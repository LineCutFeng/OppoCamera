package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineAssemblerUtil.kt */
/* loaded from: classes9.dex */
public final class n78 extends Lambda implements Function0<String> {
    final /* synthetic */ fh1 $effectUsage;
    final /* synthetic */ List<fh1> $effectUsageList;
    final /* synthetic */ int $requestCode;
    final /* synthetic */ String $sessionName;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n78(String str, int i, List<fh1> list, fh1 fh1) {
        super(0);
        this.$sessionName = str;
        this.$requestCode = i;
        this.$effectUsageList = list;
        this.$effectUsage = fh1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getEffectCache], sessionName = ");
        sb.append(this.$sessionName);
        sb.append(", requestCode = ");
        sb.append(this.$requestCode);
        sb.append(", effectListSize = ");
        nd5.a(this.$effectUsageList, sb, "showAllEffectName = ");
        List<fh1> list = this.$effectUsageList;
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<fh1> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (fh1 fh1 : list2) {
            arrayList.add(fh1.f4131a);
        }
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, " --> ", null, null, 0, null, e88.INSTANCE, 30, null));
        sb.append(", full link effectsKey :");
        sb.append(this.$effectUsage.l);
        return sb.toString();
    }
}
