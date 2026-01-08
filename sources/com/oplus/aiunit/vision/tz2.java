package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CapsuleTitleView.kt */
/* loaded from: classes10.dex */
public final class tz2 extends Lambda implements Function0<String> {
    final /* synthetic */ int $finalParentWith;
    final /* synthetic */ String $title;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tz2(int i, String str) {
        super(0);
        this.$finalParentWith = i;
        this.$title = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setProgressText] finalParentWith:" + this.$finalParentWith + " title:" + this.$title;
    }
}
