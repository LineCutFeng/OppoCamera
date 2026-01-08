package com.oplus.aiunit.aikit.base.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.nl;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Base64;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BitmapUtil {
    private static final String TAG = "BitmapUtils";
    public static final int kMaxChannelValue = 262143;
    private static int mGenerateName;
    public static final BitmapUtil INSTANCE = new BitmapUtil();
    private static final HashMap<String, Integer> sBmpPrefixIndexMap = new HashMap<>();

    private BitmapUtil() {
    }

    private final int YUV2RGB(int i, int i2, int i3) {
        int i4 = i - 16;
        int i5 = i2 - 128;
        int i6 = i3 - 128;
        if (i4 < 0) {
            i4 = 0;
        }
        int i7 = i4 * 1192;
        return ((((int) Math.min(262143.0d, Math.max(0.0d, (double) ((i6 * 1634) + i7)))) << 6) & 16711680) | ViewCompat.MEASURED_STATE_MASK | ((((int) Math.min(262143.0d, Math.max(0.0d, (double) ((i7 - (i6 * 833)) - (i5 * 400))))) >> 2) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((((int) Math.min(262143.0d, Math.max(0.0d, (double) ((i5 * 2066) + i7)))) >> 10) & 255);
    }

    private final void addPixelValue(int i, ByteBuffer byteBuffer, int i2, int i3) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if ((i2 & 128) == 128) {
            z = true;
        } else {
            z = false;
        }
        if ((i2 & 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i2 & 2) == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i2 & 4) == 4) {
            z4 = true;
        }
        if (z2 && !z) {
            byteBuffer.putFloat(((float) ((i & 255) - i3)) * 0.0078125f);
            byteBuffer.putFloat(((float) (((i >> 8) & 255) - i3)) * 0.0078125f);
            byteBuffer.putFloat(((float) (((i >> 16) & 255) - i3)) * 0.0078125f);
        }
        if (z3 && !z) {
            byteBuffer.putFloat(((float) (((i >> 16) & 255) - i3)) * 0.0078125f);
            byteBuffer.putFloat(((float) (((i >> 8) & 255) - i3)) * 0.0078125f);
            byteBuffer.putFloat(((float) ((i & 255) - i3)) * 0.0078125f);
        }
        if (z3 && z) {
            byteBuffer.put((byte) ((i >> 16) & 255));
            byteBuffer.put((byte) ((i >> 8) & 255));
            byteBuffer.put((byte) (i & 255));
        }
        if (z2 && z) {
            byteBuffer.put((byte) (i & 255));
            byteBuffer.put((byte) ((i >> 8) & 255));
            byteBuffer.put((byte) ((i >> 16) & 255));
        }
        if (z4 && z) {
            byteBuffer.put((byte) ((int) ((((double) (i & 255)) * 0.11d) + (((double) ((i >> 8) & 255)) * 0.59d) + (((double) ((i >> 16) & 255)) * 0.3d))));
        }
    }

    private final void argbToNv21(int[] iArr, int i, int i2, byte[] bArr) {
        int i3 = i * i2;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = 0;
            while (i7 < i) {
                int i8 = iArr[i5];
                int i9 = (16711680 & i8) >> 16;
                int i10 = (65280 & i8) >> 8;
                int i11 = i8 & 255;
                int i12 = i10 * TsExtractor.TS_STREAM_TYPE_AC3;
                int a2 = (nl.a(i11, 112, (i9 * -38) - (i10 * 74), 128) >> 8) + 128;
                int i13 = (((((i9 * 112) - (i10 * 94)) - (i11 * 18)) + 128) >> 8) + 128;
                int i14 = i4 + 1;
                bArr[i4] = (byte) ((nl.a(i11, 25, i12 + (i9 * 66), 128) >> 8) + 16);
                if (i6 % 2 == 0 && i5 % 2 == 0 && i3 < bArr.length - 2) {
                    int i15 = i3 + 1;
                    bArr[i3] = (byte) i13;
                    i3 = i15 + 1;
                    bArr[i15] = (byte) a2;
                }
                i5++;
                i7++;
                i4 = i14;
            }
        }
    }

    private final int convertByteToInt(byte[] bArr, int i) {
        return bArr[i] & 255;
    }

    private final String generateCurrentTimeName() {
        return eq.a(new SimpleDateFormat("yyyyMMddHH-mm-ss", Locale.getDefault()).format(new GregorianCalendar().getTime()), ".jpg");
    }

    private final Bitmap.Config getConfig(Bitmap bitmap) {
        Bitmap.Config config = bitmap.getConfig();
        Intrinsics.checkNotNullExpressionValue(config, "getConfig(...)");
        return config;
    }

    private final int nextPowerOf2(int i) {
        if (i <= 0 || i > 1073741824) {
            i--;
        }
        int i2 = (i >> 16) | i;
        int i3 = i2 | (i2 >> 8);
        int i4 = i3 | (i3 >> 4);
        int i5 = i4 | (i4 >> 2);
        return (i5 | (i5 >> 1)) + 1;
    }

    public final Bitmap addPaddingBottomForBitmap(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight() + i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final Bitmap addPaddingForBitmap(Bitmap bitmap, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth() + i + i2, bitmap.getHeight() + i3 + i4, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawBitmap(bitmap, (float) i, (float) i3, (Paint) null);
        return createBitmap;
    }

    public final Bitmap addPaddingLeftForBitmap(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth() + i, bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawBitmap(bitmap, (float) i, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final Bitmap addPaddingLeftRightForBitmap(Bitmap bitmap, int i, int i2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (i == 0 && i2 == 0) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth() + i + i2, bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawBitmap(bitmap, (float) i, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final Bitmap addPaddingRightForBitmap(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth() + i, bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final Bitmap addPaddingTopBottomForBitmap(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (i == 0) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight() + i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawBitmap(bitmap, 0.0f, (float) (i / 2), (Paint) null);
        return createBitmap;
    }

    public final Bitmap addPaddingTopForBitmap(Bitmap bitmap, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight() + i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawBitmap(bitmap, 0.0f, (float) i, (Paint) null);
        return createBitmap;
    }

    public final Bitmap base64ToBitmap(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            byte[] decode = Base64.getDecoder().decode(str);
            Intrinsics.checkNotNullExpressionValue(decode, "decode(...)");
            return BitmapFactory.decodeByteArray(decode, 0, decode.length);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final String bitmap2base64(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap != null) {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        }
        byte[] encode = Base64.getEncoder().encode(byteArrayOutputStream.toByteArray());
        Intrinsics.checkNotNullExpressionValue(encode, "encode(...)");
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        return new String(encode, charset);
    }

    public final byte[] bitmapToByteArray(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public final float calScale(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        if (i > i3 || i2 > i4) {
            if (i > i2) {
                f3 = (float) i3;
                f2 = (float) i;
            } else {
                f3 = (float) i4;
                f2 = (float) i2;
            }
            f = f3 / f2;
        } else {
            f = 1.0f;
        }
        Log.d(TAG, "calScale " + f + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + i + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + i2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + i4);
        return f;
    }

    public final int computeSampleSize(float f) {
        int i = 1;
        if (f <= 0.0f) {
            return 1;
        }
        int intValue = ((Integer) Double.valueOf(Math.ceil((double) (1.0f / f)))).intValue();
        if (1 <= intValue) {
            i = intValue;
        }
        if (i <= 8) {
            return nextPowerOf2(i);
        }
        return ((i + 7) / 8) * 8;
    }

    public final void convertBitmapToByteBuffer(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int[] iArr = new int[bitmap.getHeight() * bitmap.getWidth()];
        if (byteBuffer != null) {
            byteBuffer.rewind();
            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
            int width = bitmap.getWidth();
            int i3 = 0;
            for (int i4 = 0; i4 < width; i4++) {
                int height = bitmap.getHeight();
                for (int i5 = 0; i5 < height; i5++) {
                    i3++;
                    addPixelValue(iArr[i3], byteBuffer, i, i2);
                }
            }
        }
    }

    public final void convertBitmapToByteBufferUint8Gray(Bitmap bitmap, ByteBuffer byteBuffer, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(iArr, "values");
        if (byteBuffer != null) {
            byteBuffer.rewind();
            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
            int i3 = 0;
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = 0;
                while (i5 < i2) {
                    int i6 = i3 + 1;
                    int i7 = iArr[i3];
                    byteBuffer.put((byte) ((int) ((((float) (i7 & 255)) * 0.114f) + (((float) ((i7 >> 8) & 255)) * 0.587f) + (((float) ((i7 >> 16) & 255)) * 0.299f))));
                    i5++;
                    i3 = i6;
                }
            }
        }
    }

    public final byte[] convertRGBBitmapToByteBuffer(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        byte[] bArr = new byte[bitmap.getHeight() * bitmap.getWidth() * 3];
        int[] iArr = new int[bitmap.getHeight() * bitmap.getWidth()];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int height = bitmap.getHeight() * bitmap.getWidth();
        int i = 0;
        for (int i2 = 0; i2 < height; i2++) {
            int i3 = iArr[i2];
            bArr[i] = (byte) ((i3 >> 16) & 255);
            bArr[i + 1] = (byte) ((i3 >> 8) & 255);
            bArr[i + 2] = (byte) (i3 & 255);
            i += 3;
        }
        return bArr;
    }

    public final byte[] convertRGBBitmapToByteBufferInt8(Bitmap bitmap, float f, float f2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        byte[] bArr = new byte[bitmap.getHeight() * bitmap.getWidth() * 3];
        int[] iArr = new int[bitmap.getHeight() * bitmap.getWidth()];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int height = bitmap.getHeight() * bitmap.getWidth();
        int i = 0;
        for (int i2 = 0; i2 < height; i2++) {
            int i3 = iArr[i2];
            bArr[i] = (byte) ((int) ((((float) ((i3 >> 16) & 255)) / f2) + f));
            bArr[i + 1] = (byte) ((int) ((((float) ((i3 >> 8) & 255)) / f2) + f));
            bArr[i + 2] = (byte) ((int) ((((float) (i3 & 255)) / f2) + f));
            i += 3;
        }
        return bArr;
    }

    public final Bitmap convertYToBitmap(byte[] bArr, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        int[] iArr = new int[i * i2];
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i3 * i5;
            int i7 = 0;
            while (i7 < i) {
                int i8 = bArr[i6 + i7] & 255;
                iArr[i4] = i8 | (i8 << 16) | ViewCompat.MEASURED_STATE_MASK | (i8 << 8);
                i7++;
                i4++;
            }
        }
        createBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
        return createBitmap;
    }

    public final void convertYUV420ToARGB8888(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        Intrinsics.checkNotNullParameter(bArr, "yData");
        Intrinsics.checkNotNullParameter(bArr2, "uData");
        Intrinsics.checkNotNullParameter(bArr3, "vData");
        Intrinsics.checkNotNullParameter(iArr, "out");
        int i6 = 0;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = i3 * i7;
            int i9 = (i7 >> 1) * i4;
            int i10 = 0;
            while (i10 < i) {
                int i11 = ((i10 >> 1) * i5) + i9;
                iArr[i6] = YUV2RGB(convertByteToInt(bArr, i8 + i10), convertByteToInt(bArr2, i11), convertByteToInt(bArr3, i11));
                i10++;
                i6++;
            }
        }
    }

    public final Object[] createScaledBitmap(Bitmap bitmap, int i, int i2, int i3) {
        if (bitmap == null) {
            return null;
        }
        Object[] objArr = new Object[2];
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2 && i3 == 0) {
            objArr[0] = bitmap;
            objArr[1] = Float.valueOf(1.0f);
            return objArr;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float min = ((float) ((int) Math.min((double) i, (double) width))) / ((float) width);
        float min2 = ((float) ((int) Math.min((double) i2, (double) height))) / ((float) height);
        if (min >= min2) {
            min = min2;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(min, min);
        matrix.postRotate((float) i3);
        if (bitmap.isRecycled() || bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
            objArr[0] = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        } else {
            Log.d(TAG, "create bitmap");
            objArr[0] = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        }
        objArr[1] = Float.valueOf(min);
        Class<?> cls = objArr.getClass();
        Log.d(TAG, "ret class:" + cls);
        return objArr;
    }

    public final Bitmap cropBitmap(Bitmap bitmap, Bitmap bitmap2, Rect rect) {
        Intrinsics.checkNotNullParameter(bitmap, "oriBitmap");
        Intrinsics.checkNotNullParameter(bitmap2, "pBitmap");
        Intrinsics.checkNotNullParameter(rect, "padRect");
        Log.i(TAG, "cropBitmap");
        Bitmap createBitmap = Bitmap.createBitmap(bitmap2, rect.left, rect.top, bitmap.getWidth(), bitmap.getHeight());
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        return createBitmap;
    }

    public final String encodeImage(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        String encodeToString = android.util.Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        try {
            byteArrayOutputStream.close();
            return encodeToString;
        } catch (IOException e) {
            String message = e.getMessage();
            Intrinsics.checkNotNull(message);
            Log.e(TAG, message);
            return encodeToString;
        }
    }

    public final String generateFiftyTimeName() {
        if (mGenerateName == 50) {
            mGenerateName = 0;
        }
        mGenerateName++;
        return dl2.a("no_", mGenerateName, "_time_", generateCurrentTimeName());
    }

    public final Bitmap getBitmap(ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        byteBuffer.rewind();
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        int i3 = i * i2;
        int[] iArr = new int[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            byte b = byteBuffer.get(i4);
            int i5 = b * 256;
            iArr[i4] = (i5 * 256) + i5 + b + ViewCompat.MEASURED_STATE_MASK;
        }
        createBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
        return createBitmap;
    }

    public final Bitmap getEyeBox(Bitmap bitmap, int[] iArr, float f, float f2, int i, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "srcBitmap");
        Intrinsics.checkNotNullParameter(iArr, "landmarks");
        if (z) {
            int i2 = i / 4;
            int i3 = i2 / 2;
            return Bitmap.createBitmap(bitmap, ((int) (((float) iArr[176]) + f)) - i3, ((int) (((float) iArr[177]) + f2)) - i3, i2, i2);
        }
        int i4 = (int) (((float) iArr[68]) + f);
        int i5 = (int) (((float) iArr[69]) + f2);
        int i6 = i / 4;
        Log.d("Utils:", i4 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + i5);
        int i7 = i6 / 2;
        int i8 = i4 - i7;
        int i9 = 0;
        if (i8 < 0) {
            bitmap = addPaddingLeftForBitmap(bitmap, i7 - i4);
        } else {
            int i10 = i5 - i7;
            if (i10 < 0) {
                bitmap = addPaddingLeftForBitmap(bitmap, i10);
            } else {
                i9 = i10;
                return Bitmap.createBitmap(bitmap, i8, i9, i6, i6);
            }
        }
        i8 = 0;
        return Bitmap.createBitmap(bitmap, i8, i9, i6, i6);
    }

    public final Bitmap getRGBBitmap(ByteBuffer byteBuffer, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        byteBuffer.rewind();
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        int i3 = i * i2;
        int[] iArr = new int[i3];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = i4 + 2;
            if (i6 < i3 * 3) {
                iArr[i5] = (byteBuffer.get(i4 + 1) * 256) + (byteBuffer.get(i4) * 256 * 256) + byteBuffer.get(i6) + ViewCompat.MEASURED_STATE_MASK;
                i5++;
                i4 += 3;
            } else {
                createBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
                return createBitmap;
            }
        }
    }

    public final float getScaleBySideLength(int i, int i2, int i3) {
        float f = (float) i3;
        float f2 = f / ((float) i);
        float f3 = f / ((float) i2);
        if (f2 > f3) {
            return f3;
        }
        return f2;
    }

    public final boolean isBitmapEqual(Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(bitmap, "b1");
        Intrinsics.checkNotNullParameter(bitmap2, "b2");
        return Arrays.equals(bitmapToByteArray(bitmap), bitmapToByteArray(bitmap2));
    }

    public final Bitmap paddingBitmap(Bitmap bitmap, int i) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        new Canvas(createBitmap).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return createBitmap;
    }

    public final Bitmap paddingBitmapRight(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
            return null;
        }
        new Canvas(bitmap).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        return bitmap;
    }

    public final Bitmap resizeBitmap(Bitmap bitmap, int i) {
        if (bitmap == null) {
            Log.e(TAG, "bitmap is null");
            return null;
        }
        Matrix matrix = new Matrix();
        float floatValue = ((Float) Double.valueOf(Math.sqrt((double) (((float) i) / ((float) bitmap.getByteCount()))))).floatValue();
        Log.i(TAG, "compressSize=" + floatValue);
        matrix.postScale(floatValue, floatValue);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0041, code lost:
        if (java.lang.Math.abs((double) r9) <= 45.0d) goto L_0x0043;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap rotateBitmap(android.graphics.Bitmap r8, float r9) {
        /*
            r7 = this;
            if (r8 != 0) goto L_0x0004
            r7 = 0
            return r7
        L_0x0004:
            r7 = 90
            float r7 = (float) r7
            float r7 = r9 - r7
            double r0 = (double) r7
            double r0 = java.lang.Math.abs(r0)
            r2 = 4631530004285489152(0x4046800000000000, double:45.0)
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 > 0) goto L_0x001a
            r9 = 1119092736(0x42b40000, float:90.0)
            goto L_0x0044
        L_0x001a:
            r7 = 180(0xb4, float:2.52E-43)
            float r7 = (float) r7
            float r7 = r9 - r7
            double r0 = (double) r7
            double r0 = java.lang.Math.abs(r0)
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 > 0) goto L_0x0029
            goto L_0x0043
        L_0x0029:
            r7 = 270(0x10e, float:3.78E-43)
            float r7 = (float) r7
            float r7 = r9 - r7
            double r0 = (double) r7
            double r0 = java.lang.Math.abs(r0)
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 > 0) goto L_0x003a
            r9 = -1028390912(0xffffffffc2b40000, float:-90.0)
            goto L_0x0044
        L_0x003a:
            double r0 = (double) r9
            double r0 = java.lang.Math.abs(r0)
            int r7 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r7 > 0) goto L_0x0044
        L_0x0043:
            r9 = 0
        L_0x0044:
            int r3 = r8.getWidth()
            int r4 = r8.getHeight()
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            int r7 = -r3
            float r7 = (float) r7
            r0 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 / r0
            int r1 = -r4
            float r1 = (float) r1
            float r1 = r1 / r0
            r5.postTranslate(r7, r1)
            float r7 = -r9
            r5.postRotate(r7)
            float r7 = (float) r3
            float r7 = r7 / r0
            float r9 = (float) r4
            float r9 = r9 / r0
            r5.postTranslate(r7, r9)
            r1 = 0
            r2 = 0
            r6 = 0
            r0 = r8
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r0, r1, r2, r3, r4, r5, r6)
            java.lang.String r8 = "createBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.aikit.base.utils.BitmapUtil.rotateBitmap(android.graphics.Bitmap, float):android.graphics.Bitmap");
    }

    public final void saveBitmap(Bitmap bitmap, String str, Context context) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "filename");
        if (context != null) {
            File externalFilesDir = context.getExternalFilesDir(null);
            Intrinsics.checkNotNull(externalFilesDir);
            String absolutePath = externalFilesDir.getAbsolutePath();
            StringBuilder a2 = bl2.a("Saving bitmap ", bitmap.getWidth(), SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, bitmap.getHeight(), " to ");
            a2.append(absolutePath);
            a2.append("/");
            a2.append(str);
            Log.i(TAG, a2.toString());
            File file = new File(absolutePath);
            if (!file.mkdirs()) {
                Log.i(TAG, "Make dir failed");
            }
            File file2 = new File(file, str);
            if (file2.exists()) {
                file2.delete();
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 99, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (Exception e) {
                Log.e(TAG, e.toString());
            }
        }
    }

    public final void saveImageData(byte[] bArr, String str, Context context) {
        Intrinsics.checkNotNullParameter(str, "filename");
        if (context != null) {
            File externalFilesDir = context.getExternalFilesDir(null);
            Intrinsics.checkNotNull(externalFilesDir);
            String absolutePath = externalFilesDir.getAbsolutePath();
            Log.i(TAG, "Saving imageData to " + absolutePath + "/" + str);
            File file = new File(absolutePath);
            if (!file.mkdirs()) {
                Log.i(TAG, "Make dir failed");
            }
            File file2 = new File(file, str);
            if (file2.exists()) {
                file2.delete();
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                fileOutputStream.write(bArr);
                fileOutputStream.flush();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileOutputStream, null);
            } catch (Exception e) {
                Log.e(TAG, e.toString());
            }
        }
    }

    public final void saveTimeBitmap(Bitmap bitmap, Context context) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String generateCurrentTimeName = generateCurrentTimeName();
        saveBitmap(bitmap, "time_" + generateCurrentTimeName, context);
    }

    public final byte[] convertBitmapToByteBuffer(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        byte[] bArr = new byte[bitmap.getHeight() * bitmap.getWidth()];
        int[] iArr = new int[bitmap.getHeight() * bitmap.getWidth()];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int height = bitmap.getHeight() * bitmap.getWidth();
        for (int i = 0; i < height; i++) {
            int i2 = iArr[i];
            bArr[i] = (byte) ((int) ((((double) (i2 & 255)) * 0.11d) + (((double) ((i2 >> 8) & 255)) * 0.59d) + (((double) ((i2 >> 16) & 255)) * 0.3d)));
        }
        return bArr;
    }

    public final Bitmap cropBitmap(Bitmap bitmap, RectF rectF) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rectF, "faceRect");
        float f = rectF.left;
        float f2 = rectF.top;
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, (int) f, (int) f2, (int) (rectF.right - f), (int) (rectF.bottom - f2));
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        return createBitmap;
    }

    public final Bitmap paddingBitmap(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
            Log.e(TAG, "backBitmap " + bitmap + " frontBitmap " + bitmap2);
            return null;
        }
        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(copy);
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        Rect rect2 = new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
        Log.d(TAG, "backBitmap " + rect + " frontBitmap " + rect2);
        canvas.drawBitmap(bitmap2, (float) ((bitmap.getWidth() - bitmap2.getWidth()) / 2), (float) ((bitmap.getHeight() - bitmap2.getHeight()) / 2), (Paint) null);
        return copy;
    }

    public final Bitmap resizeBitmap(Bitmap bitmap, int i, int i2) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Log.d(TAG, "resizeBitmap started");
        long currentTimeMillis = System.currentTimeMillis();
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, false);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
        createScaledBitmap.setConfig(Bitmap.Config.ARGB_8888);
        Log.d(TAG, "resizeBitmap stopped, cost " + (System.currentTimeMillis() - currentTimeMillis) + " ms.");
        return createScaledBitmap;
    }

    public final void saveTimeBitmap(Bitmap bitmap, Context context, String str, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(str, "prefix");
        HashMap<String, Integer> hashMap = sBmpPrefixIndexMap;
        if (hashMap.size() > 5) {
            hashMap.clear();
        }
        hashMap.putIfAbsent(str, 0);
        Integer num = hashMap.get(str);
        Intrinsics.checkNotNull(num);
        int intValue = num.intValue();
        if (intValue <= i) {
            int i2 = intValue + 1;
            hashMap.put(str, Integer.valueOf(i2));
            String generateCurrentTimeName = generateCurrentTimeName();
            saveBitmap(bitmap, str + "_" + i2 + "_" + generateCurrentTimeName, context);
        }
    }
}
