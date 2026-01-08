package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalSyncDataVisitor.kt */
/* loaded from: classes9.dex */
public final class cxb extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, List<a>> $globalIdToImageFileListMap;
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cxb(long j, Map<String, List<a>> map) {
        super(0);
        this.$start = j;
        this.$globalIdToImageFileListMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getDuplicateGlobalIdFileMap cost: = ");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        edo.a(j, sb, "ms size:");
        return nl.c(this.$globalIdToImageFileListMap, sb);
    }
}
