package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoSlotSizeCalculator.kt */
@SourceDebugExtension({"SMAP\nPhotoSlotSizeCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotSizeCalculator.kt\ncom/oplus/gallery/basebiz/transition/PhotoSlotSizeCalculator$getDoubleTapZoomInScale$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,395:1\n1#2:396\n*E\n"})
/* loaded from: classes8.dex */
public final class oxg extends Lambda implements Function0<Float> {
    final /* synthetic */ fy0 $provider;
    final /* synthetic */ nxg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oxg(nxg nxg, fy0 fy0) {
        super(0);
        this.this$0 = nxg;
        this.$provider = fy0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        float a2 = nxg.a(this.this$0, this.$provider);
        nxg nxg = this.this$0;
        fy0 fy0 = this.$provider;
        nxg.getClass();
        float f = 2.5f;
        if (nxg.b(fy0)) {
            f = Math.max(2.5f, nxg.c(fy0, a2));
        }
        return Float.valueOf(a2 * f);
    }
}
