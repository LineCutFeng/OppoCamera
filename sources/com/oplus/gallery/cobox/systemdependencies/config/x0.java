package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class x0 extends Lambda implements Function2<LayoutManager.LayoutClassification, LayoutManager.LayoutClassification, Unit> {
    final /* synthetic */ c.r this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x0(c.r rVar) {
        super(2);
        this.this$0 = rVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(LayoutManager.LayoutClassification layoutClassification, LayoutManager.LayoutClassification layoutClassification2) {
        invoke(layoutClassification, layoutClassification2);
        return Unit.INSTANCE;
    }

    public final void invoke(LayoutManager.LayoutClassification layoutClassification, LayoutManager.LayoutClassification layoutClassification2) {
        Intrinsics.checkNotNullParameter(layoutClassification, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(layoutClassification2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.b.A(layoutClassification, layoutClassification2);
    }
}
