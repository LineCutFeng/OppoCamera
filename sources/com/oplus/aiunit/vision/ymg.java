package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerAdapter.kt */
/* loaded from: classes10.dex */
public final class ymg extends Lambda implements Function1<dng, Unit> {
    final /* synthetic */ int $slot;

    /* compiled from: PhotoPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $slot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$slot = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return kj1.a(new StringBuilder("[notifySlotChanged] (slot: Int = "), this.$slot, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ymg(int i) {
        super(1);
        this.$slot = i;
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
        n85.b("PhotoPagerAdapter", new a(this.$slot));
        dng.d(this.$slot);
    }
}
