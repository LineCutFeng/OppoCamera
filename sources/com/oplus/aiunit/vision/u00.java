package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.util.Size;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiDeGlareImageSizeInterceptor.kt */
/* loaded from: classes10.dex */
public final class u00 extends gim {
    public final Size b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u00(Size size, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = size;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(bundle, "param");
        Size size = this.b;
        if (size == null) {
            return true;
        }
        if (xsk.d(size) > 256 && xsk.c(size) < 6000) {
            if (xsk.c(size) / xsk.d(size) <= 8) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        int i;
        int i2;
        int i3 = 0;
        Size size = this.b;
        if (size != null) {
            i = xsk.d(size);
        } else {
            i = 0;
        }
        if (i < 256) {
            i2 = R$string.picture3d_editor_aihd_disable_too_small;
        } else {
            if (size != null) {
                i3 = xsk.c(size);
            }
            if (i3 > 6000) {
                i2 = R$string.picture3d_editor_aihd_disable_too_large;
            } else {
                i2 = R$string.picture3d_editor_aihd_disable_ratio_too_large;
            }
        }
        return new NotificationAction.ToastAction(Integer.valueOf(i2), null, null, 6);
    }
}
