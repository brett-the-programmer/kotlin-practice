package com.github.brett_the_programmer.kotlintraining0

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.brett_the_programmer.kotlintraining0.ui.theme.KotlinTraining0Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinTraining0Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppEntryComposite(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppPreview() {
    KotlinTraining0Theme {
        AppEntryComposite()
    }
}

@Composable
fun HeaderImage() {
    val image = painterResource(R.drawable.bg_compose_background)
    Row {
        Image(
            painter = image,
            contentDescription = "A neat image",
            contentScale = ContentScale.FillWidth
        )
    }
}

@Composable
fun AppEntryComposite(modifier: Modifier = Modifier) {
    val modifier = modifier.padding(16.dp)

    Column (modifier = Modifier.padding(vertical = 2.dp).verticalScroll(rememberScrollState())) {
        HeaderImage()
        Text(
            text = stringResource(R.string.header_text),
            fontSize = 24.sp,
            modifier = modifier
        )
        Text(
            text = stringResource(R.string.description_text),
            textAlign = TextAlign.Justify,
            modifier = modifier
        )
        Text(
            text = stringResource(R.string.tutorial_info_text),
            textAlign = TextAlign.Justify,
            modifier = modifier
        )
    }
}