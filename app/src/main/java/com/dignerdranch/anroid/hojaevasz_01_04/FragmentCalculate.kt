package com.dignerdranch.anroid.hojaevasz_01_04

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.slider.Slider

class FragmentCalculate : Fragment(R.layout.fragment_calculate) {

    private val handler = Handler(Looper.getMainLooper())

    private val run = Runnable {
        parentFragmentManager.beginTransaction()
            .replace(R.id.MainContainer, FragmentLogIn())
            .commit()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPref = requireContext().getSharedPreferences("DATA_CALCULATE", Context.MODE_PRIVATE)

        var etTime = requireView().findViewById<EditText>(R.id.etTime)
        var sValue = requireView().findViewById<Slider>(R.id.sValue)
        var btnCalculate = requireView().findViewById<Button>(R.id.btnCalculate)
        var btnBack = requireView().findViewById<Button>(R.id.btnBack)

        btnCalculate.setOnClickListener {
            var time = etTime.text.toString()
            var value = sValue.value.toString()

            if (time == "" || value == "") {
                Toast.makeText(
                    requireContext(),
                    R.string.MessEmptyData,
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            var prefEditor = sharedPref.edit()
            prefEditor.putString("TIME", time)
            prefEditor.putString("SUM", value)
            prefEditor.apply()

            parentFragmentManager.beginTransaction()
                .replace(R.id.MainContainer, FragmentResult())
                .commit()
        }

       btnCalculate.setOnClickListener {
           handler.postDelayed(run, 5000)
       }
    }
}