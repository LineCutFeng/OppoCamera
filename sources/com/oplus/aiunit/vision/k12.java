package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.mqe;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BehaviorHelper.kt */
/* loaded from: classes10.dex */
public final class k12 {
    public static float a(int i, int i2, int i3) {
        float f = (float) i3;
        if (f <= 0.0f) {
            kg8.o("BehaviorHelper", "calculateProgress. range should > 0f", null);
        }
        return ((Number) tgc.f(Integer.valueOf(i - i2), 0, Integer.valueOf(i3))).floatValue() / f;
    }

    public static String d(Throwable th) {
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

    public static void g(String str, Exception exc, int i) {
        String str2;
        if ((i & 1) != 0) {
            str = "TLog";
        }
        if ((i & 2) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        Intrinsics.checkParameterIsNotNull(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkParameterIsNotNull(str2, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkParameterIsNotNull(exc, "t");
    }

    public void b(Throwable th, mqe.g gVar) {
        Intrinsics.checkNotNullParameter("Paging.PagingPipeline", TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(gVar, "msgBlock");
        kg8.b("Paging.PagingPipeline", 7, gVar.invoke() + d(th));
    }

    public void c(String str, Throwable th, Function0 function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        kg8.l(str, 7, ((String) function0.invoke()) + d(th), null);
    }

    public void e(String str, Throwable th, Function0 function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, "msgBlock");
        kg8.w(str, 7, ((String) function0.invoke()) + d(th));
    }
}
