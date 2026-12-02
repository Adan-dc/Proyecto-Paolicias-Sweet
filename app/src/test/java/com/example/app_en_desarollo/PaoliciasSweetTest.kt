package com.example.app_en_desarollo

import com.example.app_en_desarollo.model.ReservaModel
import com.example.app_en_desarollo.ui.viewmodel.filtrarProductos
import com.example.app_en_desarollo.ui.viewmodel.telefonoRegistroValido
import com.gabriel.paoliciasSweet.model.ProductosModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PaoliciasSweetTest {
    @Test
    fun reservaRedondeaAlSiguienteBloqueDeDiez() {
        assertEquals(90_000, ReservaModel(asistentes = "10").cotizacion)
        assertEquals(180_000, ReservaModel(asistentes = "11").cotizacion)
    }

    @Test
    fun catalogoFiltraPorSeccionYCategoriaSinDistinguirTildes() {
        val cafe = ProductosModel(nombre = "Latte", seccion = "Bebidas", tipo = "Cafés")
        val jugo = ProductosModel(nombre = "Naranja", seccion = "Bebidas", tipo = "Jugos")
        val pack = ProductosModel(nombre = "Pack café", seccion = "Packs", tipo = "Cafés")

        val resultado = filtrarProductos(listOf(jugo, pack, cafe), "Bebidas", "cafe")

        assertEquals(listOf(cafe), resultado)
    }

    @Test
    fun registroCompruebaPrefijoYLargoDelTelefono() {
        assertTrue(telefonoRegistroValido("+56 9 12345678"))
        assertFalse(telefonoRegistroValido("+54 9 12345678"))
        assertFalse(telefonoRegistroValido("+56 9 1234567"))
    }
}
