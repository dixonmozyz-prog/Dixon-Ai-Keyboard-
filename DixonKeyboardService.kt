package com.dixon.aikeyboard

import android.graphics.Color
import android.graphics.Typeface
import android.inputmethodservice.InputMethodService
import android.view.Gravity
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.TextView

class DixonKeyboardService : InputMethodService() {

    private var isCaps = false
    private var isSymbols = false
    private val keyButtons = mutableListOf<Button>()

    private val letterRows = listOf(
        listOf("q","w","e","r","t","y","u","i","o","p"),
        listOf("a","s","d","f","g","h","j","k","l"),
        listOf("z","x","c","v","b","n","m")
    )

    private val symbolRows = listOf(
        listOf("1","2","3","4","5","6","7","8","9","0"),
        listOf("@","#","$","%","&","-","+","(",")"),
        listOf("*","\"","'",":",";","!","?")
    )

    private lateinit var rootContainer: LinearLayout
    private lateinit var keysContainer: LinearLayout

    override fun onCreateInputView(): View {
        val density = resources.displayMetrics.density
        fun dp(v: Int): Int = (v * density).toInt()

        rootContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#0B1221"))
            setPadding(dp(4), dp(6), dp(4), dp(8))
        }

        // Top Tone Toolbar
        val scroll = HorizontalScrollView(this).apply {
            isHorizontalScrollBarEnabled = false
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = dp(6) }
        }

        val toneBar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(2), dp(2), dp(2), dp(2))
        }

        val tones = listOf(
            "Pro" to ToneRewriter.Tone.PROFESSIONAL,
            "Casual" to ToneRewriter.Tone.CASUAL,
            "Confident" to ToneRewriter.Tone.CONFIDENT,
            "Friendly" to ToneRewriter.Tone.FRIENDLY,
            "Funny" to ToneRewriter.Tone.FUNNY,
            "Savage" to ToneRewriter.Tone.SAVAGE,
            "SMS" to ToneRewriter.Tone.SMS,
            "Rephrase" to ToneRewriter.Tone.REPHRASE
        )

        val brandLabel = TextView(this).apply {
            text = "DIXON"
            setTextColor(Color.parseColor("#FFD700"))
            textSize = 11f
            typeface = Typeface.DEFAULT_BOLD
            setPadding(dp(6), dp(4), dp(8), dp(4))
        }
        toneBar.addView(brandLabel)

        for ((label, tone) in tones) {
            val chip = Button(this).apply {
                text = label
                isAllCaps = false
                textSize = 12f
                setTextColor(Color.parseColor("#F1F5F9"))
                setBackgroundResource(R.drawable.tone_chip_bg)
                minHeight = 0
                minimumHeight = 0
                minWidth = 0
                minimumWidth = 0
                setPadding(dp(12), dp(6), dp(12), dp(6))
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    dp(32)
                ).apply { rightMargin = dp(6) }
                setOnClickListener { applyTone(tone) }
            }
            toneBar.addView(chip)
        }

        scroll.addView(toneBar)
        rootContainer.addView(scroll)

        keysContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        rootContainer.addView(keysContainer)

        buildKeys()
        return rootContainer
    }

    private fun applyTone(tone: ToneRewriter.Tone) {
        val ic = currentInputConnection ?: return
        val before = ic.getTextBeforeCursor(500, 0)?.toString() ?: ""
        val after = ic.getTextAfterCursor(200, 0)?.toString() ?: ""
        val full = before + after
        if (full.isBlank()) return

        val rewritten = ToneRewriter.rewrite(full, tone)
        ic.deleteSurroundingText(before.length, after.length)
        ic.commitText(rewritten, 1)
    }

    private fun buildKeys() {
        keysContainer.removeAllViews()
        keyButtons.clear()

        val density = resources.displayMetrics.density
        fun dp(v: Int): Int = (v * density).toInt()
        val rows = if (isSymbols) symbolRows else letterRows

        for (rowIndex in rows.indices) {
            val rowLayout = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    dp(46)
                ).apply { bottomMargin = dp(5) }
            }

            if (rowIndex == 2) {
                val shiftBtn = makeSpecialKey(if (isCaps) "⬆" else "⇧", 1.5f) {
                    if (!isSymbols) {
                        isCaps = !isCaps
                        buildKeys()
                    }
                }
                rowLayout.addView(shiftBtn)
            }

            for (ch in rows[rowIndex]) {
                val label = if (!isSymbols && isCaps) ch.uppercase() else ch
                val key = Button(this).apply {
                    text = label
                    isAllCaps = false
                    textSize = 18f
                    setTextColor(Color.parseColor("#F1F5F9"))
                    setBackgroundResource(R.drawable.key_bg)
                    minHeight = 0
                    minimumHeight = 0
                    minWidth = 0
                    minimumWidth = 0
                    setPadding(0, 0, 0, 0)
                    layoutParams = LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.MATCH_PARENT, 1f
                    ).apply {
                        leftMargin = dp(2)
                        rightMargin = dp(2)
                    }
                    setOnClickListener {
                        currentInputConnection?.commitText(label, 1)
                        if (isCaps && !isSymbols) {
                            isCaps = false
                            buildKeys()
                        }
                    }
                }
                keyButtons.add(key)
                rowLayout.addView(key)
            }

            if (rowIndex == 2) {
                val delBtn = makeSpecialKey("⌫", 1.5f) {
                    currentInputConnection?.deleteSurroundingText(1, 0)
                }
                rowLayout.addView(delBtn)
            }

            keysContainer.addView(rowLayout)
        }

        // Bottom row: ?123 | Switch | Space | . | Enter
        val bottomRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                dp(46)
            )
        }

        bottomRow.addView(makeSpecialKey(if (isSymbols) "ABC" else "?123", 1.4f) {
            isSymbols = !isSymbols
            buildKeys()
        })

        bottomRow.addView(makeSpecialKey("🌐", 1.0f) {
            val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showInputMethodPicker()
        })

        bottomRow.addView(makeSpecialKey("Dixon AI", 4.2f) {
            currentInputConnection?.commitText(" ", 1)
        })

        bottomRow.addView(makeSpecialKey(".", 1.0f) {
            currentInputConnection?.commitText(".", 1)
        })

        bottomRow.addView(makeSpecialKey("↵", 1.5f) {
            currentInputConnection?.commitText("\n", 1)
        })

        keysContainer.addView(bottomRow)
    }

    private fun makeSpecialKey(label: String, weight: Float, onClick: () -> Unit): Button {
        val density = resources.displayMetrics.density
        fun dp(v: Int): Int = (v * density).toInt()
        return Button(this).apply {
            text = label
            isAllCaps = false
            textSize = 14f
            setTextColor(Color.parseColor("#FFD700"))
            setBackgroundResource(R.drawable.key_special_bg)
            minHeight = 0
            minimumHeight = 0
            minWidth = 0
            minimumWidth = 0
            setPadding(0, 0, 0, 0)
            layoutParams = LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.MATCH_PARENT, weight
            ).apply {
                leftMargin = dp(2)
                rightMargin = dp(2)
            }
            setOnClickListener { onClick() }
        }
    }
}
