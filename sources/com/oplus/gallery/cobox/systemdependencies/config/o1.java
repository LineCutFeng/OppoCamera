package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.r1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class o1 extends Lambda implements Function2<Configs.WorkflowMode, Configs.WorkflowMode, Unit> {
    final /* synthetic */ c.u this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o1(c.u uVar) {
        super(2);
        this.this$0 = uVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Configs.WorkflowMode workflowMode, Configs.WorkflowMode workflowMode2) {
        invoke(workflowMode, workflowMode2);
        return Unit.INSTANCE;
    }

    public final void invoke(Configs.WorkflowMode workflowMode, Configs.WorkflowMode workflowMode2) {
        Intrinsics.checkNotNullParameter(workflowMode, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(workflowMode2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13808a.i().f13810a.invoke((r1.a) workflowMode, workflowMode2);
    }
}
