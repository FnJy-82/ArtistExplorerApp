package com.example.artistexplorerapp.ui.state

import com.example.artistexplorerapp.ui.model.Artist

sealed class ArtistUiState {

    data object Initial : ArtistUiState()
    data object Loading : ArtistUiState()
    data class Success(val artist: Artist) : ArtistUiState()
    data class Error(val message: String) : ArtistUiState()
}