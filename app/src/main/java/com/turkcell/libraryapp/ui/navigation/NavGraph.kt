package com.turkcell.libraryapp.ui.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.turkcell.libraryapp.ui.screen.LoginScreen
import com.turkcell.libraryapp.ui.screen.RegisterScreen
import com.turkcell.libraryapp.ui.viewmodel.AuthViewModel

/*Class dosyası açtık çünkü kranlar birer "nesne" (obje) değildir; sadece ekrana ne çizileceğini söyleyen
birer talimattır. Bu yüzden NavGraph, LoginScreen veya herhangi bir arayüz elemanı sadece birer
@Composable fun (fonksiyon) olarak yazılır. Durum tutmazlar, sadece çağrıldıklarında ekrana bir şeyler çizerler.*/

//Bu dosya tüm sayfaları tek bir çatı altında toplar ve aralarındaki kapıları tanımlar.

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
    viewModel: AuthViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    NavHost(navController = navController, startDestination = Screen.Login.route)//Uygulama ilk açıldığında kullanıcının karşısına çıkacak ilk sayfa
    {
        //Giriş yap
        composable(Screen.Login.route) {
            LoginScreen(navController = navController, viewModel = viewModel) }
        //Kayıt ol
        composable(Screen.Register.route) {
            RegisterScreen(navController = navController, viewModel = viewModel)  }
    }
}