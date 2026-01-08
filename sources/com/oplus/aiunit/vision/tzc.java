package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MetadataRecoveryProcessor.kt */
/* loaded from: classes9.dex */
public final class tzc extends Lambda implements Function0<String> {
    final /* synthetic */ int $addOrUpdateSize;
    final /* synthetic */ List<a> $insertData;
    final /* synthetic */ Set<a> $updateData;
    final /* synthetic */ c0d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tzc(int i, c0d c0d, Set<a> set, List<a> list) {
        super(0);
        this.$addOrUpdateSize = i;
        this.this$0 = c0d;
        this.$updateData = set;
        this.$insertData = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[process], addOrUpdateSize:");
        sb.append(this.$addOrUpdateSize);
        sb.append(", abandonSize:");
        sb.append(this.this$0.f2610a);
        sb.append(" ,updateData:");
        sb.append(this.$updateData.size());
        sb.append(", insertData:");
        return dic.a(this.$insertData, sb);
    }
}
