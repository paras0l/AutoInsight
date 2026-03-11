# AutoHub - 汽车资讯平台 Android 客户端

## 项目概述

AutoHub 是一款面向汽车爱好者的资讯聚合平台，类似于懂车帝，提供汽车资讯、车型库、用户社区、用车服务等功能。

---

## 快速启动

### 环境要求

| 依赖项 | 版本要求 |
|--------|----------|
| **JDK** | 17+ (推荐 Corretto 17 或 Zulu 17) |
| **Android SDK** | API 34 (Android 14) |
| **Gradle** | 8.2 (项目自带 Wrapper) |
| **Android Studio** | Hedgehog (2023.1.1) 或更高版本 |

### 配置 SDK 路径

在项目根目录创建 `local.properties` 文件（如不存在），配置 Android SDK 路径：

```properties
sdk.dir=/path/to/your/Android/sdk
```

macOS 默认路径：
```properties
sdk.dir=/Users/<username>/Library/Android/sdk
```

### 构建项目

#### 方式一：使用命令行

```bash
# 进入项目目录
cd /path/to/aiapps

# 赋予 Gradle Wrapper 执行权限（首次运行）
chmod +x ./gradlew

# 构建 Debug APK
./gradlew assembleDebug

# 构建完成后，APK 位于：
# app/build/outputs/apk/debug/app-debug.apk
```

#### 方式二：使用 Android Studio

1. 打开 Android Studio
2. 选择 **File → Open**，选择项目目录
3. 等待 Gradle 同步完成
4. 点击 **Build → Build Bundle(s) / APK(s) → Build APK(s)**

### 运行项目

#### 方式一：使用命令行（模拟器）

```bash
# 查看可用模拟器
emulator -list-avds

# 启动模拟器
emulator -avd <AVD_NAME> &

# 等待设备就绪并安装 APK
adb wait-for-device
adb install -r app/build/outputs/apk/debug/app-debug.apk

# 启动应用
adb shell am start -n com.autohub.app/.MainActivity
```

#### 方式二：使用命令行（真机）

1. 在手机上开启 **开发者选项** 和 **USB 调试**
2. 通过 USB 连接手机到电脑
3. 运行以下命令：

```bash
# 查看已连接设备
adb devices

# 安装 APK
adb install -r app/build/outputs/apk/debug/app-debug.apk

# 启动应用
adb shell am start -n com.autohub.app/.MainActivity
```

#### 方式三：使用 Android Studio

1. 在 Android Studio 中打开项目
2. 选择目标设备（模拟器或已连接的真机）
3. 点击 **Run ▶** 按钮或按 `Ctrl+R` (macOS: `⌘R`)

### 常见问题

#### Gradle 构建失败

如果使用 `./gradlew` 命令没有输出，可以尝试直接调用 Java：

```bash
java -Dorg.gradle.appname=gradlew \
     -classpath gradle/wrapper/gradle-wrapper.jar \
     org.gradle.wrapper.GradleWrapperMain \
     assembleDebug --console=plain
```

#### 清理构建缓存

```bash
./gradlew clean
```

#### 查看详细构建日志

```bash
./gradlew assembleDebug --info --stacktrace
```

---

## 技术架构

### 技术栈

| 层级 | 技术选型 | 理由 |
|------|----------|------|
| **UI层** | Jetpack Compose | 声明式UI，现代开发体验，性能优异 |
| **架构层** | MVVM + Clean Architecture | 清晰分层，易于测试维护 |
| **网络层** | Retrofit + OkHttp | 成熟稳定，生态完善 |
| **本地存储** | Room + DataStore | 类型安全，协程支持 |
| **状态管理** | Kotlin Flow + StateFlow | 响应式数据流 |
| **依赖注入** | Hilt | 官方推荐，编译时注入 |
| **图片加载** | Coil | Kotlin优先，轻量高效 |
| **日志监控** | Timber + Firebase Crashlytics | 开发调试 + 生产监控 |
| **自动化测试** | JUnit4 + MockK + Turbine | 单元测试 + 协程测试 |

### 项目结构

```
com.autohub.app/
├── data/                          # 数据层
│   ├── local/                     # 本地数据源
│   │   ├── dao/                   # Room DAOs
│   │   ├── entity/                # Room 实体
│   │   └── datastore/             # DataStore preferences
│   ├── remote/                    # 远程数据源
│   │   ├── api/                   # Retrofit API 接口
│   │   ├── dto/                   # 数据传输对象
│   │   └── interceptor/           # 网络拦截器
│   ├── repository/                # Repository 实现
│   └── mapper/                    # DTO <-> Domain 映射
├── domain/                        # 领域层
│   ├── model/                     # 领域模型
│   ├── repository/                # Repository 接口
│   ├── usecase/                   # 用例实现
│   └── util/                      # 领域工具类
├── presentation/                  # 表现层
│   ├── ui/                        # Compose 页面
│   │   ├── home/                  # 首页模块
│   │   ├── news/                  # 资讯模块
│   │   ├── car/                   # 车型库模块
│   │   ├── community/             # 社区模块
│   │   ├── profile/               # 个人中心模块
│   │   └── components/            # 公共组件
│   ├── viewmodel/                 # ViewModels
│   ├── navigation/                # 导航配置
│   └── theme/                     # 主题配置
├── di/                            # Hilt 依赖注入模块
├── core/                          # 核心功能
│   ├── base/                      # 基类封装
│   ├── extension/                 # 扩展函数
│   ├── util/                      # 工具类
│   └── constant/                  # 常量定义
└── test/                          # 测试目录
```

---

## 功能模块

### 基本功能 (MVP)

#### 1. 首页 (Home)

| 功能 | 描述 | 优先级 |
|------|------|--------|
| 顶部搜索框 | 全局搜索（车型、资讯、帖子） | P0 |
| Banner 轮播 | 重要活动/广告展示 | P0 |
| 快捷入口 | 选车、询价、社区、用车服务 | P0 |
| 推荐资讯流 | 瀑布流展示汽车资讯 | P0 |
| 热门车型卡片 | 热门/降价车型推荐 | P1 |
| 猜你喜欢 | 个性化推荐 | P1 |

#### 2. 资讯模块 (News)

| 功能 | 描述 | 优先级 |
|------|------|--------|
| 资讯列表 | 多分类资讯流（推荐、热点、视频、图片） | P0 |
| 资讯详情 | 图文/视频详情，评论互动 | P0 |
| 资讯搜索 | 按关键词搜索资讯 | P0 |
| 收藏/分享 | 收藏资讯，分享到社交平台 | P1 |
| 资讯订阅 | 订阅品牌/车型资讯推送 | P2 |

#### 3. 车型库 (Car Model)

| 功能 | 描述 | 优先级 |
|------|------|--------|
| 品牌列表 | 按字母排序的品牌列表 | P0 |
| 车型筛选 | 按级别、价位、能源类型筛选 | P0 |
| 车型详情 | 参数配置、图片库、经销商查询 | P0 |
| 对比功能 | 多车型参数对比 | P1 |
| 询价功能 | 获取当地4S店报价 | P1 |
| 降价提醒 | 车型降价通知 | P2 |

#### 4. 社区 (Community)

| 功能 | 描述 | 优先级 |
|------|------|--------|
| 帖子列表 | 关注/推荐/热门帖子流 | P0 |
| 发帖功能 | 图文/视频发帖 | P0 |
| 帖子详情 | 查看评论，回复帖子 | P0 |
| 用户主页 | 个人主页，关注粉丝 | P1 |
| 话题标签 | 按话题浏览帖子 | P1 |
| 热门话题 | 社区热门话题榜 | P2 |

#### 5. 个人中心 (Profile)

| 功能 | 描述 | 优先级 |
|------|------|--------|
| 用户登录 | 手机号+验证码登录 | P0 |
| 编辑资料 | 头像、昵称、简介 | P0 |
| 我的收藏 | 收藏的资讯/帖子 | P0 |
| 浏览历史 | 历史记录管理 | P1 |
| 我的帖子 | 发过的帖子管理 | P1 |
| 系统设置 | 通知设置、主题切换 | P1 |

---

### 高级功能 (后续迭代)

| 功能 | 描述 | 迭代优先级 |
|------|------|--------|
| 视频频道 | 汽车短视频/直播 | V1 |
| VR看车 | 360°全景看车 | V1 |
| 3D看车 | 3D模型交互展示 | V2 |
| 智能推荐 | AI个性化推荐引擎 | V1 |
| 语音助手 | 语音搜车、语音问答 | V2 |
| 社区直播 | 实时直播互动 | V2 |
| 二手车估价 | AI估值服务 | V2 |
| 违章查询 | 车辆违章查询 | V2 |
| 保养提醒 | 车辆保养提醒服务 | V2 |
| 油耗追踪 | 记录分析油耗 | V3 |
| 车友会 | 品牌/车型车友会 | V3 |
| 车载互联 | 手机-车机互联 | V3 |
| AR看车 | AR增强现实展示 | V3 |

---

## UI/UX 设计规范

### 设计系统

| 设计维度 | 规范值 |
|----------|--------|
| **设计风格** | 现代简约、信息优先、精致细节 |
| **主色调** | `#FF6B35` (活力橙) |
| **辅助色** | `#1A1A1A` (深灰)、`#F5F5F5` (浅灰)、`#FAFAFA` (极浅灰背景) |
| **字体** | Noto Sans SC (主字体，支持中英文)、Roboto (英文备选) |
| **圆角** | 8dp / 12dp / 16dp / 20dp / 24dp |
| **阴影** | 多层级阴影系统 (见下方阴影规范) |
| **间距** | 4dp 基准网格，卡片间距 16dp，内容间距 12dp |
| **背景色** | 页面主背景 `#FAFAFA`，卡片背景 `#FFFFFF` |

### 阴影规范

| 层级 | Blur | Offset | Color | 用途 |
|------|------|--------|-------|------|
| **S1 微光** | 4dp | (0, 1) | rgba(0,0,0,0.04) | 列表项、菜单项 |
| **S2 轻量** | 6dp | (0, 1) | rgba(0,0,0,0.06) | 卡片、输入框 |
| **S3 中量** | 8dp | (0, 2) | rgba(0,0,0,0.08) | 搜索框、按钮 |
| **S4 醒目** | 12dp | (0, 4) | rgba(255,107,53,0.15) | 主题色强调卡片 |
| **S5 导航** | 20dp | (0, -2) | rgba(0,0,0,0.1) | 底部导航栏投影 |

### 文字排版规范

**文字溢出处理 (强制规范)：**

所有文本组件必须设置 `textGrowth: fixed-width` 和 `width: fill_container` 属性，防止文本框根据内容自动扩展而超出屏幕。中文内容更易产生换行问题，需特别注意。

| 文本类型 | 属性设置 | 示例 |
|----------|----------|------|
| 页面/卡片标题 | textGrowth: fixed-width, width: fill_container | 新闻标题、车型名称 |
| 正文描述 | textGrowth: fixed-width, width: fill_container | 资讯摘要、帖子内容 |
| 单行文本 | textGrowth: fixed-width, width: fill_container | 用户名、价格、标签、导航文字 |
| 辅助信息 | textGrowth: fixed-width, width: fill_container | 时间、阅读量、分类标签 |

```kotlin
// 标题文字
Text(
    text = "这是一段可能很长的标题",
    modifier = Modifier.fillMaxWidth()
)

// 描述文字
Text(
    text = "这是一段较长的描述内容，可能包含多行信息",
    modifier = Modifier.fillMaxWidth()
)

// 单行文字 (用户名、标签、价格等)
Text(
    text = "用户名",
    modifier = Modifier.fillMaxWidth()
)
```

**字体规范：**

| 字体 | 用途 | 说明 |
|------|------|------|
| **Noto Sans SC** | 所有中文内容 | 思源黑体，中文显示最优 |
| **Roboto** | 英文/数字备选 | 与 Noto Sans SC 搭配协调 |

**字号规范：**

| 用途 | 字号 | 字重 | 行高 | maxLines |
|------|------|------|------|----------|
| 大标题 | 28sp | 700 | 36sp | 2 |
| 页面标题 | 22-24sp | 700 | 32sp | 1 |
| 卡片标题 | 15-16sp | 500-600 | 24sp | 2 |
| 正文内容 | 14sp | 400-500 | 20-22sp | 2-3 |
| 辅助说明 | 12-13sp | 400 | 16-18sp | 1 |
| 标签/角标 | 10-11sp | 500 | 14sp | 1 |

### 渐变规范

**品牌渐变 (用于重要卡片和头部背景)：**

```kotlin
// 主品牌渐变
fill = "linear-gradient(135deg, #FF6B35 0%, #FF8C5A 50%, #FFB366 100%)"

// 强调渐变
fill = "linear-gradient(135deg, #FFF0E6 0%, #FFE8D9 100%)"
```

### 组件规范

```kotlin
// 按钮规范
PrimaryButton: 高度 48dp, 圆角 24dp, 主色填充, 字重 600
SecondaryButton: 高度 48dp, 圆角 24dp, 描边样式, 字重 500
Chip/Filter: 高度 36-44dp, 圆角 22dp, 背景色 #F5F5F5 或主色

// 卡片规范
Card: 圆角 16dp, 阴影 S2, 背景 #FFFFFF
NewsCard: 圆角 16dp, 阴影 S2, 图片比例 16:9
CarCard: 圆角 12dp, 阴影 S2, 图片比例 4:3
PostCard: 圆角 16dp, 阴影 S2, 全宽布局

// 列表规范
ListItem: 高度 56dp, 单行 48dp, 双行 72dp
MenuItem: 高度 56dp, 圆角 12dp, 图标 22dp

// 图片规范
Avatar: 圆形或圆角 50%, 尺寸 40dp / 64dp / 72dp
Thumbnail: 圆角 8-12dp, 尺寸 90dp / 100dp / 120dp
Banner: 圆角 16-20dp, 高度 120-160dp
```

### 底部导航栏

底部导航栏是全局统一的导航组件，固定在所有页面的最底部。

| 属性 | 规范值 |
|------|--------|
| **高度** | 64dp (含底部安全区 24dp padding) |
| **背景色** | `#FFFFFF` |
| **分隔线** | 顶部 1dp 边框，颜色 `#E5E5E5` |
| **阴影** | S5 层级 (顶部投影) |
| **图标大小** | 24dp |
| **字体大小** | 10sp |
| **激活颜色** | `#FF6B35` (主橙色) |
| **未激活颜色** | `#999999` |
| **布局** | `space_around` 均等分布 |
| **内边距** | Padding(vertical: 8, horizontal: 16) + 底部安全区 24dp |

**布局要求：**
- 所有页面必须使用 `Column` 布局，MainContent区域设置 `weight = 1f` 实现占满剩余空间
- 底部导航栏固定在 Column 底部，不随内容滚动
- 页面高度固定为屏幕高度，内部使用 `justifyContent = SpaceBetween` 实现布局

```kotlin
// Compose 实现示例
Column(modifier = Modifier.fillMaxSize()) {
    // 页面内容区域
    Column(
        modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
    ) {
        // 页面内容
    }

    // 底部导航栏 (固定在底部)
    BottomNavigationBar(
        modifier = Modifier.fillMaxWidth()
    )
}
```

### 页面布局规范

**标准页面结构：**

```
┌─────────────────────────────────────┐
│ 状态栏 (44dp)                        │
├─────────────────────────────────────┤
│ 页面标题/Header区域 (48-100dp)        │
├─────────────────────────────────────┤
│                                       │
│  内容区域 (weight = 1f, 可滚动)        │
│                                       │
│                                       │
├─────────────────────────────────────┤
│ 底部导航栏 (64dp, 固定)               │
└─────────────────────────────────────┘
```

**Header 区域规范：**
- 标题字号：22sp，字重 700
- 副标题字号：14sp，字重 400，颜色 #666666
- Header 高度：56dp
- 水平内边距：16dp
- 标题区域底部间距：16dp

**内容区域规范：**
- 卡片间距：16dp (推荐资讯、车型卡片)
- 卡片内边距：16dp (标准卡片)、20dp (社区帖子卡片)
- 列表项间距：12dp
- 内容区域内边距：16dp (水平方向)
- 元素间间距：8-12dp (文字与图片)、4-6dp (密集信息)

### 深色模式

- 自动跟随系统主题
- 支持手动切换
- 色彩饱和度优化
- 对比度 WCAG AA+
- 背景色调整为 `#121212`
- 卡片背景调整为 `#1E1E1E`
- 文字颜色相应调整以保持可读性

---

## 网络层设计

### API 分层

```kotlin
// 第一层：底层 API
interface AutoHubApi {
    @GET("news/list")
    suspend fun getNewsList(@Query("page") page: Int): Response<NewsListDto>
}

// 第二层：Repository
class NewsRepositoryImpl @Inject constructor(
    private val api: AutoHubApi
) : NewsRepository {
    override fun getNewsList(page: Int): Flow<Result<List<News>>> { ... }
}

// 第三层：UseCase
class GetNewsListUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    operator fun invoke(page: Int): Flow<Result<List<News>>> { ... }
}
```

### 错误处理

```kotlin
sealed class AppException : Exception() {
    data class NetworkError(val message: String) : AppException()
    data class ServerError(val code: Int, val message: String) : AppException()
    data class ParseError(val message: String) : AppException()
    data class Unauthorized(val message: String) : AppException()
    data class ValidationError(val message: String) : AppException()
}
```

### 缓存策略

| 数据类型 | 缓存策略 | 时效 |
|----------|----------|------|
| 资讯列表 | 网络优先 + 本地缓存 | 5分钟 |
| 车型数据 | 本地缓存优先 | 24小时 |
| 用户数据 | 实时获取 | 即时 |
| 社区帖子 | 网络优先 | 2分钟 |

---

## 数据库设计

### 核心表结构

```sql
-- 用户表
CREATE TABLE users (
    id INTEGER PRIMARY KEY,
    nickname TEXT NOT NULL,
    avatar TEXT,
    bio TEXT,
    followers_count INTEGER DEFAULT 0,
    following_count INTEGER DEFAULT 0,
    created_at INTEGER
);

-- 资讯表
CREATE TABLE news (
    id INTEGER PRIMARY KEY,
    title TEXT NOT NULL,
    summary TEXT,
    cover_url TEXT,
    author_id INTEGER,
    category TEXT,
    tags TEXT,
    view_count INTEGER DEFAULT 0,
    comment_count INTEGER DEFAULT 0,
    published_at INTEGER,
    is_favorite INTEGER DEFAULT 0,
    FOREIGN KEY (author_id) REFERENCES users(id)
);

-- 车型表
CREATE TABLE car_models (
    id INTEGER PRIMARY KEY,
    brand_id INTEGER,
    name TEXT NOT NULL,
    level TEXT,
    price_min REAL,
    price_max REAL,
    energy_type TEXT,
    image_url TEXT,
    FOREIGN KEY (brand_id) REFERENCES car_brands(id)
);

-- 帖子表
CREATE TABLE posts (
    id INTEGER PRIMARY KEY,
    user_id INTEGER,
    content TEXT,
    images TEXT,
    topic_id INTEGER,
    like_count INTEGER DEFAULT 0,
    comment_count INTEGER DEFAULT 0,
    created_at INTEGER,
    FOREIGN KEY (user_id) REFERENCES users(id)
);
```

---

## 性能优化

### 启动优化

| 优化项 | 策略 |
|--------|------|
| 冷启动时间 | < 1.5秒 |
| 懒加载模块 | 按需初始化非核心功能 |
| 布局优化 | 减少嵌套，使用 Compose 优化组件 |
| 图片预加载 | 首页 Banner 预加载 |

### 内存优化

- 图片加载使用 Coil 内存缓存
- 大图采样处理
- 及时释放资源（ViewModel、协程）
- LeakCanary 内存泄漏检测

### 网络优化

- GZIP 压缩
- 请求合并
- 数据缓存
- 离线支持

### 列表优化

- Recycler/ LazyList 回收机制
- DiffUtil 增量更新
- 图片渐进式加载
- 分页加载 (Paging3)

---

## 安全性

### 数据安全

- HTTPS 双向认证
- 接口签名验证
- 敏感数据加密存储
- 防抓包检测

### 客户端安全

- 代码混淆 (R8/ProGuard)
- 动态完整性检测
- 防调试机制
- 证书锁定

---

## 测试策略

### 单元测试

| 测试类型 | 覆盖率目标 |
|----------|-----------|
| UseCase 测试 | > 80% |
| ViewModel 测试 | > 85% |
| Repository 测试 | > 70% |
| Utility 测试 | > 90% |

### UI 测试

- Compose 组件测试
- 关键流程 E2E 测试
- Golden Image 测试

### 性能测试

- 帧率监控 (60fps)
- 内存占用监控
- 启动时间监控
- 网络请求耗时

---

## 持续集成

### CI/CD 流程

```
代码提交 → 静态分析 → 单元测试 → 构建 → 集成测试 → 签名 → 上传
   ↓           ↓           ↓          ↓        ↓          ↓        ↓
Lint      Test Coverage   Build     UI Test   Sign      Firebase
Detekt    SonarQube       APK       Espresso  App Store  Distribution
```

### 质量门禁

- Lint 检查通过
- 单元测试覆盖率 > 70%
- 无 Critical/Blocker 漏洞
- 构建成功

---

## 开发规范

### Git 规范

```
分支策略: GitFlow
- main: 生产分支
- develop: 开发分支
- feature/*: 功能分支
- hotfix/*: 紧急修复

提交规范: Conventional Commits
- feat: 新功能
- fix: Bug 修复
- docs: 文档更新
- refactor: 重构
- test: 测试
- chore: 构建/工具
```

### 代码规范

- Kotlin 官方风格指南
- Compose 最佳实践
- Android 命名规范
- 注释覆盖率 > 30%

---

## 项目里程碑

### Phase 1: MVP (6-8周)

- [ ] 项目架构搭建
- [ ] 首页功能开发
- [ ] 资讯模块
- [ ] 车型库基础功能
- [ ] 用户系统 (登录/注册)
- [ ] 社区基础功能

### Phase 2: 完善 (4-6周)

- [ ] 车型对比功能
- [ ] 询价功能
- [ ] 收藏/历史记录
- [ ] 消息推送
- [ ] 性能优化
- [ ] Bug 修复

### Phase 3: 增强 (6-8周)

- [ ] 视频频道
- [ ] 智能推荐
- [ ] VR看车
- [ ] 社区直播
- [ ] 二手车估价

---

## 参考资料

- [Android 官方文档](https://developer.android.com/)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [Clean Architecture](https://developer.android.com/jetpack/compose/architecture)
- [Kotlin 协程](https://kotlinlang.org/docs/coroutines-overview.html)

---

## 贡献指南

1. Fork 本仓库
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交改动 (`git commit -m 'feat: Add amazing feature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建 Pull Request

---

## 许可证

MIT License - see LICENSE file for details
