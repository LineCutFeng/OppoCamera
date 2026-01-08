package com.oplus.aiunit.core.utils;

import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.hbd;
import com.oplus.aiunit.vision.sd5;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001cH\bø\u0001\u0000J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0007J\u0018\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0007J\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0007J \u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H\u0007J\u001a\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010 H\u0007J\u0018\u0010!\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0007J\"\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001cH\bø\u0001\u0000J\u0018\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0007J\u0018\u0010#\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0007J\u0018\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000fH\u0007J\u0012\u0010(\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010)\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u0004H\u0007J\u0018\u0010+\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0007J\u0018\u0010,\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0007J\r\u0010-\u001a\u00020\u0019H\u0001¢\u0006\u0002\b.J\r\u0010/\u001a\u00020\u0019H\u0001¢\u0006\u0002\b0J\u0018\u00101\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nXT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u000e\u0010\u0016\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011\u0002\u0007\n\u0005\b20\u0001¨\u00062"}, d2 = {"Lcom/oplus/aiunit/core/utils/AILog;", "", "()V", "BIZ_TAG", "", "HIDE_MULTI", "LOG_KEY", "LOG_KEY_MTK", "LOG_TAG", "NUM_1", "", "NUM_2", "NUM_3", "ROOT_TAG", "debugMode", "", "getDebugMode", "()Z", "setDebugMode", "(Z)V", "<set-?>", "isDebugging", "isInitialized", "isLogOn", "d", "", TriggerEvent.NOTIFICATION_TAG, NotificationCompat.CATEGORY_MESSAGE, "Lkotlin/Function0;", "dMask", "e", "throwable", "", "eMask", "i", "iMask", "init", "context", "Landroid/content/Context;", "debug", "mask", "maskPath", "path", "printD", "printI", "refreshDebugSwitch", "refreshDebugSwitch$aiunit_sdk_toolkits_release", "refreshLogSwitch", "refreshLogSwitch$aiunit_sdk_toolkits_release", "w", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AILog {
    private static final String HIDE_MULTI = "****";
    private static final String LOG_KEY = "persist.sys.assert.panic";
    private static final String LOG_KEY_MTK = "persist.sys.assert.enable";
    private static final String LOG_TAG = "AIUnit";
    private static final int NUM_1 = 1;
    private static final int NUM_2 = 2;
    private static final int NUM_3 = 3;
    private static final String ROOT_TAG = "AIUnit-SDK";
    private static volatile boolean debugMode;
    private static volatile boolean isDebugging;
    private static volatile boolean isInitialized;
    private static volatile boolean isLogOn;
    public static final AILog INSTANCE = new AILog();
    private static String BIZ_TAG = "";

    private AILog() {
    }

    @JvmStatic
    public static final void d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (debugMode || isDebugging) {
            Log.d(BIZ_TAG + Soundex.SILENT_MARKER + str, str2);
        }
    }

    @JvmStatic
    public static final void dMask(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (debugMode || isDebugging) {
            Log.d(sd5.a(new StringBuilder(), BIZ_TAG, Soundex.SILENT_MARKER, str), mask(str2));
        }
    }

    @JvmStatic
    public static final void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.e(BIZ_TAG + Soundex.SILENT_MARKER + str, str2);
    }

    @JvmStatic
    public static final void eMask(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.e(sd5.a(new StringBuilder(), BIZ_TAG, Soundex.SILENT_MARKER, str), mask(str2));
    }

    @JvmStatic
    public static final void i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (isLogOn || debugMode) {
            Log.i(BIZ_TAG + Soundex.SILENT_MARKER + str, str2);
        }
    }

    @JvmStatic
    public static final void iMask(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (isLogOn || debugMode) {
            Log.i(sd5.a(new StringBuilder(), BIZ_TAG, Soundex.SILENT_MARKER, str), mask(str2));
        }
    }

    @JvmStatic
    public static final void init(Context context, boolean z) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isInitialized) {
            String str2 = context.getApplicationInfo().packageName;
            Intrinsics.checkNotNull(str2);
            int i2 = StringsKt__StringsKt.lastIndexOf$default(str2, ".", 0, false, 6, (Object) null);
            if (i2 <= 0 || (i = i2 + 1) >= str2.length()) {
                str = ROOT_TAG;
            } else {
                StringBuilder sb = new StringBuilder("AIUnit-SDK(");
                String substring = str2.substring(i);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                sb.append(substring);
                sb.append(')');
                str = sb.toString();
            }
            BIZ_TAG = str;
            debugMode = z;
            refreshDebugSwitch$aiunit_sdk_toolkits_release();
            refreshLogSwitch$aiunit_sdk_toolkits_release();
            isInitialized = true;
        }
    }

    @JvmStatic
    public static final String mask(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        int length = str.length();
        if (length <= 4) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String substring = str.substring(0, 2);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        sb.append(substring);
        sb.append(HIDE_MULTI);
        String substring2 = str.substring(length - 2, length);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        sb.append(substring2);
        return sb.toString();
    }

    @JvmStatic
    public static final String maskPath(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        List list = StringsKt__StringsKt.split$default(str, new String[]{"/"}, false, 0, 6, (Object) null);
        if (list.size() <= 3) {
            return str;
        }
        return ((String) list.get(0)) + IOUtils.DIR_SEPARATOR_UNIX + ((String) list.get(1)) + "/****/" + ((String) list.get(list.size() - 2)) + IOUtils.DIR_SEPARATOR_UNIX + ((String) list.get(list.size() - 1));
    }

    @JvmStatic
    public static final void printD(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.d(BIZ_TAG + Soundex.SILENT_MARKER + str, str2);
    }

    @JvmStatic
    public static final void printI(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.i(BIZ_TAG + Soundex.SILENT_MARKER + str, str2);
    }

    @JvmStatic
    public static final void refreshDebugSwitch$aiunit_sdk_toolkits_release() {
        isDebugging = Log.isLoggable(LOG_TAG, 3);
        String str = BIZ_TAG;
        printI(str, "refreshDebugSwitch: isDebugging = " + isDebugging);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x006c, code lost:
        if (com.oplus.aiunit.core.utils.AILog.isDebugging == false) goto L_0x0070;
     */
    @kotlin.jvm.JvmStatic
    @android.annotation.SuppressLint({"PrivateApi"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void refreshLogSwitch$aiunit_sdk_toolkits_release() {
        /*
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            java.lang.String r1 = "refreshLogSwitch: isLogOn = "
            java.lang.String r2 = "refreshLogSwitch: qeOff = "
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x008a
            java.lang.String r3 = "android.os.SystemProperties"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: all -> 0x008a
            java.lang.String r4 = "getBoolean"
            r5 = 2
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch: all -> 0x008a
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            r8 = 0
            r6[r8] = r7     // Catch: all -> 0x008a
            java.lang.Class r7 = java.lang.Boolean.TYPE     // Catch: all -> 0x008a
            r9 = 1
            r6[r9] = r7     // Catch: all -> 0x008a
            java.lang.reflect.Method r4 = r3.getMethod(r4, r6)     // Catch: all -> 0x008a
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch: all -> 0x008a
            java.lang.String r7 = "persist.sys.assert.panic"
            r6[r8] = r7     // Catch: all -> 0x008a
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch: all -> 0x008a
            r6[r9] = r7     // Catch: all -> 0x008a
            java.lang.Object r6 = r4.invoke(r3, r6)     // Catch: all -> 0x008a
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: all -> 0x008a
            java.lang.String r10 = "persist.sys.assert.enable"
            r5[r8] = r10     // Catch: all -> 0x008a
            r5[r9] = r7     // Catch: all -> 0x008a
            java.lang.Object r3 = r4.invoke(r3, r5)     // Catch: all -> 0x008a
            java.lang.String r4 = com.oplus.aiunit.core.utils.AILog.BIZ_TAG     // Catch: all -> 0x008a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x008a
            r5.<init>(r2)     // Catch: all -> 0x008a
            r5.append(r6)     // Catch: all -> 0x008a
            java.lang.String r2 = ", qeOffMtk = "
            r5.append(r2)     // Catch: all -> 0x008a
            r5.append(r3)     // Catch: all -> 0x008a
            java.lang.String r2 = r5.toString()     // Catch: all -> 0x008a
            printI(r4, r2)     // Catch: all -> 0x008a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)     // Catch: all -> 0x008a
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: all -> 0x008a
            boolean r2 = r6.booleanValue()     // Catch: all -> 0x008a
            if (r2 != 0) goto L_0x006e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)     // Catch: all -> 0x008a
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: all -> 0x008a
            boolean r0 = r3.booleanValue()     // Catch: all -> 0x008a
            if (r0 != 0) goto L_0x006e
            boolean r0 = com.oplus.aiunit.core.utils.AILog.isDebugging     // Catch: all -> 0x008a
            if (r0 == 0) goto L_0x0070
        L_0x006e:
            com.oplus.aiunit.core.utils.AILog.isLogOn = r9     // Catch: all -> 0x008a
        L_0x0070:
            java.lang.String r0 = com.oplus.aiunit.core.utils.AILog.BIZ_TAG     // Catch: all -> 0x008a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x008a
            r2.<init>(r1)     // Catch: all -> 0x008a
            boolean r1 = com.oplus.aiunit.core.utils.AILog.isLogOn     // Catch: all -> 0x008a
            r2.append(r1)     // Catch: all -> 0x008a
            java.lang.String r1 = r2.toString()     // Catch: all -> 0x008a
            printI(r0, r1)     // Catch: all -> 0x008a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x008a
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x008a
            goto L_0x0095
        L_0x008a:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x0095:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x00a2
            java.lang.String r1 = com.oplus.aiunit.core.utils.AILog.BIZ_TAG
            java.lang.String r2 = "refreshLogSwitch exception"
            android.util.Log.e(r1, r2, r0)
        L_0x00a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.core.utils.AILog.refreshLogSwitch$aiunit_sdk_toolkits_release():void");
    }

    @JvmStatic
    public static final void w(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.w(BIZ_TAG + Soundex.SILENT_MARKER + str, str2);
    }

    public final boolean getDebugMode() {
        return debugMode;
    }

    public final boolean isDebugging() {
        return isDebugging;
    }

    public final boolean isLogOn() {
        return isLogOn;
    }

    public final void setDebugMode(boolean z) {
        debugMode = z;
    }

    @JvmStatic
    public static final void d(String str, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, NotificationCompat.CATEGORY_MESSAGE);
        AILog aILog = INSTANCE;
        if (aILog.getDebugMode() || aILog.isDebugging()) {
            printD(str, function0.invoke());
        }
    }

    @JvmStatic
    public static final void e(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkNotNullParameter(th, "throwable");
        Log.e(sd5.a(new StringBuilder(), BIZ_TAG, Soundex.SILENT_MARKER, str), str2, th);
    }

    @JvmStatic
    public static final void i(String str, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, NotificationCompat.CATEGORY_MESSAGE);
        AILog aILog = INSTANCE;
        if (aILog.isLogOn() || aILog.getDebugMode()) {
            printI(str, function0.invoke());
        }
    }

    @JvmStatic
    public static final void e(String str, Throwable th) {
        String str2;
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        String a2 = sd5.a(new StringBuilder(), BIZ_TAG, Soundex.SILENT_MARKER, str);
        if (th == null || (str2 = th.getMessage()) == null) {
            str2 = hbd.a("null: ", th);
        }
        Log.e(a2, str2);
    }
}
