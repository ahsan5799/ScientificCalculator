package com.example.scientificcalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.*

class MainActivity : AppCompatActivity() {
    private lateinit var tvResult: TextView
    private lateinit var tvExpression: TextView
    private var currentInput = ""
    private var operator = ""
    private var firstOperand = 0.0
    private var isNewInput = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        tvResult = findViewById(R.id.tvResult)
        tvExpression = findViewById(R.id.tvExpression)
        mapOf(R.id.btn0 to "0", R.id.btn1 to "1", R.id.btn2 to "2", R.id.btn3 to "3",
              R.id.btn4 to "4", R.id.btn5 to "5", R.id.btn6 to "6", R.id.btn7 to "7",
              R.id.btn8 to "8", R.id.btn9 to "9", R.id.btnDot to "."
        ).forEach { (id, v) -> findViewById<Button>(id).setOnClickListener { appendInput(v) } }
        findViewById<Button>(R.id.btnPlus).setOnClickListener { setOperator("+") }
        findViewById<Button>(R.id.btnMinus).setOnClickListener { setOperator("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { setOperator("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { setOperator("÷") }
        findViewById<Button>(R.id.btnPow).setOnClickListener { setOperator("^") }
        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculate() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clear() }
        findViewById<Button>(R.id.btnNegate).setOnClickListener { negate() }
        findViewById<Button>(R.id.btnPercent).setOnClickListener { percent() }
        findViewById<Button>(R.id.btnSin).setOnClickListener { applyScientific("sin") }
        findViewById<Button>(R.id.btnCos).setOnClickListener { applyScientific("cos") }
        findViewById<Button>(R.id.btnTan).setOnClickListener { applyScientific("tan") }
        findViewById<Button>(R.id.btnLog).setOnClickListener { applyScientific("log") }
        findViewById<Button>(R.id.btnLn).setOnClickListener  { applyScientific("ln") }
        findViewById<Button>(R.id.btnSqrt).setOnClickListener { applyScientific("√") }
        findViewById<Button>(R.id.btnPi).setOnClickListener { insertPi() }
    }

    private fun appendInput(value: String) {
        if (isNewInput) { currentInput = ""; isNewInput = false }
        if (value == "." && currentInput.contains(".")) return
        currentInput += value
        tvResult.text = currentInput
    }
    private fun setOperator(op: String) {
        if (currentInput.isEmpty()) return
        firstOperand = currentInput.toDouble(); operator = op
        tvExpression.text = "${fmt(firstOperand)} $op"; isNewInput = true
    }
    private fun calculate() {
        if (operator.isEmpty() || currentInput.isEmpty()) return
        val b = currentInput.toDouble()
        val r = when (operator) {
            "+" -> firstOperand + b; "-" -> firstOperand - b
            "×" -> firstOperand * b; "÷" -> if (b != 0.0) firstOperand / b else Double.NaN
            "^" -> firstOperand.pow(b); else -> b
        }
        tvExpression.text = "${fmt(firstOperand)} $operator ${fmt(b)} ="
        tvResult.text = fmt(r); currentInput = r.toString(); operator = ""; isNewInput = true
    }
    private fun applyScientific(func: String) {
        val v = if (currentInput.isEmpty()) 0.0 else currentInput.toDouble()
        val r = when (func) {
            "sin" -> sin(Math.toRadians(v)); "cos" -> cos(Math.toRadians(v))
            "tan" -> tan(Math.toRadians(v)); "log" -> if (v > 0) log10(v) else Double.NaN
            "ln" -> if (v > 0) ln(v) else Double.NaN; "√" -> if (v >= 0) sqrt(v) else Double.NaN
            else -> v
        }
        tvExpression.text = "$func(${fmt(v)})"; tvResult.text = fmt(r)
        currentInput = r.toString(); isNewInput = true
    }
    private fun insertPi() { currentInput = Math.PI.toString(); tvResult.text = fmt(Math.PI) }
    private fun negate() { if (currentInput.isEmpty()) return; val v = currentInput.toDouble() * -1; currentInput = v.toString(); tvResult.text = fmt(v) }
    private fun percent() { if (currentInput.isEmpty()) return; val v = currentInput.toDouble() / 100; currentInput = v.toString(); tvResult.text = fmt(v) }
    private fun clear() { currentInput = ""; operator = ""; firstOperand = 0.0; isNewInput = false; tvResult.text = "0"; tvExpression.text = "" }
    private fun fmt(v: Double) = if (v == v.toLong().toDouble()) v.toLong().toString() else "%.6g".format(v)
}
