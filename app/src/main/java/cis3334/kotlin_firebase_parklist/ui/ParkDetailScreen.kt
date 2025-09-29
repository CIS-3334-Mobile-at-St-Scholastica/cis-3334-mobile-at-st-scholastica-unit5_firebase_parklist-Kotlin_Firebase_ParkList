package cis3334.kotlin_firebase_parklist.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import cis3334.kotlin_firebase_parklist.data.model.Park // Keep Park data class import
import cis3334.kotlin_firebase_parklist.ui.theme.Kotlin_Firebase_ParkListTheme
import cis3334.kotlin_firebase_parklist.viewmodel.ParkViewModel

// Sample data has been moved to ParkViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParkDetailScreen(
    navController: NavHostController,
    parkId: String?,
    viewModel: ParkViewModel = viewModel()
) {
    // Use LaunchedEffect to call selectPark when parkId changes or on initial composition
    LaunchedEffect(parkId) {
        if (parkId != null) {
            viewModel.selectPark(parkId)
        } else {
            // Optionally handle the case where parkId is null, e.g., clear selection or show error
            viewModel.selectPark(null) // Clear selection if parkId is null
        }
    }

    val selectedPark by viewModel.selectedPark.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(selectedPark?.name ?: "Park Details") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.Start // Changed from CenterHorizontally
        ) {
            selectedPark?.let { park ->
                Text("Name: ${park.name}", style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Address: ${park.address}", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Latitude: ${park.latitude}", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Longitude: ${park.longitude}", style = MaterialTheme.typography.bodyLarge)
            } ?: run {
                // Displayed if parkId was null or park was not found by the ViewModel
                Text("Park not found or ID is missing.", style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ParkDetailScreenPreview_Found() {
    Kotlin_Firebase_ParkListTheme {
        // For preview, we'd ideally mock the ViewModel or pass data directly if the composable allowed.
        // This preview will use a default ViewModel instance. For a specific park, you'd need a mock ViewModel setup.
        val dummyNavController = rememberNavController()
        // To effectively preview a found park, the ViewModel would need to be pre-populated
        // or the selectPark method called in a way that affects the preview.
        // For now, this preview will likely show "Park not found" unless the default ViewModel
        // happens to have a park selected or parkId="park1" matches its initial state.
        ParkDetailScreen(navController = dummyNavController, parkId = "park1")
    }
}

@Preview(showBackground = true)
@Composable
fun ParkDetailScreenPreview_NotFound() {
    Kotlin_Firebase_ParkListTheme {
        val dummyNavController = rememberNavController()
        ParkDetailScreen(navController = dummyNavController, parkId = "unknown-park-id")
    }
}
