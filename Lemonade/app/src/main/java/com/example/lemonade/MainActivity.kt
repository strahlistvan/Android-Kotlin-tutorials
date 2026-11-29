package com.example.lemonade

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme() {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    LemonadeApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
@Preview
fun LemonadeApp(modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = topAppBarColors(
                    containerColor = colorResource(R.color.yellow),
                    titleContentColor = colorResource(R.color.black)
                ),
                title = {
                    Text("Lemonade maker app", fontWeight = FontWeight.Bold)
                }
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = colorResource(R.color.yellow),
                contentColor = colorResource(R.color.black),
            ) {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    text = "How to make lemonade?",
                )
            }
        },
    ) {
        LemonadeImageWithButton(modifier.fillMaxSize().wrapContentSize(Alignment.Center));
    }
}

@Composable
fun LemonadeImageWithButton(modifier: Modifier = Modifier){
    // remember current step
    val currentStep = remember { mutableStateOf(1) };

    val squeezeLimit = remember { mutableStateOf((2..4).random()) };
    val squeezeCount = remember { mutableStateOf(0) };

    // set image by current step
    val imgResourceId = when(currentStep.value) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }

    // set text by current step
    val strResourceId = when(currentStep.value) {
        1 -> R.string.tap
        2 -> R.string.keep_tap
        3 -> R.string.drink
        else -> R.string.empty
    }

    Column( modifier = modifier.fillMaxSize()
           ,horizontalAlignment = Alignment.CenterHorizontally
           ,verticalArrangement = Arrangement.Center )
    {
        Button( shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.purple_500)),
                onClick = {
                  if (currentStep.value == 2) {
                        squeezeCount.value ++;
                        if (squeezeCount.value == squeezeLimit.value) {
                            currentStep.value = 3;
                        }
                    }
                    else {
                        currentStep.value ++;
                    }
                    if (currentStep.value > 4) {
                        currentStep.value = 1;
                        squeezeCount.value = 0;
                    }
                },
        ) {
            Image( painter = painterResource( imgResourceId )
                   ,contentDescription = "lemon_drink")
        }
        Text( text = stringResource(strResourceId)
            ,fontSize = 18.sp
            ,modifier = Modifier.padding(top = 36.dp))
    }
}
