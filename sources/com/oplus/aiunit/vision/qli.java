package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: RecycleOperation.kt */
/* loaded from: classes10.dex */
public final class qli extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $count;
    final /* synthetic */ List<wli> $recycleOperationEntryList;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qli(List<wli> list, Ref.IntRef intRef, long j) {
        super(0);
        this.$recycleOperationEntryList = list;
        this.$count = intRef;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("updateGalleryMedia,size=");
        nd5.a(this.$recycleOperationEntryList, sb, "->");
        sb.append(this.$count.element);
        sb.append(",cost=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
