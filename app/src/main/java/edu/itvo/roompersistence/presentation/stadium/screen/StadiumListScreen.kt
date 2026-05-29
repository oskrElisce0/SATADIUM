package edu.itvo.roompersistence.presentation.stadium.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import edu.itvo.roompersistence.presentation.stadium.components.StadiumItem
import edu.itvo.roompersistence.presentation.stadium.event.StadiumListEvent
import edu.itvo.roompersistence.presentation.stadium.viewmodel.StadiumListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StadiumListScreen(
    onAddStadium: () -> Unit,
    viewModel: StadiumListViewModel = hiltViewModel()
) {
    val state = viewModel.state.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista de Estadios") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddStadium) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Agregar Estadio")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(state.stadiums) { stadium ->
                StadiumItem(
                    stadium = stadium,
                    onDeleteClick = {
                        viewModel.onEvent(StadiumListEvent.DeleteStadium(stadium))
                    }
                )
            }
        }
    }
}
