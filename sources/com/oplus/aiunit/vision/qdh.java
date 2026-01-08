package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.widget.seekbar.a;

/* compiled from: PlaybackThumbLineProxySeekbar.kt */
/* loaded from: classes9.dex */
public final class qdh implements a {

    /* renamed from: a  reason: collision with root package name */
    public int f8935a;
    public int b = 10000;
    public a.AbstractC0903a c;

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    public final int getMax() {
        return this.b;
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    public final int getMin() {
        return this.f8935a;
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    public final void setMax(int i) {
        this.b = i;
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    public final void setMin(int i) {
        this.f8935a = i;
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    public final void setOnSeekBarChangeListener(a.AbstractC0903a aVar) {
        this.c = aVar;
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    public final void setProgress(int i, boolean z) {
        a.AbstractC0903a aVar = this.c;
        if (aVar != null) {
            aVar.a(this, i, z);
        }
    }
}
