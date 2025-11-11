package com.play.offlinefirstanime.ui.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.play.offlinefirstanime.AnimeApplication
import com.play.offlinefirstanime.model.AnimeContents
import com.play.offlinefirstanime.viewmodel.tool.GenericViewModelFactory
import com.play.offlinefirstanime.ui.component.MainAnimeAdapter
import com.play.offlinefirstanime.viewmodel.HomeViewModel
import com.play.offlinefirstanime.R
import com.play.offlinefirstanime.util.Resource
import com.play.offlinefirstanime.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch

class HomeFragment: Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val homeViewModel by lazy {
        val app = requireActivity().application as AnimeApplication
        val mainRepo = app.mainRepo

        ViewModelProvider(
            this,// or requireActivity
            GenericViewModelFactory { HomeViewModel(mainRepo)}
        )[HomeViewModel::class.java]
    }
    private lateinit var animeAdapter: MainAnimeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //view is ready

        setupInitialAdapter()
        observeAnimeList()
    }

    private fun setupInitialAdapter() {
        animeAdapter = MainAnimeAdapter(
            arrayListOf<AnimeContents>(),
            onItemClick = { anime ->
                val action = HomeFragmentDirections.actionHomeToAnimeDetailFragment(anime)
                findNavController().navigate(action)
            },
            onBookmarkClick = { anime ->
                homeViewModel.addOrRemoveBookmark(anime)
            }
        )
        binding.rvAnimes.adapter = animeAdapter
        binding.rvAnimes.layoutManager = GridLayoutManager(requireContext(), 3)
    }

    private fun observeAnimeList() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                homeViewModel.animeUiListResult.collect { result ->
                    Log.d("test", "addOrRemoveBookmark: observe triggered")
                    when (result) {
                        is Resource.Success -> {
                            val listOfAnimes = result.result
                            Log.d("test", "addOrRemoveBookmark: observe triggered and updating UI")
                            animeAdapter.updateData(listOfAnimes)
                        }

                        is Resource.Failure -> {
                            Toast.makeText(
                                requireContext(),
                                "Failed to fetch data",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                        Resource.Loading -> {
                            //show loading
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}