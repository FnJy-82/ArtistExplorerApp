package com.example.artistexplorerapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.artistexplorerapp.data.container.ArtistServerContainer
import com.example.artistexplorerapp.ui.state.ArtistUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {

    private val container = ArtistServerContainer()
    private val repository = container.ArtistServerRepository
    private val _uiState = MutableStateFlow<ArtistUiState>(ArtistUiState.Initial)
    val uiState: StateFlow<ArtistUiState> = _uiState

    fun loadArtist(name: String) {
        viewModelScope.launch {
            _uiState.value = ArtistUiState.Loading

            if (name.isBlank()) {
                _uiState.value = ArtistUiState.Error("Artist name cannot be empty.")
                return@launch
            }

            val artist = repository.GetArtist(name)

            if (artist != null) {
                _uiState.value = ArtistUiState.Success(artist)
            } else {
                _uiState.value = ArtistUiState.Error("Artist not found.")
            }
        }
    }
}