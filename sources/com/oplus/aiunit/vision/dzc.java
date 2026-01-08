package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: MetadataBackupProcessor.kt */
/* loaded from: classes9.dex */
public final class dzc extends Lambda implements Function0<String> {
    final /* synthetic */ List<a> $list;
    final /* synthetic */ long $startTime;
    final /* synthetic */ Ref.IntRef $updateCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dzc(List<a> list, Ref.IntRef intRef, long j) {
        super(0);
        this.$list = list;
        this.$updateCount = intRef;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[processUpdateData] expect update count: ");
        nd5.a(this.$list, sb, " real update count: ");
        sb.append(this.$updateCount.element);
        sb.append("   cost = ");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
