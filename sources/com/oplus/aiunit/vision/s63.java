package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseTrackUtils.kt */
/* loaded from: classes8.dex */
public final class s63 extends Lambda implements Function1<Set<? extends Integer>, String> {
    public static final s63 INSTANCE = new s63();

    public s63() {
        super(1);
    }

    public final String invoke(Set<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "types");
        Intrinsics.checkNotNullParameter(set, "sceneIdList");
        Intrinsics.checkNotNullParameter("count(_id)", "projectWhere");
        String str = " SELECT count(_id) FROM local_media WHERE _data IN (" + y63.i(set) + ") AND (card_case_type = -1)";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ String invoke(Set<? extends Integer> set) {
        return invoke((Set<Integer>) set);
    }
}
