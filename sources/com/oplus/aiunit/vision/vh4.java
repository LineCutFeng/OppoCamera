package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.cobox.systemdependencies.config.u1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageViewModel.kt */
/* loaded from: classes8.dex */
public final class vh4 extends Lambda implements Function1<u1, Unit> {
    final /* synthetic */ float $axisX;
    final /* synthetic */ float $axisY;
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ float $scale;

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<u1.a, Unit> {
        final /* synthetic */ float $axisX;
        final /* synthetic */ float $axisY;
        final /* synthetic */ int $layoutSlot;
        final /* synthetic */ float $scale;

        /* compiled from: CollageViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.vh4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0514a extends Lambda implements Function0<String> {
            final /* synthetic */ float $axisX;
            final /* synthetic */ float $axisY;
            final /* synthetic */ int $layoutSlot;
            final /* synthetic */ float $scale;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0514a(int i, float f, float f2, float f3) {
                super(0);
                this.$layoutSlot = i;
                this.$scale = f;
                this.$axisX = f2;
                this.$axisY = f3;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[notifyAssetScale] layoutSlot=");
                sb.append(this.$layoutSlot);
                sb.append(", scale=");
                sb.append(this.$scale);
                sb.append(" at(");
                sb.append(this.$axisX);
                sb.append(FileHighlighter.PARAMS_DIVIDER);
                return tue.b(sb, this.$axisY, ')');
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, float f, float f2, float f3) {
            super(1);
            this.$layoutSlot = i;
            this.$scale = f;
            this.$axisX = f2;
            this.$axisY = f3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(u1.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(u1.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$assetStates");
            int i = this.$layoutSlot;
            if (i >= 0 && i < aVar.d().getCount()) {
                kg8.c("CollageViewModel", 3, new C0514a(this.$layoutSlot, this.$scale, this.$axisX, this.$axisY));
                g38 g38 = aVar.d().get(this.$layoutSlot);
                if (g38 != null) {
                    g38.s();
                    float f = this.$scale;
                    g38.q1(f, f, this.$axisX, this.$axisY);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vh4(int i, float f, float f2, float f3) {
        super(1);
        this.$layoutSlot = i;
        this.$scale = f;
        this.$axisX = f2;
        this.$axisY = f3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(u1 u1Var) {
        invoke(u1Var);
        return Unit.INSTANCE;
    }

    public final void invoke(u1 u1Var) {
        Intrinsics.checkNotNullParameter(u1Var, "$this$config");
        u1Var.d(new a(this.$layoutSlot, this.$scale, this.$axisX, this.$axisY));
    }
}
