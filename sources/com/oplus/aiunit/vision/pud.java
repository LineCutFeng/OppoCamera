package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrPagesDBHelper.kt */
/* loaded from: classes8.dex */
public final class pud extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<yej> $list;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pud(ArrayList<yej> arrayList, long j) {
        super(0);
        this.$list = arrayList;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getScannedImageListWithContent, list size = ");
        u4c.b(this.$list, sb, ", cost time = ");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
