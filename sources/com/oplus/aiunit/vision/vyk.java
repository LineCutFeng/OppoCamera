package com.oplus.aiunit.vision;

import android.util.Size;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotSizeCalculator.kt */
/* loaded from: classes8.dex */
public final class vyk implements dtk {

    /* compiled from: PhotoSlotSizeCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Float> {
        final /* synthetic */ fy0 $provider;

        /* compiled from: PhotoSlotSizeCalculator.kt */
        /* renamed from: com.oplus.aiunit.vision.vyk$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0521a extends Lambda implements Function0<String> {
            final /* synthetic */ float $this_apply;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0521a(float f) {
                super(0);
                this.$this_apply = f;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[getMaxZoomScale] current maxScale = " + this.$this_apply;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(fy0 fy0) {
            super(0);
            this.$provider = fy0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            tx0 e = this.$provider.e();
            fy0 fy0 = this.$provider;
            float width = fy0.g().width() / e.c().f5123a;
            Number valueOf = width > 0.0f ? Float.valueOf(width) : Integer.valueOf(fy0.getContentSize().getWidth());
            float height = fy0.g().height() / e.c().b;
            float i = (float) oya.i(valueOf.doubleValue(), (height > 0.0f ? Float.valueOf(height) : Integer.valueOf(fy0.getContentSize().getHeight())).doubleValue(), (double) fy0.d().getWidth(), (double) fy0.d().getHeight());
            if (bi8.f2380a ? ((Boolean) ci8.P.getValue()).booleanValue() : false) {
                kg8.i("SmallGifSizeRule", new C0521a(i), 2);
            }
            return Float.valueOf(i);
        }
    }

    /* compiled from: PhotoSlotSizeCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Float> {
        final /* synthetic */ fy0 $provider;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(fy0 fy0) {
            super(0);
            this.$provider = fy0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            tx0 e = this.$provider.e();
            fy0 fy0 = this.$provider;
            float width = fy0.g().width() / e.c().f5123a;
            Number valueOf = width > 0.0f ? Float.valueOf(width) : Integer.valueOf(fy0.getContentSize().getWidth());
            float height = fy0.g().height() / e.c().b;
            return Float.valueOf((float) oya.i(valueOf.doubleValue(), (height > 0.0f ? Float.valueOf(height) : Integer.valueOf(fy0.getContentSize().getHeight())).doubleValue(), (double) fy0.d().getWidth(), (double) fy0.d().getHeight()));
        }
    }

    /* compiled from: PhotoSlotSizeCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Float> {
        final /* synthetic */ fy0 $provider;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(fy0 fy0) {
            super(0);
            this.$provider = fy0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            tx0 e = this.$provider.e();
            fy0 fy0 = this.$provider;
            float width = fy0.g().width() / e.c().f5123a;
            Number valueOf = width > 0.0f ? Float.valueOf(width) : Integer.valueOf(fy0.getContentSize().getWidth());
            float height = fy0.g().height() / e.c().b;
            double d = (double) 2;
            return Float.valueOf((float) oya.i(valueOf.doubleValue(), (height > 0.0f ? Float.valueOf(height) : Integer.valueOf(fy0.getContentSize().getHeight())).doubleValue(), ((double) fy0.d().getWidth()) / d, ((double) fy0.d().getHeight()) / d));
        }
    }

    @Override // com.oplus.aiunit.vision.dtk
    public final boolean a(fvm fvm) {
        Intrinsics.checkNotNullParameter(fvm, "transitionPreviewData");
        Size size = fvm.f4302a;
        int width = size.getWidth();
        int height = size.getHeight();
        if (!Intrinsics.areEqual(fvm.b, "image/gif") || Math.max(width, height) >= 500) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.dtk
    public final void b(fy0 fy0) {
        Intrinsics.checkNotNullParameter(fy0, "provider");
        fy0.l(new a(fy0));
        fy0.k(new b(fy0));
        fy0.b(new c(fy0));
    }
}
