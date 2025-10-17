package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.filkom.mycv2.screen.Login
import com.filkom.mycv2.screen.DetailScreen
import com.filkom.mycv2.screen.DaftarScreen
import com.filkom.mycv2.viewmodel.UserListViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val userViewModel: UserListViewModel = viewModel()
            MyAppNavHost(navController, userViewModel)
        }
    }
}

@Composable
fun MyAppNavHost(navController: NavHostController, userViewModel: UserListViewModel) {
    NavHost(navController = navController, startDestination = "login") {

        composable("login") {
            Login(
                onLogin = { navController.navigate("detail") },
                onDaftar = { navController.navigate("daftar") }
            )
        }

        composable("detail") {
            val user = userViewModel.userData.value
            DetailScreen(
                nim = user.nim,
                nama = user.nama,
                email = user.email,
                alamat = user.alamat,
                onDaftar = { navController.navigate("daftar") }
            )
        }

        composable("daftar") {
            DaftarScreen(
                onSimpan = { nim, nama, email, alamat ->
                    userViewModel.simpanData(nim, nama, email, alamat)
                    navController.navigate("detail")
                }
            )
        }
    }
}
