package com.vladyslav.animes.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FabPosition
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

@Composable
fun Content() {
    var showForm by rememberSaveable { mutableStateOf(false) }
    val animes = remember { mutableStateListOf<String>() }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        floatingActionButton = {
            if (!showForm) {
                FloatingActionButton(onClick = {
                    showForm = true
                }) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "add"
                    )

                }
            }

        },
        floatingActionButtonPosition = FabPosition.Center,


        ) { paddingValues ->
        Box(
            modifier = Modifier.padding(
                paddingValues = paddingValues
            )
        ) {
            if (showForm) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                        .background(Color.LightGray),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    var animeTextField by rememberSaveable { mutableStateOf("") }
                    Text(text = "Introduce un anime")
                    TextField(
                        value = animeTextField,
                        onValueChange = { animeTextField = it }
                    )

                    Button(
                        onClick = {
                            showForm = false
                           if (!animes.contains(animeTextField)){}
                            animes.add(animeTextField.trim())
                        },
                        enabled = animeTextField.isNotEmpty()

                    ) {
                        Text(text = "Guardar")
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                ) {
                    Text(text = "La lista de animes",
                     )
                    if (animes.isEmpty()) {
                        Text(
                            text = "No hay animes",
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            items(items = animes,
                                key = {it}
                            ) {anime ->

                                var checked by rememberSaveable {mutableStateOf(false) }

                                ListItem(

                                    colors = ListItemDefaults.colors(
                                        containerColor = Color.Green
                                    ),
                                    headlineContent = {
                                        Text(text = anime,
                                            textDecoration = if (checked) TextDecoration.LineThrough else TextDecoration.None
                                            )

                                    },

                                    modifier = Modifier.padding(vertical = 4.dp),
                                    trailingContent = {
                                        if (checked){
                                            IconButton(onClick = {
                                                animes.remove(element = anime)
                                            },
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Delete,
                                                    contentDescription = "delete"
                                                )
                                            }
                                        }
                                    },
                                    leadingContent = {
                                        Checkbox(
                                            checked = checked,
                                            onCheckedChange = {checked = it}
                                        )
                                    }

                                )

                            }
                        }
                        Button(onClick = { animes.clear() },
                            ) {
                            Text(text = "Borrar lista")
                        }
                    }
                    Row(modifier = Modifier
                        .fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "Vladyslav Dumynsky")
                    }
                }
            }
        }


    }

}
