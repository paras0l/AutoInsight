package com.autohub.app.core.constant

object AppConstants {
    const val BASE_URL = "https://api.autohub.com/"
    const val DATABASE_NAME = "autohub.db"
    const val PAGE_SIZE = 20
    const val CACHE_DURATION = 5 * 60 * 1000
    
    object Preferences {
        const val KEY_TOKEN = "token"
        const val KEY_USER_ID = "user_id"
        const val KEY_THEME = "theme"
    }
}

object NavigationRoutes {
    const val HOME = "home"
    const val NEWS = "news"
    const val NEWS_DETAIL = "news_detail/{newsId}"
    const val CAR = "car"
    const val CAR_DETAIL = "car_detail/{carId}"
    const val COMMUNITY = "community"
    const val POST_DETAIL = "post_detail/{postId}"
    const val PROFILE = "profile"
    const val SETTINGS = "settings"
    const val LOGIN = "login"
}
