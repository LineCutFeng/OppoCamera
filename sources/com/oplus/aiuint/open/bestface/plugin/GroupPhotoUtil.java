package com.oplus.aiuint.open.bestface.plugin;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GroupPhotoUtil.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoUtil.kt\ncom/oplus/aiuint/open/bestface/plugin/GroupPhotoUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,143:1\n13644#2,3:144\n*S KotlinDebug\n*F\n+ 1 GroupPhotoUtil.kt\ncom/oplus/aiuint/open/bestface/plugin/GroupPhotoUtil\n*L\n97#1:144,3\n*E\n"})
/* loaded from: classes6.dex */
public final class GroupPhotoUtil {
    public static final GroupPhotoUtil INSTANCE = new GroupPhotoUtil();
    private static final int MAX_FACE_SIZE = 1024;
    private static final int MAX_IMAGE_SIZE = 960;
    private static final String TAG = "GroupPhotoUtil";

    private GroupPhotoUtil() {
    }

    private final float getFaceScale(Integer num, Integer num2) {
        if (num == null) {
            return 1.0f;
        }
        num.intValue();
        if (num2 == null) {
            return 1.0f;
        }
        num2.intValue();
        if (num.intValue() <= 1024 && num2.intValue() <= 1024) {
            return 1.0f;
        }
        float min = Math.min(1024.0f / ((float) num.intValue()), 1024.0f / ((float) num2.intValue()));
        AILog.d(TAG, "[getFaceScale] AIPlugin, scale: " + min);
        return min;
    }

    public static /* synthetic */ Rect outScaleFaceRect$default(GroupPhotoUtil groupPhotoUtil, Rect rect, Bitmap bitmap, float f, float f2, float f3, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 0.1f;
        }
        if ((i & 8) != 0) {
            f2 = 0.0f;
        }
        if ((i & 16) != 0) {
            f3 = 0.01f;
        }
        return groupPhotoUtil.outScaleFaceRect(rect, bitmap, f, f2, f3);
    }

    public final float getImageScale(Integer num, Integer num2) {
        if (num == null) {
            return 1.0f;
        }
        num.intValue();
        if (num2 == null) {
            return 1.0f;
        }
        num2.intValue();
        if (num.intValue() <= 960 && num2.intValue() <= 960) {
            return 1.0f;
        }
        float min = Math.min(960.0f / ((float) num.intValue()), 960.0f / ((float) num2.intValue()));
        AILog.d(TAG, "[getFaceScale] AISDK, scale: " + min);
        return min;
    }

    public final Rect outScaleFaceRect(Rect rect, Bitmap bitmap, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        Rect rect2 = new Rect();
        float f4 = f2 + f;
        float f5 = f4 * ((float) (i3 - i));
        rect2.left = (int) Math.max(((float) i) - f5, 0.0f);
        float f6 = (f + f3) * ((float) (i4 - i2));
        rect2.top = (int) Math.max(((float) i2) - f6, 0.0f);
        rect2.right = Math.min((int) (((float) i3) + f5), width);
        rect2.bottom = Math.min((int) (((float) i4) + f6), height);
        return rect2;
    }

    public final Bitmap resizeImage(Bitmap bitmap) {
        int i;
        Intrinsics.checkNotNullParameter(bitmap, "originalBitmap");
        AILog.d(TAG, "[resizeImage] AISDK, start, originalBitmap: " + bitmap.getWidth() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + bitmap.getHeight());
        int i2 = 960;
        if (Math.max(bitmap.getWidth(), bitmap.getHeight()) <= 960) {
            return bitmap;
        }
        if (bitmap.getWidth() > bitmap.getHeight()) {
            i = (bitmap.getHeight() * 960) / bitmap.getWidth();
        } else {
            i2 = (bitmap.getWidth() * 960) / bitmap.getHeight();
            i = 960;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i2, i, true);
        AILog.d(TAG, "[resizeImage] AISDK, end, resultBitmap: " + createScaledBitmap.getWidth() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + createScaledBitmap.getHeight());
        Intrinsics.checkNotNullExpressionValue(createScaledBitmap, "{\n            val tgtWit…)\n            }\n        }");
        return createScaledBitmap;
    }

    public final PointF[] scalePoint(PointF[] pointFArr, Rect rect) {
        Intrinsics.checkNotNullParameter(pointFArr, "points");
        Intrinsics.checkNotNullParameter(rect, "rect");
        PointF[] pointFArr2 = new PointF[pointFArr.length];
        float faceScale = getFaceScale(Integer.valueOf(rect.right - rect.left), Integer.valueOf(rect.bottom - rect.top));
        int length = pointFArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            PointF pointF = pointFArr[i];
            int i3 = i2 + 1;
            if (pointF != null) {
                float f = pointF.x - ((float) rect.left);
                float f2 = 0.0f;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                float f3 = f * faceScale;
                float f4 = pointF.y - ((float) rect.top);
                if (f4 >= 0.0f) {
                    f2 = f4;
                }
                pointFArr2[i2] = new PointF(f3, f2 * faceScale);
            }
            i++;
            i2 = i3;
        }
        return pointFArr2;
    }
}
