package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.technologies.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageContentPass.kt */
/* loaded from: classes8.dex */
public final class bsa extends Lambda implements Function0<String> {
    final /* synthetic */ int $dstDataSpace;
    final /* synthetic */ float $dstHdrSdrRatio;
    final /* synthetic */ int $srcDataSpace;
    final /* synthetic */ float $srcHdrSdrRatio;
    final /* synthetic */ float $srcLumaScale;
    final /* synthetic */ c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bsa(c cVar, int i, int i2, float f, float f2, float f3) {
        super(0);
        this.this$0 = cVar;
        this.$srcDataSpace = i;
        this.$dstDataSpace = i2;
        this.$srcHdrSdrRatio = f;
        this.$dstHdrSdrRatio = f2;
        this.$srcLumaScale = f3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        c cVar = this.this$0;
        int i = this.$srcDataSpace;
        c.a aVar = c.V;
        cVar.getClass();
        String a2 = f65.a(i);
        c cVar2 = this.this$0;
        int i2 = this.$dstDataSpace;
        cVar2.getClass();
        String a3 = f65.a(i2);
        float f = this.$srcHdrSdrRatio;
        float f2 = this.$dstHdrSdrRatio;
        float f3 = this.$srcLumaScale;
        StringBuilder a4 = xdo.a("[updateImageGamutConvertArgsOnDeadline] dataSpace=[", a2, " --> ", a3, "], hdrSdrRatio=[");
        zl2.a(a4, f, " --> ", f2, "], scale=");
        a4.append(f3);
        return a4.toString();
    }
}
