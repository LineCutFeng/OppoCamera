package com.coui.component.responsiveui;

import android.util.Log;
import com.baidu.mapauto.auth.net.a;
import com.oplus.aiunit.vision.cm0;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ResponsiveUILog.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0018\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0014\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0017\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u001a\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u001d\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001c\u0010\rR\u0017\u0010 \u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001f\u0010\r¨\u0006#"}, d2 = {"Lcom/coui/component/responsiveui/ResponsiveUILog;", "", "", TriggerEvent.NOTIFICATION_TAG, "", "logStatus", "", "level", "", "isLoggable", a.b, "Z", "getLOG_VERBOSE", "()Z", "LOG_VERBOSE", "b", "getLOG_DEBUG", "LOG_DEBUG", "c", "getLOG_INFO", "LOG_INFO", "d", "getLOG_WARN", "LOG_WARN", "e", "getLOG_ERROR", "LOG_ERROR", "f", "getLOG_ASSERT", "LOG_ASSERT", "g", "getLOG_SILENT", "LOG_SILENT", "<init>", "()V", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes5.dex */
public final class ResponsiveUILog {
    public static final ResponsiveUILog INSTANCE = new ResponsiveUILog();

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f1338a;
    public static final boolean b;
    public static final boolean c;
    public static final boolean d;
    public static final boolean e;
    public static final boolean f;
    public static final boolean g;

    static {
        boolean z;
        boolean isLoggable = Log.isLoggable("COUI", 2);
        f1338a = isLoggable;
        boolean isLoggable2 = Log.isLoggable("COUI", 3);
        b = isLoggable2;
        boolean isLoggable3 = Log.isLoggable("COUI", 4);
        c = isLoggable3;
        boolean isLoggable4 = Log.isLoggable("COUI", 5);
        d = isLoggable4;
        boolean isLoggable5 = Log.isLoggable("COUI", 6);
        e = isLoggable5;
        boolean isLoggable6 = Log.isLoggable("COUI", 7);
        f = isLoggable6;
        if (isLoggable || isLoggable2 || isLoggable3 || isLoggable4 || isLoggable5 || isLoggable6) {
            z = false;
        } else {
            z = true;
        }
        g = z;
    }

    public final boolean getLOG_ASSERT() {
        return f;
    }

    public final boolean getLOG_DEBUG() {
        return b;
    }

    public final boolean getLOG_ERROR() {
        return e;
    }

    public final boolean getLOG_INFO() {
        return c;
    }

    public final boolean getLOG_SILENT() {
        return g;
    }

    public final boolean getLOG_VERBOSE() {
        return f1338a;
    }

    public final boolean getLOG_WARN() {
        return d;
    }

    public final boolean isLoggable(String str, int i) {
        return Log.isLoggable(str, i);
    }

    public final void logStatus(String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        boolean isLoggable = Intrinsics.areEqual(str, "COUI") ? f1338a : Log.isLoggable(str, 2);
        boolean isLoggable2 = Intrinsics.areEqual(str, "COUI") ? b : Log.isLoggable(str, 3);
        boolean isLoggable3 = Intrinsics.areEqual(str, "COUI") ? c : Log.isLoggable(str, 2);
        boolean isLoggable4 = Intrinsics.areEqual(str, "COUI") ? d : Log.isLoggable(str, 2);
        boolean isLoggable5 = Intrinsics.areEqual(str, "COUI") ? e : Log.isLoggable(str, 2);
        boolean isLoggable6 = Intrinsics.areEqual(str, "COUI") ? f : Log.isLoggable(str, 2);
        boolean z = Intrinsics.areEqual(str, "COUI") ? g : !isLoggable && !isLoggable2 && !isLoggable3 && !isLoggable4 && !isLoggable5 && !isLoggable6;
        StringBuilder sb = new StringBuilder("\n            Log status for tag: ");
        sb.append(str);
        sb.append("\n            VERBOSE: ");
        sb.append(isLoggable);
        sb.append("\n            DEBUG: ");
        cm0.b(sb, isLoggable2, "\n            INFO: ", isLoggable3, "\n            WARN: ");
        cm0.b(sb, isLoggable4, "\n            ERROR: ", isLoggable5, "\n            ASSERT: ");
        sb.append(isLoggable6);
        sb.append("\n            SILENT: ");
        sb.append(z);
        sb.append("\n            ");
        Log.println(7, "COUI", StringsKt.trimIndent(sb.toString()));
    }

    public final void logStatus() {
        logStatus("COUI");
    }
}
