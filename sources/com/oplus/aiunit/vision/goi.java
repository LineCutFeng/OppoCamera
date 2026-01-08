package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class goi extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<cq1> $selectFiles;
    final /* synthetic */ List<Integer> $selectedIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public goi(List<Integer> list, ArrayList<cq1> arrayList) {
        super(0);
        this.$selectedIds = list;
        this.$selectFiles = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[releaseCShot] selectSize: ");
        nd5.a(this.$selectedIds, sb, "->");
        return z53.b(this.$selectFiles, sb);
    }
}
