package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: BaseLocalSyncDataVisitor.kt */
/* loaded from: classes9.dex */
public final class rr1 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, ContentValues> $map;
    final /* synthetic */ Ref.IntRef $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rr1(Ref.IntRef intRef, Map<String, ContentValues> map) {
        super(0);
        this.$result = intRef;
        this.$map = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[applyBatchUpdate] refactor_db_batch result count:");
        sb.append(this.$result.element);
        sb.append(", expect count=");
        return nl.c(this.$map, sb);
    }
}
