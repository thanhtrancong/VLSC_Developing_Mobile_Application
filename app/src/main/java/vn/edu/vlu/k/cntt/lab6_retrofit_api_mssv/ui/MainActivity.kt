package vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.R
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.adapter.ProductAdapter
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.databinding.ActivityMainBinding
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.viewmodel.ProductViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ProductViewModel by viewModels()

    private val productAdapter = ProductAdapter { product ->
        Toast.makeText(this, product.title, Toast.LENGTH_SHORT).show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        applyWindowInsets()
        setupRecyclerView()
        observeViewModel()

        binding.btnRetry.setOnClickListener {
            viewModel.loadProducts()
        }
    }

    private fun applyWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setupRecyclerView() {
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = productAdapter
            setHasFixedSize(true)
        }
    }

    private fun observeViewModel() {
        viewModel.products.observe(this) { productList ->
            productAdapter.submitList(productList)
            binding.recyclerView.visibility = View.VISIBLE
            binding.layoutError.visibility = View.GONE
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.errorMessage.observe(this) { errorMsg ->
            if (errorMsg != null) {
                binding.tvError.text = getString(R.string.error_network_prefix, errorMsg)
                binding.layoutError.visibility = View.VISIBLE
                binding.recyclerView.visibility = View.GONE
            }
        }
    }
}
