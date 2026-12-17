package com.demo.androidtest.failjdk

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import java.util.ArrayList
import java.util.SequencedCollection

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val items: SequencedCollection<String> = ArrayList()
        items.add("alpha")
        items.add("beta")
        val first = ArrayList(items).getFirst()
        val textView = TextView(this)
        textView.text = "first=$first"
        setContentView(textView)
    }
}
