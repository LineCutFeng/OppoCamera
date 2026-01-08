package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpritesTextureData.kt */
/* loaded from: classes7.dex */
public final class w4l {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f11556a;
    public final Rect b;

    public w4l(Bitmap bitmap, Rect rect) {
        Intrinsics.checkNotNullParameter(bitmap, "mBitmap");
        Intrinsics.checkNotNullParameter(rect, "mRect");
        this.f11556a = bitmap;
        this.b = rect;
    }
}
