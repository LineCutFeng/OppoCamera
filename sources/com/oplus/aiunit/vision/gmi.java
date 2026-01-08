package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleUpgrade.kt */
/* loaded from: classes10.dex */
public final class gmi extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<ContentValues> $contentValuesList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gmi(ArrayList<ContentValues> arrayList) {
        super(0);
        this.$contentValuesList = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return z53.b(this.$contentValuesList, new StringBuilder("getNeedUpgradeContentValuesList contentValuesList.size = "));
    }
}
