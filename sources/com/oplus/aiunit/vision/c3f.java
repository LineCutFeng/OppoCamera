package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PersonalFilterController.kt */
/* loaded from: classes8.dex */
public final class c3f extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isSelectedFilter;
    final /* synthetic */ boolean $isToPersonalFilter;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c3f(boolean z, boolean z2) {
        super(0);
        this.$isSelectedFilter = z;
        this.$isToPersonalFilter = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "replaceModelSetIfNeed to PersonalFilter isInDataFiltering:" + this.$isSelectedFilter + " isToPersonalFilter:" + this.$isToPersonalFilter;
    }
}
