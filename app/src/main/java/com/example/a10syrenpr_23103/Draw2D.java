package com.example.a10syrenpr_23103;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

public class Draw2D extends View {
    private Paint mPaint = new Paint();
    private Rect mRect = new Rect();
    private Bitmap mBitmap;

    public Draw2D(Context context) {
        super(context);
        // Загружаем изображение кота из ресурсов
        Resources res = this.getResources();
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.my_cat);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = canvas.getWidth();
        int height = canvas.getHeight();

        // 1. Заливаем фон белым цветом
        mPaint.setStyle(Paint.Style.FILL);
        mPaint.setColor(Color.WHITE);
        canvas.drawPaint(mPaint);

        // 2. Рисуем желтое солнце (круг)
        mPaint.setAntiAlias(true);
        mPaint.setColor(Color.YELLOW);
        canvas.drawCircle(width - 30, 30, 25, mPaint);

        // 3. Рисуем зеленую лужайку (прямоугольник)
        mPaint.setColor(Color.GREEN);
        canvas.drawRect(0, height - 30, width, height, mPaint);

        // 4. Текст "Лужайка только для котов"
        mPaint.setColor(Color.BLUE);
        mPaint.setTextSize(32);
        canvas.drawText("Лужайка только для котов", 30, height - 32, mPaint);

        // 5. Текст "Лучик солнца!" под углом
        int x = width - 170;
        int y = 190;
        mPaint.setColor(Color.GRAY);
        mPaint.setTextSize(27);
        String beam = "Лучик солнца!";
        canvas.save();
        canvas.rotate(-45, x + mRect.exactCenterX(), y + mRect.exactCenterY());
        canvas.drawText(beam, x, y, mPaint);
        canvas.restore();

        // 6. Рисуем кота
        if (mBitmap != null) {
            // Кот должен стоять НА лужайке, а не над ней
            canvas.drawBitmap(mBitmap, width - mBitmap.getWidth(), height - mBitmap.getHeight() - 30, mPaint);
        }
    }
}
