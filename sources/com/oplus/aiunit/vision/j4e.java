package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.aiunit.vision.ioa;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class j4e extends Lambda implements Function0<Bitmap> {
    final /* synthetic */ Bitmap $bitmap;

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<ke8, Bitmap> {
        final /* synthetic */ Bitmap $bitmap;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap) {
            super(1);
            this.$bitmap = bitmap;
        }

        public final Bitmap invoke(ke8 ke8) {
            Intrinsics.checkNotNullParameter(ke8, "$this$runOnGLContext");
            lri.f6888a.getClass();
            eri b = lri.b();
            r52 r52 = new r52(this.$bitmap, false);
            r52.load();
            ColorSpace.Rgb e = yk4.e();
            Intrinsics.checkNotNull(e);
            Bitmap a2 = ioa.b.a(lri.g(b, r52, e, null), false, 3);
            lri.d(b);
            return a2;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j4e(Bitmap bitmap) {
        super(0);
        this.$bitmap = bitmap;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Bitmap invoke() {
        return (Bitmap) ne8.b(new a(this.$bitmap));
    }
}
