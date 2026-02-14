package com.example.cams

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import com.example.cams.R

class CreateNoticeActivity : AppCompatActivity() {

    private lateinit var spinnerType: Spinner
    private lateinit var etTitle: EditText
    private lateinit var etDescription: EditText
    private lateinit var etLink: EditText

    private lateinit var cbCS: CheckBox
    private lateinit var cbEC: CheckBox
    private lateinit var cbME: CheckBox
    private lateinit var cbCE: CheckBox

    private lateinit var cbFY: CheckBox
    private lateinit var cbSY: CheckBox
    private lateinit var cbTY: CheckBox

    private lateinit var cbEvent: CheckBox
    private lateinit var rbYes: RadioButton
    private lateinit var rbNo: RadioButton
    private lateinit var btnPublish: Button

    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_notice)

        spinnerType = findViewById(R.id.spinnerNoticeType)
        etTitle = findViewById(R.id.etTitle)
        etDescription = findViewById(R.id.etDescription)
        etLink = findViewById(R.id.etLink)

        cbCS = findViewById(R.id.cbCS)
        cbEC = findViewById(R.id.cbEC)
        cbME = findViewById(R.id.cbME)
        cbCE = findViewById(R.id.cbCE)

        cbFY = findViewById(R.id.cbFY)
        cbSY = findViewById(R.id.cbSY)
        cbTY = findViewById(R.id.cbTY)

        cbEvent = findViewById(R.id.cbEvent)
        rbYes = findViewById(R.id.rbYes)
        rbNo = findViewById(R.id.rbNo)
        btnPublish = findViewById(R.id.btnPublish)

        // Radio buttons control hidden cbEvent
        rbYes.setOnClickListener { cbEvent.isChecked = true }
        rbNo.setOnClickListener { cbEvent.isChecked = false }

        btnPublish.setOnClickListener {
            publishNotice()
        }
    }

    private fun publishNotice() {
        val title = etTitle.text.toString().trim()
        val description = etDescription.text.toString().trim()
        val linkText = etLink.text.toString().trim()
        val link = if (linkText.isEmpty()) null else linkText

        val type = spinnerType.selectedItem.toString()
        val isEvent = cbEvent.isChecked

        val departments = mutableListOf<String>()
        if (cbCS.isChecked) departments.add("Computer Science")
        if (cbEC.isChecked) departments.add("Electronics")
        if (cbME.isChecked) departments.add("Mechanical")
        if (cbCE.isChecked) departments.add("Civil")

        val years = mutableListOf<String>()
        if (cbFY.isChecked) years.add("FY")
        if (cbSY.isChecked) years.add("SY")
        if (cbTY.isChecked) years.add("TY")

        if (title.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Title and Description are required", Toast.LENGTH_SHORT).show()
            return
        }

        if (departments.isEmpty()) {
            Toast.makeText(this, "Select at least one department", Toast.LENGTH_SHORT).show()
            return
        }

        if (years.isEmpty()) {
            Toast.makeText(this, "Select at least one year", Toast.LENGTH_SHORT).show()
            return
        }

        val notice = hashMapOf(
            "noticeType" to type,
            "title" to title,
            "description" to description,
            "externalLink" to link,
            "targetDepartments" to departments,
            "targetYears" to years,
            "isEvent" to isEvent
        )

        db.collection("notices")
            .add(notice)
            .addOnSuccessListener {
                Toast.makeText(this, "Notice Published Successfully", Toast.LENGTH_SHORT).show()
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Publish Failed: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }
}
