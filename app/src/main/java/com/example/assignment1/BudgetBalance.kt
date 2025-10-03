package com.example.assignment1
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow


class BudgetBalance : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_budget_balance)
        val incomeInput = findViewById<EditText>(R.id.IncomeAmount)
        val EMIInput = findViewById<EditText>(R.id.EMIAmount)
        val expensesInput = findViewById<EditText>(R.id.ExpensesAmount)
        val calculate = findViewById<Button>(R.id.Calculate)
        val Output = findViewById<TextView>(R.id.Output)


        calculate.setOnClickListener {
            val income = incomeInput.text.toString().toDoubleOrNull()
            val expenses = expensesInput.text.toString().toDoubleOrNull()
            val emi = EMIInput.text.toString().toDoubleOrNull()
            if(income!=null && expenses!=null && emi!=null){
                val budget = income - expenses - emi
                val budgetRounded = "%.2f".format(budget)
                val inputText = budgetRounded.toString()
                Output.text = "Budget Balance: $$inputText"
            }
            else{
                Toast.makeText(this,"One or more entries missing",Toast.LENGTH_SHORT).show()
            }
        }

        val back = findViewById<Button>(R.id.Back)
        back.setOnClickListener {
            finish()
        }


    }
}