package com.oplus.aiunit.vision;

import com.heytap.ipswitcher.config.HostEntity;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HostConfigManager.kt */
/* loaded from: classes6.dex */
public final class c0a extends Lambda implements Function1<List<? extends HostEntity>, Unit> {
    final /* synthetic */ d0a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c0a(d0a d0a) {
        super(1);
        this.this$0 = d0a;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends HostEntity> list) {
        invoke((List<HostEntity>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<HostEntity> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        if (!list.isEmpty()) {
            for (HostEntity hostEntity : list) {
                this.this$0.c.put(hostEntity.getHost(), hostEntity.getStrategy());
            }
            String str = this.this$0.f3071a;
            ((j0c) this.this$0.e.getValue()).f(str, "list of strategy is " + this.this$0.c, null, new Object[0]);
            d0a d0a = this.this$0;
            if (d0a.b) {
                ConcurrentHashMap<String, String> concurrentHashMap = d0a.c;
                if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                    d0a.b = true;
                    return;
                }
                j0c.b((j0c) d0a.e.getValue(), d0a.f3071a, "sync local hosts ip strategy..", null, 12);
                d0a.b = false;
                d0a.i.checkUpdate();
            }
        }
    }
}
