package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoSlotSizeCalculator.kt */
@SourceDebugExtension({"SMAP\nPhotoSlotSizeCalculator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSlotSizeCalculator.kt\ncom/oplus/gallery/basebiz/transition/PhotoSlotSizeCalculator$getMaxZoomScale$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,395:1\n1#2:396\n*E\n"})
/* loaded from: classes8.dex */
public final class pxg extends Lambda implements Function0<Float> {
    final /* synthetic */ fy0 $provider;
    final /* synthetic */ nxg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pxg(nxg nxg, fy0 fy0) {
        super(0);
        this.this$0 = nxg;
        this.$provider = fy0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        float f;
        float f2;
        float a2 = nxg.a(this.this$0, this.$provider);
        nxg nxg = this.this$0;
        fy0 fy0 = this.$provider;
        nxg.getClass();
        if (!nxg.b(fy0)) {
            f = 2.5f;
        } else {
            float c = nxg.c(fy0, a2);
            int height = fy0.getContentSize().getHeight() * fy0.getContentSize().getWidth();
            boolean z = false;
            if (height < 1000000) {
                f2 = 1.0f;
            } else {
                boolean z2 = true;
                if (1000000 <= height && height < 9000000) {
                    f2 = 5.5f;
                } else {
                    if (9000000 <= height && height < 36000000) {
                        f2 = 15.0f;
                    } else {
                        if (36000000 > height || height >= 64000000) {
                            z2 = false;
                        }
                        f2 = z2 ? 30.0f : 50.0f;
                    }
                }
            }
            float max = Math.max(f2, 2.0f * c);
            if (bi8.f2380a) {
                z = ((Boolean) ci8.P.getValue()).booleanValue();
            }
            if (z) {
                kg8.i("PhotoSlotSizeCalculator", new qxg(f2, c, max), 2);
            }
            f = max;
        }
        return Float.valueOf(a2 * f);
    }
}
