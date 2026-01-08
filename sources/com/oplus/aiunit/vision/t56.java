package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditShortcutComplexSetModel.kt */
/* loaded from: classes8.dex */
public final class t56 extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $saveMySuccess;
    final /* synthetic */ boolean $saveShortcutSuccess;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t56(boolean z, boolean z2) {
        super(0);
        this.$saveShortcutSuccess = z;
        this.$saveMySuccess = z2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("saveData, saveShortcut=");
        sb.append(this.$saveShortcutSuccess);
        sb.append(", saveMy=");
        return lg2.c(sb, this.$saveMySuccess, FileHighlighter.PARAMS_DIVIDER);
    }
}
