package com.example.proyecto

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto.ui.theme.ProyectoTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.AddLink
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.rememberDrawerState
import kotlin.time.Duration.Companion.milliseconds

class MainActivity : ComponentActivity() {
    private val tab = "MainActivity"
    private var keepSplash = true

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        splashScreen.setKeepOnScreenCondition { keepSplash }

        lifecycleScope.launch {
            delay(3000.milliseconds)
            keepSplash = false
        }

        super.onCreate(savedInstanceState)

        showToast("Funcion onCreate()")

        enableEdgeToEdge()
        setContent {
            ProyectoTheme {
                ViewContainer()
            }
        }
    }

    override fun onStart(){
        super.onStart()
        showToast("Funcion onStart()")
    }

    fun showToast(message:String){
        val toast = Toast.makeText(
            this,
            message,
            Toast.LENGTH_LONG
        )
        toast.show()
        Log.i(tab,message)
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun ViewContainer() {
    val intentContext = LocalContext.current
    var plusCounter = 0

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed);

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet { }
        },
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(stringResource(R.string.app_name)) },
                    colors = topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.secondary,
                        titleContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                drawerState.open()
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "TODO",
                                tint = Color.White
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = {
                            try {
                                val url = Uri.parse("https://github.com/")
                                val intent = Intent(Intent.ACTION_VIEW, url)
                                context.startActivity(intent)
                            } catch (e: Exception) {
                                Toast.makeText(context, "Escoge un navegador", Toast.LENGTH_LONG)
                                    .show()
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Default.AddLink,
                                contentDescription = "Favorito",
                                tint = Color.White,
                            )
                        }
                        IconButton(onClick = {
                            val intent = Intent(context, SecondActivity::class.java)
                            context.startActivity(intent) // Launch the activity
                        }) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Compartir",
                                tint = Color.White,
                            )
                        }

                        DropdownMenu()
                    }
                )
            },
            bottomBar = {
                BottomAppBar(
                    containerColor = MaterialTheme.colorScheme.secondary,
                    contentColor = MaterialTheme.colorScheme.primary
                ) {
                    Text(
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        text = "micui",
                        color = Color.White,
                        fontSize = 18.sp,
                    )
                }
            },
            floatingActionButton = {
                FloatingActionButton(onClick = {
                    var str = ""

                    if (plusCounter == 0) {
                        str = "naco"
                    } else if (plusCounter == 1) {
                        str = "prieto"
                    } else if (plusCounter == 2) {
                        str = "gato"
                    } else if (plusCounter == 3) {
                        str = "pobre"
                    }

                    scope.launch {
                        snackbarHostState.showSnackbar(str)
                    }

                    plusCounter++

                    if (plusCounter >= 4) {
                        plusCounter = 0
                    }
                }) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Añadir" // TODO: xd
                    )
                }
            },
            snackbarHost = {
                SnackbarHost(snackbarHostState);
            },
            modifier = Modifier.fillMaxSize()
        ) { innerPadding ->
            ContentView()
        }
    }
}

@Composable
fun ContentView() {
    ProyectoTheme {
        var counter by rememberSaveable { mutableStateOf(0) }

        LazyColumn (
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Red)
                .padding(8.dp)
        ) {
            item {
                Image(
                    painter = painterResource(id = R.drawable.android1920x1080),
                    contentDescription = stringResource(R.string.image_description),
                    modifier = Modifier
                        .fillMaxSize()
                        .height(270.dp)
                        .padding(8.dp)
                        .padding(top = 55.dp)
                )

                Row(modifier = Modifier.padding(top = 2.dp)) {
                    Image(
                        painter = painterResource(R.drawable.baseline_add_circle_outline_24),
                        contentDescription = "Like",
                        modifier = Modifier
                            .clickable { counter++ }
                            .padding(start = 12.dp)
                    )
                    Text(
                        text = counter.toString(),
                        fontSize = 20.sp,
                        color = Color.White,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }

                Text(
                    text = stringResource(R.string.subject),
                    fontSize = 24.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxSize(),
                    textAlign = TextAlign.Center
                )

                Text(
                    text = stringResource(R.string.name),
                    fontSize = 20.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxSize(),
                    textAlign = TextAlign.Center
                )

                Text(
                    text = stringResource(R.string.last_name),
                    fontSize = 20.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxSize(),
                    textAlign = TextAlign.Center
                )

                LazyRow(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    item {
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui1"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui2"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                        Image(
                            modifier = Modifier
                                .size(200.dp)
                                .fillMaxWidth()
                                .height(100.dp)
                                .padding(8.dp),
                            painter = painterResource(id = R.drawable.cui),
                            contentDescription = "cui3"
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DropdownMenu() {
    var expanded by remember { mutableStateOf(false) }
    var context = LocalContext.current

    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "TODO",
                tint = Color.White
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text("wasap") },
                onClick = {
                    val number = "+00 9876543210"
                    val url = "https://api.whatsapp.com/send?phone=4493872771"
                    val i = Intent(Intent.ACTION_VIEW)

                    try {
                        i.setData(Uri.parse(url))
                        context.startActivity(i)
                    } catch (e: Exception) {

                    }
                },
                leadingIcon = {
                    Icon(Icons.Default.Person, contentDescription = null)
                }
            )

            DropdownMenuItem(
                text = { Text("twirer") },
                onClick = {
                    expanded = false

                    val appIntent = Intent(Intent.ACTION_VIEW, Uri.parse("twitter://user?screen_name=lumpalette"))
                    val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://twitter.com"))

                    try {
                        context.startActivity(appIntent)
                    } catch (e: Exception) {
                        context.startActivity(webIntent)
                    }
                },
                leadingIcon = {
                    Icon(Icons.Default.Settings, contentDescription = null)
                }
            )

            HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

            DropdownMenuItem(
                text = { Text("kmara") },
                onClick = {
                    expanded = false

                    context.openCameraDirectly()
                },
                leadingIcon = {
                    Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null)
                }
            )
        }
    }
}

fun Context.openCameraDirectly() {
    val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }

    try {
        this.startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(this, "No se encontró ninguna aplicación de cámara", Toast.LENGTH_SHORT).show()
    }
}