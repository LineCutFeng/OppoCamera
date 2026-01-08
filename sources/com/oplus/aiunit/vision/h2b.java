package com.oplus.aiunit.vision;

import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: InputArgumentsVM.kt */
/* loaded from: classes10.dex */
public final class h2b extends Lambda implements Function0<String> {
    final /* synthetic */ Intent $intent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h2b(Intent intent) {
        super(0);
        this.$intent = intent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectDataSource]  No image file detected for edit, intent is " + this.$intent + ' ';
    }
}
