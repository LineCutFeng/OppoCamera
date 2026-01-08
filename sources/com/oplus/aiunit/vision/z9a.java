package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;

/* compiled from: IExportVideoEngine.kt */
/* loaded from: classes9.dex */
public interface z9a extends AutoCloseable {
    int M2(String str, ok7 ok7, boolean z);

    boolean a2(Context context, Uri uri, long j, long j2, fin fin);

    void d1(Rect rect);

    void d5(ejn ejn);

    void h8();

    void p7(float f, RectF rectF);

    void reset();

    void x0(Uri uri, long j, long j2, long j3, long j4);
}
