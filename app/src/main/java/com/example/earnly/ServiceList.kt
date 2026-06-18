package com.example.earnly

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

//LOGO DESIGN LIS
@Composable
fun LogoDesignScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState()) // Manual scroll
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 48.dp, start = 8.dp, end = 8.dp, bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back"
                )
            }
        }

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Title Section
            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                Text(
                    text = "Logo Design",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "Hire a designer for your brand.",
                    color = MaterialTheme.colorScheme.outline
                )
            }

            // List Items
            ServiceItemCard(
                title = "Minimalist Logo",
                price = 450,
                rating = "4.9",
                reviews = "2.5k",
                imageRes = R.drawable.logoediting
            ) {
                val title = Uri.encode("Minimalist Logo")
                navController.navigate("service_detail/$title/450")
            }

            ServiceItemCard(
                title = "Modern Logo",
                price = 300,
                rating = "4.8",
                reviews = "1.9k",
                imageRes = R.drawable.logoediting
            ) {
                val title = Uri.encode("Modern Logo")
                navController.navigate("service_detail/$title/300")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

// AI ARTIST LIST
@Composable
fun AIArtistScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 48.dp, start = 8.dp, end = 8.dp, bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
            Text(
                text = "Earnly AI",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge
            )
        }

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(modifier = Modifier.padding(bottom = 8.dp)) {
                Text(
                    text = "AI Artist Services",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "Generate stunning digital art.",
                    color = MaterialTheme.colorScheme.outline
                )
            }

            ServiceItemCard(
                title = "AI Character Portrait",
                price = 50,
                rating = "5.0",
                reviews = "1.2k",
                imageRes = R.drawable.seniai
            ) {
                val title = Uri.encode("AI Character Portrait")
                navController.navigate("service_detail/$title/50")
            }

            ServiceItemCard(
                title = "AI Backgrounds",
                price = 35,
                rating = "4.7",
                reviews = "2.1k",
                imageRes = R.drawable.seniai
            ) {
                val title = Uri.encode("AI Backgrounds")
                navController.navigate("service_detail/$title/35")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

//SERVICE ITEM CARD
@Composable
fun ServiceItemCard(
    title: String,
    price: Int,
    rating: String,
    reviews: String,
    imageRes: Int,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(130.dp)
            .clickable { onClick() },
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier
                    .weight(0.4f)
                    .fillMaxHeight(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .weight(0.6f)
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = Color(0xFFFFB300),
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = " $rating",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.FavoriteBorder,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Text(
                    text = title,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1
                )

                Text(
                    text = "RM $price",
                    modifier = Modifier.align(Alignment.End),
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}