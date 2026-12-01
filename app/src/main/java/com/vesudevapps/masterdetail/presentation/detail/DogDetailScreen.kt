package com.vesudevapps.masterdetail.presentation.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.vesudevapps.masterdetail.R
import com.vesudevapps.masterdetail.domain.model.DogDetailsModel
import com.vesudevapps.masterdetail.ui.theme.BackgroundApp
import com.vesudevapps.masterdetail.ui.theme.BackgroundComponent
import com.vesudevapps.masterdetail.ui.theme.ControlColor
import com.vesudevapps.masterdetail.ui.theme.SecondaryText

@Composable
fun DogDetailsScreen(
    id: Int,
    onBackSelected: () -> Unit,
    viewModel: DogDeitailViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()


    LaunchedEffect(id) {

        viewModel.loadDog(id)

    }

    DogDetailsContent(uiState, onBackSelected)


}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogDetailsContent(uiState: DogDetalUiState, onBackSelected: () -> Unit) {

    val tittle = if (uiState is DogDetalUiState.Succes) {
        uiState.detalUiState.name

    } else {
        "Detalle"
    }

    Scaffold(

        contentColor = BackgroundApp,

        topBar = {
            TopAppBar(
                { Text(tittle) },
                navigationIcon = {
                    IconButton(onClick = onBackSelected) {
                        Icon(
                            painterResource(R.drawable.baseline_arrow_back_24),
                            contentDescription = "Back"
                        )
                    }
                }, colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BackgroundApp,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }

    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp), contentAlignment = Alignment.Center
        ) {
            when (uiState) {
                is DogDetalUiState.Error -> {
                    Text(uiState.message, color = Color.White)
                }

                DogDetalUiState.Loading -> {
                    CircularProgressIndicator()
                }

                is DogDetalUiState.Succes -> {
                    DogDetailSuccessContent(uiState.detalUiState)
                }
            }

        }

    }

}

@Composable
fun DogDetailSuccessContent(dogDetail: DogDetailsModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        AsyncImage(
            dogDetail.image,
            contentDescription = "Dog",
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.height(24.dp))

        Text(
            text = dogDetail.name,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = dogDetail.breed,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = ControlColor
        )


        Spacer(Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = BackgroundComponent
            )
        ) {

            Column(Modifier.padding(20.dp)) {

                DetailRow("Edad",dogDetail.age.toString())
                DetailRow("Peso",dogDetail.weight)
                DetailRow("Origen",dogDetail.origin)
            }

        }
        Spacer(Modifier.height(24.dp))

        Text(dogDetail.description, fontSize = 16.sp, color = Color.White)
        Spacer(Modifier.height(8.dp))
        Text(dogDetail.temperament, fontSize = 16.sp, color = Color.White)



    }
}


@Composable
fun DetailRow(tittle: String,value: String){

    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 9.dp)) {

        Text(tittle, modifier = Modifier.weight(1f), color = SecondaryText)
        Text(value, color = Color.White)

    }

}