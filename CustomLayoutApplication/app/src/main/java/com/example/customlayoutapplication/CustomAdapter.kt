package com.example.customlayoutapplication

import android.app.Activity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintSet

class CustomAdapter(val context: Activity, var arrayList:List<ListItem>):ArrayAdapter<ListItem>(context, R.layout.list_item,arrayList)
{
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {

        var inflater = LayoutInflater.from(context)
        var view = inflater.inflate(R.layout.list_item, null)
        var imgView = view.findViewById<ImageView>(R.id.img1)
        var name = view.findViewById<TextView>(R.id.t1)
        var price = view.findViewById<TextView>(R.id.t2)
        imgView.setImageResource(arrayList[position].imageid)
        name.setText(arrayList[position].name)
        price.setText(arrayList[position].description)
        return view
    }
}