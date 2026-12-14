// MainActivity.kt
package com.ute.catalogo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.ute.catalogo.ui.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                // ◀ CAMBIA AQUÍ para probar cada paso:
                //Paso01_ViewModelScreen()
                //Paso02_UiStateScreen()
                //Paso03_NavigationScreenTaco()

                // ── _mp · Clínica Veterinaria Huellitas ──
                //Paso01_ViewModelScreen_mp()
                //Paso02_UiStateScreen_mp()
                Paso03_NavigationScreenTaco_mp()
            }
        }
    }
}
