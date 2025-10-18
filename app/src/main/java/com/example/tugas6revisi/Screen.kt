package com.example.tugas6revisi

import java.net.URLEncoder
import java.nio.charset.StandardCharsets

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")

    object Detail : Screen("detail") {

        fun createRouteFromLogin(email: String): String {
            val encodedEmail = URLEncoder.encode(email, StandardCharsets.UTF_8.name())
            return "detail?email=$encodedEmail"
        }

        fun createRouteFromRegister(nim: String, nama: String, email: String, alamat: String): String {
            val encodedNim = URLEncoder.encode(nim, StandardCharsets.UTF_8.name())
            val encodedNama = URLEncoder.encode(nama, StandardCharsets.UTF_8.name())
            val encodedEmail = URLEncoder.encode(email, StandardCharsets.UTF_8.name())
            val encodedAlamat = URLEncoder.encode(alamat, StandardCharsets.UTF_8.name())
            return "detail?nim=$encodedNim&nama=$encodedNama&email=$encodedEmail&alamat=$encodedAlamat"
        }
    }
}