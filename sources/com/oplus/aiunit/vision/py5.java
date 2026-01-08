package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.SurfaceControl;
import com.oplus.aiunit.vision.px6;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DualImageHdrMode.kt */
/* loaded from: classes10.dex */
public final class py5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ SurfaceControl.Transaction $transaction;
    final /* synthetic */ ey5 this$0;

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMask], grayImage is recycle.";
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ Bitmap $maskImage;
        final /* synthetic */ Bitmap $sharedImage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, Bitmap bitmap2, boolean z) {
            super(0);
            this.$maskImage = bitmap;
            this.$sharedImage = bitmap2;
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMask] setMaskImage maskImage:" + this.$maskImage + ", shareImage:" + this.$sharedImage + " result " + this.$it;
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMask], grayImage is null.";
        }
    }

    /* compiled from: DualImageHdrMode.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMask], brightenSession is null.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public py5(ey5 ey5, SurfaceControl.Transaction transaction) {
        super(0);
        this.this$0 = ey5;
        this.$transaction = transaction;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Bitmap f;
        ey5 ey5 = this.this$0;
        IBrightenSession iBrightenSession = ey5.g;
        if (iBrightenSession == null) {
            kg8.H("DualImageHdrMode", 3, d.INSTANCE);
            return;
        }
        rba rba = ey5.e;
        if (rba == null || (f = rba.f()) == null) {
            kg8.H("DualImageHdrMode", 3, c.INSTANCE);
        } else if (f.isRecycled()) {
            kg8.H("DualImageHdrMode", 3, a.INSTANCE);
        } else {
            Bitmap asShared = f.asShared();
            Intrinsics.checkNotNullExpressionValue(asShared, "asShared(...)");
            kg8.c("DualImageHdrMode", 3, new b(f, asShared, iBrightenSession.O7(this.$transaction, asShared, px6.d.f8730a)));
        }
    }
}
