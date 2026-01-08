package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: PresentationSystem.kt */
/* loaded from: classes8.dex */
public final class csh extends Lambda implements Function0<String> {
    final /* synthetic */ pri.i $error;
    final /* synthetic */ zri $renderTarget;
    final /* synthetic */ nrh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public csh(nrh nrh, zri zri, pri.i iVar) {
        super(0);
        this.this$0 = nrh;
        this.$renderTarget = zri;
        this.$error = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        nrh nrh = this.this$0;
        KProperty<Object>[] kPropertyArr = nrh.w;
        k38 d = nrh.l().b().d();
        tii tii = this.$renderTarget.g;
        k38 e = this.this$0.l().b().e();
        pri.i iVar = this.$error;
        return "[tryRenderImage] viewport: " + d + ", constraintArea: " + tii + "content: " + e + ", error: " + iVar;
    }
}
