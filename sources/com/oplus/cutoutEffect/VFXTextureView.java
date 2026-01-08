package com.oplus.cutoutEffect;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VFXTextureView.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\bB\u0013\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010B\u001d\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000f\u0010\u0013B%\b\u0016\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0015J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/oplus/cutoutEffect/VFXTextureView;", "Landroid/view/TextureView;", "Landroid/view/TextureView$SurfaceTextureListener;", "", "value", "", "setEffectType", "Lcom/oplus/cutoutEffect/VFXNative;", com.baidu.mapauto.auth.net.a.b, "Lcom/oplus/cutoutEffect/VFXNative;", "getVfxEngine", "()Lcom/oplus/cutoutEffect/VFXNative;", "vfxEngine", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "CutoutEffect_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes7.dex */
public final class VFXTextureView extends TextureView implements TextureView.SurfaceTextureListener {

    /* renamed from: a  reason: collision with root package name */
    public final VFXNative f13287a;
    public int b;
    public int c;
    public a d;
    public final String e;

    /* compiled from: VFXTextureView.kt */
    /* loaded from: classes7.dex */
    public interface a {
        void a();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public VFXTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
        Intrinsics.checkNotNull(context);
        this.f13287a = new VFXNative();
        this.e = "1.0.0_LOS";
        setSurfaceTextureListener(this);
        setOpaque(false);
    }

    public final VFXNative getVfxEngine() {
        return this.f13287a;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        Log.d("CutoutEffect", "[Version:" + this.e + "] SurfaceTextureAvailable");
        this.f13287a.f(new Surface(surfaceTexture), i, i2);
        this.b = i;
        this.c = i2;
        a aVar = this.d;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        Log.d("CutoutEffect", "[Version:" + this.e + "] onSurfaceTextureDestroyed");
        VFXNative vFXNative = this.f13287a;
        vFXNative.h();
        vFXNative.b();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        Log.e("CutoutEffect", "onSurfaceTextureSizeChanged");
        if (this.b != i || this.c != i2) {
            this.b = i;
            this.c = i2;
            this.f13287a.f(new Surface(surfaceTexture), i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
    }

    public final void setEffectType(int i) {
        this.f13287a.e(i);
    }

    public VFXTextureView(Context context) {
        this(context, null);
    }

    public VFXTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
