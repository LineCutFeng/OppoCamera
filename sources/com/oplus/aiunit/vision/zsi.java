package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pri;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderingSystem.kt */
/* loaded from: classes8.dex */
public final class zsi extends Lambda implements Function0<String> {
    final /* synthetic */ ra7 $entity;
    final /* synthetic */ pri.i $error;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zsi(pri.i iVar, ra7 ra7) {
        super(0);
        this.$error = iVar;
        this.$entity = ra7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        pri.i iVar = this.$error;
        String name = this.$entity.getName();
        return "[renderEntityMask] occur error=" + iVar + " when rendering Entity('" + name + "'), check rendering coding";
    }
}
