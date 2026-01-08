package com.oplus.aiunit.vision;

import com.coui.appcompat.edittext.COUIEditText;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SingleEditDialog.kt */
/* loaded from: classes9.dex */
public final class srk extends Lambda implements Function0<String> {
    final /* synthetic */ int $value;
    final /* synthetic */ prk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public srk(prk prk, int i) {
        super(0);
        this.this$0 = prk;
        this.$value = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("orientation changed, old:");
        sb.append(this.this$0.p);
        sb.append(", new:");
        sb.append(this.$value);
        sb.append(" isFocused: ");
        COUIEditText cOUIEditText = this.this$0.c;
        sb.append(cOUIEditText != null ? Boolean.valueOf(cOUIEditText.isFocused()) : null);
        return sb.toString();
    }
}
