package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.technologies.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: ImageOutlinePass.kt */
/* loaded from: classes8.dex */
public final class qua extends Lambda implements Function0<String> {
    final /* synthetic */ int $dstDataSpace;
    final /* synthetic */ float $dstHdrSdrRatio;
    final /* synthetic */ int $outlineColorDataSpace;
    final /* synthetic */ float $outlineColorHdrSdrRatio;
    final /* synthetic */ float $outlineColorLumaScale;
    final /* synthetic */ f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qua(f fVar, int i, int i2, float f, float f2, float f3) {
        super(0);
        this.this$0 = fVar;
        this.$outlineColorDataSpace = i;
        this.$dstDataSpace = i2;
        this.$outlineColorHdrSdrRatio = f;
        this.$dstHdrSdrRatio = f2;
        this.$outlineColorLumaScale = f3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        f fVar = this.this$0;
        fVar.getClass();
        KProperty<?> kProperty = f.G[7];
        f fVar2 = this.this$0;
        int i = this.$outlineColorDataSpace;
        fVar2.getClass();
        String a2 = f65.a(i);
        f fVar3 = this.this$0;
        int i2 = this.$dstDataSpace;
        fVar3.getClass();
        String a3 = f65.a(i2);
        float f = this.$outlineColorHdrSdrRatio;
        float f2 = this.$dstHdrSdrRatio;
        float f3 = this.$outlineColorLumaScale;
        return "[updateOutlineColorGamutConvertArgsOnDeadline] outlineColor=" + ((wj4) fVar.C.getValue(fVar, kProperty)) + ", dataSpace=[" + a2 + " --> " + a3 + "], hdrSdrRatio=[" + f + " --> " + f2 + "], scale=" + f3;
    }
}
