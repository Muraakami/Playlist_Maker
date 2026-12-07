package com.example.playlistmaker

import android.os.Bundle
import android.os.PersistableBundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import com.example.playlistmaker.SearchActivity.Companion.TEXT_EDIT_CONST


class SearchActivity : AppCompatActivity() {
    private var textInEditText : String = TEXT_EDIT_CONST

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if(savedInstanceState != null){
            textInEditText =  savedInstanceState.getString(SEARCH_TEXT_EDIT, TEXT_EDIT_CONST)
        }
        setContentView(R.layout.activity_search)

        val inputEditText = findViewById<EditText>(R.id.searchEditText)
        inputEditText.setText(textInEditText)
        val clearButton = findViewById<ImageButton>(R.id.searchButtonEraseText)
        val closeWindow = findViewById<ImageButton>(R.id.searchCloseWindow)


        clearButton.visibility = clearButtonVisibility(textInEditText)
        closeWindow.setOnClickListener { finish() }

        clearButton.setOnClickListener {
            inputEditText.setText("")
            textInEditText = TEXT_EDIT_CONST
            if (currentFocus != null && currentFocus is EditText) {
                val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(inputEditText.windowToken, 0)
            }
        }

        val simpleTextWatcher = object : TextWatcher{
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(s: CharSequence?, p1: Int, p2: Int, p3: Int) {
                clearButton.visibility = clearButtonVisibility(s)
                textInEditText = s.toString()
            }

            override fun afterTextChanged(p0: Editable?) {

            }
        }
        inputEditText.addTextChangedListener(simpleTextWatcher)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(SEARCH_TEXT_EDIT, textInEditText)
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        val searchTextEdit = findViewById<EditText>(R.id.searchEditText)
        searchTextEdit.setText(savedInstanceState.getString(SEARCH_TEXT_EDIT, TEXT_EDIT_CONST))
    }

    private fun clearButtonVisibility(s: CharSequence?): Int {
        return if(s.isNullOrEmpty()){
            View.GONE
        }else{
            View.VISIBLE
        }
    }
    private fun clearButtonVisibility(s: String): Int {
        return if(s.isEmpty()){
            View.GONE
        }else{
            View.VISIBLE
        }
    }

    companion object{
        const val SEARCH_TEXT_EDIT = "SEARCH_TEXT"
        const val TEXT_EDIT_CONST = ""
    }
}