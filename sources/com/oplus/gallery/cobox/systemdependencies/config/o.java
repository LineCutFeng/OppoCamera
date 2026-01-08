package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.aiunit.vision.uy3;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class o extends Lambda implements Function2<Configs.AudioBitDepth, Configs.AudioBitDepth, Unit> {
    final /* synthetic */ c.h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o(c.h hVar) {
        super(2);
        this.this$0 = hVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Configs.AudioBitDepth audioBitDepth, Configs.AudioBitDepth audioBitDepth2) {
        invoke(audioBitDepth, audioBitDepth2);
        return Unit.INSTANCE;
    }

    public final void invoke(Configs.AudioBitDepth audioBitDepth, Configs.AudioBitDepth audioBitDepth2) {
        Intrinsics.checkNotNullParameter(audioBitDepth, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(audioBitDepth2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
        this.this$0.f13795a.c().j.invoke((uy3.a) Integer.valueOf(audioBitDepth.getBitDepth()), Integer.valueOf(audioBitDepth2.getBitDepth()));
    }
}
