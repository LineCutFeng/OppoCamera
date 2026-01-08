package com.oplus.tbluniformeditor.plugins.imagequalityenhance;

import android.graphics.Bitmap;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.cj0;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import com.oplus.tbluniformeditor.common.graphic.ImageUtil;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: ImagePreprocess.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002J\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ \u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J(\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0012H\u0002J(\u0010\u0017\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/imagequalityenhance/ImagePreprocess;", "", "()V", "MAX_LEN", "", "MIN_LEN", "TAG", "", "compressBitmap", "Landroid/graphics/Bitmap;", "bitmap", "targetLen", "process", "isRecommend", "", "scaleBitmap", MapBundleKey.MapObjKey.OBJ_SRC, "scale", "", "filter", MasterWatermarkJsonReader.ElementContentChild.TEXTVIEW_MAX_WIDTH, "maxHeight", "suggestScale", "scaleToSuggestSize", "desireWidth", "desireHeight", "scaleMode", "libimagequalityenhanceplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ImagePreprocess {
    public static final ImagePreprocess INSTANCE = new ImagePreprocess();
    private static final int MAX_LEN = 4096;
    private static final int MIN_LEN = 1024;
    private static final String TAG = "ImagePreprocess";

    private ImagePreprocess() {
    }

    private final Bitmap compressBitmap(Bitmap bitmap, int i) {
        cj0.c(TAG, "[compressBitmap] bitmap size: " + bitmap.getWidth() + " x " + bitmap.getHeight() + ", targetLen " + i);
        return scaleToSuggestSize(bitmap, i, i, 2);
    }

    private final Bitmap scaleBitmap(Bitmap bitmap, int i, int i2, float f) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (i > 0 && i2 > 0 && (width > i || height > i2)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.ENGLISH, "[scaleBitmap] bitmap is too large for canvas to upload, resize from (%d, %d) to (%d, %d)", Arrays.copyOf(new Object[]{Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf((int) (((float) width) * f)), Integer.valueOf((int) (((float) height) * f))}, 4));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            cj0.l(format);
            bitmap = scaleBitmap(bitmap, f, true);
        }
        StringBuilder a2 = bl2.a("scaleBitmap maxWidth = ", i, "maxHeight = ", i2, ",scaledBitmap = ");
        a2.append(bitmap);
        cj0.l(a2.toString());
        return bitmap;
    }

    private final Bitmap scaleToSuggestSize(Bitmap bitmap, int i, int i2, int i3) {
        float f;
        float width = (float) bitmap.getWidth();
        float height = (float) bitmap.getHeight();
        float f2 = (float) i;
        float f3 = (float) i2;
        int i4 = ImageUtil.f16202a;
        if (i3 != 1) {
            if (!(i3 != 2 || width == 0.0f || height == 0.0f || f2 == 0.0f || f3 == 0.0f)) {
                if (width / height <= f2 / f3) {
                    f = f3 / height;
                }
                f = f2 / width;
            }
            f = 1.0f;
        } else {
            if (!(width == 0.0f || height == 0.0f || f2 == 0.0f || f3 == 0.0f)) {
                if (width / height > f2 / f3) {
                    f = f3 / height;
                }
                f = f2 / width;
            }
            f = 1.0f;
        }
        return scaleBitmap(bitmap, i, i2, f);
    }

    public final Bitmap process(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int max = Math.max(bitmap.getWidth(), bitmap.getHeight());
        cj0.c(TAG, "[process] max len: " + max + " isRecommend: " + z);
        if (max <= 1024) {
            return bitmap;
        }
        if (z) {
            return compressBitmap(bitmap, 1024);
        }
        if (max <= 4096) {
            return bitmap;
        }
        return compressBitmap(bitmap, 4096);
    }

    private final Bitmap scaleBitmap(Bitmap bitmap, float f, boolean z) {
        if (f <= 0.0f) {
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) (((float) bitmap.getWidth()) * f), (int) (f * ((float) bitmap.getHeight())), z);
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "createScaledBitmap(\n    …         filter\n        )");
        return createScaledBitmap;
    }
}
