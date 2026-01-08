package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: CardCaseDataOperationApi.kt */
/* loaded from: classes8.dex */
public final class a63 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.ObjectRef<ArrayList<zj1>> $entryList;
    final /* synthetic */ long $time;
    final /* synthetic */ String $where;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a63(String str, Ref.ObjectRef<ArrayList<zj1>> objectRef, long j) {
        super(0);
        this.$where = str;
        this.$entryList = objectRef;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("where = ");
        sb.append(this.$where);
        sb.append(", result size = ");
        ArrayList<zj1> arrayList = this.$entryList.element;
        sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        sb.append(", cost time = ");
        return lh0.a(System.currentTimeMillis(), this.$time, sb, "ms ");
    }
}
