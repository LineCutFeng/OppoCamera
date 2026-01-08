package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SeniorSelectScanner.kt */
/* loaded from: classes9.dex */
public final class vxj extends Lambda implements Function0<String> {
    final /* synthetic */ List<ywj> $blackSeniorInfoList;
    final /* synthetic */ long $filterTime;
    final /* synthetic */ ArrayList<qlc> $notScannedItemList;
    final /* synthetic */ List<qlc> $scannedItemList;
    final /* synthetic */ Ref.ObjectRef<List<ywj>> $seniorInfoList;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.qlc> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vxj(ArrayList<qlc> arrayList, List<? extends qlc> list, Ref.ObjectRef<List<ywj>> objectRef, List<ywj> list2, long j) {
        super(0);
        this.$notScannedItemList = arrayList;
        this.$scannedItemList = list;
        this.$seniorInfoList = objectRef;
        this.$blackSeniorInfoList = list2;
        this.$filterTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("scanImage. end. notScannedSize=");
        u4c.b(this.$notScannedItemList, sb, ", scannedSize=");
        nd5.a(this.$scannedItemList, sb, ", seniorSize=");
        nd5.a(this.$seniorInfoList.element, sb, ", blackSeniorSize=");
        nd5.a(this.$blackSeniorInfoList, sb, ", selectFilterTime=");
        sb.append(this.$filterTime);
        return sb.toString();
    }
}
