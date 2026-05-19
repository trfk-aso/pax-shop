package paxsport.retail.paxshop.ui.composable.screen.productdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import paxsport.retail.paxshop.ui.state.DataUiState
import paxsport.retail.paxshop.ui.theme.NavyDark
import paxsport.retail.paxshop.ui.theme.SkyBlue
import paxsport.retail.paxshop.ui.theme.SportBlue
import paxsport.retail.paxshop.ui.viewmodel.ProductDetailsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsScreen(
    productId: Int,
    onBack: () -> Unit
) {
    val viewModel: ProductDetailsViewModel = koinViewModel()
    
    LaunchedEffect(productId) {
        viewModel.observeProductDetails(productId)
    }
    
    val state by viewModel.productDetailsState.collectAsState()
    var addedToCart by remember { mutableStateOf(false) }

    when (val detailsState = state) {
        is DataUiState.Initial, is DataUiState.Empty -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = SportBlue)
            }
        }
        is DataUiState.Populated -> {
            val product = detailsState.data
            Scaffold(
                bottomBar = {
                    Surface(shadowElevation = 8.dp) {
                        Button(
                            onClick = {
                                viewModel.addProductToCart()
                                addedToCart = true
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .height(52.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = if (addedToCart) SkyBlue else SportBlue)
                        ) {
                            Text(
                                if (addedToCart) "✓ Added to Cart" else "Add to Cart",
                                fontWeight = FontWeight.Bold,
                                fontSize = 17.sp
                            )
                        }
                    }
                }
            ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(paddingValues)
        ) {
            Box(modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)) {
                AsyncImage(
                    model = product.imageUrl,
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    Color.Transparent,
                                    NavyDark.copy(0.9f)
                                )
                            )
                        )
                )
                // Back button
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(8.dp)
                        .background(Color.Black.copy(0.4f), shape = RoundedCornerShape(8.dp))
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                // Price badge in overlay
                Text(
                    text = "£${product.price}",
                    color = SkyBlue,
                    fontWeight = FontWeight.Black,
                    fontSize = 26.sp,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp, bottom = 12.dp)
                )
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = product.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    lineHeight = 28.sp
                )
                Spacer(modifier = Modifier.height(8.dp))

                Surface(
                    color = SportBlue.copy(alpha = 0.12f),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = product.category.displayName,
                        color = SportBlue,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Specs row (icons + values)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    SpecItem(icon = Icons.Default.Star, label = "Top Rated")
                    SpecItem(icon = Icons.Default.LocalShipping, label = "Free Delivery")
                    SpecItem(icon = Icons.Default.Shield, label = "2-Year Warranty")
                }

                Spacer(modifier = Modifier.height(16.dp))
                Divider()
                Spacer(modifier = Modifier.height(16.dp))

                // Short punchy description (max 3 lines shown)
                Text("About this Product", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    product.description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    lineHeight = 22.sp,
                    maxLines = 6
                )
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}
}
}

@Composable
private fun SpecItem(icon: ImageVector, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, contentDescription = label, tint = SportBlue, modifier = Modifier.size(28.dp))
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurface.copy(0.6f))
    }
}
