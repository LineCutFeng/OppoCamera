package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanPersonPetProviderHelper.kt */
/* loaded from: classes9.dex */
public final class jo8 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Long> $groupIdList;
    final /* synthetic */ StringBuilder $whereClause;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jo8(List<Long> list, StringBuilder sb) {
        super(0);
        this.$groupIdList = list;
        this.$whereClause = sb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "deletePersonPetGroup,groupIdList=" + this.$groupIdList + ",whereClause=" + ((Object) this.$whereClause);
    }
}
