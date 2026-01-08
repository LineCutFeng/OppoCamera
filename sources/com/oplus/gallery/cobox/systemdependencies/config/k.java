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
public final class k extends Lambda implements Function3<Integer, Configs.SelectedState, Configs.SelectedState, Unit> {
    final /* synthetic */ c.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k(c.b bVar) {
        super(3);
        this.this$0 = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.SelectedState selectedState, Configs.SelectedState selectedState2) {
        invoke(num.intValue(), selectedState, selectedState2);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, Configs.SelectedState selectedState, Configs.SelectedState selectedState2) {
        Intrinsics.checkNotNullParameter(selectedState, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(selectedState2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13789a.k().e.invoke(Integer.valueOf(i), selectedState, selectedState2);
        if (selectedState2 == Configs.SelectedState.SELECTED) {
            this.this$0.b.p(i);
        } else {
            this.this$0.b.g(i);
        }
    }
}
