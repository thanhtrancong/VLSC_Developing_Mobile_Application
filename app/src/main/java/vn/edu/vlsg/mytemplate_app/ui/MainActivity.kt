package vn.edu.vlsg.mytemplate_app.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import kotlinx.coroutines.launch
import vn.edu.vlsg.mytemplate_app.databinding.ActivityMainBinding
import vn.edu.vlsg.mytemplate_app.viewmodel.NoteViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: NoteViewModel by viewModels()
    private lateinit var adapter: NoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        setupListeners()
        observeNotes()
    }

    private fun setupRecyclerView() {
        adapter = NoteAdapter(
            onDeleteClick = { note ->
                viewModel.deleteNote(note)
                Toast.makeText(this, "Đã xóa ghi chú: ${note.title}", Toast.LENGTH_SHORT).show()
            }
        )
        binding.recyclerNotes.layoutManager = LinearLayoutManager(this)
        binding.recyclerNotes.adapter = adapter
    }

    private fun setupListeners() {
        binding.btnSave.setOnClickListener {
            val title = binding.edtTitle.text?.toString()?.trim().orEmpty()
            val content = binding.edtContent.text?.toString()?.trim().orEmpty()

            if (title.isNotBlank() && content.isNotBlank()) {
                viewModel.addNote(title, content)
                binding.edtTitle.text?.clear()
                binding.edtContent.text?.clear()
                Toast.makeText(this, "Đã lưu ghi chú mới!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Vui lòng nhập đầy đủ tiêu đề và nội dung!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun observeNotes() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.notesFlow.collect { notes ->
                    adapter.submitList(notes)
                    binding.tvStatus.text = "Tổng số Note: ${notes.size}"
                }
            }
        }
    }
}
