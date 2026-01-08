package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ParameterAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class zre extends Lambda implements Function0<String> {
    final /* synthetic */ List<x2b> $insertReqList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zre(List<x2b> list) {
        super(0);
        this.$insertReqList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$insertReqList, new StringBuilder("validateNewProjectAndInsert, insertList="));
    }
}
