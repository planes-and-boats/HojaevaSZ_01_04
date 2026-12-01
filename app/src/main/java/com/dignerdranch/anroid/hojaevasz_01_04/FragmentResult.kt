package com.dignerdranch.anroid.hojaevasz_01_04

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class FragmentResult : Fragment(R.layout.fragment_result) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPref = requireContext().getSharedPreferences("DATA_CALCULATE", Context.MODE_PRIVATE)
        val savedTime = sharedPref.getString("TIME", null)
        val savedSum = sharedPref.getString("SUM", null)

        var tvTime = requireView().findViewById<TextView>(R.id.tvTime)
        var tvSum = requireView().findViewById<TextView>(R.id.tvSum)
        var tvResult = requireView().findViewById<TextView>(R.id.tvResult)

        if (savedTime != null) {
            tvTime.text = savedTime.toString()
        }

        if (savedSum != null) {
            tvSum.text = savedSum.toString()
        }

        if (savedSum != null && savedTime != null) {
            tvResult.text = ((70000 / 8) + 70000 * 5.9).toString()
        }

        var btnBackToReg = requireView().findViewById<Button>(R.id.btnBackToReg)

        btnBackToReg.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.MainContainer, FragmentLogIn())
                .commit()
        }

    }
}