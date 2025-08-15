package com.example.ujasi

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TabBarNavigation(){

    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Meals", "Places")

    Row(
        modifier = Modifier
            .background(Color(0xFFEFEFEF), shape = RoundedCornerShape(40))
            .padding(end = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        tabs.forEachIndexed { index, title ->
            Text(
                text = title,
                fontSize = 14.sp,
                color = if (selectedTabIndex == index) Color.White else Color.Black,
                modifier = Modifier
                    .clip(RoundedCornerShape(40))
                    .background(
                        if (selectedTabIndex == index) Color.Black else Color.Transparent
                    )
                    .clickable { selectedTabIndex = index }
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }
    }

}

@Preview(
    showSystemUi = true
)
@Composable
fun TabBarNavPreview(){
    Column(
        modifier = Modifier.padding(top = 48.dp)
    ){
        TabBarNavigation()

    }

}