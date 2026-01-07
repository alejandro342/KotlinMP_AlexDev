package com.alex.dev.exampleuno.navigation


object Routes {
    const val LOGIN = "login"
    const val HOME = "home"
    const val DETAIL = "detail/{id}"
    fun detail(id: String) = "detail/$id"
}