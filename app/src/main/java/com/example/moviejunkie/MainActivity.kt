package com.example.moviejunkie

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.moviejunkie.ui.theme.MovieJunkieTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovieJunkieTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val imageList = listOf(R.drawable.cinema, R.drawable.cinema1, R.drawable.cinema2, R.drawable.cinema3)
                    var index by rememberSaveable { mutableIntStateOf(0) }
                    val image = painterResource(imageList[index])
                    HomeScreen(
                        Modifier.padding(innerPadding),
                        sampleList(),
                        image,
                        onImageChange = { index = (index + 1) % imageList.size }
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column (
        modifier = modifier
            .padding(16.dp)
            .background(color = Color.Black.copy(alpha = 0.5f), shape = RoundedCornerShape(8.dp))
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Movie Junkie App",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(10.dp),
            color = Color.White
        )
        Text(
            text = "Welcome $name, to the greatest movie app ever!",
            modifier = Modifier.padding(10.dp),
            color = Color.White,
            textAlign = TextAlign.Center
        )
    }

}


@Composable
fun HomeScreen(modifier: Modifier, movieList: List<Film>, image: Painter, onImageChange: () -> Unit){
    Box(modifier = modifier){
        Image(
            painter = image,
            contentDescription = "Hintergrundbild",
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement  = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Greeting("Luke", modifier)
            Button(
                onClick = { onImageChange() },
                modifier = Modifier.padding(bottom = 20.dp)
            ){
                Text("Bild wechseln")
            }
            MovieList(movieList)
        }
    }
}


@Preview(uiMode = UI_MODE_NIGHT_YES, showBackground = false)
@Composable
fun GreetingPreview() {
    MovieJunkieTheme {
        Greeting("Luke")
    }
}

@Preview(uiMode = UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun HomeScreenPreview(){
    MovieJunkieTheme {
        val imageList = listOf(R.drawable.cinema, R.drawable.cinema1, R.drawable.cinema2, R.drawable.cinema3)
        var index by rememberSaveable { mutableIntStateOf(0) }
        val image = painterResource(imageList[index])
        HomeScreen(
            Modifier.padding(),
            sampleList(),
            image,
            onImageChange = { index = (index + 1) % imageList.size}
        )
    }
}