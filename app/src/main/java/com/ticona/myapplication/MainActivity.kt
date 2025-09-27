package com.ticona.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ticona.myapplication.ui.theme.Sem06Theme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Sem06Theme {
                val navController = rememberNavController()
                var clickCount by remember { mutableStateOf(0) } // contador global

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { CustomTopBar(navController) },
                    bottomBar = { CustomBottomBar(navController) },
                    floatingActionButton = {
                        FloatingActionButton(
                            onClick = { clickCount++ },
                            containerColor = Color(0xFFFFB6C1)
                        ) {
                            Text("+", fontSize = 24.sp, color = Color.White)
                        }
                    },
                    floatingActionButtonPosition = FabPosition.End,
                    containerColor = Color(0xFFFFF0F5)
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("home") { CustomContent(clickCount, innerPadding) }
                        composable("profile") { ProfileScreen() }
                        composable("build") { BuildScreen() }
                        composable("menu") { MenuScreen() }
                        composable("favorite") { FavoriteScreen() }
                        composable("delete") { DeleteScreen() }
                    }
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTopBar(navController: NavController) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = { /* TODO: Drawer */ }) {
                Icon(imageVector = Icons.Rounded.Menu, contentDescription = "Menu", tint = Color(0xFFB19CD9))
            }
        },
        title = { Text(text = "Sample Title", color = Color(0xFF6A5ACD)) },
        actions = {
            IconButton(onClick = { /* TODO: búsqueda */ }) {
                Icon(imageVector = Icons.Rounded.Search, contentDescription = "Buscar", tint = Color(0xFFB0E0E6))
            }
            IconButton(onClick = { navController.navigate("profile") }) {
                Icon(imageVector = Icons.Outlined.AccountCircle, contentDescription = "Perfil", tint = Color(0xFFFFB6C1))
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFE6E6FA))
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomBottomBar(navController: NavController) {
    BottomAppBar(
        modifier = Modifier.fillMaxWidth(),
        containerColor = Color(0xFFE0FFFF)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.navigate("build") }) {
                Icon(Icons.Filled.Build, contentDescription = "Build", tint = Color(0xFFB0C4DE))
            }
            IconButton(onClick = { navController.navigate("menu") }) {
                Icon(Icons.Filled.Menu, contentDescription = "Menu", tint = Color(0xFFFFDAB9))
            }
            IconButton(onClick = { navController.navigate("favorite") }) {
                Icon(Icons.Filled.Favorite, contentDescription = "Favorite", tint = Color(0xFFFFB6C1))
            }
            IconButton(onClick = { navController.navigate("delete") }) {
                Icon(Icons.Filled.Delete, contentDescription = "Delete", tint = Color(0xFFADD8E6))
            }
        }
    }
}


@Composable
fun CustomContent(clickCount: Int, padding: PaddingValues) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .background(Color(0xFFFFF0F5)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "¡Bienvenido a mi app!",
            fontSize = 24.sp,
            color = Color(0xFF6A5ACD)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Has presionado el botón $clickCount veces",
            fontSize = 20.sp,
            color = Color(0xFF6A5ACD)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Aquí puedes agregar más contenido de la app",
            fontSize = 18.sp,
            color = Color(0xFFB19CD9)
        )
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color(0xFFFFE4E1)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Outlined.AccountCircle,
            contentDescription = "Avatar",
            modifier = Modifier.size(100.dp),
            tint = Color(0xFFFFB6C1)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text("Nombre de usuario", style = MaterialTheme.typography.titleMedium, color = Color(0xFF6A5ACD))
        Text("maye@gmail.com", style = MaterialTheme.typography.bodyMedium, color = Color(0xFF6A5ACD))
    }
}

@Composable
fun BuildScreen() { SimpleScreen("Build Screen", Color(0xFFB0C4DE)) }
@Composable
fun MenuScreen() { SimpleScreen("Menu Screen", Color(0xFFFFDAB9)) }
@Composable
fun FavoriteScreen() { SimpleScreen("Favorite Screen", Color(0xFFFFB6C1)) }
@Composable
fun DeleteScreen() { SimpleScreen("Delete Screen", Color(0xFFADD8E6)) }

@Composable
fun SimpleScreen(title: String, background: Color) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(background),
        contentAlignment = Alignment.Center
    ) {
        Text(title, color = Color.White, style = MaterialTheme.typography.titleLarge)
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    Sem06Theme {
        CustomContent(clickCount = 0, padding = PaddingValues(0.dp))
    }
}
