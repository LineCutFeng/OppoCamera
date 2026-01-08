package com.oplus.aiunit.vision;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: QuickImageMapManager.kt */
/* loaded from: classes8.dex */
public final class idi extends Lambda implements Function0<Unit> {
    final /* synthetic */ long $dstMediaId;
    final /* synthetic */ long $srcMediaId;

    /* compiled from: QuickImageMapManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $dstMediaId;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$dstMediaId = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return tmc.a(new StringBuilder("<notifyQuickCopied> push a dstMediaId"), this.$dstMediaId, " already exists in quickImageMap. return!");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public idi(long j, long j2) {
        super(0);
        this.$dstMediaId = j;
        this.$srcMediaId = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        uci.b();
        ConcurrentHashMap<Long, Long> concurrentHashMap = uci.f;
        boolean z = false;
        if (concurrentHashMap != null && concurrentHashMap.containsKey(Long.valueOf(this.$dstMediaId))) {
            z = true;
        }
        if (z) {
            kg8.H("QuickImageMapManager", 3, new a(this.$dstMediaId));
            return;
        }
        uci uci = uci.f10755a;
        uci.a(uci);
        ConcurrentHashMap<Long, Long> concurrentHashMap2 = uci.f;
        if (concurrentHashMap2 != null) {
            concurrentHashMap2.put(Long.valueOf(this.$dstMediaId), Long.valueOf(this.$srcMediaId));
        }
        uci.f();
    }
}
