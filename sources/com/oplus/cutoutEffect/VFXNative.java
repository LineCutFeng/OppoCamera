package com.oplus.cutoutEffect;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.Surface;
import com.oplus.aiunit.vision.w4l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VFXNative.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H J\u0019\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H J\u0019\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H J\u0019\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH J\u0011\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H J+\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H J\u0011\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H J\u0011\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H J\u0011\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0004H ¨\u0006\u001b"}, d2 = {"Lcom/oplus/cutoutEffect/VFXNative;", "", "Landroid/content/res/AssetManager;", "assetManager", "", "nativeInit", "handle", "", "type", "", "nativeEffectType", "spriteNum", "nativeCreateScene", "", "alpha", "nativeSetBGAlpha", "nativeDestroy", "Landroid/view/Surface;", "surface", "width", "height", "nativeSetSurface", "nativeDestroySurface", "nativeStartAnimator", "nativeStopAnimator", "<init>", "()V", "CutoutEffect_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes7.dex */
public final class VFXNative {

    /* renamed from: a  reason: collision with root package name */
    public long f13286a;
    public boolean b;
    public boolean c;
    public final ArrayList<Sprite> d = new ArrayList<>();

    static {
        System.loadLibrary("CutoutEffect");
    }

    private final native void nativeCreateScene(long j, int i);

    private final native void nativeDestroy(long j);

    private final native void nativeDestroySurface(long j);

    private final native void nativeEffectType(long j, int i);

    private final native long nativeInit(AssetManager assetManager);

    private final native void nativeSetBGAlpha(long j, float f);

    private final native void nativeSetSurface(long j, Surface surface, int i, int i2);

    private final native void nativeStartAnimator(long j);

    private final native void nativeStopAnimator(long j);

    public final ArrayList<Sprite> a(ArrayList<w4l> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "inResultData");
        boolean z = this.c;
        ArrayList<Sprite> arrayList2 = this.d;
        if (!z) {
            this.c = true;
            int size = arrayList.size();
            nativeCreateScene(this.f13286a, size);
            for (int i = 0; i < size; i++) {
                Sprite sprite = new Sprite(this, i);
                w4l w4l = arrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(w4l, "inResultData[i]");
                w4l w4l2 = w4l;
                Bitmap bitmap = w4l2.f11556a;
                Rect rect = w4l2.b;
                sprite.b(bitmap, rect.right - rect.left, rect.bottom - rect.top, rect.centerX(), rect.centerY());
                arrayList2.add(sprite);
            }
        }
        return arrayList2;
    }

    public final void b() {
        nativeDestroy(this.f13286a);
        this.f13286a = 0;
    }

    public final void c(AssetManager assetManager) {
        if (!this.b) {
            this.b = true;
            this.f13286a = nativeInit(assetManager);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        if (r3 < 1.0f) goto L_0x000d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(float r3) {
        /*
            r2 = this;
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x000c
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r3 = r0
        L_0x000d:
            long r0 = r2.f13286a
            r2.nativeSetBGAlpha(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.cutoutEffect.VFXNative.d(float):void");
    }

    public final void e(int i) {
        nativeEffectType(this.f13286a, i);
    }

    public final void f(Surface surface, int i, int i2) {
        nativeSetSurface(this.f13286a, surface, i, i2);
    }

    public final void g() {
        nativeStartAnimator(this.f13286a);
    }

    public final void h() {
        nativeStopAnimator(this.f13286a);
    }
}
