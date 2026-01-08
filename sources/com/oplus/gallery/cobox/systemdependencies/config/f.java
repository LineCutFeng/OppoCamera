package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.aiunit.vision.tii;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class f extends Lambda implements Function3<Integer, tii, tii, Unit> {
    final /* synthetic */ c.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(c.b bVar) {
        super(3);
        this.this$0 = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, tii tii, tii tii2) {
        invoke(num.intValue(), tii, tii2);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, tii tii, tii tii2) {
        Intrinsics.checkNotNullParameter(tii, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(tii2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13789a.k().f.invoke(Integer.valueOf(i), tii, tii2);
        this.this$0.b.B(i, tii2);
    }
}
