package ph.edu.auf.japhetong.exampart2.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ph.edu.auf.japhetong.exampart2.databinding.ItemNoteBinding
import ph.edu.auf.japhetong.exampart2.models.NoteModel

class NotesAdapter(private var notes: MutableList<NoteModel>) :
    RecyclerView.Adapter<NotesAdapter.NoteViewHolder>() {

    inner class NoteViewHolder(val binding: ItemNoteBinding) : //changed the item binding
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding) // added return statement
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        //added contents for onBindViewHolder
        val note = notes[position]
        holder.binding.apply {
            tvTitle.text = note.title
            tvContent.text = note.content
        }
    }

    override fun getItemCount() = notes.size //para hindi na 0 yung irereturn

    @SuppressLint("NotifyDataSetChanged")
    fun filterList(filtered: List<NoteModel>) {
        //Added contents para magupdate yung list
        notes = filtered.toMutableList()
        notifyDataSetChanged()
    }

    fun addNewItem(note: NoteModel){
        notes.add(note)
        notifyItemInserted(notes.size -1)
    }
}