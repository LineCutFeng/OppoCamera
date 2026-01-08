package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$plurals;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveSlowMotionInterceptors.kt */
/* loaded from: classes10.dex */
public final class a3e extends gim {
    public final Context b;
    public final vpa c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a3e(ContextWrapper contextWrapper, vpa vpa, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(contextWrapper, "context");
        Intrinsics.checkNotNullParameter(vpa, "vBus");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = contextWrapper;
        this.c = vpa;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        w3e w3e = (w3e) han.b(this.c, "OliveVM/UiState");
        if (w3e == null) {
            w3e = new w3e(null, 0, false, false, null, 0, 0, -1);
        }
        if (w3e.g <= 4000) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        String quantityString = this.b.getResources().getQuantityString(R$plurals.photoeditorpage_olive_duration_over_plural, 4, 4);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return new NotificationAction.ToastAction(null, null, quantityString, 3);
    }
}
