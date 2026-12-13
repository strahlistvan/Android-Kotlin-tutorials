package com.example.artspace

import android.annotation.SuppressLint
import android.app.Activity
import android.content.pm.ActivityInfo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.ui.input.pointer.pointerInput

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    @SuppressLint("SourceLockedOrientationActivity", "UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // disable device rotation
            val context = LocalContext.current
            (context as? Activity)?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                        colors = topAppBarColors(
                            containerColor = colorResource(R.color.purple_500),
                            titleContentColor = colorResource(R.color.white)
                        ),
                        title = {
                            Text(text = stringResource(R.string.app_name), fontWeight = FontWeight.Bold)
                        }
                    )
                }
            ) {
                ArtSpace()
            }
        }
    }
}

class Artwork(
    var imgResourceId: Int,
    var titleStringId: Int,
    var artistStringId: Int
)

val myImgResList = listOf(
    Artwork(imgResourceId = R.drawable.cica1,  titleStringId = R.string.title1, artistStringId = R.string.artist1)
   ,Artwork(imgResourceId = R.drawable.cica4,  titleStringId = R.string.title2, artistStringId = R.string.artist2)
   ,Artwork(imgResourceId = R.drawable.kutya1, titleStringId = R.string.title3, artistStringId = R.string.artist3)
   ,Artwork(imgResourceId = R.drawable.cica3,  titleStringId = R.string.title4, artistStringId = R.string.artist4)
   ,Artwork(imgResourceId = R.drawable.kutya2, titleStringId = R.string.title5, artistStringId = R.string.artist5)
)

@SuppressLint("AutoboxingStateCreation", "ConfigurationScreenWidthHeight")
@Composable
fun ArtSpace(modifier: Modifier = Modifier) {

    val screenHeight = LocalConfiguration.current.screenHeightDp.dp

    var currentArtworkIndex by remember { mutableStateOf(0) }
    val currentArtwork: Artwork = myImgResList[currentArtworkIndex]

    Column( modifier = modifier.fillMaxSize()
                               .padding(32.dp)
                               .verticalScroll(rememberScrollState())
                               .pointerInput(currentArtworkIndex) {
                                    var totalDrag = 0f
                                    detectHorizontalDragGestures(
                                        onHorizontalDrag = { _, dragAmount -> totalDrag += dragAmount },
                                        onDragEnd = {
                                            if (totalDrag > 40.dp.toPx()) {
                                                currentArtworkIndex = prevState(currentArtworkIndex)
                                            }
                                            else if (totalDrag < -40.dp.toPx()) {
                                                currentArtworkIndex = nextState(currentArtworkIndex)
                                            }
                                        }
                                    )
                                }
           ,horizontalAlignment = Alignment.CenterHorizontally
           ,verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(48.dp))
        Image(
            painter = painterResource(id = currentArtwork.imgResourceId)
           ,contentDescription = stringResource(id = currentArtwork.titleStringId)
           ,contentScale = ContentScale.Fit
           ,modifier = Modifier.fillMaxWidth().height(screenHeight / 2).padding(top = 48.dp)
        )

        Text(
            text = stringResource(id = currentArtwork.titleStringId)
           ,fontSize   = 18.sp
           ,fontWeight = FontWeight.Bold
           ,modifier   = Modifier.padding(top = 24.dp, bottom = 16.dp)
        )
        Text(text = "${stringResource(R.string.author)}: ${stringResource(currentArtwork.artistStringId)}")

        Row(modifier = Modifier.padding(vertical = 16.dp)) {
            MyLittleButton(
                labelId   = R.string.prev_button
               ,onClickFun = { currentArtworkIndex = prevState(currentArtworkIndex) }
            )
            MyLittleButton(
                 labelId    = R.string.next_button
                ,onClickFun = { currentArtworkIndex = nextState(currentArtworkIndex) }
            )
        }
    }
}

fun nextState (currentState: Int): Int {
    return (currentState + 1) % myImgResList.size
}
fun prevState (currentState: Int): Int {
    return if (currentState == 0) myImgResList.size -1 else currentState - 1
}

@Composable
fun MyLittleButton(
     @StringRes labelId: Int
    ,onClickFun: () -> Unit
    ,modifier: Modifier = Modifier
) {
    Button(
        onClick  = onClickFun
       ,colors   = ButtonDefaults.buttonColors(containerColor = colorResource(R.color.purple_500))
       ,modifier = modifier.padding(horizontal = 8.dp)
    ) {
        Text(text = stringResource(id = labelId))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = topAppBarColors(
                    containerColor = colorResource(R.color.purple_500),
                    titleContentColor = colorResource(R.color.white)
                ),
                title = {
                    Text(text = stringResource(R.string.app_name), fontWeight = FontWeight.Bold)
                }
            )
        }
    ) {
        ArtSpace()
    }
}