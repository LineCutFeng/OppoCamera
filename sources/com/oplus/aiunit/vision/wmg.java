package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerAdapter.kt */
/* loaded from: classes10.dex */
public final class wmg extends Lambda implements Function1<dng, Unit> {
    final /* synthetic */ int $count;
    final /* synthetic */ int $start;

    /* compiled from: PhotoPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $count;
        final /* synthetic */ int $start;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2) {
            super(0);
            this.$start = i;
            this.$count = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[notifySlotBatchInserted] (start: Int = ");
            sb.append(this.$start);
            sb.append(", count: Int = ");
            return kj1.a(sb, this.$count, ')');
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wmg(int i, int i2) {
        super(1);
        this.$start = i;
        this.$count = i2;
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
        n85.b("PhotoPagerAdapter", new a(this.$start, this.$count));
        dng.f(this.$start, this.$count);
    }
}
