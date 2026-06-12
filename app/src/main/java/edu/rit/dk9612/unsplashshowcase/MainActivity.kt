package edu.rit.dk9612.unsplashshowcase
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Person

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Black
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {

    var isFullScreen by remember { mutableStateOf(false) }

    if (isFullScreen) {

        FullScreenImageScreen(
            onImageClick = { isFullScreen = false }
        )
    } else {

        DetailsScreen(
            onImageClick = { isFullScreen = true }
        )
    }
}

@Composable
fun DetailsScreen(onImageClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // --- 1. OVERLAY PIN AND TEXT ON IMAGE ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.sagrada1), // Replace with your image name
                contentDescription = "Main Photo",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clickable { onImageClick() }
            )

            // This Row represents the overlay text and icon
            Row(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Location",
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Barcelona, Spain",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // --- 2. USER INFO AND ACTION BUTTONS ROW ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profile Picture",
                modifier = Modifier
                    .size(40.dp)
                    .clip(androidx.compose.foundation.shape.CircleShape)
                    .background(Color.DarkGray)
                    .padding(4.dp),
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(16.dp))


            Text(
                text = "Biel Morro",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )


            Spacer(modifier = Modifier.weight(1f))

            // Action Icons
            Icon(imageVector = Icons.Default.Download, contentDescription = "Download", tint = Color.White)
            Spacer(modifier = Modifier.width(16.dp))
            Icon(imageVector = Icons.Default.FavoriteBorder, contentDescription = "Like", tint = Color.White)
            Spacer(modifier = Modifier.width(16.dp))
            Icon(imageVector = Icons.Default.BookmarkBorder, contentDescription = "Save", tint = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- CAMERA DETAILS GRID ---
        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                InfoItem(title = "Camera", value = "NIKON D3200", modifier = Modifier.weight(1f))
                InfoItem(title = "Aperture", value = "f/5.0", modifier = Modifier.weight(1f))
            }
            Row(modifier = Modifier.fillMaxWidth()) {
                InfoItem(title = "Focal Length", value = "18.0mm", modifier = Modifier.weight(1f))
                InfoItem(title = "Shutter Speed", value = "1/125s", modifier = Modifier.weight(1f))
            }
            Row(modifier = Modifier.fillMaxWidth()) {
                InfoItem(title = "ISO", value = "100", modifier = Modifier.weight(1f))
                InfoItem(title = "Dimensions", value = "3906 x 4882", modifier = Modifier.weight(1f))
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // ---  BOTTOM STATS ROW ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StatItem(title = "Views", value = "8.8M")
            StatItem(title = "Downloads", value = "99.1K")
            StatItem(title = "Likes", value = "1.8K")
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- 3. BOTTOM TAG BUTTONS ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp) // Adds space between the buttons
        ) {

            Surface(
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp), // Creates the pill shape
                color = Color.DarkGray
            ) {
                Text(
                    text = "barcelona",
                    color = Color.LightGray,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }


            Surface(
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
                color = Color.DarkGray
            ) {
                Text(
                    text = "spain",
                    color = Color.LightGray,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }
    }
}

@Composable
fun FullScreenImageScreen(onImageClick: () -> Unit) {

    Image(
        painter = painterResource(id = R.drawable.sagrada1),
        contentDescription = "Full Screen Photo",
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .fillMaxSize()
            .clickable { onImageClick() }
    )
}


@Composable
fun InfoItem(title: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = title, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Text(text = value, color = Color.Gray, fontSize = 12.sp)
    }
}


@Composable
fun StatItem(title: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = title, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Text(text = value, color = Color.Gray, fontSize = 12.sp)
    }
}