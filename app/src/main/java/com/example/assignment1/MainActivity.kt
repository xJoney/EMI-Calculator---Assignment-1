package com.example.assignment1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import kotlin.math.pow
import kotlin.math.round


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets


            val loanInput = findViewById<EditText>(R.id.LoanAmount)
            val interestInput = findViewById<EditText>(R.id.Interest)
            val tenureInput = findViewById<EditText>(R.id.Tenure)
            val submitBtn = findViewById<Button>(R.id.Calculate)
            val Output = findViewById<TextView>(R.id.Output)

            //submit button (btn checks value before calculating)
            submitBtn.setOnClickListener {
                val loan = loanInput.text.toString().toDoubleOrNull()
                val interest = interestInput.text.toString().toDoubleOrNull()
                val tenure = tenureInput.text.toString().toDoubleOrNull()
                if(loan!=null && interest!=null && tenure!=null){
                    // calculates emi by finding monthlyInterest first and then plugging values into emi equation
                    val monthlyInterest = interest/12/100
                    val tenureMonths = tenure * 12
                    val emi = (loan * monthlyInterest * (1 + monthlyInterest).pow(tenureMonths.toDouble())) / ((1 + monthlyInterest).pow(tenureMonths.toDouble()) -1)
                    val emiRounded = "%.2f".format(emi)
                    val inputText = emiRounded.toString()
                    Output.text = "Equated Monthly Installments(EMI): $$inputText"
                }
                else{
                    if(loan==null){
                        Toast.makeText(this,"Missing entry for Loan",Toast.LENGTH_SHORT).show()
                    }
                    if(interest==null){
                        Toast.makeText(this,"Missing entry for Interest",Toast.LENGTH_SHORT).show()
                    }
                    if(tenure==null){
                        Toast.makeText(this,"Missing entry for Tenure",Toast.LENGTH_SHORT).show()
                    }
                }
            }
            insets
            val budgetBalance = findViewById<Button>(R.id.BudgetBalance)
            budgetBalance.setOnClickListener {
                startActivity(Intent(this, BudgetBalance::class.java))
            }
            insets

        }
    }
}