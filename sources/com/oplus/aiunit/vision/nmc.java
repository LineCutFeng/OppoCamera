package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.BidiFormatter;
import android.util.Size;
import androidx.annotation.StringRes;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorNotificationActions.kt */
/* loaded from: classes10.dex */
public final class nmc extends gim {
    public final Context b;
    public final Size c;
    public final int d;
    public final int e;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nmc(Application application, Size size, int i, @StringRes int i2, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(size, "mediaSize");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = application;
        this.c = size;
        this.d = i;
        this.e = i2;
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        Size size = this.c;
        if (((float) xsk.c(size)) / ((float) xsk.d(size)) <= ((float) this.d)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        return new NotificationAction.ToastAction(null, null, BidiFormatter.getInstance(Locale.getDefault()).unicodeWrap(this.b.getString(this.e)), 3);
    }
}
