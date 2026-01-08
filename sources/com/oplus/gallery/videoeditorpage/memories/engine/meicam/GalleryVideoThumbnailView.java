package com.oplus.gallery.videoeditorpage.memories.engine.meicam;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.oplus.aiunit.vision.fba;

/* loaded from: classes11.dex */
public class GalleryVideoThumbnailView extends LinearLayout implements fba {

    /* renamed from: a  reason: collision with root package name */
    public fba f15666a;

    public GalleryVideoThumbnailView(Context context) {
        super(context);
    }

    @Override // com.oplus.aiunit.vision.fba
    public double getPixelPerMicrosecond() {
        fba fba = this.f15666a;
        if (fba != null) {
            return fba.getPixelPerMicrosecond();
        }
        return 0.0d;
    }

    @Override // com.oplus.aiunit.vision.fba
    public int getScrollState() {
        fba fba = this.f15666a;
        if (fba != null) {
            return fba.getScrollState();
        }
        return 0;
    }

    @Override // android.view.View, com.oplus.aiunit.vision.fba
    public final void scrollTo(int i, int i2) {
        fba fba = this.f15666a;
        if (fba != null) {
            fba.scrollTo(i, i2);
        }
    }

    @Override // com.oplus.aiunit.vision.fba
    public void setScrollListener(fba.a aVar) {
        fba fba = this.f15666a;
        if (fba != null) {
            fba.setScrollListener(aVar);
        }
    }

    public void setThumbController(fba fba) {
        this.f15666a = fba;
    }

    @Override // com.oplus.aiunit.vision.fba
    public void setTouchListener(View.OnTouchListener onTouchListener) {
        fba fba = this.f15666a;
        if (fba != null) {
            fba.setTouchListener(onTouchListener);
        }
    }

    public GalleryVideoThumbnailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GalleryVideoThumbnailView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
