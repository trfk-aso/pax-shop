package paxsport.retail.paxshop.ui.composable.screen.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel
import paxsport.retail.paxshop.ui.theme.NavyDark
import paxsport.retail.paxshop.ui.theme.SkyBlue
import paxsport.retail.paxshop.ui.theme.SportBlue
import paxsport.retail.paxshop.ui.viewmodel.IUHKOnboardingVM

private data class OnboardingSlide(
    val imageUrl: String,
    val title: String,
    val description: String
)

private val slides = listOf(
    OnboardingSlide(
        imageUrl = "https://followthefold.com/wp-content/uploads/2025/11/Winter-Camping-Packing-List-1920x1080.jpg",
        title = "Gear Up for Adventure",
        description = "Discover premium sports equipment, outdoor gear, and accessories for every athlete and adventurer."
    ),
    OnboardingSlide(
        imageUrl = "https://static.ticimax.cloud/8230/Uploads/Blog/Kamp-Alaninda-Kaybolmamanin-Yollari-e97f.jpg",
        title = "Fish, Camp & Explore",
        description = "Everything you need for fishing trips, camping expeditions, and water adventures — in one place."
    ),
    OnboardingSlide(
        imageUrl = "https://cdn.blastness.biz/media/1347/Top-stock/thumbs/full/1920-Bici1.jpg",
        title = "Ride & Conquer",
        description = "Top-of-the-range bicycles, boats, and trail gear to fuel your next outdoor conquest."
    )
)

@Composable
fun OnboardingScreen(
    onGetStarted: () -> Unit
) {
    val viewModel: IUHKOnboardingVM = koinViewModel()
    val pagerState = rememberPagerState(pageCount = { slides.size })
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize()) {
        HorizontalPager(state = pagerState) { page ->
            val slide = slides[page]

            Box(modifier = Modifier.fillMaxSize()) {
                AsyncImage(
                    model = slide.imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    NavyDark.copy(alpha = 0.4f),
                                    NavyDark.copy(alpha = 0.85f)
                                )
                            )
                        )
                )

                // CENTER TEXT
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 28.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = slide.title,
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 32.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = slide.description,
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        TextButton(
            onClick = {
                viewModel.setOnboarded()
                onGetStarted()
            },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 48.dp, end = 16.dp)
        ) {
            Text("Skip", color = Color.White, fontWeight = FontWeight.SemiBold)
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(slides.size) { index ->
                    Box(
                        modifier = Modifier
                            .size(if (pagerState.currentPage == index) 24.dp else 8.dp, 8.dp)
                            .clip(CircleShape)
                            .background(
                                if (pagerState.currentPage == index) SkyBlue else Color.White.copy(
                                    alpha = 0.4f
                                )
                            )
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            if (pagerState.currentPage == slides.size - 1) {
                Button(
                    onClick = {
                        viewModel.setOnboarded()
                        onGetStarted()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SportBlue),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .padding(horizontal = 32.dp)
                        .fillMaxWidth(0.7f)
                ) {
                    Text(
                        "Get Started",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            } else {
                Button(
                    onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) } },
                    colors = ButtonDefaults.buttonColors(containerColor = SportBlue),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .padding(horizontal = 32.dp)
                        .fillMaxWidth(0.7f)
                ) {
                    Text(
                        "Next",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }
        }
    }
}
