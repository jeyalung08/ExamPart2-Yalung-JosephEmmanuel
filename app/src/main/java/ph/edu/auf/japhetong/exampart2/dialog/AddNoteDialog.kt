package ph.edu.auf.japhetong.exampart2.dialog

import android.app.AlertDialog
import android.app.Dialog
//import android.app.DialogFragment
import androidx.fragment.app.DialogFragment //update base class
import android.os.Bundle

import ph.edu.auf.japhetong.exampart2.databinding.DialogAddNoteBinding
import ph.edu.auf.japhetong.exampart2.models.NoteModel

class AddNoteDialog(private val onNoteAdded: (NoteModel) -> Unit) : DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val binding = DialogAddNoteBinding.inflate(layoutInflater)

        return AlertDialog.Builder(requireContext())
            .setTitle("Add Note")
            .setView(binding.root)  //attach layout
            .setPositiveButton("Add") { _, _ ->
                //Para macapture yung user input
                val title = binding.etTitle.text.toString().trim()
                val content = binding.etContent.text.toString().trim()

                // Validation for empty note
                if (title.isNotEmpty() && content.isNotEmpty()) {
                    val note = NoteModel(title, content) // create new note
                    onNoteAdded(note)
                }
            }
            .setNegativeButton("Cancel", null)
            .create()
    }
}