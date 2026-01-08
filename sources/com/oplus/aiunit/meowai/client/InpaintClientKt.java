package com.oplus.aiunit.meowai.client;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toSimpleString", "", "Landroid/graphics/Bitmap;", "Detector_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class InpaintClientKt {
    public static final String toSimpleString(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        return "(" + bitmap.getWidth() + ", " + bitmap.getHeight() + ", " + bitmap.getConfig() + ')';
    }
}
