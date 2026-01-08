package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonPetGroupScanner.kt */
/* loaded from: classes9.dex */
public final class k2f extends Lambda implements Function0<String> {
    final /* synthetic */ List<p2f> $personPetInfoList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k2f(List<p2f> list) {
        super(0);
        this.$personPetInfoList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$personPetInfoList, new StringBuilder("scan,  personPetInfoList:"));
    }
}
