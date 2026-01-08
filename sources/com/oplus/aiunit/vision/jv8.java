package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: GeneralSceneFilter.kt */
/* loaded from: classes7.dex */
public final class jv8 extends Lambda implements Function0<Unit> {
    final /* synthetic */ oyc $lookupTable;
    final /* synthetic */ List<Integer> $peopleLabels;
    final /* synthetic */ ev1<xt0, ? extends dv1> $response;

    /* compiled from: GeneralSceneFilter.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function1<xt0, Boolean> {
        final /* synthetic */ oyc $lookupTable;
        final /* synthetic */ List<Integer> $peopleLabels;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(oyc oyc, List<Integer> list) {
            super(1);
            this.$lookupTable = oyc;
            this.$peopleLabels = list;
        }

        public final Boolean invoke(xt0 xt0) {
            Intrinsics.checkNotNullParameter(xt0, "it");
            nyc a2 = ((f5l) this.$lookupTable).a(xt0.f12256a);
            if (a2 == null) {
                return Boolean.TRUE;
            }
            String str = a2.e;
            if (str == null) {
                str = "";
            }
            if ((StringsKt__StringsKt.contains$default(str, "有人", false, 2, (Object) null)) || (StringsKt__StringsKt.contains$default(str, "一位", false, 2, (Object) null)) || (StringsKt__StringsKt.contains$default(str, "人像", false, 2, (Object) null)) || (StringsKt__StringsKt.contains$default(str, "人物", false, 2, (Object) null))) {
                return Boolean.FALSE;
            }
            List<Integer> list = this.$peopleLabels;
            Intrinsics.checkNotNullExpressionValue(list, "$peopleLabels");
            return Boolean.valueOf(CollectionsKt.intersect(a2.g, CollectionsKt.toSet(list)).isEmpty());
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jv8(ev1<xt0, ? extends dv1> ev1, oyc oyc, List<Integer> list) {
        super(0);
        this.$response = ev1;
        this.$lookupTable = oyc;
        this.$peopleLabels = list;
    }

    public static final boolean invoke$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$response.d.removeIf(new iv8(new a(this.$lookupTable, this.$peopleLabels), 0));
    }
}
