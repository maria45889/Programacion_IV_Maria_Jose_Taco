package com.ute.componentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.ute.componentes.ui.components.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                // ◀ CAMBIA AQUÍ para probar cada paso:
                //EjercicioBasicoTextField()
                //EjercicioTrapecio()
                //EjercicioCalcularDescuento()
                //CalculadoraCompra()
                //EjercicioBasicoTextFieldConteo()
                //EjercicioBasicoTextFieldConteoBoton()
                //ConteoConBoton()
                //EjercicioBasicoLazyColumn()
                //EjercicioBasicoScaffold()
                //Paso01_TextFieldScreen()
                //Paso02_CardScreen()
                //Paso03_LazyColumnScreen()
                //Paso04_ScaffoldScreen()
                //Paso05_NavBarScreen()
                //Paso06_DialogosScreen()

                // ── _mp · Clínica Veterinaria Huellitas ──
                //EjercicioBasicoTextField_mp()
                //EjercicioTrapecio_mp()
                //CalculadoraCompra_mp()
                //EjercicioBasicoTextFieldConteo_mp()
                //ConteoConBoton_mp()
                //EjercicioBasicoLazyColumn_mp()
                //EjercicioBasicoScaffold_mp()
                //Paso01_TextFieldScreen_mp()
                //Paso02_CardScreen_mp()
                //Paso03_LazyColumnScreen_mp()
                //Paso04_ScaffoldScreen_mp()
                //Paso05_NavBarScreen_mp()
                Paso06_DialogosScreen_mp()
            }
        }
    }
}
