package paxsport.retail.paxshop.ui.composable.screen.checkout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.androidx.compose.koinViewModel
import paxsport.retail.paxshop.ui.state.DataUiState
import paxsport.retail.paxshop.ui.theme.SportBlue
import paxsport.retail.paxshop.ui.viewmodel.CartViewModel
import paxsport.retail.paxshop.ui.viewmodel.CheckoutViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    onBack: () -> Unit,
    onOrderPlaced: () -> Unit
) {
    val cartViewModel: CartViewModel = koinViewModel()
    val checkoutViewModel: CheckoutViewModel = koinViewModel()
    val cartItems by cartViewModel.cartItems.collectAsState(initial = emptyList())
    val total by cartViewModel.cartTotal.collectAsState(initial = 0.0)
    val orderState by checkoutViewModel.orderState.collectAsState()
    val emailInvalid by checkoutViewModel.emailInvalidState.collectAsState()

    var showDialog by remember { mutableStateOf(false) }
    var orderNumber by remember { mutableStateOf("") }

    val isFormValid = checkoutViewModel.customerFirstName.isNotBlank() &&
            checkoutViewModel.customerLastName.isNotBlank() &&
            checkoutViewModel.customerEmail.isNotBlank()

    LaunchedEffect(orderState) {
        if (orderState is DataUiState.Populated) {
            orderNumber = (orderState as DataUiState.Populated).data.orderNumber
            showDialog = true
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Order Placed!", fontWeight = FontWeight.Bold) },
            text = { Text("Your order #$orderNumber has been received. We'll have it ready for collection within 24 hours!") },
            confirmButton = {
                Button(
                    onClick = { onOrderPlaced() },
                    colors = ButtonDefaults.buttonColors(containerColor = SportBlue)
                ) { Text("View Orders") }
            }
        )
    }

    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Order Summary", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    cartItems.forEach { item ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "${item.name} ×${item.quantity}",
                                fontSize = 14.sp,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                "£${"%.2f".format(item.price * item.quantity)}",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        }
                    }
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Total", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(
                            "£${"%.2f".format(total)}",
                            fontWeight = FontWeight.Black,
                            fontSize = 18.sp,
                            color = SportBlue
                        )
                    }
                }
            }

            Text("Your Details", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            OutlinedTextField(
                value = checkoutViewModel.customerFirstName,
                onValueChange = { checkoutViewModel.updateCustomerFirstName(it) },
                label = { Text("First Name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
            )
            OutlinedTextField(
                value = checkoutViewModel.customerLastName,
                onValueChange = { checkoutViewModel.updateCustomerLastName(it) },
                label = { Text("Last Name") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
            )
            OutlinedTextField(
                value = checkoutViewModel.customerEmail,
                onValueChange = { checkoutViewModel.updateCustomerEmail(it) },
                label = { Text("Email Address") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                isError = emailInvalid,
                supportingText = {
                    if (emailInvalid) {
                        Text(
                            "Please enter a valid email address",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                },
                singleLine = true,
            )

            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = {
                    checkoutViewModel.placeOrder()
                },
                enabled = isFormValid,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SportBlue)
            ) {
                Text("Place Order", fontWeight = FontWeight.Bold, fontSize = 17.sp)
            }
        }
    }
}
