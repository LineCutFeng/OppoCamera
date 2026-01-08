package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class g extends Lambda implements Function3<Integer, Configs.MirrorState, Configs.MirrorState, Unit> {
    final /* synthetic */ c.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(c.b bVar) {
        super(3);
        this.this$0 = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.MirrorState mirrorState, Configs.MirrorState mirrorState2) {
        invoke(num.intValue(), mirrorState, mirrorState2);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, Configs.MirrorState mirrorState, Configs.MirrorState mirrorState2) {
        Intrinsics.checkNotNullParameter(mirrorState, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(mirrorState2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13789a.k().b.invoke(Integer.valueOf(i), mirrorState, mirrorState2);
    }
}
