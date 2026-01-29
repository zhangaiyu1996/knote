package cn.com.zhangaiyu.knote.knote

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform