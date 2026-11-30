package com.farhanfrozen.catatankuliah.ui

sealed interface CatatanEvent {
    data class OnJudulChanged(val value: String) : CatatanEvent
    data class OnMataKuliahChanged(val value: String) : CatatanEvent
    data class OnDeadlineChanged(val value: String) : CatatanEvent
    data class OnIsiChanged(val value: String) : CatatanEvent
    data object OnSimpanClicked : CatatanEvent
    data class OnHapusClicked(val id: Long) : CatatanEvent
}