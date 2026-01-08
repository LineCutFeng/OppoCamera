package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: MediaDataEntryHelper.kt */
/* loaded from: classes9.dex */
public final class kjc extends Lambda implements Function0<String> {
    final /* synthetic */ List<wt0> $mediaDataEntryList;
    final /* synthetic */ Ref.IntRef $offset;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kjc(long j, Ref.IntRef intRef, List<wt0> list) {
        super(0);
        this.$start = j;
        this.$offset = intRef;
        this.$mediaDataEntryList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[queryAllMediaDataToMediaDataEntry] Query cost time: ");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, ", offset: ");
        sb.append(this.$offset.element);
        sb.append(", entries.size: ");
        sb.append(this.$mediaDataEntryList.size());
        sb.append(", PAGE_SIZE: 200");
        return sb.toString();
    }
}
