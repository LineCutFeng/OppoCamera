package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.nz1;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CShotUpdateHelper.kt */
/* loaded from: classes9.dex */
public final class qr2 extends mz1<h6n> {
    public qr2(List<h6n> list) {
        super(list, 100);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<com.oplus.aiunit.vision.h6n>] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<h6n> b(List<? extends h6n> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        long currentTimeMillis = System.currentTimeMillis();
        nz1.a aVar = new nz1.a();
        aVar.f6623a = 0;
        aVar.b(list);
        new nz1(aVar).a();
        StringBuilder sb = new StringBuilder("processOneBatch, cost time: ");
        kg8 kg8 = kg8.f6299a;
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        kg8.e("CShotUpdateHelper", sb.toString(), null);
        return CollectionsKt.emptyList();
    }
}
