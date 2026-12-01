package com.vladyslav.vladyslavexamen1.ui.exercise2

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ShoppingBasket
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.vladyslav.vladyslavexamen1.R

@Composable
fun Exercise2() {
    var countOfProducts by rememberSaveable { mutableStateOf(0) }
    var productsList = remember { mutableStateListOf<String>()  }
    var buttonVisible by rememberSaveable { mutableStateOf(true) }
    var textValue by rememberSaveable { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Text(text = "Exercise 2 - La Compra")
                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = "shop"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                if (buttonVisible) {
                    Button(onClick = {
                        buttonVisible = false
                    }) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "add"
                        )
                        Text(text = "Añadir Producto")
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        TextField(
                            value = textValue.trim().lowercase(),
                            onValueChange = { textValue = it },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.ShoppingBasket,
                                    contentDescription = "basket"
                                )
                            }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Button(onClick = {
                                textValue = ""
                                buttonVisible = true
                            }) { Text(text = "Cerrar") }
                            Button(
                                onClick = {
                                    productsList.add(textValue)
                                    textValue = ""
                                    buttonVisible = true
                                },
                                enabled = (!textValue.isBlank() && !productsList.contains(textValue))
                            ) { Text(text = "Guardar") }
                        }

                        if (productsList.contains(textValue)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "El producto ya existe",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(40.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .background(Color.LightGray),
            ) {

                LazyColumn(
                    verticalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                ) {

                    item {
                        OutlinedCard(
                            modifier = Modifier
                                .background(Color.LightGray)
                                .padding(8.dp)
                                .fillMaxWidth()
                        ) {
                            Text(
                                text = "Lista de productos",
                                color = Color.Black
                            )
                        }
                    }
                    items(productsList) { product ->
                        OutlinedCard(
                            modifier = Modifier
                                .background(Color.LightGray)
                                .padding(8.dp)
                                .fillMaxWidth()
                        ) {


                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {

                                Text(

                                    text = product,
                                    modifier = Modifier.padding(14.dp),

                                    )
                                IconButton(onClick = { productsList.remove(product) }) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "delete"
                                    )
                                }
                            }

                        }
                    }
                }
            }
            Row(modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.Center) {
               if (!productsList.isEmpty()){
                   Button(onClick = {productsList.clear()},
                   ) {
                       Text(text = "Borrar Lista")
                   }
               }
            }
            Spacer(modifier = Modifier.height(40.dp))
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center) {
                Image(
                    painter = painterResource(R.drawable.basketb),
                    contentDescription = "basket"
                )
            }
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center) {
                Text(text = "Vladyslav Dumynsky",
                    style = MaterialTheme.typography.titleLarge)
            }
        }
    }

}