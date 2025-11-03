package com.tammam.pertemuan5.model

data class Post(
    val username: String,
    val profileImage: Int,
    val postImage: String, // ubah dari Int ke String
    val caption: String
)
