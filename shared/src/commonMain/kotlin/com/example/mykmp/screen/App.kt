package com.example.mykmp.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mykmp.MyTestRepository

@Composable
fun App() {
    val repository = remember { MyTestRepository() }
    Button(
        modifier = Modifier.padding(all = 40.dp),
        onClick = {
            repository.getPokemon()
        }
    ) {
        Text("Click!")
    }
}