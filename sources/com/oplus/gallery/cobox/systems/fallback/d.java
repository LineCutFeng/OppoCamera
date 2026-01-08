package com.oplus.gallery.cobox.systems.fallback;

import com.oplus.aiunit.vision.clb;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.q38;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.zri;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FallbackSystem.kt */
@SourceDebugExtension({"SMAP\nFallbackSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FallbackSystem.kt\ncom/oplus/gallery/cobox/systems/fallback/FallbackSystem$fallbackPreviewState$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function0<Unit> {
    final /* synthetic */ t1 $configManager;
    final /* synthetic */ clb $layout;
    final /* synthetic */ zri $renderTarget;
    final /* synthetic */ a this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, clb clb, zri zri, t1 t1Var) {
        super(0);
        this.this$0 = aVar;
        this.$layout = clb;
        this.$renderTarget = zri;
        this.$configManager = t1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        q38 q38 = this.this$0.o;
        clb clb = this.$layout;
        q38.n(clb.c, clb.d, 0.0f, 1.0f);
        g38.t0(this.$renderTarget.s.f, q38);
        q38 q382 = this.this$0.p;
        clb clb2 = this.$layout;
        q382.n(clb2.e, clb2.f, 0.0f, 1.0f);
        g38.t0(this.$renderTarget.s.f, q382);
        c.o f = this.$configManager.f();
        LinkedList linkedList = tii.d;
        a aVar = this.this$0;
        float[] fArr = aVar.o.f8797a;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float[] fArr2 = aVar.p.f8797a;
        f.f(tii.b.c(f2, f3, fArr2[0], fArr2[1]));
    }
}
