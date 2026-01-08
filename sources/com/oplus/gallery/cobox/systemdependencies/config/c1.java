package com.oplus.gallery.cobox.systemdependencies.config;

import android.net.Uri;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class c1 extends Lambda implements Function2<List<Uri>, List<Uri>, Unit> {
    final /* synthetic */ c.r this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c1(c.r rVar) {
        super(2);
        this.this$0 = rVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<Uri> list, List<Uri> list2) {
        invoke(list, list2);
        return Unit.INSTANCE;
    }

    public final void invoke(List<Uri> list, List<Uri> list2) {
        Intrinsics.checkNotNullParameter(list, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(list2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13805a.g().f13809a.invoke(list2);
    }
}
