package vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.ui

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.R
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.adapter.ProductAdapter
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.databinding.ActivityMainBinding
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.viewmodel.ProductViewModel
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.viewmodel.SortOrder

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ProductViewModel by viewModels()

    private val productAdapter = ProductAdapter { product ->
        startActivity(DetailActivity.newIntent(this, product.id))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        applyWindowInsets()
        setupRecyclerView()
        setupSwipeRefresh()
        setupSearchAndSort()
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

    private fun setupSwipeRefresh() {
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadProducts()
        }
    }

    private fun setupSearchAndSort() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                viewModel.setSearchQuery(query ?: "")
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.setSearchQuery(newText ?: "")
                return true
            }
        })

        val sortOptions = arrayOf(
            getString(R.string.sort_default),
            getString(R.string.sort_price_asc),
            getString(R.string.sort_price_desc)
        )

        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            sortOptions
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        binding.spinnerSort.adapter = spinnerAdapter
        binding.spinnerSort.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val sortOrder = when (position) {
                    1 -> SortOrder.PRICE_ASC
                    2 -> SortOrder.PRICE_DESC
                    else -> SortOrder.DEFAULT
                }
                viewModel.setSortOrder(sortOrder)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun observeViewModel() {
        viewModel.products.observe(this) { productList ->
            productAdapter.submitList(productList)
            binding.swipeRefresh.visibility = View.VISIBLE
            binding.layoutError.visibility = View.GONE
        }

        viewModel.isLoading.observe(this) { isLoading ->
            if (binding.swipeRefresh.isRefreshing) {
                if (!isLoading) {
                    binding.swipeRefresh.isRefreshing = false
                }
            } else {
                binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            }
        }

        viewModel.errorMessage.observe(this) { errorMsg ->
            if (errorMsg != null) {
                binding.tvError.text = getString(R.string.error_network_prefix, errorMsg)
                binding.layoutError.visibility = View.VISIBLE
                binding.swipeRefresh.visibility = View.GONE
            }
        }
    }
}
