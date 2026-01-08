package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.djh;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutTransformCalculator.kt */
/* loaded from: classes8.dex */
public final class fjh implements ejh {

    /* compiled from: PopoutTransformCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ tii $outerBounds;
        final /* synthetic */ tii $visibleBounds;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(tii tii, tii tii2) {
            super(0);
            this.$outerBounds = tii;
            this.$visibleBounds = tii2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculate] wtf! outerBounds(" + this.$outerBounds + ") or visibleBounds(" + this.$visibleBounds + ") is empty! ";
        }
    }

    /* compiled from: PopoutTransformCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ float $axisX;
        final /* synthetic */ float $axisY;
        final /* synthetic */ tii $outerBounds;
        final /* synthetic */ Configs.b $popoutState;
        final /* synthetic */ tii $previewContentBounds;
        final /* synthetic */ float $scale;
        final /* synthetic */ tii $visibleBounds;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f, float f2, float f3, tii tii, tii tii2, tii tii3, Configs.b bVar) {
            super(0);
            this.$scale = f;
            this.$axisX = f2;
            this.$axisY = f3;
            this.$outerBounds = tii;
            this.$visibleBounds = tii2;
            this.$previewContentBounds = tii3;
            this.$popoutState = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[calculate] scale=" + this.$scale + " at (" + this.$axisX + ", " + this.$axisY + "), outerBounds=" + this.$outerBounds + ", visibleBounds=" + this.$visibleBounds + ", previewContentBounds=" + this.$previewContentBounds + " popoutState: " + this.$popoutState;
        }
    }

    @Override // com.oplus.aiunit.vision.ejh
    public final djh.a a(tii tii, tii tii2, tii tii3, Configs.b bVar) {
        Intrinsics.checkNotNullParameter(tii, "outerBounds");
        Intrinsics.checkNotNullParameter(tii2, "visibleBounds");
        Intrinsics.checkNotNullParameter(tii3, "previewContentBounds");
        Intrinsics.checkNotNullParameter(bVar, "popoutState");
        float f = 0.0f;
        float f2 = 1.2f;
        if (tii.u2() || tii2.u2()) {
            kg8.s("PopoutTransformRuler", 3, null, new a(tii, tii2), 4);
            return new djh.a(1.2f, 0.0f, 0.0f);
        }
        boolean z = false;
        if (!tii2.u2()) {
            float[] fArr = tii2.f8797a;
            float f3 = fArr[0];
            float[] fArr2 = tii.f8797a;
            if (f3 <= fArr2[0] && fArr[1] <= fArr2[1] && fArr[2] >= fArr2[2] && fArr[3] >= fArr2[3]) {
                z = true;
            }
        }
        if (z) {
            if ((tii.L1() * tii.m2()) / (tii2.L1() * tii2.m2()) < 0.5f) {
                f2 = 2.5f;
            }
        }
        float m2 = tii2.m2() * 0.5f;
        if (bVar.d()) {
            f = tii2.L1();
        }
        kg8.c("PopoutTransformRuler", 3, new b(f2, m2, f, tii, tii2, tii3, bVar));
        return new djh.a(f2, m2, f);
    }
}
