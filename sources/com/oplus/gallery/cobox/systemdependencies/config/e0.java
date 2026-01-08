package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.aiunit.vision.wj4;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class e0 extends Lambda implements Function2<wj4, wj4, Unit> {
    final /* synthetic */ c.j this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e0(c.j jVar) {
        super(2);
        this.this$0 = jVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(wj4 wj4, wj4 wj42) {
        invoke(wj4, wj42);
        return Unit.INSTANCE;
    }

    public final void invoke(wj4 wj4, wj4 wj42) {
        Intrinsics.checkNotNullParameter(wj4, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(wj42, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13797a.j().d.invoke(wj4, wj42);
    }
}
