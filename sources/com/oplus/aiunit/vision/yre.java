package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ParameterAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class yre extends Lambda implements Function0<String> {
    final /* synthetic */ ArrayList<ContentValues> $invalidValuesList;
    final /* synthetic */ ArrayList<ContentValues> $validValuesList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yre(ArrayList<ContentValues> arrayList, ArrayList<ContentValues> arrayList2) {
        super(0);
        this.$validValuesList = arrayList;
        this.$invalidValuesList = arrayList2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("validateNewProjectAndInsert, validValuesList=");
        u4c.b(this.$validValuesList, sb, ", invalidValuesList=");
        return z53.b(this.$invalidValuesList, sb);
    }
}
