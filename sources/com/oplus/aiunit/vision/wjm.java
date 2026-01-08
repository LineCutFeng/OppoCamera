package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TopActionbarSection.kt */
/* loaded from: classes11.dex */
public final class wjm extends Lambda implements Function0<String> {
    final /* synthetic */ String $srcUri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wjm(String str) {
        super(0);
        this.$srcUri = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "refreshDoneButtonClickable,can not find specInfo, srcUri: " + this.$srcUri;
    }
}
