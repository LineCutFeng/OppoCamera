package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SeniorSelectScanner.kt */
/* loaded from: classes9.dex */
public final class zxj extends Lambda implements Function0<String> {
    final /* synthetic */ long $filterTime;
    final /* synthetic */ List<ywj> $labelFilteredOutInfoList;
    final /* synthetic */ ArrayList<qlc> $notScannedItemList;
    final /* synthetic */ Ref.ObjectRef<List<ywj>> $seniorInfoList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zxj(ArrayList<qlc> arrayList, Ref.ObjectRef<List<ywj>> objectRef, List<ywj> list, long j) {
        super(0);
        this.$notScannedItemList = arrayList;
        this.$seniorInfoList = objectRef;
        this.$labelFilteredOutInfoList = list;
        this.$filterTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("scanVideo. end. notScannedSize=");
        u4c.b(this.$notScannedItemList, sb, ", seniorSize=");
        nd5.a(this.$seniorInfoList.element, sb, ", filteredOutSize=");
        nd5.a(this.$labelFilteredOutInfoList, sb, ", selectFilterTime=");
        sb.append(this.$filterTime);
        return sb.toString();
    }
}
