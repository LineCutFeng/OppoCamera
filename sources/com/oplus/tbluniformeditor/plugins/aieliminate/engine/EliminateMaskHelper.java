package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.EliminatePath;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes12.dex */
public class EliminateMaskHelper {
    private static final byte MASK_BACKGROUND = 0;
    private static final int MASK_MAX_LAYER_COUNT = 128;
    private static final String TAG = e93.d("EliminateMaskHelper");

    public static byte[] convertMaskToByteArray(@NonNull Bitmap bitmap) {
        ByteBuffer allocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(allocate);
        return allocate.array();
    }

    public static Bitmap drawPath(@NonNull Bitmap bitmap, EliminatePath eliminatePath, boolean z) {
        if (eliminatePath == null || eliminatePath.getPoints().isEmpty() || eliminatePath.getStrokeWidth() < 1.0f) {
            return null;
        }
        Canvas canvas = new Canvas(bitmap);
        Paint paint = getPaint(eliminatePath.getStrokeWidth());
        canvas.drawColor(0);
        Path drawPath = getDrawPath(eliminatePath.getPoints());
        if (drawPath == null) {
            return null;
        }
        canvas.drawPath(drawPath, paint);
        if (z) {
            paint.setStyle(Paint.Style.FILL);
            canvas.drawPath(drawPath, paint);
        }
        return bitmap;
    }

    public static void extractLayersByMask(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3) {
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(false);
        paint.setDither(false);
        paint.setFilterBitmap(false);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        canvas.drawBitmap(bitmap3, new Rect(0, 0, bitmap3.getWidth(), bitmap3.getHeight()), rect, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap2, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), rect, paint);
    }

    private static Path getDrawPath(List<PointF> list) {
        if (list.isEmpty()) {
            return null;
        }
        Path path = new Path();
        for (int i = 0; i < list.size(); i++) {
            float f = list.get(i).x;
            float f2 = list.get(i).y;
            if (i == 0) {
                path.moveTo(f, f2);
            } else {
                path.lineTo(f, f2);
            }
        }
        return path;
    }

    public static int getMaskArea(Bitmap bitmap) {
        int i;
        byte[] convertMaskToByteArray = convertMaskToByteArray(bitmap);
        if (bitmap.getConfig() == Bitmap.Config.ALPHA_8) {
            i = 1;
        } else if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            i = 4;
        } else {
            cj0.f(TAG, "getMaskArea error config: " + bitmap.getConfig(), null);
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < convertMaskToByteArray.length; i3 += i) {
            if (convertMaskToByteArray[i3] != 0) {
                i2++;
            }
        }
        return i2;
    }

    private static Paint getPaint(float f) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f);
        paint.setColor(-1);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setAntiAlias(false);
        paint.setDither(false);
        return paint;
    }

    public static int[] parseLayerArea(byte[] bArr, int i) {
        int[] iArr = new int[0];
        if (i <= 128) {
            iArr = new int[i];
            for (byte b : bArr) {
                iArr[b] = iArr[b] + 1;
            }
        }
        return iArr;
    }
}
