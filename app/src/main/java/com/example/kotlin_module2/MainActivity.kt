package com.example.kotlin_module2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextIndent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AllTasksApp() }
    }
}

@Composable
fun AllTasksApp() {
    var selectedTask by remember { mutableIntStateOf(1) }
    val row1 = listOf(1, 3, 4, 5)
    val row2 = listOf(6, 7, 8, 10)

    Column(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFEEEEEE))
                .padding(top = 40.dp, bottom = 8.dp, start = 8.dp, end = 8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            listOf(row1, row2).forEach { rowTasks ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    rowTasks.forEach { taskNumber ->
                        Button(
                            onClick = { selectedTask = taskNumber },
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(vertical = 4.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (selectedTask == taskNumber) Color(0xFF6200EE) else Color.Gray
                            )
                        ) { Text("№$taskNumber", color = Color.White, fontSize = 12.sp) }
                    }
                }
            }
        }
        HorizontalDivider()
        Box(modifier = Modifier.fillMaxSize()) {
            when (selectedTask) {
                1 -> Task1Screen()
                3 -> Task3Screen()
                4 -> Task4Screen()
                5 -> Task5Screen()
                6 -> Task6Screen()
                7 -> Task7Screen()
                8 -> WaterTracker()
                10 -> ShoppingCartScreen()
            }
        }
    }
}

// ==================== ЗАДАНИЕ 1 и 2 ====================

@Composable
fun Hello(name: String?, modifier: Modifier = Modifier) {
    val message = if (name == null) "Имя не задано" else "Привет, $name!"
    Text(text = message, fontSize = 20.sp, modifier = modifier.padding(8.dp))
}

@Composable
fun Task1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Hello(name = "Иршат")
        Hello(name = null)
    }
}

@Preview(name = "portrait", showBackground = true, showSystemUi = true,
    device = "spec:width=411dp,height=891dp,orientation=portrait")
@Composable
fun HelloPreviewPortrait() { Hello("Иршат") }

@Preview(name = "landscape", showBackground = true, showSystemUi = true,
    device = "spec:width=891dp,height=411dp,orientation=landscape")
@Composable
fun HelloPreviewLandscape() { Hello("Иршат") }

@Preview(name = "round", showBackground = true, showSystemUi = true,
    backgroundColor = 0xFFFFFF00,
    device = "spec:width=200dp,height=200dp")
@Composable
fun HelloPreviewRound() {
    Box(
        modifier = Modifier.fillMaxSize().clip(CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Hello("Иршат")
    }
}

// ==================== ЗАДАНИЕ 3 ====================

@Composable
fun Task3Screen() {
    val description = stringResource(id = R.string.compose_description)
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text(description, color = Color.Green, fontSize = 16.sp,
            fontStyle = FontStyle.Italic, textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth())
        Text(description, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(description, fontSize = 24.sp, color = Color.Black,
            style = TextStyle(textIndent = TextIndent(firstLine = 48.sp)),
            textDecoration = TextDecoration.Underline,
            modifier = Modifier.background(Color.Green).padding(start = 8.dp))
    }
}

// ==================== ЗАДАНИЕ 4 ====================

@Composable
fun Task4Screen() {
    Box(Modifier.fillMaxSize().padding(16.dp)) {
        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(2.dp, Color.Gray),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.LightGray,
                contentColor = Color.Black
            )
        ) { Text("Нажми на меня") }
    }
}

// ==================== ЗАДАНИЕ 5 ====================

@Composable
fun Task5Screen() {
    Box(
        modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.Gray),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier.fillMaxHeight().padding(vertical = 16.dp).aspectRatio(1f),
            shape = CircleShape,
            color = Color(0xFFFF5722)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("АИ", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            }
        }
    }
}

// ==================== ЗАДАНИЕ 6 ====================

@Composable
fun CircleTopRight() {
    Box(
        modifier = Modifier.size(width = 240.dp, height = 120.dp).background(Color.Black),
        contentAlignment = Alignment.TopEnd
    ) {
        Image(painter = painterResource(id = R.drawable.circle), contentDescription = "Circle Top Right")
    }
}

@Composable
fun CircleCenterPurple() {
    Box(
        modifier = Modifier.size(width = 240.dp, height = 120.dp).background(Color.Blue),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Circle Purple",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF9C27B0))
        )
    }
}

@Composable
fun Task6Screen() {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        CircleTopRight()
        CircleCenterPurple()
    }
}

// ==================== ЗАДАНИЕ 7 ====================

@Composable
fun ContactCard(
    name: String,
    position: String,
    phone: String,
    address: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = name, fontWeight = FontWeight.Bold, fontSize = 12.sp, textAlign = TextAlign.Center)
        Text(text = position, fontSize = 11.sp, textAlign = TextAlign.Center)
        Text(text = phone, fontSize = 11.sp, textAlign = TextAlign.Center)
        Text(text = address, fontSize = 11.sp, textAlign = TextAlign.Center)
    }
}

@Composable
fun Task7Screen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ContactCard(
            name = "Имя: Евгений\nОтчество: Андреевич\nФамилия: Лукашин",
            position = "Должность: Курьер",
            phone = "Мобильный телефон: +7 495 495 95 95",
            address = "Адрес: г. Москва, 3-я улица Строителей, д. 25, кв. 12",
            modifier = Modifier.fillMaxWidth().background(Color(0xFFD9D9D9))
        )

        ContactCard(
            name = "Имя: Василий\nОтчество: Егорович\nФамилия: Кузякин",
            position = "Должность: Курьер",
            phone = "Мобильный телефон: —",
            address = "Адрес: Ивановская область, дер. Крутово, д. 4",
            modifier = Modifier.fillMaxWidth().background(Color(0xFFD9D9D9))
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFD9D9D9)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ContactCard(
                name = "Имя: Людмила\nОтчество: Прокофьевна\nФамилия: Калугина",
                position = "Должность: Продавец",
                phone = "Мобильный телефон: +7 495 788 78 78",
                address = "Адрес: Москва, Большая Никитская, д. 43, кв. 290",
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "★",
                fontSize = 28.sp,
                color = Color(0xFFFFC107),
                modifier = Modifier.padding(end = 8.dp) // звезда поверх серого
            )
        }
    }
}

// ==================== ЗАДАНИЕ 8 ====================

@Composable
fun WaterTracker() {
    var waterCount by remember { mutableIntStateOf(0) }
    var streakDays by remember { mutableIntStateOf(0) }

    val primaryColor = Color(0xFF2196F3)
    val secondaryColor = Color.Gray
    val buttonTextColor = Color.White

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Трекер воды", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = primaryColor)
        Spacer(Modifier.height(48.dp))
        Text("$waterCount мл", fontSize = 48.sp, fontWeight = FontWeight.Bold, color = secondaryColor)
        Spacer(Modifier.height(24.dp))
        Text("Дней подряд (1500 мл и более): $streakDays", fontSize = 18.sp)
        Spacer(Modifier.height(24.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = { waterCount += 250 },
                colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
            ) { Text("+250 мл", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = buttonTextColor) }

            OutlinedButton(onClick = {
                if (waterCount >= 1500) streakDays++ else streakDays = 0
                waterCount = 0
            }) { Text("Завершить день") }
        }
    }
}

// ==================== ЗАДАНИЕ 10 ====================

data class CartProduct(val id: Int, val name: String, val price: Int)

@Composable
fun ShoppingCartScreen() {
    val context = LocalContext.current
    var products by remember {
        mutableStateOf(listOf(
            CartProduct(1, "Товар 1", 100),
            CartProduct(2, "Товар 2", 250),
            CartProduct(3, "Товар 3", 3)
        ))
    }
    val totalSum = products.sumOf { it.price }

    LaunchedEffect(totalSum) {
        if (totalSum > 500) {
            Toast.makeText(context, "Доставка бесплатная!", Toast.LENGTH_SHORT).show()
        }
    }

    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Корзина покупок", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        products.forEach { product ->
            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                Text("${product.name} — ${formatRubles(product.price)}", fontSize = 18.sp)
                Button(onClick = { products = products.filter { it.id != product.id } }) { Text("Удалить") }
            }
        }
        HorizontalDivider()
        Text("Итого: ${formatRubles(totalSum)}", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                val nextId = (products.maxOfOrNull { it.id } ?: 0) + 1
                products = products + CartProduct(nextId, "Товар $nextId", Random.nextInt(1, 500))
            }) { Text("Добавить товар") }

            if (products.isNotEmpty()) {
                Button(onClick = { products = products.dropLast(1) }) { Text("Удалить товар") }
            }

            Button(onClick = {
                Toast.makeText(context, "Заказ оформлен на ${formatRubles(totalSum)}", Toast.LENGTH_SHORT).show()
            }) { Text("Оформить") }
        }
    }
}

fun formatRubles(amount: Int): String {
    val mod100 = amount % 100
    val mod10 = amount % 10
    val word = when {
        mod100 in 11..14 -> "рублей"
        mod10 == 1 -> "рубль"
        mod10 in 2..4 -> "рубля"
        else -> "рублей"
    }
    return "$amount $word"
}