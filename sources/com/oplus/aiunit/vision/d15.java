package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CustomPictureManagerActivity.kt */
/* loaded from: classes11.dex */
public final class d15 extends Lambda implements Function0<String> {
    final /* synthetic */ String $widgetCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d15(String str) {
        super(0);
        this.$widgetCode = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[widgetCheckUpdate]___forceUpdate, code = " + this.$widgetCode;
    }
}
