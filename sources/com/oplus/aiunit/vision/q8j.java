package com.oplus.aiunit.vision;

import android.util.Log;
import android.view.KeyEvent;
import androidx.core.app.NotificationCompat;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.photoeditor.editingvvm.beauty.BeautyFeatureType;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SLog.kt */
/* loaded from: classes6.dex */
public final class q8j implements pca, n4a {
    public static void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        String concat = "sysapi-".concat(str);
        StringBuilder a2 = wdo.a(str2);
        a2.append(h(null));
        Log.d(concat, a2.toString());
    }

    @JvmStatic
    public static final void f(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        String concat = "sysapi-".concat(str);
        StringBuilder a2 = wdo.a(str2);
        a2.append(h(th));
        Log.e(concat, a2.toString());
    }

    public static String h(Throwable th) {
        if (th != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(th.getMessage());
            sb.append(' ');
            StackTraceElement[] stackTrace = th.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            sb.append(ArraysKt.getOrNull(stackTrace, 0));
            String sb2 = sb.toString();
            if (sb2 != null) {
                return sb2;
            }
        }
        return "";
    }

    public static String i(int i) {
        return "Container:Directory[" + (i + 1) + "]/Container:Item";
    }

    public static void j(String str) {
        Intrinsics.checkNotNullParameter("HdrSdrManager", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        Log.w("sysapi-HdrSdrManager", str + h(null));
    }

    @Override // com.oplus.aiunit.vision.pca
    public boolean a(y2a y2a, int i, KeyEvent keyEvent) {
        Integer num;
        boolean z;
        w5j w5j = (w5j) y2a;
        Intrinsics.checkNotNullParameter(w5j, "alert");
        StringBuilder sb = new StringBuilder("[onKey]: 4==keyCode->");
        sb.append(i);
        sb.append(",1==");
        if (keyEvent != null) {
            num = Integer.valueOf(keyEvent.getAction());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(",alertType->");
        d3c.a(sb, w5j.c, "EliminateModelInstallDialogInterceptor", null);
        if (i != 4) {
            return false;
        }
        if (keyEvent == null || keyEvent.getAction() != 1) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.n4a
    public BeautyFeatureType b() {
        return BeautyFeatureType.IPU;
    }

    @Override // com.oplus.aiunit.vision.n4a
    public boolean c() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.n4a
    public boolean d() {
        return true;
    }
}
