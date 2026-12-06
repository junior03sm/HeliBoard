// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.latin.ai

import android.content.Context
import java.io.File

/** Chave e modelo ficam em noBackupFilesDir: não entram no backup do Android nem no do teclado. */
object AiStore {
    const val DEFAULT_MODEL = "gemini-flash-lite-latest"

    private fun keyFile(context: Context) = File(context.noBackupFilesDir, "ai_key")
    private fun modelFile(context: Context) = File(context.noBackupFilesDir, "ai_model")

    private fun read(file: File) = if (file.exists()) file.readText().trim() else ""

    fun apiKey(context: Context) = read(keyFile(context))

    fun model(context: Context) = read(modelFile(context)).ifEmpty { DEFAULT_MODEL }

    fun save(context: Context, key: String, model: String) {
        keyFile(context).writeText(key.trim())
        modelFile(context).writeText(model.trim())
    }
}
