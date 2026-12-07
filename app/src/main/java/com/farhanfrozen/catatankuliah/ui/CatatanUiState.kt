package com.farhanfrozen.catatankuliah.ui

import com.farhanfrozen.catatankuliah.data.Catatan

/**
 * Representasi tunggal keadaan UI layar catatan.
 */
data class CatatanUiState(
    val daftar: List<Catatan> = emptyList(),
    val namaTersimpan: String = "",
    val namaInput: String = "",
    val tampilkanIsi: Boolean = true,
    val judulInput: String = "",
    val isiInput: String = "",
    val catatanYangDiedit: Catatan? = null,
    val sedangMemuat: Boolean = true,
    val pesan: String? = null
) {
    val sedangMengedit: Boolean get() = catatanYangDiedit != null
}
