package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CardCaseDataOperationApi.kt */
/* loaded from: classes8.dex */
public final class f63 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<zj1> $allBackupEntryList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f63(ArrayList<zj1> arrayList) {
        super(0);
        this.$allBackupEntryList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$allBackupEntryList, new StringBuilder("allBackupEntryList.size = "));
    }
}
