package com.ute.catalogo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ute.catalogo.ui.*
import com.ute.catalogo.ui.theme.CatalogoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CatalogoTheme {
                // ── _mp · Clínica Veterinaria Huellitas ──
                //Paso01_ViewModelScreen_mp()
                //Paso02_UiStateScreen_mp()
                Paso03_NavigationScreenTaco_mp()
            }
        }
    }
}
