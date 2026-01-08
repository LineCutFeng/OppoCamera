package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.aiunit.vision.j73;
import com.oplus.aiunit.vision.uy3;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class r extends Lambda implements Function2<j73, j73, Unit> {
    final /* synthetic */ c.h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r(c.h hVar) {
        super(2);
        this.this$0 = hVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(j73 j73, j73 j732) {
        invoke(j73, j732);
        return Unit.INSTANCE;
    }

    public final void invoke(j73 j73, j73 j732) {
        Intrinsics.checkNotNullParameter(j73, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(j732, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13795a.c().n.invoke((uy3.d) j73, j732);
    }
}
