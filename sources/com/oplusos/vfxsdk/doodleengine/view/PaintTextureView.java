package com.oplusos.vfxsdk.doodleengine.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import com.oplus.aiunit.vision.al2;
import com.oplusos.vfxsdk.doodleengine.util.PaintInstance;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaintTextureView.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B#\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000fB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u0010J\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¨\u0006\u0011"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/view/PaintTextureView;", "Landroid/view/TextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lcom/oplusos/vfxsdk/doodleengine/util/PaintInstance;", "paintInstance", "", "setPaintInstance", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class PaintTextureView extends TextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: a  reason: collision with root package name */
    public PaintInstance f16299a;
    public Surface b;
    public boolean c;
    public boolean d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PaintTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        setSurfaceTextureListener(this);
    }

    public final void a() {
        boolean z;
        Trace.beginSection("TextureView.activateSurface");
        StringBuilder sb = new StringBuilder("Life Cycle, activate surface of TextureView: mActivated: ");
        sb.append(this.c);
        sb.append(", mSurface: ");
        if (this.b != null) {
            z = true;
        } else {
            z = false;
        }
        al2.a(sb, z, "PAINT:PaintTextureView");
        if (!this.c && this.b != null) {
            setVisibility(0);
            this.c = true;
            PaintInstance paintInstance = this.f16299a;
            if (paintInstance != null) {
                Surface surface = this.b;
                Intrinsics.checkNotNull(surface);
                PaintInstance.surfaceCreated$default(paintInstance, surface, false, 2, null);
            }
        }
        Trace.endSection();
    }

    public final void b() {
        Trace.beginSection("TextureView.deactivateSurface");
        al2.a(new StringBuilder("Life Cycle, deactivate surface of TextureView, mActivated: "), this.c, "PAINT:PaintTextureView");
        if (this.c) {
            setVisibility(4);
            this.c = false;
        }
        Trace.endSection();
    }

    public final void c() {
        Trace.beginSection("TextureView.destroySurface");
        if (this.c) {
            Log.d("PAINT:PaintTextureView", "Life Cycle, destroy surface of TextureView");
            this.c = false;
            PaintInstance paintInstance = this.f16299a;
            if (paintInstance != null) {
                paintInstance.destroySurface();
            }
        }
        Trace.endSection();
    }

    public final void d(boolean z) {
        this.d = z;
        al2.a(new StringBuilder("enableSurface, mEnabled: "), this.d, "PAINT:PaintTextureView");
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.d("PAINT:PaintTextureView", "Life Cycle, onDetachedFromWindow");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        al2.a(new StringBuilder("Life Cycle, onSurfaceTextureAvailable, mEnabled: "), this.d, "PAINT:PaintTextureView");
        Surface surface = this.b;
        if (surface != null) {
            surface.release();
        }
        this.b = new Surface(surfaceTexture);
        if (this.d) {
            a();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        Log.d("PAINT:PaintTextureView", "Life Cycle, onSurfaceTextureDestroyed");
        c();
        Surface surface = this.b;
        if (surface != null) {
            surface.release();
        }
        this.b = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        PaintInstance paintInstance;
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        StringBuilder sb = new StringBuilder("Life Cycle, onSurfaceTextureSizeChanged: ");
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        sb.append(", mEnabled: ");
        sb.append(this.d);
        sb.append(", mActivated: ");
        al2.a(sb, this.c, "PAINT:PaintTextureView");
        Surface surface = this.b;
        if (surface != null) {
            surface.release();
        }
        Surface surface2 = new Surface(surfaceTexture);
        this.b = surface2;
        if (this.d && this.c && (paintInstance = this.f16299a) != null) {
            Intrinsics.checkNotNull(surface2);
            PaintInstance.surfaceChanged$default(paintInstance, surface2, false, 2, null);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
    }

    public final void setPaintInstance(PaintInstance paintInstance) {
        this.f16299a = paintInstance;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PaintTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public PaintTextureView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
