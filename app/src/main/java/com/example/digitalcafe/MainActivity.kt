package com.example.digitalcafe

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    private lateinit var etemail: EditText
    private lateinit var etpassword: EditText
    private lateinit var btnvalidate: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        etemail=findViewById<EditText>(R.id.etemail)
        etpassword=findViewById<EditText>(R.id.etpassword)
        btnvalidate=findViewById<Button>(R.id.btnvalidate)

        btnvalidate.setOnClickListener { event ->
            val email = etemail.text.toString()
            val password = etpassword.text.toString()
            if (email.isNotEmpty() && password.isNotEmpty()) {
                if (IsValidPassword(password) && email.endsWith("@rajalakshmi.edu.in")) {
                    etpassword.error = null
                    Toast.makeText(this, "Password is valid And Correct Email Address", Toast.LENGTH_SHORT).show()
                    println("Password is valid")


                }
                else {
                    Toast.makeText(this,"Enter Proper email Address",Toast.LENGTH_LONG).show()
                    Toast.makeText(this,"A valid Password must contain atleast 1 uppercase letter , numeric values and must have 12 characters",Toast.LENGTH_SHORT).show()

                    println("A valid Password must have atleast 1 uppercase letter, numeric values and must be od 12 characters.")
                }


            } else {
                println("The text fields must not be empty.")
            }


        }

    }
    private fun IsValidPassword(password:String):Boolean{
        val passwordRegex=Regex("^(?=.*[a-zA-Z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{12,}$")
        return passwordRegex.matches(password)


    }
}