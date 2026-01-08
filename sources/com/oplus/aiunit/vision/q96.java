package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginFuncDelegate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: EditingSession.kt */
/* loaded from: classes9.dex */
public final class q96 extends Lambda implements Function0<Unit> {
    final /* synthetic */ r96 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q96(r96 r96) {
        super(0);
        this.this$0 = r96;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.b("EditingSession", 3, "[pipelineScheduler] destroy context");
        ah1 ah1 = this.this$0.g;
        ah1.b = true;
        ah1.d.clear();
        ah1.e.clear();
        ah1.f.clear();
        ah1.g.clear();
        ah1.h.clear();
        ai1 ai1 = this.this$0.k;
        ((ConcurrentHashMap) ai1.f.getValue()).clear();
        ((ConcurrentHashMap) ai1.g.getValue()).clear();
        ((ConcurrentHashMap) ai1.h.getValue()).clear();
        ((ConcurrentHashMap) ai1.i.getValue()).clear();
        tg1 tg1 = this.this$0.j;
        for (sg1 sg1 : tg1.f10339a.d.values()) {
            tg1.b.a(sg1);
            sg1.b().b();
        }
        xg1 xg1 = this.this$0.i;
        ((s64) xg1.d.getValue()).b();
        ((s64) xg1.b.getValue()).b();
        Lazy lazy = xg1.e;
        ((s64) lazy.getValue()).b();
        ((s64) lazy.getValue()).b();
        mv2 mv2 = this.this$0.h.f4152a;
        mv2.d().f();
        mv2.c().f();
        f96.a(kg8.f6299a, "Cache#CacheRouter", new dv2(mv2));
        rg1 rg1 = this.this$0.p.f3682a;
        rg1.b.clear();
        LinkedHashMap linkedHashMap = rg1.c.b;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            IPluginFuncDelegate iPluginFuncDelegate = ((og1) entry.getValue()).b;
            if (iPluginFuncDelegate != null) {
                iPluginFuncDelegate.release();
            }
        }
        linkedHashMap.clear();
        CoroutineScopeKt.cancel$default(this.this$0.d, null, 1, null);
    }
}
