package com.farhanfrozen.catatankuliah.ui

import com.farhanfrozen.catatankuliah.data.Catatan

data class CatatanUiState(
    val judulInput: String = "",
    val mataKuliahInput: String = "",
    val deadlineInput: String = "",
    val isiInput: String = "",
    val daftarCatatan: List<Catatan> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)