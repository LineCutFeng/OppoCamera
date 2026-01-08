package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GeneralSceneFilter.kt */
/* loaded from: classes7.dex */
public final class gv8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Set<Integer> $keptLabelIds;
    final /* synthetic */ oyc $lookupTable;
    final /* synthetic */ Set<Integer> $removedLabelIds;
    final /* synthetic */ ev1<xt0, ? extends dv1> $response;

    /* compiled from: GeneralSceneFilter.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function1<xt0, Boolean> {
        final /* synthetic */ Set<Integer> $keptLabelIds;
        final /* synthetic */ oyc $lookupTable;
        final /* synthetic */ Set<Integer> $removedLabelIds;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(oyc oyc, Set<Integer> set, Set<Integer> set2) {
            super(1);
            this.$lookupTable = oyc;
            this.$keptLabelIds = set;
            this.$removedLabelIds = set2;
        }

        public final Boolean invoke(xt0 xt0) {
            Intrinsics.checkNotNullParameter(xt0, "it");
            nyc a2 = ((f5l) this.$lookupTable).a(xt0.f12256a);
            if (a2 == null) {
                return Boolean.TRUE;
            }
            Set set = CollectionsKt.toSet(a2.g);
            if (!CollectionsKt.intersect(set, this.$keptLabelIds).isEmpty()) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(!CollectionsKt.intersect(set, this.$removedLabelIds).isEmpty());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gv8(ev1<xt0, ? extends dv1> ev1, oyc oyc, Set<Integer> set, Set<Integer> set2) {
        super(0);
        this.$response = ev1;
        this.$lookupTable = oyc;
        this.$keptLabelIds = set;
        this.$removedLabelIds = set2;
    }

    /* access modifiers changed from: private */
    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$response.d.removeIf(new fv8(new a(this.$lookupTable, this.$keptLabelIds, this.$removedLabelIds), 0));
    }
}
