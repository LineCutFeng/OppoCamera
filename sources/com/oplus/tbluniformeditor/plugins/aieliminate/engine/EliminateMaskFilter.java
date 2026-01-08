package com.oplus.tbluniformeditor.plugins.aieliminate.engine;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.SystemClock;
import android.util.Log;
import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.e93;
import com.oplus.tbluniformeditor.common.graphic.BitmapUtil;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.OverlapLayer;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentResult;
import com.oplus.tbluniformeditor.plugins.aieliminate.data.SegmentationLayer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes12.dex */
public class EliminateMaskFilter {
    private static final int MASK_COMPLETE_FILL_NUM = -1;
    private static final String TAG = e93.d("EliminateMaskFilter");

    public static List<OverlapLayer> calculateOverlapArea(SegmentResult segmentResult, Bitmap bitmap) {
        Bitmap copy = segmentResult.getMask().copy(Bitmap.Config.ARGB_8888, false);
        Bitmap drawOverlapsArea = drawOverlapsArea(copy, bitmap);
        copy.recycle();
        return getLayersInOverlap(segmentResult, drawOverlapsArea);
    }

    private static Bitmap drawOverlapsArea(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap requestBitmap = requestBitmap(bitmap.getWidth(), bitmap.getHeight(), null);
        Canvas canvas = new Canvas(requestBitmap);
        Paint paint = new Paint();
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return requestBitmap.copy(Bitmap.Config.ALPHA_8, true);
    }

    public static Bitmap filterAlpha8Layer(byte[] bArr, int i, int i2, List<Integer> list, boolean z) {
        byte b;
        if (list.isEmpty()) {
            return null;
        }
        int i3 = 0;
        for (Integer num : list) {
            int intValue = num.intValue();
            if (intValue > i3) {
                i3 = intValue;
            }
        }
        int i4 = i3 + 1;
        byte[] bArr2 = new byte[i4];
        for (Integer num2 : list) {
            int intValue2 = num2.intValue();
            if (z) {
                b = -1;
            } else {
                b = (byte) intValue2;
            }
            bArr2[intValue2] = b;
        }
        byte[] bArr3 = new byte[bArr.length];
        for (int i5 = 0; i5 < bArr.length; i5++) {
            byte b2 = bArr[i5];
            if (b2 < i4) {
                bArr3[i5] = bArr2[b2];
            }
        }
        Bitmap requestBitmap = requestBitmap(i, i2, Bitmap.Config.ALPHA_8);
        requestBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr3));
        return requestBitmap;
    }

    private static List<OverlapLayer> getLayersInOverlap(SegmentResult segmentResult, Bitmap bitmap) {
        int[] parseLayerArea = EliminateMaskHelper.parseLayerArea(EliminateMaskHelper.convertMaskToByteArray(bitmap), segmentResult.getLayersCapacity());
        ArrayList arrayList = new ArrayList();
        for (SegmentationLayer segmentationLayer : segmentResult.getMaskMetadata().getLayers()) {
            int i = parseLayerArea[segmentationLayer.getMaskFlag()];
            arrayList.add(new OverlapLayer(segmentationLayer, i, ((float) i) / ((float) segmentationLayer.getMaskArea())));
        }
        return arrayList;
    }

    private static Bitmap requestBitmap(int i, int i2, Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        return BitmapUtil.d(i, i2, config);
    }

    public static List<Bitmap> splitAlpha8Layer(byte[] bArr, int i, int i2, List<Integer> list, boolean z) {
        byte[] bArr2;
        byte b;
        cj0.c(TAG, "[splitAlpha8Layer] execute");
        if (list.isEmpty()) {
            return null;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = 0;
        for (Integer num : list) {
            int intValue = num.intValue();
            if (intValue > i3) {
                i3 = intValue;
            }
        }
        int i4 = i3 + 1;
        byte[] bArr3 = new byte[i4];
        byte[][] bArr4 = new byte[i4];
        for (Integer num2 : list) {
            int intValue2 = num2.intValue();
            if (z) {
                b = -1;
            } else {
                b = (byte) intValue2;
            }
            bArr3[intValue2] = b;
            bArr4[intValue2] = new byte[bArr.length];
        }
        Log.d(TAG, "layerTable: " + Arrays.toString(bArr3));
        for (int i5 = 0; i5 < bArr.length; i5++) {
            byte b2 = bArr[i5];
            if (b2 < i4 && (bArr2 = bArr4[b2]) != null) {
                bArr2[i5] = bArr3[b2];
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr5 = bArr4[i6];
            if (bArr5 != null) {
                Bitmap requestBitmap = requestBitmap(i, i2, Bitmap.Config.ALPHA_8);
                requestBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr5));
                arrayList.add(requestBitmap);
            }
        }
        cj0.c(TAG, "[splitAlpha8Layer] cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        return arrayList;
    }
}
