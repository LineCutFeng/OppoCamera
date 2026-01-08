package com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy;

import com.oplus.aiunit.vision.d0f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.ClosedRange;

/* compiled from: ScrollablePresentationTransformStrategy.kt */
/* loaded from: classes8.dex */
public final class g extends Lambda implements Function0<String> {
    final /* synthetic */ float $left;
    final /* synthetic */ float $right;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(float f, float f2, a aVar) {
        super(0);
        this.$left = f;
        this.$right = f2;
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        float f = this.$left;
        float f2 = this.$right;
        ClosedRange<Float> closedRange = this.this$0.e.b;
        StringBuilder a2 = d0f.a("[gotoDetailViewWithScrollLimitation][HORIZONTAL] left: ", f, ", right: ", f2, ", range: ");
        a2.append(closedRange);
        a2.append(", keep current position");
        return a2.toString();
    }
}
