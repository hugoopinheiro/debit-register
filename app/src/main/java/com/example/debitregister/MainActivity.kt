package com.example.debitregister

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.debitregister.ui.theme.DebitRegisterTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DebitRegisterTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.White) {
                    DebitRegister()
                }
            }
        }
    }
}

@Composable
fun DebitRegister() {
    val expenses = listOf(
        Expense("Pizza", 30.0, "31/08/2025"),
        Expense("Coca-cola", 30.0, "31/08/2025")
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F0EB))
    ) {
        HeaderSection()
        CategoryRow()
        ExpenseList(expenses)
    }
}
@Composable
fun HeaderSection() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color(0xFFE74C3C),
                shape = RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)
            )
            .padding(vertical = 32.dp, horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Bem vindo, Carlos", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Você gastou hoje", fontSize = 16.sp, color = Color.White)
            Text("R$ 500", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Spacer(modifier = Modifier.height(24.dp))
            Text("ESCOLHER PERÍODO:", fontSize = 14.sp, color = Color.White, fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text("Hoje", color = Color.White, fontWeight = FontWeight.Medium)
                Text("Essa Semana", color = Color.White, fontWeight = FontWeight.Medium)
                Text("Esse Mês", color = Color.White, fontWeight = FontWeight.Medium)
            }
        }
    }
}
@Composable
fun CategoryRow(){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly

    ) {
        IconButton(onClick = {}) {
            Icon(imageVector = Icons.Filled.Home, contentDescription = "Casa")
        }
        IconButton(onClick = {}) {
            Icon(imageVector = Icons.Filled.Home, contentDescription = "Casa")
        }
        IconButton(onClick = {}) {
            Icon(imageVector = Icons.Filled.Restaurant, contentDescription = "Comida")
        }
        IconButton(onClick = {}) {
            Icon(imageVector = Icons.Filled.DirectionsCar, contentDescription = "Carro")
        }
        IconButton(onClick = {}) {
            Icon(imageVector = Icons.Filled.Build, contentDescription = "Outros")
        }
    }
}

data class Expense(val title: String, val amount: Double, val date: String)
@Composable
fun ExpenseList(expenses: List<Expense>){
    LazyColumn(modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        items(expenses){ expense ->
            ExpenseItem(expense)
        }
    }
}

@Composable
fun ExpenseItem(expense: Expense){
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp)
        .background(Color.White, shape = RoundedCornerShape(12.dp))
        .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically) {
        Text("${expense.title} (R$ ${expense.amount.toInt()})", fontWeight = FontWeight.Medium)
        Text(expense.date, color = Color.Gray, fontSize = 14.sp, textAlign = TextAlign.End)
    }
}
@Preview(showBackground = true)
@Composable
fun DebitRegisterPreview() {
    DebitRegister()
}