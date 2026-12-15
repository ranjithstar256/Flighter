package tm.kp.ran.flighter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val navcontr = rememberNavController()

            NavHost(navcontr, startDestination = "home"){

                composable("home"){
                    Home(navcontr)
                }
                composable("settings"){
                    Settings(navcontr)
                }
                composable("about"){
                    About(navcontr)
                }
                composable("profile"){
                    Profile(navcontr)
                }

            }
        }
    }

    @Composable
    fun Home(navcontr: NavHostController) {
        Column(verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize().background(Color.Blue)) {

            Text("I am Home Screen")
            Button({

                navcontr.navigate("settings")


            }) {
                Text("go to settings")
            }
        }
    }
    @Composable
    fun Settings(navcontr: NavHostController) {
        Column(verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize().background(Color.Green)) {

            Text("I am Settings Screen")
            Button({

                navcontr.navigate("profile")

            }) {
                Text("go to Profile")
            }
        }
    }
    @Composable
    fun Profile(navcontr: NavHostController) {
        Column(verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize().background(Color.Cyan)) {

            Text("I am Profile Screen")
            Button({

                navcontr.navigate("about")


            }) {
                Text("go to About")
            }
        }
    }
    @Composable
    fun About(navcontr: NavHostController) {
        Column(verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize().background(Color.Yellow)) {

            Text("I am About Screen")
            Button(

                {

                    navcontr.navigate("home")

            }) {

                Text("go to Home")
            }
        }
    }
}
