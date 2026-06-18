package com.example.earnly

import android.os.Bundle
import android.net.Uri
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.earnly.ui.theme.EarnlyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EarnlyTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val viewModel: EarnlyViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "profile_form"
    ) {
        composable(route = "profile_form") {
            ProfileFormScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(route = "dashboard") {
            DashboardWrapper(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(route = "servicelist") {
            LogoDesignScreen(navController = navController)
        }

        composable(route = "ai_artist") {
            AIArtistScreen(navController = navController)
        }
        composable(route = "profile_screen"){
            ProfileWrapper(navController = navController,
                viewModel = viewModel)
        }

        composable(route = "order_status") {
            OrderStatusWrapper(
                navController = navController,
                viewModel = viewModel)
        }

        composable(
            route = "service_detail/{title}/{price}",
            arguments = listOf(
                navArgument("title") { type = NavType.StringType },
                navArgument("price") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val title = backStackEntry.arguments?.getString("title") ?: ""
            val price = backStackEntry.arguments?.getString("price") ?: "0"

            ServiceDetailScreen(
                navController = navController,
                title = title,
                price = price,
                viewModel = viewModel
            )
        }
    }
}

@Composable
fun DashboardWrapper(
    navController: NavController,
    viewModel: EarnlyViewModel
) {
    val userProfile by viewModel.uiState.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            // FIX: Hantar navController kat sini supaya Navigation nyala
            EarnlyBottomNav(navController = navController)
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            EarnlyDashboard(
                userName = userProfile.name,
                navController = navController
            )
        }
    }
}

@Composable
fun OrderStatusWrapper(
    navController: NavController,
    viewModel: EarnlyViewModel
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            EarnlyBottomNav(navController = navController)
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            OrderStatusScreen(
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}

@Composable
fun ProfileWrapper(
    navController: NavController,
    viewModel: EarnlyViewModel
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            EarnlyBottomNav(navController = navController)
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            ProfileScreen(
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}
@Composable
fun EarnlyDashboard(userName: String, navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (userName.isEmpty()) "Earnly." else "Hi, $userName!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold
            )
            Icon(Icons.Default.Notifications, contentDescription = null)
        }

        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "Popular Services", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ServiceCard(
                title = "Logo Design",
                imageRes = R.drawable.logoediting,
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        navController.navigate("servicelist")
                    }
            )
            ServiceCard(
                title = "AI Artists",
                imageRes = R.drawable.seniai,
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        navController.navigate("ai_artist")
                    }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
        ExplorerBox()
        Spacer(modifier = Modifier.height(24.dp))
        MyInterest()
    }
}

@Composable
fun ServiceCard(title: String, imageRes: Int, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(180.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.2f)))
            Text(
                text = title,
                modifier = Modifier.align(Alignment.BottomStart).padding(12.dp),
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )
        }
    }
}

@Composable
fun ExplorerBox() {
    Card(
        modifier = Modifier.fillMaxWidth().height(130.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(0.6f)) {
                Text(text = "Explore Work", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                Text(text = "Made on Earnly", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline)
            }
            Image(
                painter = painterResource(id = R.drawable.explore),
                contentDescription = null,
                modifier = Modifier.weight(0.4f).fillMaxHeight(),
                contentScale = ContentScale.Fit
            )
        }
    }
}

@Composable
fun MyInterest() {
    var textInput by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf("") }
    var isSaved by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = if (isSaved) "Interest Saved!" else "What's your interest?",
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = textInput,
                    onValueChange = { textInput = it },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = {
                    if (textInput.isNotEmpty()) {
                        resultText = "Goal: $textInput"
                        isSaved = true
                    }
                }) {
                    Icon(Icons.Default.Check, contentDescription = null)
                }
            }
            AnimatedVisibility(visible = isSaved) {
                Text(text = resultText, modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}
@Composable
fun ServiceDetailScreen(
    navController: NavController,
    title: String,
    price: String,
    viewModel: EarnlyViewModel
) {
    Scaffold(
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .navigationBarsPadding(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Price",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.Gray
                        )
                        Text(
                            text = "RM $price",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Button(
                        onClick = {
                            // Logic add order guna ViewModel
                            viewModel.addOrder(title)
                            navController.navigate("order_status")
                        },
                        modifier = Modifier
                            .width(150.dp)
                            .height(50.dp),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Text(
                            text = "Pay Now",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()) // HARAMKAN LAZY COLUMN
        ) {
            // Header back button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back"
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Service Details",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Seller Info Card
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                        shape = MaterialTheme.shapes.medium
                    )
                    .padding(12.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.logoediting),
                    contentDescription = null,
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Earnly Official Store",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Verified Professional Seller",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.ExtraBold
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = Color(0xFFFFB300),
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = " 4.9 ",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = "(2.5k Reviews)",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Description",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Get high-quality $title services. Fast delivery and professional support included.\n\n" +
                        "• High Resolution Files\n" +
                        "• Commercial Use License\n" +
                        "• 24/7 Customer Support",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.outline,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun EarnlyBottomNav(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        val navItems = listOf(
            Triple("Home", "dashboard", Icons.Default.Home),
            Triple("Order", "order_status", Icons.Default.List),
            Triple("Profile", "profile_screen", Icons.Default.AccountCircle)
        )

        navItems.forEach { (label, route, icon) ->
            NavigationBarItem(
                selected = currentRoute == route,
                onClick = {
                    if (currentRoute != route) {
                        navController.navigate(route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(text = label) }
            )
        }
    }
}