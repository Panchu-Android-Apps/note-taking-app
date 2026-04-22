package com.example.notetakingapp

import android.app.AlertDialog
import android.app.Dialog
import android.app.DialogFragment
import android.os.Bundle
import android.view.View
import android.view.LayoutInflater
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText


class DialogNewNote : DialogFragment() {

    override
    fun onCreateDialog(savedInstanceState: Bundle?): Dialog? {

        // Use the Builder class for convenient dialog construction
        val builder = AlertDialog.Builder(activity!!)

        val inflater = activity!!.layoutInflater

        val dialogView = inflater.inflate(R.layout.dialog_new_note, null)

        val editTitle = dialogView.findViewById<EditText>(R.id.editTitle)

        val editDescription = dialogView.findViewById<EditText>(R.id.editDescription)

        val checkBoxIdea = dialogView.findViewById<CheckBox>(R.id.checkBoxIdea)

        //Another way to cast this. we have to cast it to specific classes because the function returns a View
        val checkBoxTodo = dialogView.findViewById(R.id.checkBoxTodo) as CheckBox

        val checkBoxImportant = dialogView.findViewById(R.id.checkBoxImportant) as CheckBox

        val btnCancel = dialogView.findViewById<Button>(R.id.btnCancel)

        val btnOK = dialogView.findViewById<Button>(R.id.btnOk)

        builder.setView(dialogView).setMessage("Add a new note")

        btnCancel.setOnClickListener { dismiss()  }

        btnOK.setOnClickListener {

            //Create a new Note
            val newNote = Note()

            //Set its properties
            newNote.title = editTitle.text.toString()
            newNote.description = editDescription.text.toString()
            newNote.idea = checkBoxIdea.isChecked
            newNote.todo = checkBoxTodo.isChecked
            newNote.important = checkBoxImportant.isChecked

            //Get a reference to MainActivity
            val callingActivity = activity as MainActivity?

            //Pass the new Note to MainActivity
            callingActivity!!.createNewNote(newNote)

            //Close the dialog
            dismiss()

        }

        return builder.create()
    }


}