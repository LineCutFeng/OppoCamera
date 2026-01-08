package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.aiunit.vision.g38;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function3<Integer, g38, g38, Unit> {
    final /* synthetic */ c.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(c.b bVar) {
        super(3);
        this.this$0 = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, g38 g38, g38 g382) {
        invoke(num.intValue(), g38, g382);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, g38 g38, g38 g382) {
        Intrinsics.checkNotNullParameter(g38, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(g382, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13789a.k().i.invoke(Integer.valueOf(i), g38, g382);
    }
}
