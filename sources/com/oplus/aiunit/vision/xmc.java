package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.BidiFormatter;
import android.util.Size;
import androidx.annotation.StringRes;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorNotificationActions.kt */
/* loaded from: classes10.dex */
public final class xmc extends gim {
    public final Context b;
    public final Size c;
    public final int d;
    public final int e;
    public final Integer f;

    public /* synthetic */ xmc(Application application, Size size, Function1 function1) {
        this(application, size, 256, 10800, null, function1);
    }

    @Override // com.oplus.aiunit.vision.tp4
    public final boolean b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "param");
        Size size = this.c;
        if (xsk.c(size) > this.e || xsk.d(size) < this.d) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.gim
    public final NotificationAction.ToastAction e() {
        int i;
        if (xsk.c(this.c) > this.e) {
            i = R$string.picture3d_editor_text_image_is_too_big;
        } else {
            Integer num = this.f;
            if (num != null) {
                i = num.intValue();
            } else {
                i = R$string.picture3d_editor_text_image_is_too_small;
            }
        }
        return new NotificationAction.ToastAction(null, null, BidiFormatter.getInstance(Locale.getDefault()).unicodeWrap(this.b.getString(i)), 3);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xmc(Application application, Size size, int i, int i2, @StringRes Integer num, Function1 function1) {
        super(function1);
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(size, "mediaSize");
        Intrinsics.checkNotNullParameter(function1, "updateUI");
        this.b = application;
        this.c = size;
        this.d = i;
        this.e = i2;
        this.f = num;
    }
}
