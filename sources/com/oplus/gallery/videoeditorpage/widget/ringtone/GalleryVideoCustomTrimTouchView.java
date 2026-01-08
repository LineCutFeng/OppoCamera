package com.oplus.gallery.videoeditorpage.widget.ringtone;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes11.dex */
public class GalleryVideoCustomTrimTouchView extends GalleryVideoTrimTouchView {
    public int g0;

    public GalleryVideoCustomTrimTouchView(Context context) {
        super(context);
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView
    public final boolean b() {
        if (this.m < 5) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView
    public final void c(float f) {
        float f2 = this.i;
        int i = this.q;
        if (f >= f2 - ((float) (i * 2))) {
            float f3 = this.j;
            if (f <= ((float) (i * 2)) + f3) {
                this.m = 3;
                if (f >= f2 - ((float) (i * 2)) && f <= f2 + ((float) i)) {
                    this.m = 1;
                    this.n = false;
                }
                if (f >= f3 - ((float) i) && f <= f3 + ((float) (i * 2))) {
                    this.m = 2;
                    this.n = false;
                    return;
                }
                return;
            }
        }
        this.m = 4;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView
    public final int d(boolean z) {
        if (!z) {
            return this.e * 2;
        }
        return 0;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView
    public final boolean f() {
        return this.o;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView
    public final boolean g() {
        if (this.m != 4) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView
    public float getMaxTrimContentWidth() {
        return (float) this.p;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.ringtone.GalleryVideoTrimTouchView
    public int getRightBorderLimit() {
        return this.g0;
    }

    public GalleryVideoCustomTrimTouchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GalleryVideoCustomTrimTouchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
