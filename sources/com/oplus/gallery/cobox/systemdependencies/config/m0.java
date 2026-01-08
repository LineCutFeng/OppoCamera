package com.oplus.gallery.cobox.systemdependencies.config;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxConfigManager.kt */
/* loaded from: classes8.dex */
public final class m0 extends Lambda implements Function2<AtomicLong, AtomicLong, Unit> {
    public static final m0 INSTANCE = new m0();

    public m0() {
        super(2);
    }

    public final void invoke(AtomicLong atomicLong, AtomicLong atomicLong2) {
        Intrinsics.checkNotNullParameter(atomicLong, EventType.CityFenceExtra.BUNDLE_KEY_OLD);
        Intrinsics.checkNotNullParameter(atomicLong2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(AtomicLong atomicLong, AtomicLong atomicLong2) {
        invoke(atomicLong, atomicLong2);
        return Unit.INSTANCE;
    }
}
