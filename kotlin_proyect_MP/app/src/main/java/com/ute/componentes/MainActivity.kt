package com.ute.componentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.ute.componentes.ui.theme.ComponentesTheme
import java.text.NumberFormat
import java.util.Locale

private data class Product(
    val id: Int,
    val name: String,
    val brand: String,
    val category: String,
    val price: Double,
    val presentation: String,
    val species: String,
    val stock: Int,
    val featured: Boolean = false
)

private data class CartItem(val product: Product, val quantity: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComponentesTheme(dynamicColor = false) {
                VetShopApp()
            }
        }
    }
}

@Composable
private fun VetShopApp() {
    val products = remember {
        listOf(
            Product(1, "Adulto", "Royal Canin", "Alimentos", 32.50, "3 kg", "Perro", 10, true),
            Product(2, "Atún", "Whiskas", "Alimentos", 8.75, "85 g", "Gato", 20, true),
            Product(3, "Gotero antipulgas", "Bravecto", "Medicamentos", 12.00, "1 pipeta", "Ambos", 15),
            Product(4, "Hipoalergénico", "Hartz", "Higiene", 9.50, "250 ml", "Ambos", 18),
            Product(5, "Antipulgas", "Seresto", "Accesorios", 15.00, "Collar", "Perro", 6),
            Product(6, "Sanitaria", "Cat's Best", "Higiene", 6.25, "5 kg", "Gato", 25, true),
            Product(7, "Cachorros", "Nutramax", "Medicamentos", 10.50, "100 g", "Cachorros", 12),
            Product(8, "Reflectante", "Pawaboo", "Accesorios", 13.00, "1.5 m", "Perro", 9)
        )
    }
    var search by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Todos") }
    var selectedTab by remember { mutableStateOf(0) }
    var selectedProduct by remember { mutableStateOf<Product?>(null) }
    var showCheckout by remember { mutableStateOf(false) }
    var checkoutComplete by remember { mutableStateOf(false) }
    val cart = remember { mutableStateMapOf<Int, CartItem>() }

    val filtered = products.filter { product ->
        val matchesCategory = category == "Todos" || product.category == category
        val matchesSearch = "${product.name} ${product.brand}".contains(search, ignoreCase = true)
        matchesCategory && matchesSearch
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Veterinaria Huellitas", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected = selectedTab == 0, onClick = { selectedTab = 0 }, label = { Text("Catálogo") }, icon = { Text("⌂") })
                NavigationBarItem(selected = selectedTab == 1, onClick = { selectedTab = 1 }, label = { Text("Carrito") }, icon = { Text("◫") })
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    label = { Text("Ofertas") },
                    icon = { Text("★") }
                )
            }
        }
    ) { padding ->
        if (selectedTab == 0) {
            CatalogScreen(filtered, search, category, cart, padding) { value -> search = value } { value -> category = value } { selectedProduct = it }
        } else if (selectedTab == 1) {
            CartScreen(cart, padding) { showCheckout = true }
        } else {
            CatalogScreen(
                products.filter { it.featured }, search, "Todos", cart, padding,
                { value -> search = value }, { value -> category = value },
                { selectedProduct = it }
            )
        }
    }

    selectedProduct?.let { product ->
        AlertDialog(
            onDismissRequest = { selectedProduct = null },
            title = { Text("${product.name} · ${product.brand}") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Categoría: ${product.category}")
                    Text("Presentación: ${product.presentation}")
                    Text("Especie: ${product.species}")
                    Text("Disponibles: ${product.stock}")
                    Spacer(Modifier.height(4.dp))
                    Text(formatPrice(product.price), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
            },
            confirmButton = {
                Button(onClick = {
                    val current = cart[product.id]
                    if (current == null) {
                        cart[product.id] = CartItem(product, 1)
                    } else if (current.quantity < product.stock) {
                        cart[product.id] = current.copy(quantity = current.quantity + 1)
                    }
                    selectedProduct = null
                }) { Text("Agregar") }
            },
            dismissButton = { TextButton(onClick = { selectedProduct = null }) { Text("Cerrar") } }
        )
    }

    if (showCheckout) {
        AlertDialog(
            onDismissRequest = { showCheckout = false },
            title = { Text(if (checkoutComplete) "Compra realizada" else "Confirmar compra") },
            text = {
                if (checkoutComplete) Text("¡Gracias por tu compra! Tu pedido fue registrado.")
                else Text("¿Deseas finalizar la compra por ${formatPrice(cart.values.sumOf { it.product.price * it.quantity })}?")
            },
            confirmButton = {
                Button(onClick = {
                    if (checkoutComplete) {
                        showCheckout = false
                        checkoutComplete = false
                        cart.clear()
                        selectedTab = 0
                    } else {
                        checkoutComplete = true
                    }
                }) { Text(if (checkoutComplete) "Aceptar" else "Confirmar") }
            },
            dismissButton = {
                if (!checkoutComplete) TextButton(onClick = { showCheckout = false }) { Text("Cancelar") }
            }
        )
    }
}

@Composable
private fun CatalogScreen(
    products: List<Product>,
    search: String,
    category: String,
    cart: MutableMap<Int, CartItem>,
    padding: PaddingValues,
    onSearchChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onProductSelected: (Product) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            OutlinedTextField(
                value = search,
                onValueChange = onSearchChange,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Buscar producto") },
                singleLine = true
            )
        }
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listOf("Todos", "Alimentos", "Medicamentos", "Higiene", "Accesorios")) { option ->
                    FilterChip(
                        selected = category == option,
                        onClick = { onCategoryChange(option) },
                        label = { Text(option) }
                    )
                }
            }
        }
        item {
            Text("${products.size} productos disponibles", style = MaterialTheme.typography.labelLarge)
        }
        if (products.isEmpty()) {
            item {
                Text("No encontramos productos con esos filtros.", modifier = Modifier.padding(top = 24.dp))
            }
        }
        items(products, key = { it.id }) { product ->
            ProductCard(product, cart.containsKey(product.id)) {
                onProductSelected(product)
            }
        }
    }
}

@Composable
private fun ProductCard(product: Product, inCart: Boolean, onClick: () -> Unit) {
    ElevatedCard(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(
                modifier = Modifier.size(72.dp),
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.secondaryContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("${product.brand.first()}", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("${product.name} · ${product.brand}", style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text("${product.presentation} · ${product.species}", style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(6.dp))
                Text(formatPrice(product.price), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            }
            Column(horizontalAlignment = Alignment.End) {
                if (product.featured) AssistChip(onClick = {}, label = { Text("Oferta") })
                Spacer(Modifier.height(8.dp))
                Text(if (inCart) "En carrito" else "Ver", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
private fun CartScreen(cart: MutableMap<Int, CartItem>, padding: PaddingValues, onCheckout: () -> Unit) {
    if (cart.isEmpty()) {
        Column(
            modifier = Modifier.fillMaxSize().padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("◫", style = MaterialTheme.typography.displayMedium)
            Spacer(Modifier.height(8.dp))
            Text("Tu carrito está vacío")
        }
        return
    }

    val total = cart.values.sumOf { it.product.price * it.quantity }
    Column(modifier = Modifier.fillMaxSize().padding(padding)) {
        LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(cart.values.toList(), key = { it.product.id }) { item ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${item.product.name} · ${item.product.brand}", fontWeight = FontWeight.Bold)
                            Text(formatPrice(item.product.price), style = MaterialTheme.typography.bodyMedium)
                        }
                        OutlinedButton(onClick = {
                            if (item.quantity > 1) {
                                cart[item.product.id] = item.copy(quantity = item.quantity - 1)
                            } else {
                                cart.remove(item.product.id)
                            }
                        }, modifier = Modifier.size(40.dp), contentPadding = PaddingValues(0.dp)) { Text("−") }
                        Text("${item.quantity}", modifier = Modifier.padding(horizontal = 10.dp))
                        OutlinedButton(onClick = {
                            if (item.quantity < item.product.stock) {
                                cart[item.product.id] = item.copy(quantity = item.quantity + 1)
                            }
                        }, modifier = Modifier.size(40.dp), contentPadding = PaddingValues(0.dp)) { Text("+") }
                    }
                }
            }
        }
        Surface(tonalElevation = 3.dp) {
            Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Total", style = MaterialTheme.typography.labelLarge)
                    Text(formatPrice(total), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
                Button(onClick = onCheckout) { Text("Comprar") }
            }
        }
    }
}

private fun formatPrice(value: Double): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale.US)
    return formatter.format(value)
}
