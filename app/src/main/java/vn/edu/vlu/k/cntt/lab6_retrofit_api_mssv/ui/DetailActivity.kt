package vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.R
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.databinding.ActivityDetailBinding
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.model.Product
import vn.edu.vlu.k.cntt.lab6_retrofit_api_mssv.viewmodel.DetailViewModel

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val viewModel: DetailViewModel by viewModels()
    private var productId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.title_activity_detail)

        applyWindowInsets()

        productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1)
        if (productId != -1) {
            observeViewModel()
            viewModel.loadProductDetail(productId)
        } else {
            finish()
        }

        binding.btnRetryDetail.setOnClickListener {
            if (productId != -1) {
                viewModel.loadProductDetail(productId)
            }
        }
    }

    private fun applyWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.detailMain) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun observeViewModel() {
        viewModel.product.observe(this) { product ->
            displayProductDetail(product)
            binding.scrollViewDetail.visibility = View.VISIBLE
            binding.layoutErrorDetail.visibility = View.GONE
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBarDetail.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.errorMessage.observe(this) { errorMsg ->
            if (errorMsg != null) {
                binding.tvErrorDetail.text = getString(R.string.error_network_prefix, errorMsg)
                binding.layoutErrorDetail.visibility = View.VISIBLE
                binding.scrollViewDetail.visibility = View.GONE
            }
        }
    }

    private fun displayProductDetail(product: Product) {
        binding.apply {
            tvDetailTitle.text = product.title
            tvDetailPrice.text = getString(R.string.product_price, product.price)
            tvDetailDescription.text = product.description ?: ""
            tvDetailCategory.text = getString(
                R.string.product_category_format,
                product.category?.uppercase() ?: ""
            )

            product.rating?.let { rating ->
                tvDetailRating.text = getString(R.string.product_rating_format, rating.rate, rating.count)
                tvDetailRating.visibility = View.VISIBLE
            } ?: run {
                tvDetailRating.visibility = View.GONE
            }

            imgDetail.contentDescription = getString(R.string.product_image_desc, product.title)
            imgDetail.load(product.imageUrl) {
                crossfade(true)
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    companion object {
        private const val EXTRA_PRODUCT_ID = "extra_product_id"

        fun newIntent(context: Context, productId: Int): Intent {
            return Intent(context, DetailActivity::class.java).apply {
                putExtra(EXTRA_PRODUCT_ID, productId)
            }
        }
    }
}
