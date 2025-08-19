package com.example.restauranteapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restauranteapp.modelo.CuentaMesa
import com.example.restauranteapp.modelo.ItemMesa
import com.example.restauranteapp.modelo.ItemMenu
import java.text.NumberFormat

class MainActivity : AppCompatActivity() {

    // Declara tus vistas aquí
    private lateinit var etCantidadPastelChoclo: EditText
    private lateinit var tvSubtotalPastelChoclo: TextView
    private lateinit var etCantidadCazuela: EditText
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvTotalComida: TextView
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvTotalFinal: TextView
    private lateinit var switchPropina: Switch

    // Declara las clases modelo
    private lateinit var cuentaMesa: CuentaMesa
    private lateinit var pastelDeChoclo: ItemMenu
    private lateinit var cazuela: ItemMenu

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializa las vistas de la interfaz
        etCantidadPastelChoclo = findViewById(R.id.et_cantidad_pastel)
        tvSubtotalPastelChoclo = findViewById(R.id.tv_subtotal_pastel)
        etCantidadCazuela = findViewById(R.id.et_cantidad_cazuela)
        tvSubtotalCazuela = findViewById(R.id.tv_subtotal_cazuela)
        tvTotalComida = findViewById(R.id.tv_total_comida)
        tvMontoPropina = findViewById(R.id.tv_monto_propina)
        tvTotalFinal = findViewById(R.id.tv_total_final)
        switchPropina = findViewById(R.id.switch_propina)

        // Inicializa las clases modelo con los valores del menú
        pastelDeChoclo = ItemMenu("Pastel de Choclo", 12000)
        cazuela = ItemMenu("Cazuela", 10000)

        // Inicializa la única instancia de CuentaMesa
        cuentaMesa = CuentaMesa()

        // Configura los listeners para los eventos
        setupListeners()

        // Llama a la función de actualización inicial
        updateTotals()
    }

    private fun setupListeners()
    {
        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                updateTotals()
            }
        }
        etCantidadPastelChoclo.addTextChangedListener(textWatcher)
        etCantidadCazuela.addTextChangedListener(textWatcher)

        // Listener para el Switch de propina
        switchPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            updateTotals()
        }
    }

    private fun updateTotals()
    {
        val cantidadPastel = etCantidadPastelChoclo.text.toString().toIntOrNull() ?: 0
        val cantidadCazuela = etCantidadCazuela.text.toString().toIntOrNull() ?: 0


        cuentaMesa.clearItems()


        if (cantidadPastel > 0) {
            val itemPastel = ItemMesa(pastelDeChoclo, cantidadPastel)
            cuentaMesa.agregarItem(itemPastel)
            tvSubtotalPastelChoclo.text = formatCurrency(itemPastel.calcularSubtotal())
        } else {
            tvSubtotalPastelChoclo.text = formatCurrency(0)
        }

        if (cantidadCazuela > 0) {
            val itemCazuela = ItemMesa(cazuela, cantidadCazuela)
            cuentaMesa.agregarItem(itemCazuela)
            tvSubtotalCazuela.text = formatCurrency(itemCazuela.calcularSubtotal())
        } else {
            tvSubtotalCazuela.text = formatCurrency(0)
        }


        val totalComida = cuentaMesa.calcularTotalSinPropina()
        tvTotalComida.text = formatCurrency(totalComida)

        val montoPropina = if (cuentaMesa.aceptaPropina) cuentaMesa.calcularPropina() else 0
        tvMontoPropina.text = formatCurrency(montoPropina)

        val totalFinal = totalComida + montoPropina
        tvTotalFinal.text = formatCurrency(totalFinal)
    }

    private fun formatCurrency(amount: Int): String {
        val format = NumberFormat.getCurrencyInstance(
            java.util.Locale("es", "CL")
        )
        return format.format(amount)
    }
}