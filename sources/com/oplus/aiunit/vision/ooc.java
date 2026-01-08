package com.oplus.aiunit.vision;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaTrashedAbnormalDataProcessor.kt */
/* loaded from: classes10.dex */
public final class ooc extends Lambda implements Function0<String> {
    final /* synthetic */ Collection<String> $recycleFilePathsFromDB;
    final /* synthetic */ String $where;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ooc(Collection<String> collection, String str) {
        super(0);
        this.$recycleFilePathsFromDB = collection;
        this.$where = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "deleteRecycleRecord size = " + this.$recycleFilePathsFromDB.size() + " , where = " + this.$where;
    }
}
