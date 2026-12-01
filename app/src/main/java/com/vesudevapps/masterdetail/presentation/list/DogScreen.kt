package com.vesudevapps.masterdetail.presentation.list

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.vesudevapps.masterdetail.domain.model.DogModel
import com.vesudevapps.masterdetail.ui.theme.BackgroundApp
import com.vesudevapps.masterdetail.ui.theme.BackgroundComponent
import com.vesudevapps.masterdetail.ui.theme.ControlColor
import com.vesudevapps.masterdetail.ui.theme.PrimaryButton
import com.vesudevapps.masterdetail.ui.theme.SecondaryText


@Composable
fun DogsScreen(
    dogsViewModel: DogsViewModel = hiltViewModel(),
    onDogClicked: (Int) -> Unit
) {




    val uiState by dogsViewModel.uiState.collectAsStateWithLifecycle()
    DogContent(
        uiState,
        onQueryChange = { dogsViewModel.onQueryChange(it) },
        onDogClicked = { onDogClicked(it) })




}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogContent(
    uiState: DogsUiState,
    onQueryChange: (String) -> Unit,
    onDogClicked: (Int) -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                { Text("Dogs Screen") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundApp,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },

        content = { paddingValues ->

            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .background(BackgroundApp)
            ) {

                DogsSearchBar(
                    uiState.query,
                    onValueChange = onQueryChange
                )

                Spacer(modifier = Modifier.height(32.dp))

                when {

                    uiState.isLoading -> {
                        LoadingDogState()
                    }

                    uiState.error != null -> {
                        ErrorDogState(uiState.error)
                    }


                    uiState.dogs.isEmpty() -> {
                        Box(
                            modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
                        ) {
                            Text("No encontre nada we", fontSize = 15.sp, color = SecondaryText)
                        }
                    }

                    else -> {

                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                            contentPadding = PaddingValues(bottom = 16.dp)
                        ) {

                            items(uiState.dogs, key = { dog -> dog.id }) { dog ->
                                DogItems(dog, onDogClicked = { onDogClicked(dog.id) })
                            }

                        }

                    }
                }


            }
        }
    )

}

@Composable
fun ErrorDogState(error: String) {
    Box(
        modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
    ) {
        Text(error, fontSize = 15.sp, color = SecondaryText)
    }
}

@Composable
fun LoadingDogState() {
    Box(
        modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}


@Composable
fun DogItems(
    dog: DogModel,
    onDogClicked: (Int) -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onDogClicked(dog.id) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BackgroundComponent)
    ) {


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp), verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = dog.image,
                contentDescription = dog.name,
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape), contentScale = ContentScale.Crop
            )

            Spacer(Modifier.height(16.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp)
            ) {
                Text(dog.name, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(Modifier.height(4.dp))
                Text(dog.breed, fontSize = 14.sp, color = PrimaryButton)
                Spacer(Modifier.height(4.dp))
                Text("${dog.age} años", fontSize = 14.sp, color = SecondaryText)
                Spacer(Modifier.height(4.dp))
                Text(dog.description, fontSize = 14.sp, color = SecondaryText)
            }


        }


    }

}


@Composable
fun DogsSearchBar(query: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        value = query,
        onValueChange = { query -> onValueChange(query) },
        singleLine = true,
        placeholder = { Text("Busca un perro") },
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = SecondaryText,
            unfocusedTextColor = SecondaryText,
            cursorColor = ControlColor
        ),
        shape = RoundedCornerShape(16.dp),
    )
}

