package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseDataOperationApi.kt */
/* loaded from: classes8.dex */
public final class d63 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<gw9> $result;
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d63(ArrayList<gw9> arrayList, long j) {
        super(0);
        this.$result = arrayList;
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getSucceedCreateAlbumItems count=");
        u4c.b(this.$result, sb, ", cost time:");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, "ms");
    }
}
