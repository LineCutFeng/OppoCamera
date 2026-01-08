package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.components.PlaybackOrder;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class o0 extends Lambda implements Function2<PlaybackOrder, PlaybackOrder, Unit> {
    final /* synthetic */ c.m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o0(c.m mVar) {
        super(2);
        this.this$0 = mVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(PlaybackOrder playbackOrder, PlaybackOrder playbackOrder2) {
        invoke(playbackOrder, playbackOrder2);
        return Unit.INSTANCE;
    }

    public final void invoke(PlaybackOrder playbackOrder, PlaybackOrder playbackOrder2) {
        Intrinsics.checkNotNullParameter(playbackOrder, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(playbackOrder2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13800a.d().f11073a.invoke(playbackOrder, playbackOrder2);
    }
}
