package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PortraitBlurVM.kt */
/* loaded from: classes10.dex */
public final class fkh extends Lambda implements Function0<Unit> {
    final /* synthetic */ ie7 $listener;
    final /* synthetic */ bkh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fkh(bkh bkh, ie7 ie7) {
        super(0);
        this.this$0 = bkh;
        this.$listener = ie7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        xpa xpa = this.this$0.c;
        if (xpa != null) {
            han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, false, 0, 0, null, null, null, false, 4079));
        }
        this.$listener.a(true, true);
    }
}
