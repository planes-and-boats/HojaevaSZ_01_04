package com.dignerdranch.anroid.hojaevasz_01_04

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class FragmentLogIn : Fragment(R.layout.fragment_log_in) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPref = requireContext().getSharedPreferences("DATA", Context.MODE_PRIVATE)

        val etLogIn = view.findViewById<EditText>(R.id.etLogin)
        val etPassword = view.findViewById<EditText>(R.id.etPassword)
        val btnLogIn = view.findViewById<Button>(R.id.btnLogIn)

        btnLogIn.setOnClickListener {
            val login = etLogIn.text.toString()
            val password = etPassword.text.toString()

            if (login == "" || password == "") {
                Toast.makeText(
                    requireContext(),
                    R.string.MessEmptyReg,
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val savedLogin = sharedPref.getString("LOGIN", null)
            val savedPassword = sharedPref.getString("PASSWORD", null)

            if (savedLogin == null || savedPassword == null) {
                val prefEditor = sharedPref.edit()
                prefEditor.putString("LOGIN", login)
                prefEditor.putString("PASSWORD", password)
                prefEditor.apply()
            }else {
                if (savedLogin != login || savedPassword != password) {
                    Toast.makeText(
                        requireContext(),
                        R.string.MessWrongReg,
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }
            }
            parentFragmentManager.beginTransaction()
                .replace(R.id.MainContainer, FragmentCalculate())
                .commit()
        }


    }
}