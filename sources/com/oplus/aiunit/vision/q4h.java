package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: PickedDayAlbum.kt */
/* loaded from: classes8.dex */
public final class q4h extends Lambda implements Function0<String> {
    final /* synthetic */ int $curTimeNodeDate;
    final /* synthetic */ Ref.IntRef $index;
    final /* synthetic */ Ref.IntRef $nodeIndex;
    final /* synthetic */ List<qlc> $original;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q4h(Ref.IntRef intRef, Ref.IntRef intRef2, List<qlc> list, int i) {
        super(0);
        this.$index = intRef;
        this.$nodeIndex = intRef2;
        this.$original = list;
        this.$curTimeNodeDate = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "limitMediaItem. index=" + this.$index.element + ", nodeIndex=" + this.$nodeIndex.element + ", day=" + this.$original.get(this.$index.element).r() + ", timeNodeDate=" + this.$curTimeNodeDate;
    }
}
