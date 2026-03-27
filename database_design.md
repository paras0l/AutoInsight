# 数据库设计文档

本文档说明移动端本地缓存的库表结构设计、字段用途及其架构意图。

---

## 📌 设计理念与意图总览

1.  **缓存至上 (Single Source of Truth, SSOT)**: 所有实体全员标配 `cached_at` (Long) 字段，以此控制数据的保鲜期。应用打开时优先读取本地数据库，结合该时间戳可判断是否需要发起网络请求更新缓存。
2.  **字符串主键**: 所有实体的主键 (`id`) 已统一采用 `String` 类型，保证能够兼容后端的 UUID 或是雪花算法下发的高精度数值 (BigInt 转 String处理)，杜绝 32位整形 (`Int`) 瓶颈。
3.  **反范式设计 (Denormalization)**: 为了追求极高的移动界面渲染性能，适当冗余了一些关系计数。比如在 User 表存储 `followers_count`、 在 Post 表留存 `like_count`、并在子级（如 Comment）中冗余了外键对应的发帖人名字跟头像 (`user_nickname`, `user_avatar`)，避免复杂联合查询导致的性能消耗。
4.  **外键扁平化 (JSON 存储)**: 针对数组类的数据对象（如 `List<String> images`），采用序列化后存储为 `String` 的方案，避免创建一对多维度的交叉查询表。

---

## 1. 用户表 (`users`)
**实体配置**: `UserEntity`

主要存储当前登录用户以及在社区模块中缓存下来的其他用户的基本信息。

| 字段名称 | 数据类型 | 默认值 | 用途说明与设计意图 |
| :--- | :--- | :--- | :--- |
| `id` | String | - | 主键，用户的全网唯一标识符。 |
| `nickname` | String | - | 用户昵称，用于界面主要展示。 |
| `avatar` | String? | null | 头像的 URL 指针。设计为可空，支持用户暂未上传。 |
| `bio` | String? | null | 用户个人签名/简介。 |
| `phone` | String? | null | 用户绑定的手机号，主要用于展示给账户本人查看。 |
| `email` | String? | null | 邮箱地址，绑定状态展示。 |
| `role` | Int | 0 | 角色权限校验（0=普通用户）。判断加 V 认证或管理权限。 |
| `status` | Int | 1 | 账户状态（1=正常，0=封禁等）。用于安全拦截。 |
| `followers_count`| Int | - | 冗余字段：粉丝总数。 |
| `following_count`| Int | - | 冗余字段：关注总数。避免使用 `COUNT()` 实时计算。 |
| `created_at` | Long | - | 注册时间的毫秒级时间戳。支持各时区转换。 |
| `is_current_user`| Boolean | false | **核心意图**：是否是本机登录用户。方便查询 `WHERE is_current_user=1`，免去依赖 SharedPreferences 保存登录态的麻烦。 |
| `cached_at` | Long | 系统当前时间 | 缓存的写入时间，过期判定标尺。 |

---

## 2. 社区帖子表 (`posts`)
**实体配置**: `PostEntity`

用于本地缓存社区图文动态列表。

| 字段名称 | 数据类型 | 默认值 | 用途说明与设计意图 |
| :--- | :--- | :--- | :--- |
| `id` | String | - | 帖子主键。 |
| `user_id` | String | - | 发帖人 ID (外键)。 |
| `content` | String | - | 发帖的文本内容主体。 |
| `images` | String? | null | **设计意图**：被序列化为 JSON 字符串的图片 URL 列表。由于图片和帖子的从属极强且基本随帖子同时出现，这种单列序列化设计能省去关联表的 JOIN 耗时。 |
| `topic_id` | String? | null | 关联的话题/圈子的 ID (例如#选车求助#)。 |
| `like_count` | Int | - | 冗余字段：点赞数。 |
| `comment_count`| Int | - | 冗余字段：回复数。 |
| `created_at` | Long | - | 发帖时间戳。 |
| `is_liked` | Boolean | - | 本机用户当前是否已经点赞此条帖子。 |
| `user_nickname`| String? | null | **反范式设计**：冗余发布者名字，列表一查到底无需跨表连线 user 库。 |
| `user_avatar` | String? | null | **反范式设计**：冗余发布者头像。 |
| `cached_at` | Long | 系统当前时间 | 方便配置 LRU 或定时清空策略的缓存时间。 |

---

## 3. 评论表 (`comments`)
**实体配置**: `CommentEntity`

用于缓存帖子详情页下方的留言。

| 字段名称 | 数据类型 | 默认值 | 用途说明与设计意图 |
| :--- | :--- | :--- | :--- |
| `id` | String | - | 评论主键。 |
| `post_id` | String | - | 关联的帖子标识 ID。 |
| `user_id` | String | - | 发表此评论的用户 ID。 |
| `content` | String | - | 留言正文。 |
| `created_at` | Long | - | 留言时间。 |
| `user_nickname`| String? | null | 冗余设计：由于大量刷新，此冗余降低系统开销。 |
| `user_avatar` | String? | null | 冗余发布者头像。 |
| `cached_at` | Long | 系统当前时间 | 本地控制释放的缓冲字段。 |

---

## 4. 资讯表 (`news`)
**实体配置**: `NewsEntity`

对应首页或资讯栏目的缓存列表核心（PGC 内容）。

| 字段名称 | 数据类型 | 默认值 | 用途说明与设计意图 |
| :--- | :--- | :--- | :--- |
| `id` | String | - | 文章主键。 |
| `title` | String | - | 资讯标题。 |
| `summary` | String? | null | 列表页预览的导语/引子。 |
| `cover_url` | String? | null | 封面图地址。 |
| `author_id` | String | - | 关联到发布编辑/创作者。 |
| `category` | String | - | 分类（如：新车、评测）。方便直接做查询筛选过滤分类。 |
| `tags` | String? | null | JSON 格式化的标签组（例如：`["特斯拉", "国产"]`）。 |
| `view_count` | Int | - | 浏览点击量（热度参考）。 |
| `comment_count`| Int | - | 评论数。 |
| `published_at` | Long | - | 真正上线的排期时间戳。 |
| `is_favorite` | Boolean | - | 用于用户收藏夹的联动标记。 |
| `cached_at` | Long | 系统当前时间 | 缓存控制。 |

---

## 5. 车辆快照库 (`cars`)
**实体配置**: `CarEntity`

常用于在各种瀑布流和搜索卡片展示时的骨架模型。

| 字段名称 | 数据类型 | 默认值 | 用途说明与设计意图 |
| :--- | :--- | :--- | :--- |
| `id` | String | - | 车辆主键 ID。 |
| `brand_id` | String | - | 外键，从属汽车品牌的 ID。 |
| `name` | String | - | 车系全称（如：Model Y 长续航版）。 |
| `level` | String | - | 车型尺寸（中大型车/SUV等），方便条件搜索。 |
| `price_min` | Double | - | 基础跨度报价，浮点可满足万元单位等计算。 |
| `price_max` | Double | - | 顶配跨度报价。 |
| `energy_type` | String | - | 能源类型（纯电动/插电等），用于快速筛选搜索。 |
| `image_url` | String? | null | 预览封面图片 URL。 |
| `is_favorite` | Boolean| false | 是否被当前用户收藏。 |
| `cached_at` | Long | 系统当前时间 | 缓存控制。 |

---

## 6. 车辆品牌库 (`car_brands`)
**实体配置**: `CarBrandEntity`

用于渲染“选车 - 找品牌”首字母聚合页面。

| 字段名称 | 数据类型 | 默认值 | 用途说明与设计意图 |
| :--- | :--- | :--- | :--- |
| `id` | String | - | 品牌主键 ID。 |
| `name` | String | - | 品牌全称。 |
| `logo_url` | String? | null | 品牌 Logo URL 链接。 |
| `initial` | String | - | 品牌设计的精准冗余，即首字母排序关键字（如 A 代表 奥迪），用于前端 RecyclerView 黏性索引头的高速渲染。 |
| `cached_at` | Long | 系统当前时间 | 缓存控制。 |

---

## 7. 车型详情明细表 (`car_details`)
**实体配置**: `CarDetailEntity`

对于深度浏览产生的极大详情模型做的单独宽表，避免拉低轻量级列表 (`cars`) 数据库表的查询速度。

| 字段名称 | 数据类型 | 默认值 | 用途说明与设计意图 |
| :--- | :--- | :--- | :--- |
| `id` ~ `is_favorite`| (与Car相同) | - | 为了能够无需联表直接从本库拿到所有头部展示所需数据。 |
| `images` | String? | null | 序列化的长画廊图片数组 (JSON)。 |
| `description` | String? | null | 文案描述与评语。 |
| `engine` | String? | null | 发动机具体评测配置，采用 `Nullable` 防止新能源车脱框处理。 |
| `transmission` | String? | null | 变速箱信息。 |
| `fuel_consumption`| String? | null | 工信部油耗/电耗。 |
| `seats` | Int? | null | 物理座位数配置表（如：7座、5座）。 |
| `dimensions` | String? | null | (长宽高体积) 等配置参数。 |
| `cached_at` | Long | 系统当前时间 | 详情极容易变旧变脏（如降价调价），通常设定该缓存存活期较短。 |
