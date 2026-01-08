package com.oplus.gallery.cobox.systems.fallback;

import com.oplus.aiunit.vision.tii;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FallbackSystem.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<Unit> {
    final /* synthetic */ t1 $configManager;
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, t1 t1Var, int i) {
        super(0);
        this.this$0 = aVar;
        this.$configManager = t1Var;
        this.$layoutSlot = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        a aVar = this.this$0;
        c.e<tii> eVar = this.$configManager.k().i;
        int i = this.$layoutSlot;
        LinkedList linkedList = tii.d;
        a aVar2 = this.this$0;
        float[] fArr = aVar2.o.f8797a;
        float f = fArr[0];
        float f2 = fArr[1];
        float[] fArr2 = aVar2.p.f8797a;
        tii c = tii.b.c(f, f2, fArr2[0], fArr2[1]);
        aVar.getClass();
        a.i(eVar, i, c);
    }
}
