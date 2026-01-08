package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CopyFileOperation.kt */
/* loaded from: classes8.dex */
public final class av4 extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<zj1> $filteredEntryList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public av4(ArrayList<zj1> arrayList) {
        super(0);
        this.$filteredEntryList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$filteredEntryList, new StringBuilder("[loopCheckCShotQuickList] filteredEntryList count = "));
    }
}
