package com.example.moviejunkie

import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.moviejunkie.ui.theme.MovieJunkieTheme

fun sampleList() : List<Film>{
    val movieList = mutableListOf(
        Film("Batman", 4f),
        Film("Beauty and the beast", 4.5f),
        Film("Matrix", 5f),
        Film("Pirates of the Caribbean", 3f),
        Film("Deadpool", 5f),
        Film("Guardians of the Galaxy", 2f),
        Film("Rambo", 5f),
        Film("Spiderman", 2.5f),
        Film("Harry Potter", 6f),
        Film("Tomb raider", 1f),
        Film("Star Wars", 6f),
    )
    return movieList
}

@Composable
fun MovieList(movieList: List<Film>){
    LazyColumn (modifier = Modifier) {
        items(movieList) { film ->
            Row (
                modifier = Modifier
                    .padding(15.dp),
            ){
                Row (
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(color = Color.Black.copy(alpha = 0.5f), shape = RoundedCornerShape(8.dp))
                        .padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Text("\uD83C\uDFAC ${film.title}", color = Color.White)
                    Row(
                        modifier = Modifier.padding(start = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(film.rating.toInt()) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "Gelber Stern",
                                tint = Color.Yellow, // Goldene Farbe
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Text(" (${film.rating}/5)", color = Color.White)
                    }
                }

            }
        }
    }
}

@Preview(uiMode = UI_MODE_NIGHT_YES, showBackground = false)
@Composable
fun MovieListPreview(){
    MovieJunkieTheme {
        MovieList(sampleList())
    }
}
