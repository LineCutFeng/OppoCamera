package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditInfoObserver.kt */
/* loaded from: classes10.dex */
public final class c26 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Pair<ContentValues, ContentValues>> $insertPairList;
    final /* synthetic */ List<Pair<ContentValues, ContentValues>> $updatePairList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c26(List<Pair<ContentValues, ContentValues>> list, List<Pair<ContentValues, ContentValues>> list2) {
        super(0);
        this.$insertPairList = list;
        this.$updatePairList = list2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("processUpdate, insertPairList=");
        nd5.a(this.$insertPairList, sb, ", updatePairList=");
        return dic.a(this.$updatePairList, sb);
    }
}
