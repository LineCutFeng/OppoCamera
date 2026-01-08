package com.oplus.aiunit.core.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.oplus.cardwidget.domain.pack.BaseDataPack;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIImage.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/oplus/aiunit/core/utils/AIImage;", "", "()V", "Companion", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AIImage {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AIImage";

    /* compiled from: AIImage.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0003J(\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0007J \u0010\u0014\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0007J\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\fH\u0007J\u0018\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0006H\u0007J \u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0007J \u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/core/utils/AIImage$Companion;", "", "()V", "TAG", "", "calculateSampleSize", "", "width", "height", MasterWatermarkJsonReader.ElementContentChild.TEXTVIEW_MAX_WIDTH, "maxHeight", "calculateScaleSize", "", "dstWidth", "dstHeight", BaseDataPack.KEY_DATA_COMPRESS, "Landroid/graphics/Bitmap;", "bitmap", "maxW", "maxH", "minEdgeScaleToSpecificValue", "specificValue", "scale", "scaled", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        @JvmStatic
        public final int calculateSampleSize(int i, int i2, int i3, int i4) {
            int i5;
            if (i > i3 || i2 > i4) {
                i5 = 2;
                while (true) {
                    if (i / i5 <= i3 && i2 / i5 <= i4) {
                        break;
                    }
                    i5 *= 2;
                }
            } else {
                i5 = 1;
            }
            AILog.d(AIImage.TAG, "calculateSampleSize " + i5);
            return i5;
        }

        private final float calculateScaleSize(int i, int i2, int i3, int i4) {
            float f;
            float f2 = 1.0f;
            if (i == i3) {
                f = 1.0f;
            } else {
                f = (((float) i3) * 1.0f) / ((float) i);
            }
            if (i2 != i4) {
                f2 = (((float) i4) * 1.0f) / ((float) i2);
            }
            if (f <= f2) {
                f = f2;
            }
            AILog.d(AIImage.TAG, "calculateScaleSize " + f);
            return f;
        }

        @JvmStatic
        public final Bitmap compress(Bitmap bitmap, int i, int i2) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            int calculateSampleSize = calculateSampleSize(bitmap.getWidth(), bitmap.getHeight(), i, i2);
            if (calculateSampleSize <= 1) {
                return bitmap;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    options.inSampleSize = calculateSampleSize;
                    options.inJustDecodeBounds = false;
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
                    Intrinsics.checkNotNullExpressionValue(decodeByteArray, "decodeByteArray(...)");
                    try {
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                    } catch (IOException e) {
                        AILog.e(AIImage.TAG, "compress close err: " + e.getMessage());
                    }
                    AILog.d(AIImage.TAG, "compress from [" + bitmap.getWidth() + ", " + bitmap.getHeight() + "] to [" + decodeByteArray.getWidth() + ", " + decodeByteArray.getHeight() + ']');
                    return decodeByteArray;
                } catch (Exception e2) {
                    AILog.e(AIImage.TAG, "compress error: " + e2.getMessage());
                    try {
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                    } catch (IOException e3) {
                        AILog.e(AIImage.TAG, "compress close err: " + e3.getMessage());
                    }
                    AILog.d(AIImage.TAG, "compress from [" + bitmap.getWidth() + ", " + bitmap.getHeight() + "] to [" + bitmap.getWidth() + ", " + bitmap.getHeight() + ']');
                    return bitmap;
                }
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.flush();
                    byteArrayOutputStream.close();
                } catch (IOException e4) {
                    AILog.e(AIImage.TAG, "compress close err: " + e4.getMessage());
                }
                AILog.d(AIImage.TAG, "compress from [" + bitmap.getWidth() + ", " + bitmap.getHeight() + "] to [" + bitmap.getWidth() + ", " + bitmap.getHeight() + ']');
                throw th;
            }
        }

        @JvmStatic
        public final float minEdgeScaleToSpecificValue(int i, int i2, int i3) {
            if (i > i2) {
                i = i2;
            }
            if (i > 0) {
                return (((float) i) * 1.0f) / ((float) i3);
            }
            return 0.0f;
        }

        @JvmStatic
        public final Bitmap scale(Bitmap bitmap, int i) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            float minEdgeScaleToSpecificValue = minEdgeScaleToSpecificValue(bitmap.getWidth(), bitmap.getHeight(), i);
            if (minEdgeScaleToSpecificValue <= 1.0f) {
                return bitmap;
            }
            return scale(bitmap, 1.0f / minEdgeScaleToSpecificValue);
        }

        @JvmStatic
        public final Bitmap scaled(Bitmap bitmap, int i, int i2) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
                return bitmap;
            }
            float calculateScaleSize = calculateScaleSize(bitmap.getWidth(), bitmap.getHeight(), i, i2);
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (((float) bitmap.getWidth()) * calculateScaleSize), (int) (((float) bitmap.getHeight()) * calculateScaleSize), true);
            Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(...)");
            return createScaledBitmap;
        }

        private Companion() {
        }

        @JvmStatic
        public final Bitmap scale(Bitmap bitmap, int i, int i2) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            int calculateSampleSize = calculateSampleSize(bitmap.getWidth(), bitmap.getHeight(), i, i2);
            if (calculateSampleSize <= 1) {
                return bitmap;
            }
            return scale(bitmap, 1.0f / ((float) calculateSampleSize));
        }

        @JvmStatic
        public final Bitmap scale(Bitmap bitmap, float f) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Matrix matrix = new Matrix();
            matrix.postScale(f, f);
            try {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                StringBuilder sb = new StringBuilder("scale from [");
                sb.append(bitmap.getWidth());
                sb.append(", ");
                sb.append(bitmap.getHeight());
                sb.append("] to [");
                Integer num = null;
                sb.append(createBitmap != null ? Integer.valueOf(createBitmap.getWidth()) : null);
                sb.append(", ");
                if (createBitmap != null) {
                    num = Integer.valueOf(createBitmap.getHeight());
                }
                sb.append(num);
                sb.append("]. scale = ");
                sb.append(f);
                AILog.d(AIImage.TAG, sb.toString());
                Intrinsics.checkNotNull(createBitmap);
                return createBitmap;
            } catch (Exception unused) {
                return bitmap;
            }
        }
    }

    @JvmStatic
    private static final int calculateSampleSize(int i, int i2, int i3, int i4) {
        return Companion.calculateSampleSize(i, i2, i3, i4);
    }

    @JvmStatic
    public static final Bitmap compress(Bitmap bitmap, int i, int i2) {
        return Companion.compress(bitmap, i, i2);
    }

    @JvmStatic
    public static final float minEdgeScaleToSpecificValue(int i, int i2, int i3) {
        return Companion.minEdgeScaleToSpecificValue(i, i2, i3);
    }

    @JvmStatic
    public static final Bitmap scale(Bitmap bitmap, float f) {
        return Companion.scale(bitmap, f);
    }

    @JvmStatic
    public static final Bitmap scaled(Bitmap bitmap, int i, int i2) {
        return Companion.scaled(bitmap, i, i2);
    }

    @JvmStatic
    public static final Bitmap scale(Bitmap bitmap, int i) {
        return Companion.scale(bitmap, i);
    }

    @JvmStatic
    public static final Bitmap scale(Bitmap bitmap, int i, int i2) {
        return Companion.scale(bitmap, i, i2);
    }
}
