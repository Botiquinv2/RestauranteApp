package com.example.restauranteapp.modelo

import com.example.restauranteapp.modelo.ItemMesa

class CuentaMesa {

    private val _items = mutableListOf<ItemMesa>()
    var aceptaPropina: Boolean = true

    fun clearItems() {
        _items.clear()
    }

    fun agregarItem(itemMesa: ItemMesa) {
        _items.add(itemMesa)
    }

    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (item in _items) {
            total += item.calcularSubtotal()
        }
        return total
    }

    fun calcularPropina(): Int {
        return (calcularTotalSinPropina() * 0.10).toInt()
    }

    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}