package com.ute.helloword.curso

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class EjerciciosFundamentosTest {
    @Test
    fun factorialValidaCasosBaseYDiez() {
        assertEquals(1L, 0.factorial())
        assertEquals(3_628_800L, 10.factorial())
    }

    @Test
    fun validacionDeContrasenaDevuelveErroresPrecisos() {
        assertTrue(validarContrasena("Kotlin#2026").isEmpty())
        assertEquals(4, validarContrasena("abc").size)
    }

    @Test
    fun pilaDeshaceApilarYDesapilar() {
        val pila = Pila<Int>()
        pila.apilar(1)
        pila.apilar(2)
        assertEquals(2, pila.desapilar())
        assertTrue(pila.deshacerUltimo())
        assertEquals(listOf(1, 2), pila.elementos())
        assertTrue(pila.deshacerUltimo())
        assertEquals(listOf(1), pila.elementos())
        assertTrue(pila.deshacerUltimo())
        assertTrue(pila.elementos().isEmpty())
        assertFalse(pila.deshacerUltimo())
    }

    @Test
    fun asignaPrioridadYRespetaCapacidadDeTurno() {
        val pacientes = (1..25).map { PacienteTurno("Paciente $it", if (it == 25) "P1" else "P4") }
        val agenda = asignarTurnos(pacientes)
        assertEquals("Paciente 25", agenda.agendas.first().citas.first().paciente.nombre)
        assertEquals(1, agenda.espera.size)
        assertTrue(agenda.agendas.all { it.citas.size <= 8 })
    }

    @Test
    fun temperaturaValidaConversionesYLimiteAbsoluto() {
        val temperatura = TemperaturaAmbiente(0.0)
        assertEquals(32.0, temperatura.fahrenheit, 0.001)
        assertEquals(273.15, temperatura.kelvin, 0.001)
        try {
            temperatura.celsius = -273.16
            throw AssertionError("Se esperaba IllegalArgumentException")
        } catch (_: IllegalArgumentException) {
            assertEquals(0.0, temperatura.celsius, 0.001)
        }
    }

    @Test
    fun funcionesDeTextoYFizzBuzzCubrenEntradasVaciasYLimites() {
        assertEquals("[vacío]", procesarTexto("  "))
        assertEquals(20, procesarTexto("kotlin Compose y Android").length)
        assertEquals("FizzBuzz", fizzBuzz(15))
        assertEquals("7", fizzBuzz(7))
    }
}
