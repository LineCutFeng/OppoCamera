package com.oplus.aiunit.vision;

import android.content.ContentValues;
import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: XqipCacheManager.kt */
/* loaded from: classes9.dex */
public final class n8o extends Lambda implements Function0<String> {
    final /* synthetic */ Map<OperationType, List<Pair<ContentValues, ContentValues>>> $batchMap;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<com.oplus.gallery.foundation.database.trigger.operator.OperationType, ? extends java.util.List<kotlin.Pair<android.content.ContentValues, android.content.ContentValues>>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n8o(Map<OperationType, ? extends List<Pair<ContentValues, ContentValues>>> map) {
        super(0);
        this.$batchMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return nl.c(this.$batchMap, new StringBuilder("onLocalMediaDiffChanged, batchMap.size="));
    }
}
