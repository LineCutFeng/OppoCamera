package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.util.Size;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageSizeCheckInterceptor.kt */
/* loaded from: classes10.dex */
public final class rxa extends gim {
    public final Size b;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rxa(Size size, Function1<? super NotificationAction, Unit> function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(function1, "postNotificationAction");
        this.b = size;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        Size size = this.b;
        if (size == null) {
            return true;
        }
        if (xsk.d(size) < 100 || xsk.c(size) > 10800) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        int i;
        int i2;
        Size size = this.b;
        if (size != null) {
            i = xsk.c(size);
        } else {
            i = 0;
        }
        if (i > 10800) {
            i2 = R$string.picture3d_editor_text_image_is_too_big;
        } else {
            i2 = R$string.picture3d_editor_text_image_is_too_small;
        }
        return new NotificationAction.ToastAction(Integer.valueOf(i2), null, null, 6);
    }
}
