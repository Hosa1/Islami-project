package com.route.islamic43gsunwed.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.route.islamic43gsunwed.databinding.FragmentHadethBinding
import com.route.islamic43gsunwed.databinding.FragmentQuranBinding
import com.route.islamic43gsunwed.databinding.FragmentTasbeehBinding

class TasbeehFragment : Fragment() {
    private lateinit var binding: FragmentTasbeehBinding
    private var counter = 0
    val azkar = listOf("سبحان الله","الحمدلله","الله اكبر")
    var zakrIndex = 0
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentTasbeehBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.sebha.setOnClickListener {
            updateCounter()
            rotateSebha()

        }
    }

    private fun rotateSebha(){
        binding.sebha.animate().rotationBy(360f / 33f).setDuration(150).start()
    }
    private fun updateCounter() {
            counter++
            binding.tvCounter.text = counter.toString()
            if (counter == 34) {
                counter = 0
                binding.tvCounter.text = counter.toString()
                zakrIndex++
                binding.tvAzkar.text = azkar[zakrIndex]
        }
        if (zakrIndex == azkar.size-1) {
            zakrIndex = 0
    }}
}
