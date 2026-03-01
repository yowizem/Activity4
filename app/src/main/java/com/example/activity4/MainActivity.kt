package com.example.activity4

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val formData = FormData()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        showPage1()
    }

    private fun showPage1() {
        setContentView(R.layout.activity_main)
        applyInsets()

        val firstName = findViewById<EditText>(R.id.input_first_name)
        val lastName = findViewById<EditText>(R.id.input_last_name)
        val middleName = findViewById<EditText>(R.id.input_middle_name)
        val dob = findViewById<EditText>(R.id.input_dob)

        firstName.setText(formData.firstName)
        lastName.setText(formData.lastName)
        middleName.setText(formData.middleName)
        dob.setText(formData.dob)

        findViewById<Button>(R.id.button_next_page1).setOnClickListener {
            formData.firstName = firstName.text.toString().trim()
            formData.lastName = lastName.text.toString().trim()
            formData.middleName = middleName.text.toString().trim()
            formData.dob = dob.text.toString().trim()
            showPage2()
        }
    }

    private fun showPage2() {
        setContentView(R.layout.form_page_2)
        applyInsets()

        val company = findViewById<EditText>(R.id.input_company)
        val jobTitle = findViewById<EditText>(R.id.input_job_title)
        val workEmail = findViewById<EditText>(R.id.input_work_email)
        val experience = findViewById<EditText>(R.id.input_experience)

        company.setText(formData.company)
        jobTitle.setText(formData.jobTitle)
        workEmail.setText(formData.workEmail)
        experience.setText(formData.yearsExperience)

        findViewById<Button>(R.id.button_next_page2).setOnClickListener {
            formData.company = company.text.toString().trim()
            formData.jobTitle = jobTitle.text.toString().trim()
            formData.workEmail = workEmail.text.toString().trim()
            formData.yearsExperience = experience.text.toString().trim()
            showPage3()
        }
    }

    private fun showPage3() {
        setContentView(R.layout.form_page_3)
        applyInsets()

        val emergencyName = findViewById<EditText>(R.id.input_emergency_name)
        val emergencyRelation = findViewById<EditText>(R.id.input_emergency_relation)
        val emergencyPhone = findViewById<EditText>(R.id.input_emergency_phone)
        val emergencyNote = findViewById<EditText>(R.id.input_emergency_note)

        emergencyName.setText(formData.emergencyName)
        emergencyRelation.setText(formData.emergencyRelation)
        emergencyPhone.setText(formData.emergencyPhone)
        emergencyNote.setText(formData.emergencyNote)

        findViewById<Button>(R.id.button_next_page3).setOnClickListener {
            formData.emergencyName = emergencyName.text.toString().trim()
            formData.emergencyRelation = emergencyRelation.text.toString().trim()
            formData.emergencyPhone = emergencyPhone.text.toString().trim()
            formData.emergencyNote = emergencyNote.text.toString().trim()
            showSummary()
        }
    }

    private fun showSummary() {
        setContentView(R.layout.form_summary)
        applyInsets()

        val name = listOf(
            formData.firstName,
            formData.middleName,
            formData.lastName
        ).filter { it.isNotBlank() }.joinToString(" ")

        val companyLine = listOf(
            formData.company,
            formData.jobTitle
        ).filter { it.isNotBlank() }.joinToString(" - ")

        val emergencyLine = listOf(
            formData.emergencyName,
            formData.emergencyRelation,
            formData.emergencyPhone
        ).filter { it.isNotBlank() }.joinToString(" | ")

        findViewById<TextView>(R.id.summary_name).text = "Name: $name"
        findViewById<TextView>(R.id.summary_dob).text = "Date of birth: ${formData.dob}"
        findViewById<TextView>(R.id.summary_email).text = "Work email: ${formData.workEmail}"
        findViewById<TextView>(R.id.summary_phone).text = "Company / Title: $companyLine"
        val emergencyText = if (formData.emergencyNote.isNotBlank()) {
            "$emergencyLine (${formData.emergencyNote})"
        } else {
            emergencyLine
        }
        findViewById<TextView>(R.id.summary_address).text = "Emergency contact: $emergencyText"

        findViewById<Button>(R.id.button_submit).setOnClickListener {
            Toast.makeText(this, "Form submitted!", Toast.LENGTH_SHORT).show()
            showPage1()
        }
    }

    private fun applyInsets() {
        val root = findViewById<View?>(R.id.main) ?: return
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private data class FormData(
        var firstName: String = "",
        var lastName: String = "",
        var middleName: String = "",
        var dob: String = "",
        var company: String = "",
        var jobTitle: String = "",
        var workEmail: String = "",
        var yearsExperience: String = "",
        var emergencyName: String = "",
        var emergencyRelation: String = "",
        var emergencyPhone: String = "",
        var emergencyNote: String = ""
    )
}
