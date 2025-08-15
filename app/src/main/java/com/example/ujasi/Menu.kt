package com.example.ujasi

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Menu(icon: Int, text : String){
    Card(
        modifier =Modifier
            .padding(start = 12.dp, top = 12.dp, end = 16.dp)
            .fillMaxWidth()
            .height(300.dp),
        shape = RoundedCornerShape(20.dp),

    ) {
        Column {
            Row(
                verticalAlignment = Alignment.Top
            ){
                Image(
                    painter = painterResource(icon),
                    contentDescription = text,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .padding(start = 16.dp,top = 32.dp)
                        .size(160.dp)
                        .clip(RoundedCornerShape(16.dp))
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.padding(start = 20.dp ,top = 24.dp)
                ) {
                    Text(
                        text = text,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        )

                    Text(
                        text ="Lorem ipsum dolor sit amet",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Normal,
                    )

                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .fillMaxWidth()
                    ){
                        Column {
                            Text(
                                text = "Price",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                            Text(
                                text = "$20.00",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF4CAF50),
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                        VerticalDivider(
                            thickness = 2.dp,
                            color = Color.LightGray,
                            modifier = Modifier
                                .height(60.dp)
                                .padding(top = 8.dp)
                        )
                        Column {
                            Text(
                                text = "Calories",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                            Text(
                                text = "500kcal",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF4CAF50),
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                        VerticalDivider(
                            thickness = 2.dp,
                            color = Color.LightGray,
                            modifier = Modifier
                                .height(60.dp)
                                .padding(top = 8.dp)
                        )
                        Column {
                            Text(
                                text = "Protein",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                            Text(
                                text = "40g",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF4CAF50),
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                        VerticalDivider(
                            thickness = 2.dp,
                            color = Color.LightGray,
                            modifier = Modifier
                                .height(60.dp)
                                .padding(top = 8.dp)
                        )
                        Column {
                            Text(
                                text = "Rating",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                            Text(
                                text = "5 stars",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF4CAF50),
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }

                }
            }

            HorizontalDivider(
                thickness = 2.dp,
                color = Color.LightGray,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, top = 20.dp, end = 24.dp)
            )

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, top = 16.dp, end = 16.dp)
            ){
                Text(
                    text = text,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontStyle = FontStyle.Italic,
                    modifier = Modifier.padding(8.dp)
                )
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(
                        Color.Black
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = "Order Now",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        modifier = Modifier
                            .padding(4.dp)
                    )
                }
            }
        }
    }
}

data class MenuItem(
    val icon: Int,
    val text: String
)

@Composable
fun MenuList(){
    val meals = listOf(
        MenuItem(R.drawable.cream_sauce,"Cream sauce"),
        MenuItem(R.drawable.chicken_steak,"Chicken steak"),
        MenuItem(R.drawable.meat_soup,"Meat soup"),
    )
    LazyColumn {
       items(meals) {
           meal -> Menu(
               meal.icon,
               meal.text
           )
       }
    }
}

