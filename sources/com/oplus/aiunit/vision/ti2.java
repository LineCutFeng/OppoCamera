package com.oplus.aiunit.vision;

import com.oplus.vfxsdk.naive.coe.engine.BaseRenderer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: COEEngine.kt */
@SourceDebugExtension({"SMAP\nCOEEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COEEngine.kt\ncom/oplus/vfxsdk/naive/COEEngine$renderUpdateListener$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,943:1\n1855#2,2:944\n*S KotlinDebug\n*F\n+ 1 COEEngine.kt\ncom/oplus/vfxsdk/naive/COEEngine$renderUpdateListener$1\n*L\n138#1:944,2\n*E\n"})
/* loaded from: classes4.dex */
public final class ti2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ si2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ti2(si2 si2) {
        super(0);
        this.this$0 = si2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        for (BaseRenderer baseRenderer : this.this$0.e) {
            baseRenderer.flush();
        }
    }
}
