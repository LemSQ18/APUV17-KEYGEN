package com.autopots.v17keygen

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    companion object {
        private const val SECRET_SALT = "LEMON_APU_V17_2026"
        private const val MODULUS = 4294967295L
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val hwidInput = findViewById<EditText>(R.id.editClientHwid)
        val pasteButton = findViewById<Button>(R.id.btnPasteHwid)
        val generateButton = findViewById<Button>(R.id.btnGenerateKey)
        val keyOutput = findViewById<EditText>(R.id.editGenKey)
        val copyButton = findViewById<Button>(R.id.btnCopyKey)

        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager

        fun runGenerate() {
            val clientHwid = hwidInput.text.toString()

            if (clientHwid.isEmpty()) {
                AlertDialog.Builder(this)
                    .setTitle("Input Error")
                    .setMessage("Please paste a valid HWID!")
                    .setPositiveButton("OK", null)
                    .show()
                return
            }

            val formattedKey = generateLicenseKey(clientHwid)
            keyOutput.setText(formattedKey)
            copyButton.isEnabled = true

            clipboard.setPrimaryClip(ClipData.newPlainText("License Key", formattedKey))

            AlertDialog.Builder(this)
                .setTitle("Key Generated")
                .setMessage("License Key generated and copied to clipboard!\n\nKey: $formattedKey")
                .setPositiveButton("OK", null)
                .show()
        }

        pasteButton.setOnClickListener {
            val clipData = clipboard.primaryClip
            if (clipData != null && clipData.itemCount > 0) {
                val pasted = clipData.getItemAt(0).coerceToText(this).toString()
                // Match single-line Windows Edit control by stripping CR/LF
                val cleaned = pasted.replace(Regex("[\r\n]+"), "")
                hwidInput.setText(cleaned)
                hwidInput.setSelection(cleaned.length)
                Toast.makeText(this, "Pasted from clipboard", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Clipboard is empty", Toast.LENGTH_SHORT).show()
            }
        }

        generateButton.setOnClickListener { runGenerate() }

        hwidInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                runGenerate()
                true
            } else {
                false
            }
        }

        copyButton.setOnClickListener {
            val key = keyOutput.text.toString()
            if (key.isNotEmpty()) {
                clipboard.setPrimaryClip(ClipData.newPlainText("License Key", key))
                Toast.makeText(this, "License key copied", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun generateLicenseKey(clientHwid: String): String {
        // Exact match to AHK Trim(ClientHWID): strips leading/trailing spaces and tabs
        val cleanHwid = clientHwid.trim { it == ' ' || it == '\t' }
        val combined = cleanHwid + SECRET_SALT

        var hashVal = 0L
        var index = 0
        while (index < combined.length) {
            val codePoint = combined.codePointAt(index)
            hashVal = (hashVal * 31L + codePoint.toLong()) % MODULUS
            index += Character.charCount(codePoint)
        }

        val rawHex = String.format(Locale.US, "%08X", hashVal)
        return "APU17-" + rawHex.substring(0, 4) + "-" + rawHex.substring(4, 8)
    }
}
