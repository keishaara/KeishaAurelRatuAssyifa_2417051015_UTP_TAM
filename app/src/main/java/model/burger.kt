package com.example.keishaaurelratuassyifa_2417051015_utp_tam.model

import androidx.annotation.DrawableRes

data class Burger(
    val nama: String,
    val deskripsi: String,
    val harga: String,
    @DrawableRes val gambar: Int
)