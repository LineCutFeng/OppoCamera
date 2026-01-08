package com.oplus.gallery.olivesdk.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.aiunit.vision.ega;
import com.oplus.aiunit.vision.mpd;
import com.oplus.gallery.olivesdk.util.GLog;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class TextureOliveVideoView extends TextureView implements ega {

    /* renamed from: a  reason: collision with root package name */
    public mpd f14300a;
    public Surface b;

    /* loaded from: classes9.dex */
    public static final class a implements TextureView.SurfaceTextureListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ TextureOliveVideoView f14301a;

        public a(TextureOliveVideoView textureOliveVideoView) {
            this.f14301a = textureOliveVideoView;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            FrameLayout.LayoutParams layoutParams;
            boolean z;
            Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
            TextureOliveVideoView textureOliveVideoView = this.f14301a;
            mpd player = textureOliveVideoView.getPlayer();
            if (player != null) {
                player.setSurface(textureOliveVideoView.getSurface());
            }
            ViewGroup.LayoutParams layoutParams2 = textureOliveVideoView.getLayoutParams();
            FrameLayout.LayoutParams layoutParams3 = null;
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                if (layoutParams.gravity != 17) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    layoutParams3 = layoutParams;
                }
                if (layoutParams3 != null) {
                    layoutParams3.gravity = 17;
                    textureOliveVideoView.setLayoutParams(layoutParams3);
                }
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
            mpd player = this.f14301a.getPlayer();
            if (player == null) {
                return true;
            }
            player.setSurface(null);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
            GLog.f14265a.b("TextureOliveVideoView", "onSurfaceTextureSizeChanged, width: " + i + ", height: " + i2, (Throwable) null);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextureOliveVideoView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* access modifiers changed from: private */
    public final Surface getSurface() {
        Surface surface = this.b;
        if (surface != null) {
            return surface;
        }
        if (isAvailable()) {
            this.b = new Surface(getSurfaceTexture());
        }
        return this.b;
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
        return this.f14300a;
    }

    @Override // android.view.View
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
        if (!Intrinsics.areEqual(mpd, this.f14300a)) {
            if (mpd != null) {
                mpd.setSurface(null);
            }
            this.f14300a = mpd;
            if (mpd != null) {
                mpd.setSurface(getSurface());
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TextureOliveVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setSurfaceTextureListener(new a(this));
    }

    @Override // com.oplus.aiunit.vision.upa
    public View getView() {
        return this;
    }
}
