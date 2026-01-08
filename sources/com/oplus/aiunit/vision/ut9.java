package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.SurfaceControl;
import com.oplus.aiunit.vision.px6;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrTransitionScene.kt */
/* loaded from: classes10.dex */
public final class ut9 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ SurfaceControl.Transaction $transaction;
    final /* synthetic */ ot9 this$0;

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $it;
        final /* synthetic */ Bitmap $maskImage;
        final /* synthetic */ Bitmap $sharedImage;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, Bitmap bitmap2, boolean z) {
            super(0);
            this.$maskImage = bitmap;
            this.$sharedImage = bitmap2;
            this.$it = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMask] maskImage:" + this.$maskImage + ", shareImage:" + this.$sharedImage + " result " + this.$it;
        }
    }

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMask], ignore for mask image is null.";
        }
    }

    /* compiled from: HdrTransitionScene.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMask], ignore for session is null.";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ut9(ot9 ot9, SurfaceControl.Transaction transaction) {
        super(0);
        this.this$0 = ot9;
        this.$transaction = transaction;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Bitmap bitmap;
        ot9 ot9 = this.this$0;
        IBrightenSession iBrightenSession = ot9.j;
        if (iBrightenSession == null) {
            kg8.i("HdrTransitionScene", c.INSTANCE, 2);
            return Boolean.FALSE;
        }
        up9 up9 = ot9.b;
        if (up9 == null || (bitmap = up9.f10921a) == null) {
            kg8.i("HdrTransitionScene", b.INSTANCE, 2);
            return Boolean.FALSE;
        }
        Bitmap asShared = bitmap.asShared();
        Intrinsics.checkNotNullExpressionValue(asShared, "asShared(...)");
        Boolean valueOf = Boolean.valueOf(iBrightenSession.O7(this.$transaction, asShared, px6.d.f8730a));
        kg8.i("HdrTransitionScene", new a(bitmap, asShared, valueOf.booleanValue()), 2);
        return valueOf;
    }
}
