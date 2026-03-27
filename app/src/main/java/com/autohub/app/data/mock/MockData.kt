package com.autohub.app.data.mock

import com.autohub.app.domain.model.Car
import com.autohub.app.domain.model.News
import com.autohub.app.domain.model.Post
import com.autohub.app.domain.model.User

object MockData {

    val mockUser = User(
        id = "1",
        nickname = "车友小明",
        avatar = "https://i.pravatar.cc/150?img=1",
        bio = "热爱汽车，喜欢分享用车心得",
        followersCount = 128,
        followingCount = 56,
        createdAt = System.currentTimeMillis()
    )

    val mockNewsList = listOf(
        News(
            id = "1",
            title = "2024款特斯拉Model Y正式发布，续航突破700公里",
            summary = "特斯拉今日正式发布2024款Model Y，新车在外观、内饰、续航等方面都有显著提升，续航里程最高可达715公里...",
            coverUrl = "https://images.unsplash.com/photo-1560958089-b8a1929cea89?w=800",
            authorId = "1",
            category = "新车",
            tags = listOf("特斯拉", "Model Y", "电动车"),
            viewCount = 12580,
            commentCount = 342,
            publishedAt = System.currentTimeMillis() - 86400000,
            isFavorite = false
        ),
        News(
            id = "2",
            title = "比亚迪汉EV对比特斯拉Model 3，谁更值得买？",
            summary = "两款热门电动轿车全面对比，从续航、性能、价格、智能化等多个维度深度分析，帮你做出选择...",
            coverUrl = "https://images.unsplash.com/photo-1617788138017-80ad40651399?w=800",
            authorId = "2",
            category = "评测",
            tags = listOf("比亚迪", "特斯拉", "对比评测"),
            viewCount = 8960,
            commentCount = 567,
            publishedAt = System.currentTimeMillis() - 172800000,
            isFavorite = true
        ),
        News(
            id = "3",
            title = "国内油价再次上调，92号汽油突破8元大关",
            summary = "根据国家发改委消息，自今日零时起，国内成品油价格再次上调，92号汽油每升上涨0.15元...",
            coverUrl = "https://images.unsplash.com/photo-1549317661-bd32c8ce0db2?w=800",
            authorId = "3",
            category = "热点",
            tags = listOf("油价", "新闻"),
            viewCount = 56230,
            commentCount = 1205,
            publishedAt = System.currentTimeMillis() - 43200000,
            isFavorite = false
        ),
        News(
            id = "4",
            title = "宝马新一代5系国内上市，售价43.99万起",
            summary = "宝马全新一代5系长轴距版正式上市，提供燃油和插电混动两种动力选择，共推出8款车型...",
            coverUrl = "https://images.unsplash.com/photo-1555215695-3004980ad54e?w=800",
            authorId = "4",
            category = "新车",
            tags = listOf("宝马", "5系", "豪华车"),
            viewCount = 7890,
            commentCount = 234,
            publishedAt = System.currentTimeMillis() - 259200000,
            isFavorite = false
        ),
        News(
            id = "5",
            title = "冬季用车注意事项，这5点一定要知道",
            summary = "随着气温下降，车辆使用也需要特别注意，以下是冬季用车的5个重要提示，帮你安全过冬...",
            coverUrl = "https://images.unsplash.com/photo-1449965408869-eaa3f722e40d?w=800",
            authorId = "5",
            category = "用车",
            tags = listOf("冬季", "用车知识"),
            viewCount = 3450,
            commentCount = 89,
            publishedAt = System.currentTimeMillis() - 604800000,
            isFavorite = false
        ),
        News(
            id = "6",
            title = "小米汽车SU7正式发布，售价21.59万起",
            summary = "小米汽车首款车型SU7正式上市，定位C级高性能生态科技轿车，百公里加速仅需2.78秒...",
            coverUrl = "https://images.unsplash.com/photo-1619767886558-efdc259cde1a?w=800",
            authorId = "6",
            category = "新车",
            tags = listOf("小米", "SU7", "电动车"),
            viewCount = 89320,
            commentCount = 3421,
            publishedAt = System.currentTimeMillis() - 3600000,
            isFavorite = false
        )
    )

    val mockCarList = listOf(
        Car(
            id = "1",
            brandId = "1",
            name = "Model Y 长续航版",
            level = "中型SUV",
            priceMin = 29.99,
            priceMax = 36.39,
            energyType = "纯电动",
            imageUrl = "https://images.unsplash.com/photo-1560958089-b8a1929cea89?w=800",
            isFavorite = false
        ),
        Car(
            id = "2",
            brandId = "2",
            name = "比亚迪汉 EV",
            level = "中大型车",
            priceMin = 20.98,
            priceMax = 29.98,
            energyType = "纯电动",
            imageUrl = "https://images.unsplash.com/photo-1617788138017-80ad40651399?w=800",
            isFavorite = true
        ),
        Car(
            id = "3",
            brandId = "3",
            name = "宝马5系 530Li",
            level = "中大型车",
            priceMin = 43.99,
            priceMax = 52.99,
            energyType = "汽油",
            imageUrl = "https://images.unsplash.com/photo-1555215695-3004980ad54e?w=800",
            isFavorite = false
        ),
        Car(
            id = "4",
            brandId = "4",
            name = "奔驰C级 C260L",
            level = "中型车",
            priceMin = 33.32,
            priceMax = 37.65,
            energyType = "汽油+48V轻混",
            imageUrl = "https://images.unsplash.com/photo-1618843479313-40f8afb4b4d8?w=800",
            isFavorite = false
        ),
        Car(
            id = "5",
            brandId = "5",
            name = "奥迪A4L 40TFSI",
            level = "中型车",
            priceMin = 32.18,
            priceMax = 40.08,
            energyType = "汽油",
            imageUrl = "https://images.unsplash.com/photo-1603584173870-7f23fdae1b7a?w=800",
            isFavorite = false
        ),
        Car(
            id = "6",
            brandId = "6",
            name = "小米SU7 标准版",
            level = "中大型车",
            priceMin = 21.59,
            priceMax = 29.99,
            energyType = "纯电动",
            imageUrl = "https://images.unsplash.com/photo-1619767886558-efdc259cde1a?w=800",
            isFavorite = true
        ),
        Car(
            id = "7",
            brandId = "7",
            name = "理想L9 Max",
            level = "大型SUV",
            priceMin = 42.98,
            priceMax = 45.98,
            energyType = "增程式",
            imageUrl = "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?w=800",
            isFavorite = false
        ),
        Car(
            id = "8",
            brandId = "1",
            name = "Model 3 焕新版",
            level = "中型车",
            priceMin = 23.19,
            priceMax = 33.59,
            energyType = "纯电动",
            imageUrl = "https://images.unsplash.com/photo-1560958089-b8a1929cea89?w=800",
            isFavorite = false
        )
    )

    val mockPostList = listOf(
        Post(
            id = "1",
            userId = "101",
            content = "今天去看了新款特斯拉Model Y，内饰真的提升了很多，空间也更大了。大家怎么看？#特斯拉 #ModelY",
            images = listOf(
                "https://images.unsplash.com/photo-1560958089-b8a1929cea89?w=800",
                "https://images.unsplash.com/photo-1617788138017-80ad40651399?w=800"
            ),
            topicId = "1",
            likeCount = 128,
            commentCount = 45,
            createdAt = System.currentTimeMillis() - 7200000,
            isLiked = false
        ),
        Post(
            id = "2",
            userId = "102",
            content = "宝马3系和奔驰C级怎么选？纠结中...主要是日常通勤用，偶尔跑跑高速。预算35万左右，求推荐！",
            images = null,
            topicId = "2",
            likeCount = 89,
            commentCount = 67,
            createdAt = System.currentTimeMillis() - 14400000,
            isLiked = true
        ),
        Post(
            id = "3",
            userId = "103",
            content = "刚提的新车，比亚迪汉EV，续航真的扎实！开了两周，实际续航能达到标称的90%以上，很满意！",
            images = listOf(
                "https://images.unsplash.com/photo-1617788138017-80ad40651399?w=800"
            ),
            topicId = "3",
            likeCount = 256,
            commentCount = 89,
            createdAt = System.currentTimeMillis() - 21600000,
            isLiked = false
        ),
        Post(
            id = "4",
            userId = "104",
            content = "油价又涨了，感觉开燃油车成本越来越高。在考虑要不要换电动车，大家有什么建议？",
            images = null,
            topicId = "4",
            likeCount = 67,
            commentCount = 123,
            createdAt = System.currentTimeMillis() - 28800000,
            isLiked = false
        ),
        Post(
            id = "5",
            userId = "105",
            content = "小米SU7实车体验分享：外观真的很惊艳，内饰用料也不错，车机系统很流畅。性价比确实高！",
            images = listOf(
                "https://images.unsplash.com/photo-1619767886558-efdc259cde1a?w=800",
                "https://images.unsplash.com/photo-1618843479313-40f8afb4b4d8?w=800",
                "https://images.unsplash.com/photo-1603584173870-7f23fdae1b7a?w=800"
            ),
            topicId = "5",
            likeCount = 342,
            commentCount = 156,
            createdAt = System.currentTimeMillis() - 3600000,
            isLiked = true
        )
    )

    fun getNewsById(id: String): News? = mockNewsList.find { it.id == id }

    fun getCarById(id: String): Car? = mockCarList.find { it.id == id }

    fun getPostById(id: String): Post? = mockPostList.find { it.id == id }

    fun getNewsByCategory(category: String): List<News> {
        return if (category == "recommend") mockNewsList
        else mockNewsList.filter { it.category == category || category == "all" }
    }

    fun getCarsByFilter(level: String?, energyType: String?, minPrice: Double?, maxPrice: Double?): List<Car> {
        return mockCarList.filter { car ->
            (level == null || car.level == level) &&
            (energyType == null || car.energyType == energyType) &&
            (minPrice == null || car.priceMax >= minPrice) &&
            (maxPrice == null || car.priceMin <= maxPrice)
        }
    }

    fun searchNews(query: String): List<News> {
        return mockNewsList.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.summary?.contains(query, ignoreCase = true) == true
        }
    }

    fun searchCars(query: String): List<Car> {
        return mockCarList.filter {
            it.name.contains(query, ignoreCase = true) ||
            it.level.contains(query, ignoreCase = true)
        }
    }
}
