package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerAdapter.kt */
/* loaded from: classes10.dex */
public final class vmg extends Lambda implements Function1<dng, Unit> {
    public static final vmg INSTANCE = new vmg();

    /* compiled from: PhotoPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifySlotBatchEventFinished]";
        }
    }

    public vmg() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(dng dng) {
        invoke(dng);
        return Unit.INSTANCE;
    }

    public final void invoke(dng dng) {
        Intrinsics.checkNotNullParameter(dng, "observer");
        n85.b("PhotoPagerAdapter", a.INSTANCE);
        dng.h();
    }
}
