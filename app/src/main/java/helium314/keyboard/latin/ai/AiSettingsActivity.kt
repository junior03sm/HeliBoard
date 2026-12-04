// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.latin.ai

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class AiSettingsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_SECURE) // sem prints da chave

        val padding = (24 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(padding, padding * 3, padding, padding)
        }
        fun label(value: String) = TextView(this).apply { text = value }
        val key = EditText(this).apply {
            hint = "Cole a chave aqui"
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            setText(AiStore.apiKey(this@AiSettingsActivity))
        }
        val model = EditText(this).apply {
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
            setText(AiStore.model(this@AiSettingsActivity))
        }
        val save = Button(this).apply {
            text = "Salvar"
            setOnClickListener {
                AiStore.save(this@AiSettingsActivity, key.text.toString(), model.text.toString())
                Toast.makeText(this@AiSettingsActivity, "Salvo", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
        layout.addView(label("Chave de API do Gemini"))
        layout.addView(key)
        layout.addView(label("Modelo"))
        layout.addView(model)
        layout.addView(save)
        layout.addView(label("O texto é enviado ao Google somente quando você toca no botão de correção."))
        setContentView(ScrollView(this).apply { addView(layout) })
    }
}
