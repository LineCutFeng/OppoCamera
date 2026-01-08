package com.oplus.gallery.olivesdk.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.aiunit.vision.ega;
import com.oplus.aiunit.vision.mpd;
import com.oplus.gallery.olivesdk.util.GLog;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class SurfaceOliveVideoView extends SurfaceView implements ega {

    /* renamed from: a  reason: collision with root package name */
    public mpd f14298a;

    /* loaded from: classes9.dex */
    public static final class a implements SurfaceHolder.Callback {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ SurfaceOliveVideoView f14299a;

        public a(SurfaceOliveVideoView surfaceOliveVideoView) {
            this.f14299a = surfaceOliveVideoView;
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            GLog.f14265a.b("SurfaceOliveVideoView", "format: " + i + ", width: " + i2 + ", height: " + i3, (Throwable) null);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            FrameLayout.LayoutParams layoutParams;
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            SurfaceOliveVideoView surfaceOliveVideoView = this.f14299a;
            mpd player = surfaceOliveVideoView.getPlayer();
            if (player != null) {
                player.setSurface(surfaceOliveVideoView.getSurface());
            }
            ViewGroup.LayoutParams layoutParams2 = surfaceOliveVideoView.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.gravity = 17;
                surfaceOliveVideoView.setLayoutParams(layoutParams);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            Intrinsics.checkNotNullParameter(surfaceHolder, "holder");
            mpd player = this.f14299a.getPlayer();
            if (player != null) {
                player.setSurface(null);
            }
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SurfaceOliveVideoView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* access modifiers changed from: private */
    public final Surface getSurface() {
        Surface surface = getHolder().getSurface();
        if (surface.isValid()) {
            return surface;
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ega
    public final boolean b() {
        mpd player = getPlayer();
        if (player == null) {
            return false;
        }
        return player.a();
    }

    public mpd getPlayer() {
        return this.f14298a;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        mpd player = getPlayer();
        int i4 = 0;
        if (player == null) {
            i3 = 0;
        } else {
            i3 = player.getVideoWidth();
        }
        mpd player2 = getPlayer();
        if (player2 != null) {
            i4 = player2.getVideoHeight();
        }
        if (i3 <= 0 || i4 <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        double d = (double) size;
        double d2 = (double) size2;
        double d3 = (double) i3;
        double d4 = (double) i4;
        if (d / d2 > d3 / d4) {
            size = (int) ((d2 * d3) / d4);
        } else {
            size2 = (int) ((d * d4) / d3);
        }
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // com.oplus.aiunit.vision.ega
    public void setPlayer(mpd mpd) {
        if (!Intrinsics.areEqual(mpd, this.f14298a)) {
            this.f14298a = mpd;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SurfaceOliveVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        getHolder().addCallback(new a(this));
    }

    @Override // com.oplus.aiunit.vision.upa
    public View getView() {
        return this;
    }
}
