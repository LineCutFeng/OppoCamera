package com.oplus.aiunit.vision;

import java.util.function.Predicate;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiModalResponseFilter.kt */
/* loaded from: classes7.dex */
public final class ecd extends Lambda implements Function0<Unit> {
    final /* synthetic */ bbi $parseData;
    final /* synthetic */ acd $response;

    /* compiled from: MultiModalResponseFilter.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function1<xt0, Boolean> {
        final /* synthetic */ bbi $parseData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(bbi bbi) {
            super(1);
            this.$parseData = bbi;
        }

        public final Boolean invoke(xt0 xt0) {
            nyc a2;
            Intrinsics.checkNotNullParameter(xt0, "it");
            f5l f5l = this.$parseData.d;
            if (f5l == null || (a2 = f5l.a(xt0.f12256a)) == null) {
                return Boolean.TRUE;
            }
            return Boolean.valueOf(CollectionsKt.intersect(a2.g, CollectionsKt.toSet(st0.b)).isEmpty());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ecd(acd acd, bbi bbi) {
        super(0);
        this.$response = acd;
        this.$parseData = bbi;
    }

    /* access modifiers changed from: private */
    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$response.d.removeIf(new Predicate(new a(this.$parseData)) { // from class: com.oplus.aiunit.vision.dcd

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function1 f3196a;

            {
                this.f3196a = r1;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ecd.a(obj, this.f3196a);
            }
        });
    }
}
