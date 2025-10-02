package ph.edu.auf.japhetong.exampart2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import ph.edu.auf.japhetong.exampart2.databinding.ActivityMainBinding
import ph.edu.auf.japhetong.exampart2.dialog.AddNoteDialog
import ph.edu.auf.japhetong.exampart2.helpers.PrefsHelper
import ph.edu.auf.japhetong.exampart2.models.NoteModel
import androidx.core.net.toUri
import ph.edu.auf.japhetong.exampart2.adapters.NotesAdapter

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: NotesAdapter // Fixed Spelling
    private var notes = mutableListOf<NoteModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root) //added setContentView para ma view

        // Load saved notes
        notes = PrefsHelper.loadNotes(this).toMutableList() //added the part "toMutableList"
        adapter = NotesAdapter(notes)

        //Added recyclerView bindings
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        // Search
        binding.etSearch.addTextChangedListener { text ->
            val filtered = notes.filter { it.title.contains(text.toString(), true) }
            adapter.filterList(filtered)
        }

        // Implicit Intent
        binding.btnOpenWebsite.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, "https://www.youtube.com/watch?v=xvFZjo5PgG0".toUri()) //"https://developer.android.com"
            startActivity(intent)
        }

        //Created intent para ma access yung about
        binding.btnOpenAbout.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }

        //Created intent para sa plus btn
        binding.fabAdd.setOnClickListener {
            val dialog = AddNoteDialog { note ->
                notes.add(note) //Para masave yung notes
                adapter.filterList(notes) //Para marefresh the RecyclerView
                PrefsHelper.saveNotes(this, notes) //Para masave sa SharedPreferences
            }
            dialog.show(supportFragmentManager, "AddNoteDialog")
        }
    }
}