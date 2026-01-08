package com.oplus.gallery.videoeditorpage.video.business.wallpaper;

import android.view.View;

/* compiled from: IGalleryThumbController.kt */
/* loaded from: classes11.dex */
public interface b {

    /* compiled from: IGalleryThumbController.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void a(int i);

        void b(int i);
    }

    long a(int i);

    void b();

    double getPixelPerMicrosecond();

    int getScrollState();

    void scrollTo(int i, int i2);

    void setScrollListener(a aVar);

    void setTouchListener(View.OnTouchListener onTouchListener);
}
