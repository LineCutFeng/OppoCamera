package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.presentation.ProgressManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProgressManager.kt */
/* loaded from: classes8.dex */
public final class u6i extends Lambda implements Function0<String> {
    final /* synthetic */ String $flag;
    final /* synthetic */ ProgressManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u6i(String str, ProgressManager progressManager) {
        super(0);
        this.$flag = str;
        this.this$0 = progressManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "there contains flag:" + this.$flag + " in flagList:" + this.this$0.g + " after currentFlag:" + this.this$0.e;
    }
}
