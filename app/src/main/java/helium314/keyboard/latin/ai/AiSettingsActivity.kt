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
import kotlin.concurrent.thread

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
        val result = TextView(this).apply { setTextIsSelectable(true) }
        val test = Button(this).apply {
            text = "Testar conexão"
            setOnClickListener {
                val testKey = key.text.toString().trim()
                val testModel = model.text.toString().trim().ifEmpty { AiStore.DEFAULT_MODEL }
                if (testKey.isEmpty()) {
                    result.text = "Cole a chave primeiro."
                    return@setOnClickListener
                }
                result.text = "Testando…"
                thread {
                    val answer = runCatching { AiCorrector.requestText(testKey, testModel, "eu vai amanha na cidade") }
                    runOnUiThread {
                        result.text = answer.fold(
                            onSuccess = { "Funcionou. Resposta: $it" },
                            onFailure = { "Erro: ${it.javaClass.simpleName}: ${it.message}" }
                        )
                    }
                }
            }
        }
        layout.addView(label("Chave de API do Gemini"))
        layout.addView(key)
        layout.addView(label("Modelo"))
        layout.addView(model)
        layout.addView(save)
        layout.addView(test)
        layout.addView(result)
        layout.addView(label("O texto é enviado ao Google somente quando você toca no botão de correção."))
        setContentView(ScrollView(this).apply { addView(layout) })
    }
}
