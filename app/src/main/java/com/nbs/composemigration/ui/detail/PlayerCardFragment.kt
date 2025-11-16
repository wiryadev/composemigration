package com.nbs.composemigration.ui.detail

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import coil3.load
import com.nbs.composemigration.databinding.FragmentPlayerCardBinding
import kotlinx.coroutines.launch

class PlayerCardFragment : Fragment() {

    private var _binding: FragmentPlayerCardBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DetailViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentPlayerCardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.scorerDetail.collect { details ->
                    details?.let { (scorer, bio) ->
                        val club = scorer.club

                        binding.playerCardContainer.setBackgroundColor(Color.parseColor(club.primaryColorHex))

                        binding.tvPlayerName.text = scorer.name
                        val shirtNumber = bio.shirtNumber.toString()
                        val position = bio.position

                        binding.tvClubName.text = club.name
                        binding.tvShirtNumber.text = shirtNumber
                        binding.tvPosition.text = position

                        binding.ivPlayerPhoto.load(scorer.imageUrl)

                        binding.ivClubLogo.load(club.logoUrl)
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