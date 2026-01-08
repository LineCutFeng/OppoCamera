package com.oplus.aiunit.vision;

import androidx.annotation.StringRes;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIFuncErrorHelper.kt */
/* loaded from: classes10.dex */
public final class vb {
    @JvmStatic
    public static final e89 a(NotificationAction.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "confirmCallback");
        if (NetworkMonitor.d) {
            return new e89(R$string.picture_editor_ai_network_available_toast, eVar);
        }
        return new cid(eVar);
    }

    @JvmStatic
    public static final int b(@StringRes int i) {
        if (NetworkMonitor.d) {
            return R$string.picture_editor_ai_network_available_toast;
        }
        return i;
    }
}
