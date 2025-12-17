package com.fooddelivery.app.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.fooddelivery.app.ui.theme.*

data class FoodItem(
    val name: String,
    val price: String,
    val imageUrl: String
)

@Composable
fun HomeScreen(
    onCartClick: () -> Unit,
    onFoodItemClick: (FoodItem) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("Foods") }
    var searchQuery by remember { mutableStateOf("") }
    
    val categories = listOf("Foods", "Drinks", "Snacks", "Sauce")
    val foodItems = listOf(
        FoodItem("Veggie tomato mix", "N1,900", "https://www.figma.com/api/mcp/asset/b96e0eff-741c-4aad-b587-399dee1780d7"),
        FoodItem("Spicy fish sauce", "N2,300.99", "https://www.figma.com/api/mcp/asset/9ea262db-e959-4abf-ac8b-62a240f37ea3")
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 50.dp)
        ) {
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 74.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    modifier = Modifier.size(22.dp),
                    tint = TextPrimary
                )
                
                IconButton(onClick = onCartClick) {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "Cart",
                        modifier = Modifier.size(24.dp),
                        tint = TextPrimary
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(58.dp))
            
            // Title
            Text(
                text = "Delicious\nfood for you",
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                lineHeight = 34.sp
            )
            
            Spacer(modifier = Modifier.height(28.dp))
            
            // Search bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                placeholder = {
                    Text(
                        text = "Search",
                        color = TextPrimary.copy(alpha = 0.5f),
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = TextPrimary
                    )
                },
                shape = RoundedCornerShape(30.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = SearchBackground,
                    unfocusedContainerColor = SearchBackground,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent
                )
            )
            
            Spacer(modifier = Modifier.height(46.dp))
            
            // Categories
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                categories.forEach { category ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        TextButton(onClick = { selectedCategory = category }) {
                            Text(
                                text = category,
                                fontSize = 17.sp,
                                color = if (selectedCategory == category) Primary else TextSecondary
                            )
                        }
                        if (selectedCategory == category) {
                            Box(
                                modifier = Modifier
                                    .width(87.dp)
                                    .height(3.dp)
                                    .background(
                                        color = Primary,
                                        shape = RoundedCornerShape(40.dp)
                                    )
                            )
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // See more
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Text(
                    text = "see more",
                    fontSize = 15.sp,
                    color = Primary
                )
            }
            
            Spacer(modifier = Modifier.height(19.dp))
            
            // Food items
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(34.dp)
            ) {
                items(foodItems) { item ->
                    FoodCard(item = item, onClick = { onFoodItemClick(item) })
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Bottom navigation
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 28.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home",
                    modifier = Modifier.size(31.dp),
                    tint = Primary
                )
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Favorites",
                    modifier = Modifier.size(24.dp),
                    tint = TextSecondary
                )
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile",
                    modifier = Modifier.size(24.dp),
                    tint = TextSecondary
                )
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = "History",
                    modifier = Modifier.size(29.dp),
                    tint = TextSecondary
                )
            }
        }
    }
}

@Composable
fun FoodCard(
    item: FoodItem,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .width(220.dp)
            .height(270.dp),
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Food image
            Image(
                painter = rememberAsyncImagePainter(item.imageUrl),
                contentDescription = item.name,
                modifier = Modifier
                    .size(164.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Food name
            Text(
                text = item.name,
                fontSize = 22.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary.copy(alpha = 0.9f),
                lineHeight = 22.sp,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            
            Spacer(modifier = Modifier.weight(1f))
            
            // Price
            Text(
                text = item.price,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Primary
            )
        }
    }
}
