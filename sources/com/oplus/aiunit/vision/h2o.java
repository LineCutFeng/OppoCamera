package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WidgetDatabaseHelper.kt */
/* loaded from: classes11.dex */
public final class h2o extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $validItemCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h2o(Integer num) {
        super(0);
        this.$validItemCount = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "getWidgetDisplayValidItemCount: " + this.$validItemCount;
    }
}
