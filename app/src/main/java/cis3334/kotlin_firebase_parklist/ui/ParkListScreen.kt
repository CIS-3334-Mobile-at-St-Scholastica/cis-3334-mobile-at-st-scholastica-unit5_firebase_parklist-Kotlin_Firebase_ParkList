package cis3334.kotlin_firebase_parklist.ui

import android.util.Log
import androidx.activity.ComponentActivity
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import cis3334.kotlin_firebase_parklist.data.model.Park
import cis3334.kotlin_firebase_parklist.navigation.AppDestinations
import cis3334.kotlin_firebase_parklist.ui.theme.Kotlin_Firebase_ParkListTheme
import cis3334.kotlin_firebase_parklist.viewmodel.ParkViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParkListScreen(
    navController: NavHostController,
    // Scope ViewModel to the Activity
    activity: ComponentActivity = LocalContext.current as ComponentActivity,
    viewModel: ParkViewModel = viewModel(viewModelStoreOwner = activity)
) {
    val parksList by viewModel.parks.collectAsState()

    LaunchedEffect(Unit) {
        Log.d("ParkListScreen", "Using ParkViewModel instance: ${viewModel.instanceId}")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Parks") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                navController.navigate(AppDestinations.ADD_PARK_ROUTE)
            }) {
                Icon(Icons.Filled.Add, "Add new park")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text("Number of parks: ${parksList.size}", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))

            if (parksList.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize(), // Takes remaining space
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("No parks available. Add one!")
                }
            } else {
                // Simplified list display for debugging
                parksList.forEach { park ->
                    Text("Park: ${park.name} (ID: ${park.id})")
                }
                Spacer(modifier = Modifier.height(16.dp)) // Spacer before actual LazyColumn if you re-enable it
                
                // Original LazyColumn - you can comment this out during simplified debugging or re-enable
                LazyColumn(
                    modifier = Modifier.fillMaxSize() // Takes remaining space
                ) {
                    items(parksList) { park ->
                        ParkItem(park = park, onClick = {
                            navController.navigate("${AppDestinations.PARK_DETAIL_ROUTE}/${park.id}")
                        })
                    }
                }
            }
        }
    }
}

@Composable
fun ParkItem(park: Park, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 0.dp) // Adjusted horizontal for Column padding
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = park.name, style = MaterialTheme.typography.titleMedium)
                Text(text = park.address, style = MaterialTheme.typography.bodySmall)
            }
            Icon(Icons.Filled.ChevronRight, contentDescription = "View details")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ParkListScreenPreview() {
    Kotlin_Firebase_ParkListTheme {
        val dummyNavController = rememberNavController()
        // Preview will likely have issues with activity-scoped ViewModel if not run in an Activity context.
        // For robust previews, consider passing a fake ViewModel or data directly.
        // ParkListScreen(navController = dummyNavController) // This might need adjustment for preview
    }
}

@Preview(showBackground = true)
@Composable
fun ParkItemPreview() {
    Kotlin_Firebase_ParkListTheme {
        ParkItem(
            park = Park(id = "preview1", name = "Preview Park", address = "123 Preview Lane", latitude = 0.0, longitude = 0.0),
            onClick = {}
        )
    }
}
