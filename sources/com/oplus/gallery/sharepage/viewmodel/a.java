package com.oplus.gallery.sharepage.viewmodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareInnerViewModel.kt */
/* loaded from: classes10.dex */
public final class a extends Lambda implements Function0<String> {
    final /* synthetic */ int $errCode;
    final /* synthetic */ String $errMsg;
    final /* synthetic */ boolean $success;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(boolean z, int i, String str) {
        super(0);
        this.$success = z;
        this.$errCode = i;
        this.$errMsg = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onFinished] success: " + this.$success + " errCode: " + this.$errCode + " errMsg: " + this.$errMsg;
    }
}
