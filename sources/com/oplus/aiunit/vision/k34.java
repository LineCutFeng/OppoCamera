package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.playback.FrameType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxPresentationManager.kt */
/* loaded from: classes8.dex */
public final class k34 extends Lambda implements Function0<String> {
    final /* synthetic */ float $currentRatio;
    final /* synthetic */ int $dataSpace;
    final /* synthetic */ int $desiredEdrFlags;
    final /* synthetic */ float $desiredRatio;
    final /* synthetic */ FrameType $frameType;
    final /* synthetic */ boolean $isRatioSettable;
    final /* synthetic */ boolean $shouldApplyHdrEffect;
    final /* synthetic */ j34 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k34(FrameType frameType, int i, boolean z, j34 j34, int i2, boolean z2, float f, float f2) {
        super(0);
        this.$frameType = frameType;
        this.$dataSpace = i;
        this.$shouldApplyHdrEffect = z;
        this.this$0 = j34;
        this.$desiredEdrFlags = i2;
        this.$isRatioSettable = z2;
        this.$currentRatio = f;
        this.$desiredRatio = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        FrameType frameType = this.$frameType;
        f65 f65 = f65.f4006a;
        String a2 = f65.a(this.$dataSpace);
        boolean z = this.$shouldApplyHdrEffect;
        boolean z2 = j34.C;
        String b = gg8.b(new Object[]{Integer.valueOf(this.this$0.u), Integer.valueOf(this.$desiredEdrFlags)}, 2, "edrFlags(supported=" + z2 + ")=[0x%08X --> 0x%08X], ", "format(...)");
        boolean z3 = this.$isRatioSettable;
        float f = this.$currentRatio;
        float f2 = this.$desiredRatio;
        StringBuilder sb = new StringBuilder("[applyHdrSdrDataSpace] frameType=");
        sb.append(frameType);
        sb.append(", dataSpace=");
        sb.append(a2);
        sb.append(", shouldApplyHdrEffect=");
        sb.append(z);
        sb.append(", ");
        sb.append(b);
        sb.append("hdrSdrRatio(supported=");
        sb.append(z3);
        sb.append(")=[");
        sb.append(f);
        sb.append(" --> ");
        return j61.a(sb, f2, "]");
    }
}
