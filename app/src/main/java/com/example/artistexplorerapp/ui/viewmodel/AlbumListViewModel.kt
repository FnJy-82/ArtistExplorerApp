package com.example.artistexplorerapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.artistexplorerapp.data.container.ArtistServerContainer
import com.example.artistexplorerapp.ui.model.Album
import com.example.artistexplorerapp.ui.state.ArtistUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AlbumListViewModel : ViewModel() {
    private val container = ArtistServerContainer()
    private val repository = container.ArtistServerRepository
    private val _uiState = MutableStateFlow<ArtistUiState>(ArtistUiState.Initial)
    val uiState: StateFlow<ArtistUiState> = _uiState

    private val _albums = MutableStateFlow<List<Album>>(emptyList())
    val albums: StateFlow<List<Album>> = _albums

    fun loadAlbums() {
        viewModelScope.launch {
            _albums.value = repository.GetAlbum("judas priest")
        }
    }
}