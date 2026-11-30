package com.farhanfrozen.catatankuliah.data

data class Catatan(
    val id: Long = System.currentTimeMillis(),
    val judul: String,
    val mataKuliah: String,
    val deadline: String,
    val isi: String
)