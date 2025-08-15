package com.example.ujasi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.serialization.Contextual

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppNavigation(){

    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 12.dp)
            ){
                Text(
                    text = "Ujasi",
//                    fontSize = 12.dp,
//                    fontStyle = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold

                )
                TabBarNavigation()
            }

        },
        navigationIcon = {
            Icon(
                painter = painterResource(R.drawable.baseline_menu_24),
                contentDescription = "Menu",
                modifier = Modifier.padding(start = 12.dp)
            )
        }
    )



}

@Preview(
    showSystemUi = true
)
@Composable
fun TopAppNavigationPreview(){
    TopAppNavigation()
}