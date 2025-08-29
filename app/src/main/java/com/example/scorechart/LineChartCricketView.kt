package com.example.scorechart

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatImageView


class LineChartCricketView(context: Context, attribute: AttributeSet?) : AppCompatImageView(
    context, attribute) {

    var runsPerOver: ArrayList<Int> = arrayListOf()
  /* var runsPerOver = arrayOf(6, 10, 20, 12, 17, 8,28,12)*/

    private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
        strokeWidth = 6f
        style = Paint.Style.STROKE
    }

    private val pointPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.RED
        style = Paint.Style.FILL
    }
    private val labelPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
        textSize = 36f
        textAlign = Paint.Align.CENTER
        isFakeBoldText = true
    }

    private val axisPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
        strokeWidth = 3f
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.DKGRAY
        textSize = 30f
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val padding = 80f
        val chartWidth = width - 2 * padding
        val chartHeight = height - 2 * padding

        val maxRun = runsPerOver.maxOrNull() ?: 0
        val yStep = chartHeight / (maxRun.toFloat())

        val xStep = chartWidth / (runsPerOver.size - 1).toFloat()

        // Draw X & Y axes
        canvas.drawLine(padding, height - padding, width - padding, height - padding, axisPaint)
        canvas.drawLine(padding, padding, padding, height - padding, axisPaint)

        // Create path for line
        val path = android.graphics.Path()
        runsPerOver.forEachIndexed { i, run ->
            val x = padding + i * xStep
            val y = height - padding - run * yStep

            if (i == 0) path.moveTo(x, y)
            else path.lineTo(x, y)

            // Draw point
            canvas.drawCircle(x, y, 8f, pointPaint)

            // Label overs
            canvas.drawText("${i + 1}", x, height - padding + 40f, textPaint)
        }

        // Draw line
        canvas.drawPath(path, linePaint)


        for (r in 0..maxRun step 5) {
            val y = height - padding - r * yStep
            canvas.drawText("$r", padding - 40, y, textPaint)
            }

        canvas.drawText("Overs", width / 2f, height - 20f, labelPaint)

        // Y-axis title → "Runs" (rotated)
        canvas.save()
        canvas.rotate(-90f, 40f, height / 2f)
        canvas.drawText("Runs", 40f, height / 2f, labelPaint)
        canvas.restore()
        }


}