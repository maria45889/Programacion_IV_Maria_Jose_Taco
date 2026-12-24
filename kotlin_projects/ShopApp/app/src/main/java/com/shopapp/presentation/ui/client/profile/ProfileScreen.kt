package com.shopapp.presentation.ui.client.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.shopapp.presentation.viewmodel.AuthViewModel
import com.shopapp.presentation.viewmodel.ProfileViewModel
import com.shopapp.theme.*

@Composable
fun ProfileScreen(
    authViewModel:      AuthViewModel,
    onLogout:           () -> Unit,
    onSendNotification: () -> Unit = {},
    profileViewModel:   ProfileViewModel = hiltViewModel(),
) {
    val user by authViewModel.currentUser.collectAsState()
    val profileState by profileViewModel.state.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        profileViewModel.snackbar.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    Scaffold(
        snackbarHost   = { SnackbarHost(snackbarHostState) },
        containerColor = Background,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Background)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
        ) {
            Column(
                modifier            = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                AvatarSection(
                    avatarUrl       = profileState.avatarUrl ?: user?.email,
                    username        = user?.username ?: "María José Taco",
                    isUploading     = profileState.isUploading,
                    onImageSelected = { uri -> profileViewModel.uploadAvatar(uri) },
                )

                Spacer(Modifier.height(16.dp))

                Text(
                    text       = user?.username ?: "María José Taco",
                    style      = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color      = TextPrimary,
                )
                Text(
                    text  = user?.email ?: "mjtaco@estudiante.edu",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                )
                Spacer(Modifier.height(8.dp))
                Surface(
                    color  = Accent.copy(alpha = 0.12f),
                    shape  = MaterialTheme.shapes.extraSmall,
                ) {
                    Text(
                        text       = "Estudiante: María José Taco",
                        color      = Accent,
                        fontSize   = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier   = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                        letterSpacing = 0.5.sp,
                    )
                }
            }

            Surface(
                color    = Surface,
                shape    = MaterialTheme.shapes.large,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text          = "Información de la cuenta",
                        style         = MaterialTheme.typography.labelSmall,
                        color         = TextSecondary,
                        letterSpacing = 0.8.sp,
                        modifier      = Modifier.padding(bottom = 12.dp),
                    )

                    listOf(
                        "Estudiante"    to "María José Taco",
                        "ID de usuario" to (user?.id?.toString() ?: "—"),
                        "Usuario"       to (user?.username ?: "—"),
                        "Email"         to (user?.email ?: "—"),
                        "Rol"           to (if (user?.isStaff == true) "Administrador" else "Cliente"),
                    ).forEachIndexed { i, (label, value) ->
                        Row(
                            modifier              = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text  = label,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary,
                            )
                            Text(
                                text       = value,
                                style      = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color      = TextPrimary,
                            )
                        }
                        if (i < 4) HorizontalDivider(color = BorderLight, thickness = 0.5.dp)
                    }
                }
            }

            if (user?.isStaff == true) {
                Spacer(Modifier.height(16.dp))
                Surface(
                    color    = Surface,
                    shape    = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    ListItem(
                        headlineContent   = { Text("Enviar notificación", fontWeight = FontWeight.Medium) },
                        supportingContent = { Text("Envía un correo a uno o todos los usuarios") },
                        leadingContent    = { Icon(Icons.Default.Send, contentDescription = null, tint = Accent) },
                        trailingContent   = { Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null) },
                        modifier          = Modifier.clickable(onClick = onSendNotification),
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            var showConfirm by remember { mutableStateOf(false) }

            OutlinedButton(
                onClick  = { showConfirm = true },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                colors   = ButtonDefaults.outlinedButtonColors(contentColor = Error),
                border   = ButtonDefaults.outlinedButtonBorder.copy(
                    brush = androidx.compose.ui.graphics.SolidColor(Error.copy(alpha = 0.5f)),
                ),
                shape    = MaterialTheme.shapes.medium,
            ) {
                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(8.dp))
                Text("Cerrar sesión", fontWeight = FontWeight.SemiBold)
            }

            if (showConfirm) {
                AlertDialog(
                    onDismissRequest = { showConfirm = false },
                    title            = { Text("¿Cerrar sesión?", color = TextPrimary) },
                    text             = { Text("Tu sesión se cerrará en este dispositivo.", color = TextSecondary) },
                    confirmButton    = {
                        TextButton(onClick = {
                            showConfirm = false
                            authViewModel.logout()
                            onLogout()
                        }) {
                            Text("Cerrar sesión", color = Error, fontWeight = FontWeight.Bold)
                        }
                    },
                    dismissButton    = {
                        TextButton(onClick = { showConfirm = false }) {
                            Text("Cancelar", color = TextSecondary)
                        }
                    },
                    containerColor   = Surface,
                    shape            = MaterialTheme.shapes.large,
                )
            }
        }
    }
}
