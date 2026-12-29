package com.example.digitaltimer

import android.graphics.Color
import android.graphics.Paint
import android.os.Build
import android.os.Bundle
import android.util.TypedValue
import android.view.View
import android.widget.EditText
import android.widget.NumberPicker
import android.widget.Spinner
import androidx.fragment.app.Fragment

class fragment_SetAlarm : Fragment(R.layout.fragment__set_alarm) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<NumberPicker>(R.id.ID_PickerAlarms).configure(1..50, sizeSp = 40f)
        view.findViewById<NumberPicker>(R.id.ID_NumbPickHours).configure(1..12)
        view.findViewById<NumberPicker>(R.id.ID_NumbPickMinutes).configure(0..59)
        view.findViewById<NumberPicker>(R.id.ID_NumbPickSeconds).configure(0..59)
        view.findViewById<NumberPicker>(R.id.ID_NumbPickAmPm).apply {
            val options = arrayOf("AM", "PM")
            configure(options.indices)
            displayedValues = options
        }

        view.findViewById<Spinner>(R.id.ID_OutputSelector1).setSelection(2)
        view.findViewById<Spinner>(R.id.ID_OutputSelector2).setSelection(2)
        view.findViewById<Spinner>(R.id.ID_OutputSelector3).setSelection(2)
    }

    private fun NumberPicker.configure(range: IntRange, sizeSp: Float = 20f) {
        minValue = range.first
        maxValue = range.last

        val sizePx = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_SP,
            sizeSp,
            resources.displayMetrics
        )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            textSize = sizePx
            setTextColor(Color.WHITE)
        } else {
            runCatching {
                val paintField = NumberPicker::class.java.getDeclaredField("mSelectorWheelPaint")
                paintField.isAccessible = true
                val paint = paintField.get(this) as? Paint
                paint?.textSize = sizePx
                paint?.color = Color.WHITE
            }
        }

        for (i in 0 until childCount) {
            val child = getChildAt(i)
            if (child is EditText) {
                child.setTextSize(TypedValue.COMPLEX_UNIT_SP, sizeSp)
                child.setTextColor(Color.WHITE)
            }
        }

        invalidate()
        requestLayout()
    }
}
