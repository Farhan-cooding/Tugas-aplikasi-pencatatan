package com.farhanfrozen.catatankuliah.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farhanfrozen.catatankuliah.data.Catatan
import com.farhanfrozen.catatankuliah.data.CatatanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CatatanViewModel(
    private val repository: CatatanRepository = CatatanRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(CatatanUiState(isLoading = true))
    val uiState: StateFlow<CatatanUiState> = _uiState.asStateFlow()

    init {
        muatDataAwal()
    }

    private fun muatDataAwal() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val data = repository.ambilSemuaCatatan()
            _uiState.update { it.copy(isLoading = false, daftarCatatan = data) }
        }
    }

    fun onEvent(event: CatatanEvent) {
        when (event) {
            is CatatanEvent.OnJudulChanged -> {
                _uiState.update { it.copy(judulInput = event.value, errorMessage = null) }
            }
            is CatatanEvent.OnMataKuliahChanged -> {
                _uiState.update { it.copy(mataKuliahInput = event.value, errorMessage = null) }
            }
            is CatatanEvent.OnDeadlineChanged -> {
                _uiState.update { it.copy(deadlineInput = event.value, errorMessage = null) }
            }
            is CatatanEvent.OnIsiChanged -> {
                _uiState.update { it.copy(isiInput = event.value, errorMessage = null) }
            }
            is CatatanEvent.OnSimpanClicked -> {
                simpanCatatan()
            }
            is CatatanEvent.OnHapusClicked -> {
                hapusCatatan(event.id)
            }
        }
    }

    private fun simpanCatatan() {
        val state = _uiState.value
        if (state.judulInput.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Nama tugas tidak boleh kosong") }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            val tugasBaru = Catatan(
                judul = state.judulInput.trim(),
                mataKuliah = state.mataKuliahInput.trim().ifBlank { "Umum" },
                deadline = state.deadlineInput.trim().ifBlank { "-" },
                isi = state.isiInput.trim()
            )
            val updatedList = repository.tambahCatatan(tugasBaru)
            _uiState.update {
                it.copy(
                    judulInput = "",
                    mataKuliahInput = "",
                    deadlineInput = "",
                    isiInput = "",
                    daftarCatatan = updatedList,
                    isLoading = false
                )
            }
        }
    }

    private fun hapusCatatan(id: Long) {
        viewModelScope.launch {
            val updatedList = repository.hapusCatatan(id)
            _uiState.update { it.copy(daftarCatatan = updatedList) }
        }
    }
}