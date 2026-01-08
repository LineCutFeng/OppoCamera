package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetGroupScanner.kt */
/* loaded from: classes9.dex */
public final class j2f extends Lambda implements Function0<String> {
    final /* synthetic */ List<s1f> $groupListInDB;
    final /* synthetic */ Map<String, List<s1f>> $groupMapInDB;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j2f(List<s1f> list, Map<String, List<s1f>> map) {
        super(0);
        this.$groupListInDB = list;
        this.$groupMapInDB = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("scan,  groupListInDB:");
        nd5.a(this.$groupListInDB, sb, ", groupMapInDB:");
        return nl.c(this.$groupMapInDB, sb);
    }
}
