package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class q0 extends Lambda implements Function2<PlaybackState, PlaybackState, Unit> {
    final /* synthetic */ c.m this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q0(c.m mVar) {
        super(2);
        this.this$0 = mVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(PlaybackState playbackState, PlaybackState playbackState2) {
        invoke(playbackState, playbackState2);
        return Unit.INSTANCE;
    }

    public final void invoke(PlaybackState playbackState, PlaybackState playbackState2) {
        Intrinsics.checkNotNullParameter(playbackState, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(playbackState2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13800a.d().b.invoke(playbackState, playbackState2);
    }
}
