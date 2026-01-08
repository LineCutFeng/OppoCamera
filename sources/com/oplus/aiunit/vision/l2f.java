package com.oplus.aiunit.vision;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetGroupScanner.kt */
/* loaded from: classes9.dex */
public final class l2f extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, List<s1f>> $atLessTwoRolesAndTenCountGroupMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l2f(Map<String, List<s1f>> map) {
        super(0);
        this.$atLessTwoRolesAndTenCountGroupMap = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return nl.c(this.$atLessTwoRolesAndTenCountGroupMap, new StringBuilder("scan,  multi roles and 10+ pic groupMap:"));
    }
}
