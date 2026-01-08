package com.oplus.gallery.framework.abilities.hardware.hdr;

import android.graphics.Bitmap;
import android.view.SurfaceControl;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.px6;
import com.oplus.aiunit.vision.rx6;
import com.oplus.gallery.framework.abilities.hardware.hdr.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MaskAnimationManager.kt */
/* loaded from: classes9.dex */
public final class f implements d.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SurfaceControl f14156a;
    public final /* synthetic */ SurfaceControl.Transaction b;
    public final /* synthetic */ int c;
    public final /* synthetic */ px6 d;
    public final /* synthetic */ MaskAnimationManager e;
    public final /* synthetic */ int f;

    /* compiled from: MaskAnimationManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ int $surfaceKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2) {
            super(0);
            this.$surfaceKey = i;
            this.$index = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onAnimationEnd,surfaceKey:" + this.$surfaceKey + ",index:" + this.$index;
        }
    }

    public f(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int i, px6 px6, MaskAnimationManager maskAnimationManager, int i2) {
        this.f14156a = surfaceControl;
        this.b = transaction;
        this.c = i;
        this.d = px6;
        this.e = maskAnimationManager;
        this.f = i2;
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.hdr.d.b
    public final void a(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        rx6.c(this.f14156a, this.b, bitmap, this.c, this.d);
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.hdr.d.b
    public final void onAnimationEnd() {
        MaskAnimationManager maskAnimationManager = this.e;
        int i = this.f;
        int i2 = this.c;
        maskAnimationManager.b(i, i2);
        kg8.c("MaskAnimationManager", 3, new a(i, i2));
    }
}
