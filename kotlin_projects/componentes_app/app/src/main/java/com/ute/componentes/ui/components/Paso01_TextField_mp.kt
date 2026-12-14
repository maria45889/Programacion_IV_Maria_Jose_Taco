package com.ute.componentes.ui.components

// ui/Paso01_TextField_mp.kt — Tema: Clínica Veterinaria
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Paso01_TextFieldScreen_mp() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Text(
            "Paso 1 · Registro de Tutor (Veterinaria)",
            style = MaterialTheme.typography.titleMedium
        )
        HorizontalDivider()

        DemoBusqueda_mp()
        HorizontalDivider()
        DemoFormularioTutor_mp()
    }
}

@Composable
private fun DemoBusqueda_mp() {
    var busqueda by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            "Buscar paciente o tutor",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )

        OutlinedTextField(
            value = busqueda,
            onValueChange = { busqueda = it },
            placeholder = { Text("Buscar tutor o mascota...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (busqueda.isNotEmpty()) {
                    IconButton(onClick = { busqueda = "" }) {
                        Icon(Icons.Default.Clear, contentDescription = "Limpiar búsqueda")
                    }
                }
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = if (busqueda.isBlank()) "Escribe el nombre de la mascota o dueño"
            else "Buscando ficha: \"$busqueda\"",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun DemoFormularioTutor_mp() {
    var nombre by remember { mutableStateOf("") }
    var mascota by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var clavePortal by remember { mutableStateOf("") }
    var verPass by remember { mutableStateOf(false) }

    val nombreValido = nombre.trim().length >= 2
    val mascotaValida = mascota.trim().length >= 2
    val emailValido = email.contains("@") && email.contains(".")
    val telefonoValido = telefono.length >= 7 && telefono.all { it.isDigit() || it == '+' || it == ' ' }
    val passValida = clavePortal.length >= 8

    val formularioValido = nombreValido && mascotaValida && emailValido && telefonoValido && passValida

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            "Formulario nuevo paciente veterinario",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del tutor") },
            leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
            isError = nombre.isNotEmpty() && !nombreValido,
            supportingText = {
                when {
                    nombre.isNotEmpty() && !nombreValido ->
                        Text("Mínimo 2 caracteres", color = MaterialTheme.colorScheme.error)
                    nombreValido ->
                        Text("✓ Tutor válido", color = MaterialTheme.colorScheme.primary)
                    else -> Text("Requerido")
                }
            },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = mascota,
            onValueChange = { mascota = it },
            label = { Text("Nombre y especie de mascota") },
            placeholder = { Text("Ej. Luna (Perro)") },
            leadingIcon = { Icon(Icons.Default.Pets, contentDescription = null) },
            isError = mascota.isNotEmpty() && !mascotaValida,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo electrónico") },
            placeholder = { Text("tutor@huellitas.vet") },
            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null) },
            isError = email.isNotEmpty() && !emailValido,
            supportingText = {
                if (email.isNotEmpty() && !emailValido)
                    Text("Formato inválido (requiere @ y dominio)", color = MaterialTheme.colorScheme.error)
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = telefono,
            onValueChange = { telefono = it },
            label = { Text("Teléfono de contacto") },
            placeholder = { Text("+593 99 999 9999") },
            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
            isError = telefono.isNotEmpty() && !telefonoValido,
            supportingText = {
                if (telefono.isNotEmpty() && !telefonoValido)
                    Text("Mínimo 7 dígitos", color = MaterialTheme.colorScheme.error)
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = ImeAction.Next),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = clavePortal,
            onValueChange = { clavePortal = it },
            label = { Text("Clave portal de historia clínica") },
            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
            trailingIcon = {
                IconButton(onClick = { verPass = !verPass }) {
                    Icon(
                        imageVector = if (verPass) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        contentDescription = if (verPass) "Ocultar clave" else "Mostrar clave"
                    )
                }
            },
            visualTransformation = if (verPass) VisualTransformation.None else PasswordVisualTransformation(),
            isError = clavePortal.isNotEmpty() && !passValida,
            supportingText = {
                Text(
                    text = "${clavePortal.length}/8 caracteres mínimos",
                    color = if (passValida) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password, imeAction = ImeAction.Done),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { },
            enabled = formularioValido,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (formularioValido) "Registrar paciente ✓" else "Completa todos los campos")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Paso01_Preview_mp() {
    MaterialTheme { Paso01_TextFieldScreen_mp() }
}
