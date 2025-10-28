package com.example.calculator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import net.objecthunter.exp4j.ExpressionBuilder


class MainActivity : ComponentActivity() {


    private lateinit var etExpression: EditText
    private lateinit var resultTv: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fragment_blank)

        etExpression = findViewById(R.id.et_expression)
        resultTv = findViewById(R.id.result_tv)

        // Number buttons
        val numberButtons = listOf(
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3,
            R.id.btn_4, R.id.btn_5, R.id.btn_6,
            R.id.btn_7, R.id.btn_8, R.id.btn_9, R.id.btn_dot
        )

        numberButtons.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                etExpression.append((it as Button).text)
            }
        }

        // Operator buttons
        val operators = listOf(R.id.btn_add, R.id.btn_sub, R.id.btn_mul, R.id.btn_div)
        operators.forEach { id ->
            findViewById<Button>(id).setOnClickListener {
                etExpression.append((it as Button).text)
            }
        }

        // Clear button
        findViewById<Button>(R.id.btn_clear).setOnClickListener {
            etExpression.setText("")
            resultTv.text = "Result"
        }

        // Delete button (remove last char)
        findViewById<Button>(R.id.btn_del).setOnClickListener {
            val current = etExpression.text.toString()
            if (current.isNotEmpty()) {
                etExpression.setText(current.dropLast(1))
                etExpression.setSelection(etExpression.text.length)
            }
        }

        // Equal button
        findViewById<Button>(R.id.btn_equal).setOnClickListener {
            try {
                val expression = etExpression.text.toString()
                val result = ExpressionBuilder(expression).build().evaluate()
                resultTv.text = result.toString()
            } catch (e: Exception) {
                resultTv.text = "Error"
            }
        }
    }
}
