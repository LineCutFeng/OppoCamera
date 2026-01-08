package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineTabFragment.kt */
/* loaded from: classes10.dex */
public final class wem extends Lambda implements Function0<String> {
    final /* synthetic */ String $currentPresentationType;
    final /* synthetic */ int $totalCount;
    final /* synthetic */ String $type;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wem(String str, String str2, int i) {
        super(0);
        this.$type = str;
        this.$currentPresentationType = str2;
        this.$totalCount = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onTotalCountChanged, type=" + this.$type + ", currentPresentationType=" + this.$currentPresentationType + ", totalCount=" + this.$totalCount;
    }
}
