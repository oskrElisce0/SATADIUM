package edu.itvo.roompersistence.presentation.player.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import edu.itvo.roompersistence.presentation.player.component.PlayerItem
import edu.itvo.roompersistence.presentation.player.event.PlayerListEvent
import edu.itvo.roompersistence.presentation.player.viewmodel.PlayerListViewModel

@Composable
fun PlayerListScreen(
    onNavigateToAddPlayer: () -> Unit,
    onNavigateToEditPlayer: (Long) -> Unit,
    onNavigateToStadiums: () -> Unit = {},
    onNavigateBack: () -> Unit = {},
    viewModel: PlayerListViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista de Jugadores") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToAddPlayer
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null
                )
            }
        }

    ) { innerPadding ->

        if (uiState.players.isEmpty()) {

            EmptyPlayerScreen(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            )

        } else {

            LazyColumn(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),

                contentPadding = PaddingValues(
                    16.dp
                ),

                verticalArrangement = Arrangement.spacedBy(
                    12.dp
                )
            ) {

                items(
                    items = uiState.players,
                    key = { player ->
                        player.id
                    }
                ) { player ->

                    PlayerItem(

                        player = player,

                        onEditClick = {

                            onNavigateToEditPlayer(
                                player.id
                            )
                        },

                        onDeleteClick = {

                            viewModel.onEvent(
                                PlayerListEvent.DeletePlayer(
                                    player
                                )
                            )
                        }
                    )
                }
            }
        }
    }
}