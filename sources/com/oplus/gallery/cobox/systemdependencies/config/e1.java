package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.aiunit.vision.szk;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class e1 extends Lambda implements Function2<szk, szk, Unit> {
    final /* synthetic */ c.r this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e1(c.r rVar) {
        super(2);
        this.this$0 = rVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(szk szk, szk szk2) {
        invoke(szk, szk2);
        return Unit.INSTANCE;
    }

    public final void invoke(szk szk, szk szk2) {
        Intrinsics.checkNotNullParameter(szk, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(szk2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.b.i(szk, szk2);
        this.this$0.f13805a.g().e.invoke(szk, szk2);
    }
}
