package com.example.changelayoutscreenfordifferentscreen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.changelayoutscreenfordifferentscreen.ui.theme.ChangeLayoutScreenForDifferentScreenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChangeLayoutScreenForDifferentScreenTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Greeting()
                }
            }
        }
    }
}

@Composable
fun Greeting() {
    val configuration = LocalConfiguration.current
    val screenW = configuration.screenWidthDp
    val orientation = configuration.orientation

    if (screenW <=600){
        PortraitView(Foo)
    }else{
        LandscapeView(itemList = Foo.foos,(screenW/3).dp)
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ChangeLayoutScreenForDifferentScreenTheme {
        Greeting()
    }
}


@Composable
fun PortraitView(itemList: Foo.Companion) {
    LazyColumn(
        userScrollEnabled = true,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray)
            .padding(10.dp)
        ,
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        items(itemList) {item ->
            Row(modifier= Modifier
                .fillMaxWidth()
                .background(
                    MaterialTheme.colorScheme.onBackground,
                    RoundedCornerShape(10.dp)
                )
                .padding(5.dp),
                verticalAlignment = Alignment.CenterVertically)
            {
                Image(
                    modifier=Modifier.fillMaxWidth(.2f),
                    painter = painterResource(id = item.icon),
                    contentDescription = item.title
                )

                Column(modifier= Modifier
                    .background(
                        MaterialTheme.colorScheme.onBackground,
                        RoundedCornerShape(ChangeLayoutScreenForDifferentScreenTheme.dimens.commonRadius)
                    )
                    .padding(start = ChangeLayoutScreenForDifferentScreenTheme.dimens.commonPadding),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally) {


                    Text(item.title,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Start,
                        style= MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                    )
                    Text(item.description,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .padding(top = 0.dp)
                            .fillMaxWidth(),
                        textAlign = TextAlign.Start,
                        style= MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Normal,
                    )
                }

            }
        }

    }
}