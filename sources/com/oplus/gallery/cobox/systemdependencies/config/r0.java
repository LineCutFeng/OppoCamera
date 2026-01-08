package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.aiunit.vision.t34;
import com.oplus.aiunit.vision.tii;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class r0 extends Lambda implements Function2<tii, tii, Unit> {
    final /* synthetic */ c.o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r0(c.o oVar) {
        super(2);
        this.this$0 = oVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(tii tii, tii tii2) {
        invoke(tii, tii2);
        return Unit.INSTANCE;
    }

    public final void invoke(tii tii, tii tii2) {
        Intrinsics.checkNotNullParameter(tii, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(tii2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13802a.f().c.invoke((t34.a) tii, tii2);
    }
}
