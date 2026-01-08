package com.oplus.aiunit.vision;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: TrackBalanceManager.kt */
/* loaded from: classes11.dex */
public final class rlm extends Lambda implements Function2<Long, Integer, Unit> {
    final /* synthetic */ List $list;
    final /* synthetic */ ConcurrentHashMap $resultMap;
    final /* synthetic */ tlm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rlm(tlm tlm, List list, ConcurrentHashMap concurrentHashMap) {
        super(2);
        this.this$0 = tlm;
        this.$list = list;
        this.$resultMap = concurrentHashMap;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Integer num) {
        invoke(l.longValue(), num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j, int i) {
        List<Number> list = this.$list;
        if (list != null) {
            for (Number number : list) {
                long longValue = number.longValue();
                if (j - longValue < 604800000) {
                    this.this$0.getClass();
                    long j2 = (longValue / 60000) * 60000;
                    if (this.$resultMap.containsKey(Long.valueOf(j2))) {
                        Long l = (Long) this.$resultMap.get(Long.valueOf(j2));
                        if (l != null) {
                            Long l2 = (Long) this.$resultMap.replace(Long.valueOf(j2), Long.valueOf(l.longValue() + 1));
                        }
                    } else {
                        this.$resultMap.putIfAbsent(Long.valueOf(j2), 1L);
                    }
                }
            }
        }
    }
}
