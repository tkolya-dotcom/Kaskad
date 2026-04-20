package com.cascade.dancestudio.ui.admin

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.cascade.dancestudio.databinding.FragmentAiContentClassifierBinding
import com.cascade.dancestudio.ui.viewmodel.AIContentClassifierViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class AIContentClassifierFragment : Fragment() {

    private var _binding: FragmentAiContentClassifierBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AIContentClassifierViewModel by viewModels()
    private lateinit var classifiedNewsAdapter: ClassifiedNewsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAiContentClassifierBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupClickListeners()
        observeViewModel()
        loadClassifiedNews()
    }

    private fun setupRecyclerView() {
        classifiedNewsAdapter = ClassifiedNewsAdapter()
        binding.recyclerViewClassifiedNews.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = classifiedNewsAdapter
        }
    }

    private fun setupClickListeners() {
        binding.btnClassifyContent.setOnClickListener {
            val title = binding.etNewsTitle.text.toString()
            val content = binding.etNewsContent.text.toString()

            if (title.isBlank() || content.isBlank()) {
                Toast.makeText(requireContext(), "Please enter both title and content", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            classifyContent(title, content)
        }

        binding.btnBatchClassify.setOnClickListener {
            classifyBatchContent()
        }

        binding.btnCreateChildSummary.setOnClickListener {
            val content = binding.etNewsContent.text.toString()
            if (content.isBlank()) {
                Toast.makeText(requireContext(), "Please enter content to summarize", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            createChildSummary(content)
        }

        binding.btnRefreshNews.setOnClickListener {
            loadClassifiedNews()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.classificationResult.collect { result ->
                result?.let {
                    binding.tvClassificationResult.text = """
                        Dance Style: ${it.danceStyle}
                        Confidence: ${(it.confidence * 100).toInt()}%
                        Keywords: ${it.keywords.joinToString(", ")}
                        Summary: ${it.summary}
                    """.trimIndent()
                    binding.tvClassificationResult.visibility = View.VISIBLE
                    loadClassifiedNews() // Refresh the list
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.childSummaryResult.collect { summary ->
                summary?.let {
                    binding.tvChildSummary.text = it
                    binding.tvChildSummary.visibility = View.VISIBLE
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.classifiedNews.collect { news ->
                classifiedNewsAdapter.submitList(news)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isLoading.collect { isLoading ->
                binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
                binding.btnClassifyContent.isEnabled = !isLoading
                binding.btnBatchClassify.isEnabled = !isLoading
                binding.btnCreateChildSummary.isEnabled = !isLoading
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.error.collect { error ->
                error?.let {
                    Toast.makeText(requireContext(), it, Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun classifyContent(title: String, content: String) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.classifyContent(title, content)
        }
    }

    private fun classifyBatchContent() {
        // For demo purposes, classify some sample dance news
        val sampleNews = listOf(
            mapOf(
                "title" to "New Ballet Performance at Lincoln Center",
                "content" to "The renowned ballet company presents an innovative contemporary ballet piece featuring pointe work and classical technique."
            ),
            mapOf(
                "title" to "Hip Hop Dance Workshop for Youth",
                "content" to "Urban dance instructors teach breakdancing, popping, and locking techniques to young dancers in the community."
            ),
            mapOf(
                "title" to "Jazz Dance Competition Results",
                "content" to "Local jazz dancers competed in musical theatre routines featuring swing and Charleston movements."
            )
        )

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.classifyBatchContent(sampleNews)
        }
    }

    private fun createChildSummary(content: String) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.createChildSummary(content)
        }
    }

    private fun loadClassifiedNews() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.loadClassifiedNews()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
