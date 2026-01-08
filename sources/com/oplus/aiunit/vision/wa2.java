package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class wa2 extends Lambda implements Function0<String> {
    final /* synthetic */ String $confirmMsg;
    final /* synthetic */ String $hint;
    final /* synthetic */ BottomMenuHelper this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wa2(String str, String str2, BottomMenuHelper bottomMenuHelper) {
        super(0);
        this.$confirmMsg = str;
        this.$hint = str2;
        this.this$0 = bottomMenuHelper;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "showDialogAndNotWarning: confirmMsg: " + this.$confirmMsg + ", hint: " + this.$hint + ", fromCenterDialog: " + this.this$0.h;
    }
}
