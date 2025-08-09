package vcmsa.projects.tutorialjetpackcomposelogin

import android.os.Bundle
import android.util.Log
import android.widget.ImageButton
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import vcmsa.projects.tutorialjetpackcomposelogin.ui.theme.TutorialJetPackComposeLoginTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TutorialJetPackComposeLoginTheme {
            LoginScreen()
            }
        }
    }
}


@Composable
fun LoginScreen() {
    
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    
Column(modifier = Modifier.fillMaxSize(),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally) {
    Image(painterResource(id = R.drawable.dragon_ball), "Login Image", Modifier.size(200.dp))
    Spacer(modifier = Modifier.height(5.dp))
    Text(text = "Hi there, you Back!",fontSize = 25.sp, fontWeight = FontWeight.Bold)
    Text(text = "Come on lets train Login")
    Spacer(modifier = Modifier.height(16.dp))
    OutlinedTextField(value = email, onValueChange = { email = it},label ={Text(text="Email Address")})
    Spacer(modifier = Modifier.height(16.dp))
    OutlinedTextField(value = password, onValueChange = {password = it},label ={Text(text="Password")})
    Spacer(modifier = Modifier.height(16.dp))
    Button(onClick = {
        Log.i("Credentials", "Hi $email!, Chichi told me to never show anyone this one : $password so be careful")
    }) {
    Text(text = "Login")
    }
    Spacer(modifier = Modifier.height(20.dp))
    TextButton(onClick = { /*TODO*/ }) {
        Text(text = "Forgot Password?"
    //,modifier = Modifier.clickable {  }
    )
    }
    Spacer(modifier = Modifier.height(20.dp))
    Text(text = "Sign in with")
    Spacer(modifier = Modifier.height(20.dp))
    Row(modifier = Modifier.fillMaxWidth().padding(40.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,)
    {
        Image(painterResource(id = R.drawable.google), "Login Image", Modifier.size(50.dp).clickable {
        
        })
        Image(painterResource(id = R.drawable.google), "Login Image", Modifier.size(50.dp).clickable {
        
        })
        Image(painterResource(id = R.drawable.google), "Login Image", Modifier.size(50.dp).clickable {
        
        })
    }
   
    
    
}

}