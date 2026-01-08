package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import android.graphics.Rect;

/* compiled from: IRegionDecoder.kt */
/* loaded from: classes10.dex */
public interface qja extends ooa {

    /* compiled from: IRegionDecoder.kt */
    /* loaded from: classes10.dex */
    public static final class a {
    }

    String a();

    void b();

    dsa e(Rect rect, BitmapFactory.Options options, boolean z);

    int getHeight();

    int getWidth();
}
