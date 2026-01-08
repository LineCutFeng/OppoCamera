package com.oplus.cutoutEffect;

import android.graphics.Bitmap;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Sprite.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\u0018\u00002\u00020\u0001J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H JC\u0010\u0012\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H J;\u0010\u0019\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H ¨\u0006\u001a"}, d2 = {"Lcom/oplus/cutoutEffect/Sprite;", "", "", "mHandle", "", "mIndexID", "", "mArray", "", "nativeSpriteOutLinePos", "handle", "Landroid/graphics/Bitmap;", "bitmap", "targetW", "targetH", "id", "offsetPosX", "offsetPosY", "nativeSpriteTexture", "", "isEnable", "edgeLightEnable", "antsLineEnable", "", "propertyArray", "nativeSpriteProperty", "CutoutEffect_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes7.dex */
public final class Sprite {

    /* renamed from: a  reason: collision with root package name */
    public float f13285a;
    public float b;
    public boolean j;
    public boolean k;
    public final VFXNative o;
    public final int p;
    public float c = 1.0f;
    public float d = 1.0f;
    public float e = 0.69f;
    public float f = 0.5f;
    public float g = 1.0f;
    public float h = 300.0f;
    public boolean i = true;
    public float l = 1.0f;
    public float m = 1.0f;
    public final String n = "CutoutEffect";

    public Sprite(VFXNative vFXNative, int i) {
        Intrinsics.checkNotNullParameter(vFXNative, "mEngine");
        this.o = vFXNative;
        this.p = i;
    }

    public static float a(float f) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 1.0f;
            if (f <= 1.0f) {
                return f;
            }
        }
        return f2;
    }

    private final native void nativeSpriteOutLinePos(long j, int i, int[] iArr);

    private final native void nativeSpriteProperty(long j, int i, boolean z, boolean z2, boolean z3, float[] fArr);

    private final native void nativeSpriteTexture(long j, Bitmap bitmap, int i, int i2, int i3, int i4, int i5);

    public final void b(Bitmap bitmap, int i, int i2, int i3, int i4) {
        nativeSpriteTexture(this.o.f13286a, bitmap, i, i2, this.p, i3, i4);
    }

    public final void c(float f) {
        this.d = a(f);
    }

    public final void d(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "mArray");
        long j = this.o.f13286a;
        if (j != 0) {
            nativeSpriteOutLinePos(j, this.p, iArr);
        } else {
            Log.e(this.n, "setOutLinePosArray:CutoutEffect not available");
        }
    }

    public final void e() {
        long j = this.o.f13286a;
        if (j != 0) {
            nativeSpriteProperty(j, this.p, this.i, this.j, this.k, new float[]{this.f13285a, this.b, this.e, this.f, this.g, this.h, 0.0f, this.d, this.l, this.m, this.c});
        } else {
            Log.e(this.n, "updateProperty: CutoutEffect not available");
        }
    }
}
