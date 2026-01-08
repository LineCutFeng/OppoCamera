package com.oplus.gallery.photo_page.widget.seekbar;

import androidx.annotation.MainThread;

/* compiled from: ISeekBar.kt */
/* loaded from: classes8.dex */
public interface a {
    public static final /* synthetic */ int N = 0;

    /* compiled from: ISeekBar.kt */
    /* renamed from: com.oplus.gallery.photo_page.widget.seekbar.a$a  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public interface AbstractC0903a {
        void a(a aVar, int i, boolean z);

        void b(a aVar);

        void c(a aVar);
    }

    int getMax();

    int getMin();

    @MainThread
    void setMax(int i);

    @MainThread
    void setMin(int i);

    void setOnSeekBarChangeListener(AbstractC0903a aVar);

    @MainThread
    void setProgress(int i, boolean z);
}
