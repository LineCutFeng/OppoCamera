package com.oplus.aiunit.vision;

import com.oplus.aiunit.eraser.data.ImageInteractiveSegmentationResult;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: InteractiveSegmentClient.kt */
/* loaded from: classes10.dex */
public final class t7b extends Lambda implements Function0<String> {
    final /* synthetic */ ImageInteractiveSegmentationResult $result;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t7b(ImageInteractiveSegmentationResult imageInteractiveSegmentationResult, long j) {
        super(0);
        this.$result = imageInteractiveSegmentationResult;
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[detect]:result:");
        sb.append(this.$result);
        sb.append(", cost time:");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
