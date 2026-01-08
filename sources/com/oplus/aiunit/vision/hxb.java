package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalSyncDataVisitor.kt */
/* loaded from: classes9.dex */
public final class hxb extends Lambda implements Function0<String> {
    final /* synthetic */ List<a> $expiredNeedDeleteMetaDataList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hxb(List<a> list) {
        super(0);
        this.$expiredNeedDeleteMetaDataList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$expiredNeedDeleteMetaDataList, new StringBuilder("getExpiredNeedDeleteMetaDataList, expiredNeedDeleteMetaDataList:"));
    }
}
