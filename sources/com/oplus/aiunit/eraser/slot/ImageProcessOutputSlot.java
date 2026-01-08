package com.oplus.aiunit.eraser.slot;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.data.IBitmap;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.eraser.client.InpaintClientKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImageProcessOutputSlot extends FrameOutputSlot {
    public static final Companion Companion = new Companion(null);

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageProcessOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final Bitmap getExpandMaskResult() {
        Bitmap bitmap;
        String str;
        try {
            IBitmap iBitmap = (IBitmap) getFramePackage().getParamPackage().getParamCallback("result");
            if (iBitmap != null) {
                bitmap = iBitmap.getBitmap();
            } else {
                bitmap = null;
            }
            if (bitmap != null) {
                str = InpaintClientKt.toSimpleString(bitmap);
            } else {
                str = null;
            }
            AILog.d("ImageProcessOutputSlot", "getExpandMaskResult() result = " + str);
            return bitmap;
        } catch (Exception e) {
            AILog.e("ImageProcessOutputSlot", "getExpandMaskResult() json error = " + e.getMessage());
            return null;
        }
    }

    public final Bitmap getPostResult() {
        Bitmap bitmap;
        String str;
        try {
            IBitmap iBitmap = (IBitmap) getFramePackage().getParamPackage().getParamCallback("result");
            if (iBitmap != null) {
                bitmap = iBitmap.getBitmap();
            } else {
                bitmap = null;
            }
            if (bitmap != null) {
                str = InpaintClientKt.toSimpleString(bitmap);
            } else {
                str = null;
            }
            AILog.d("ImageProcessOutputSlot", "getPostResult() result = " + str);
            return bitmap;
        } catch (Exception e) {
            AILog.e("ImageProcessOutputSlot", "getPostResult() json error = " + e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.oplus.aiunit.eraser.data.PreProcessResult, T] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.eraser.data.PreProcessResult getPreResult() {
        /*
        // Method dump skipped, instructions count: 278
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.eraser.slot.ImageProcessOutputSlot.getPreResult():com.oplus.aiunit.eraser.data.PreProcessResult");
    }
}
