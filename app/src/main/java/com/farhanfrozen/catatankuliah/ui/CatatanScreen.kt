package com.farhanfrozen.catatankuliah.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.farhanfrozen.catatankuliah.data.Catatan
import com.farhanfrozen.catatankuliah.ui.theme.CatatanKuliahTheme

@Composable
fun CatatanScreen(
    viewModel: CatatanViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    CatatanContent(
        state = uiState,
        onEvent = viewModel::onEvent
    )
}

@Composable
fun CatatanContent(
    state: CatatanUiState,
    onEvent: (CatatanEvent) -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(16.dp)
    ) {
        Text(
            text = "Catatan Tugas",
            style = MaterialTheme.typography.titleLarge,
            color = colors.onBackground
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Layar membaca state. Tombol hanya mengirim event ke ViewModel.",
            style = MaterialTheme.typography.bodySmall,
            color = colors.onBackground.copy(alpha = 0.75f)
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Kolom 1: Nama Tugas
        OutlinedTextField(
            value = state.judulInput,
            onValueChange = { onEvent(CatatanEvent.OnJudulChanged(it)) },
            placeholder = { Text("Nama tugas") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colors.primary,
                unfocusedBorderColor = colors.outline,
                focusedContainerColor = colors.surface,
                unfocusedContainerColor = colors.surface,
                focusedTextColor = colors.onSurface,
                unfocusedTextColor = colors.onSurface
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Kolom 2: Mata Kuliah
        OutlinedTextField(
            value = state.mataKuliahInput,
            onValueChange = { onEvent(CatatanEvent.OnMataKuliahChanged(it)) },
            placeholder = { Text("Mata kuliah") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colors.primary,
                unfocusedBorderColor = colors.outline,
                focusedContainerColor = colors.surface,
                unfocusedContainerColor = colors.surface,
                focusedTextColor = colors.onSurface,
                unfocusedTextColor = colors.onSurface
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Kolom 3: Deadline
        OutlinedTextField(
            value = state.deadlineInput,
            onValueChange = { onEvent(CatatanEvent.OnDeadlineChanged(it)) },
            placeholder = { Text("Deadline (cth: 10 Des 2026)") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colors.primary,
                unfocusedBorderColor = colors.outline,
                focusedContainerColor = colors.surface,
                unfocusedContainerColor = colors.surface,
                focusedTextColor = colors.onSurface,
                unfocusedTextColor = colors.onSurface
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Kolom 4: Deskripsi Tugas
        OutlinedTextField(
            value = state.isiInput,
            onValueChange = { onEvent(CatatanEvent.OnIsiChanged(it)) },
            placeholder = { Text("Deskripsi tugas") },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = colors.primary,
                unfocusedBorderColor = colors.outline,
                focusedContainerColor = colors.surface,
                unfocusedContainerColor = colors.surface,
                focusedTextColor = colors.onSurface,
                unfocusedTextColor = colors.onSurface
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(84.dp)
        )

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = { onEvent(CatatanEvent.OnSimpanClicked) },
            colors = ButtonDefaults.buttonColors(
                containerColor = colors.primary,
                contentColor = colors.onPrimary
            ),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .fillMaxWidth()
                .height(42.dp)
        ) {
            Text(text = "Simpan", style = MaterialTheme.typography.labelLarge)
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (state.errorMessage != null) {
            Text(
                text = state.errorMessage,
                color = colors.error,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    CircularProgressIndicator(
                        color = colors.primary,
                        strokeWidth = 3.dp,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
            state.daftarCatatan.isEmpty() -> {
                Text(
                    text = "Belum ada catatan tugas.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onBackground
                )
            }
            else -> {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(state.daftarCatatan, key = { it.id }) { tugas ->
                        ItemTugasCard(
                            catatan = tugas,
                            onHapus = { onEvent(CatatanEvent.OnHapusClicked(tugas.id)) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ItemTugasCard(
    catatan: Catatan,
    onHapus: () -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Surface(
        color = colors.secondaryContainer,
        contentColor = colors.onSecondaryContainer,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = catatan.judul,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = colors.onSecondaryContainer
                )
                Text(
                    text = "${catatan.mataKuliah} • Deadline: ${catatan.deadline}",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.primary
                )
                if (catatan.isi.isNotBlank()) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = catatan.isi,
                        fontSize = 13.sp,
                        color = colors.onSecondaryContainer.copy(alpha = 0.8f)
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            TextButton(onClick = onHapus) {
                Text(
                    text = "Hapus",
                    color = colors.primary,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                )
            }
        }
    }
}

// ==========================================
// PREVIEW STATES (Normal, Loading, Error)
// ==========================================

@Preview(name = "Normal State Preview", showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun CatatanContentPreview() {
    CatatanKuliahTheme {
        CatatanContent(
            state = CatatanUiState(
                daftarCatatan = listOf(
                    Catatan(
                        id = 1L,
                        judul = "Implementasi State & ViewModel",
                        mataKuliah = "Pemrograman Mobile",
                        deadline = "5 Des 2026",
                        isi = "Materi Jetpack Compose & State Management"
                    ),
                    Catatan(
                        id = 2L,
                        judul = "Normalisasi Tabel",
                        mataKuliah = "Basis Data",
                        deadline = "8 Des 2026",
                        isi = "Normalisasi 1NF sampai 3NF dan Relasi Tabel"
                    )
                )
            ),
            onEvent = {}
        )
    }
}

@Preview(name = "Loading State Preview", showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun CatatanLoadingPreview() {
    CatatanKuliahTheme {
        CatatanContent(
            state = CatatanUiState(isLoading = true),
            onEvent = {}
        )
    }
}

@Preview(name = "Error State Preview", showBackground = true, widthDp = 360, heightDp = 760)
@Composable
fun CatatanErrorPreview() {
    CatatanKuliahTheme {
        CatatanContent(
            state = CatatanUiState(
                errorMessage = "Nama tugas tidak boleh kosong",
                daftarCatatan = emptyList()
            ),
            onEvent = {}
        )
    }
}