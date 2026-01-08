package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class a1 extends Lambda implements Function2<Configs.PresentationView, Configs.PresentationView, Unit> {
    final /* synthetic */ c.r this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c.r rVar) {
        super(2);
        this.this$0 = rVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Configs.PresentationView presentationView, Configs.PresentationView presentationView2) {
        invoke(presentationView, presentationView2);
        return Unit.INSTANCE;
    }

    public final void invoke(Configs.PresentationView presentationView, Configs.PresentationView presentationView2) {
        Intrinsics.checkNotNullParameter(presentationView, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(presentationView2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13805a.g().d.invoke(presentationView, presentationView2);
    }
}
