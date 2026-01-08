package com.oplus.aiunit.vision;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GroupPhotoUserAgreementDialogInterceptor.kt */
/* loaded from: classes8.dex */
public final class yf9 extends Lambda implements Function0<String> {
    final /* synthetic */ qld $alert;
    final /* synthetic */ KeyEvent $event;
    final /* synthetic */ int $keyCode;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yf9(int i, KeyEvent keyEvent, qld qld) {
        super(0);
        this.$keyCode = i;
        this.$event = keyEvent;
        this.$alert = qld;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onKey]: 4==keyCode->");
        sb.append(this.$keyCode);
        sb.append(",1==");
        KeyEvent keyEvent = this.$event;
        sb.append(keyEvent != null ? Integer.valueOf(keyEvent.getAction()) : null);
        sb.append(" alertType->");
        sb.append(this.$alert.b);
        return sb.toString();
    }
}
