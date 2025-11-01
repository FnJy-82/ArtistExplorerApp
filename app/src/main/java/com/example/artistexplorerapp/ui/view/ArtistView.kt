package com.example.artistexplorerapp.ui.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.artistexplorerapp.ui.model.Artist
import com.example.artistexplorerapp.ui.viewmodel.AlbumListViewModel

@Composable
fun ArtistView(
    artist: Artist,
    albumListViewModel: AlbumListViewModel = viewModel()
) {

    val albums by albumListViewModel.albums.collectAsState()

    LaunchedEffect(Unit) {
        albumListViewModel.loadAlbums()
    }

    Box(
        modifier = Modifier.background(color = Color(0xFF282428))
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = artist.name,
                color = Color.White,
                fontSize = 24.sp,
                modifier = Modifier
                    .background(color = Color(0xFF191e1e))
                    .padding(horizontal = 80.dp, vertical = 4.dp)
            )
            LazyColumn {
                item {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(artist.bannerId)
                            .crossfade(true)
                            .build(),
                        contentDescription = "",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(300.dp).fillMaxSize()
                    )

                    Column(
                        horizontalAlignment = Alignment.Start,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Text(artist.name, color = Color.White)
                        Text(artist.genre, color = Color.White, fontSize = 12.sp)
                    }
                    Text(artist.biography, color = Color.White, fontSize = 12.sp)

                }

                items(albums) { album ->
                    AlbumListView(album = album)
                }
            }
        }
    }
}