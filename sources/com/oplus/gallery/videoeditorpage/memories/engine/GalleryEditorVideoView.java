package com.oplus.gallery.videoeditorpage.memories.engine;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.gallery.framework.abilities.videoedit.data.VideoRatio;
import com.oplus.gallery.videoeditorpage.memories.engine.meicam.MeicamVideoView;
import com.oplus.gallery.videoeditorpage.memories.ui.VideoSubTitleEditTextView;

/* loaded from: classes11.dex */
public class GalleryEditorVideoView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public MeicamVideoView f15664a;
    public VideoSubTitleEditTextView b;
    public int h;
    public int i;
    public int j;
    public int k;
    public float c = 0.0f;
    public float d = 0.0f;
    public VideoRatio e = new VideoRatio();
    public VideoRatio f = new VideoRatio();
    public boolean g = true;
    public boolean l = false;

    public GalleryEditorVideoView(Context context) {
        super(context);
    }

    public static void b(View view, float f, float f2) {
        if (view != null && f > 0.0f && f2 > 0.0f) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(0, 0);
            }
            layoutParams.width = (int) f;
            layoutParams.height = (int) f2;
            layoutParams.gravity = 17;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void a(VideoRatio videoRatio) {
        if (this.g) {
            this.e = videoRatio;
            float[] calculateFitSize = VideoRatio.calculateFitSize(this.e, (float) ((getWidth() - getPaddingLeft()) - getPaddingRight()), (float) ((getHeight() - getPaddingTop()) - getPaddingBottom()));
            float f = calculateFitSize[0];
            this.c = f;
            float f2 = calculateFitSize[1];
            this.d = f2;
            b(this.f15664a, f, f2);
            b(this.b, this.c, this.d);
        }
    }

    public Rect getCutSelectRect() {
        return null;
    }

    public VideoRatio getCutViewRatio() {
        return this.f;
    }

    public SurfaceView getSurfaceView() {
        return this.f15664a;
    }

    @Override // android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z || this.l) {
            this.l = false;
            a(this.e);
        }
    }

    public void setFillMode(int i) {
        MeicamVideoView meicamVideoView = this.f15664a;
        if (meicamVideoView != null) {
            meicamVideoView.setFillMode(i);
        }
    }

    public void setGalleryVideoSubTitleEditTextView(VideoSubTitleEditTextView videoSubTitleEditTextView) {
        this.b = videoSubTitleEditTextView;
        if (this.g) {
            b(videoSubTitleEditTextView, this.c, this.d);
        }
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        boolean z;
        if (this.h == i && this.i == i2 && this.j == i3 && this.k == i4) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.h = i;
            this.i = i2;
            this.j = i3;
            this.k = i4;
            this.l = true;
        }
        super.setPadding(i, i2, i3, i4);
    }

    public void setSyncVideoViewSize(boolean z) {
        this.g = z;
    }

    public GalleryEditorVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GalleryEditorVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
    }
}
