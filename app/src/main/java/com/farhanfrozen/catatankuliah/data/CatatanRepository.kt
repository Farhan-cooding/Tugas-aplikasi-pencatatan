package com.farhanfrozen.catatankuliah.data

import kotlinx.coroutines.delay

class CatatanRepository {
    private val daftarCatatan = mutableListOf(
        Catatan(
            id = 1L,
            judul = "Implementasi State & ViewModel",
            mataKuliah = "Pemrograman Mobile",
            deadline = "5 Desember 2026",
            isi = "Membuat aplikasi Jetpack Compose dengan 4 kolom input dan state preview."
        ),
        Catatan(
            id = 2L,
            judul = "Perancangan ERD & DFD",
            mataKuliah = "Rekayasa Perangkat Lunak",
            deadline = "8 Desember 2026",
            isi = "Menyelesaikan diagram konteks hingga DFD Level 2."
        )
    )

    suspend fun ambilSemuaCatatan(): List<Catatan> {
        delay(800) // Simulasi loading jaringan/database
        return daftarCatatan.toList()
    }

    suspend fun tambahCatatan(catatan: Catatan): List<Catatan> {
        delay(300)
        daftarCatatan.add(0, catatan)
        return daftarCatatan.toList()
    }

    suspend fun hapusCatatan(id: Long): List<Catatan> {
        delay(200)
        daftarCatatan.removeAll { it.id == id }
        return daftarCatatan.toList()
    }
}