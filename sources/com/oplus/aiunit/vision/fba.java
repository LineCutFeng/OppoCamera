package com.oplus.aiunit.vision;

import android.view.View;

/* compiled from: IGalleryThumbController.java */
/* loaded from: classes11.dex */
public interface fba {

    /* compiled from: IGalleryThumbController.java */
    /* loaded from: classes11.dex */
    public interface a {
    }

    double getPixelPerMicrosecond();

    int getScrollState();

    @Override // com.oplus.aiunit.vision.fba
    void scrollTo(int i, int i2);

    void setScrollListener(a aVar);

    void setTouchListener(View.OnTouchListener onTouchListener);
}
