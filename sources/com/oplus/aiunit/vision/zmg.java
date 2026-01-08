package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerAdapter.kt */
/* loaded from: classes10.dex */
public abstract class zmg implements bxk {

    /* renamed from: a  reason: collision with root package name */
    public final cng<dng> f13059a = new cng<>();

    /* compiled from: PhotoPagerAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<dng, Unit> {
        final /* synthetic */ int $slot;

        /* compiled from: PhotoPagerAdapter.kt */
        /* renamed from: com.oplus.aiunit.vision.zmg$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0610a extends Lambda implements Function0<String> {
            final /* synthetic */ int $slot;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0610a(int i) {
                super(0);
                this.$slot = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return kj1.a(new StringBuilder("[notifySlotInvalidate] (slot: Int = "), this.$slot, ')');
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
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
            n85.b("PhotoPagerAdapter", new C0610a(this.$slot));
            dng.a(this.$slot);
        }
    }

    public abstract int b();

    public final void e(int i) {
        this.f13059a.a(new a(i));
    }

    public abstract void j(int i, boolean z);
}
