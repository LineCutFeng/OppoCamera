package com.oplus.aisubsystem.sdk.common.utils;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.oplus.aisubsystem.sdk.common.utils.SDKLog$logSwitchObserver$2;
import com.oplus.aiunit.vision.gc7;
import com.oplus.aiunit.vision.yxh;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.codec.language.Soundex;

@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013*\u0001\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001dH\bø\u0001\u0000J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\"\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001dH\bø\u0001\u0000J\u0018\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J \u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H\u0007J\b\u0010!\u001a\u00020\u0004H\u0007J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020#H\u0007J\"\u0010$\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001dH\bø\u0001\u0000J\u0018\u0010$\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0018\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\bH\u0007J\u0018\u0010)\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0018\u0010*\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0018\u0010+\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0018\u0010,\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\u0018\u0010-\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\r\u0010.\u001a\u00020\u001aH\u0001¢\u0006\u0002\b/J\r\u00100\u001a\u00020\u001aH\u0001¢\u0006\u0002\b1J\u0010\u00102\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'H\u0002J\r\u00103\u001a\u00020\u001aH\u0001¢\u0006\u0002\b4J\u0010\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00020 H\u0007J\"\u00107\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001dH\bø\u0001\u0000J\u0018\u00107\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J\"\u00108\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001dH\bø\u0001\u0000J\u0018\u00108\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J \u00108\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H\u0007J\"\u00109\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001dH\bø\u0001\u0000J\u0018\u00109\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0007J \u00109\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020 H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u000f\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b@BX\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u000e\u0010\u0011\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0018\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006:"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/utils/SDKLog;", "", "()V", "LOG_KEY", "", "LOG_KEY_MTK", "TAG", "debugMode", "", "getDebugMode", "()Z", "setDebugMode", "(Z)V", "<set-?>", "isDebugging", "isInitialized", "isLogOn", "isRegisterLogSwitch", "logSwitchObserver", "com/oplus/aisubsystem/sdk/common/utils/SDKLog$logSwitchObserver$2$1", "getLogSwitchObserver", "()Lcom/oplus/aisubsystem/sdk/common/utils/SDKLog$logSwitchObserver$2$1;", "logSwitchObserver$delegate", "Lkotlin/Lazy;", "prefixTag", "d", "", TriggerEvent.NOTIFICATION_TAG, NotificationCompat.CATEGORY_MESSAGE, "Lkotlin/Function0;", "e", "tr", "", "getStackTrace", "thread", "Ljava/lang/Thread;", "i", "init", "context", "Landroid/content/Context;", "debug", "printD", "printE", "printI", "printV", "printW", "refreshDebugSwitch", "refreshDebugSwitch$aiunit_sdk_aisubsystem_release", "refreshLogSwitch", "refreshLogSwitch$aiunit_sdk_aisubsystem_release", "registerLogSwitchObserver", "startDebugMode", "startDebugMode$aiunit_sdk_aisubsystem_release", "toString", "throwable", "v", "w", "wtf", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SDKLog {

    /* renamed from: a  reason: collision with root package name */
    public static volatile boolean f1619a;
    public static volatile boolean b;
    public static volatile boolean c;
    public static volatile boolean d;
    public static volatile boolean e;
    public static final SDKLog INSTANCE = new SDKLog();
    public static String f = "AISubSystem-SDK";
    public static final Lazy g = LazyKt.lazy(SDKLog$logSwitchObserver$2.INSTANCE);

    static {
        refreshDebugSwitch$aiunit_sdk_aisubsystem_release();
        refreshLogSwitch$aiunit_sdk_aisubsystem_release();
    }

    @JvmStatic
    public static final void d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (b || c) {
            printD(str, str2);
        }
    }

    @JvmStatic
    public static final void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        printE(str, str2);
    }

    @JvmStatic
    public static final String getStackTrace() {
        Thread currentThread = Thread.currentThread();
        Intrinsics.checkNotNullExpressionValue(currentThread, "currentThread(...)");
        return getStackTrace(currentThread);
    }

    @JvmStatic
    public static final void i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (f1619a || c) {
            printI(str, str2);
        }
    }

    @JvmStatic
    public static final void init(Context context, boolean z) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        if (d) {
            printI(f, "init: has been initialized.");
            return;
        }
        String packageName = context.getApplicationContext().getPackageName();
        Intrinsics.checkNotNull(packageName);
        int i2 = StringsKt__StringsKt.lastIndexOf$default(packageName, ".", 0, false, 6, (Object) null);
        if (i2 <= 0 || (i = i2 + 1) >= packageName.length()) {
            str = gc7.a("AISubSystem(", packageName, ')');
        } else {
            StringBuilder sb = new StringBuilder("AISubSystem(");
            String substring = packageName.substring(i);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            sb.append(substring);
            sb.append(')');
            str = sb.toString();
        }
        f = str;
        c = z;
        SDKLog sDKLog = INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        sDKLog.getClass();
        if (e) {
            printI("AISubSystem", "registerLogSwitchObserver() has been registered.");
        } else {
            applicationContext.getContentResolver().registerContentObserver(Settings.System.getUriFor("log_switch_type"), true, (SDKLog$logSwitchObserver$2.AnonymousClass1) g.getValue());
            e = true;
            printI("AISubSystem", "registerLogSwitchObserver()");
        }
        d = true;
        String str2 = f;
        StringBuilder a2 = yxh.a("SDKLog init: pkg = ", packageName, ", suffixTag = ");
        a2.append(f);
        a2.append(", debugMode = ");
        a2.append(c);
        printI(str2, a2.toString());
    }

    @JvmStatic
    public static final void printD(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.d(f + Soundex.SILENT_MARKER + str, str2);
    }

    @JvmStatic
    public static final void printE(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.e(f + Soundex.SILENT_MARKER + str, str2);
    }

    @JvmStatic
    public static final void printI(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.i(f + Soundex.SILENT_MARKER + str, str2);
    }

    @JvmStatic
    public static final void printV(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.v(f + Soundex.SILENT_MARKER + str, str2);
    }

    @JvmStatic
    public static final void printW(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.w(f + Soundex.SILENT_MARKER + str, str2);
    }

    @JvmStatic
    public static final void refreshDebugSwitch$aiunit_sdk_aisubsystem_release() {
        b = Log.isLoggable("AISubSystem", 3);
        printI("AISubSystem", "refreshDebugSwitch: isDebugging = " + b);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x006c, code lost:
        if (com.oplus.aisubsystem.sdk.common.utils.SDKLog.b == false) goto L_0x0070;
     */
    @kotlin.jvm.JvmStatic
    @android.annotation.SuppressLint({"PrivateApi"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void refreshLogSwitch$aiunit_sdk_aisubsystem_release() {
        /*
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            java.lang.String r1 = "AISubSystem"
            java.lang.String r2 = "refreshLogSwitch: isLogOn = "
            java.lang.String r3 = "refreshLogSwitch: qeOff = "
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0088
            java.lang.String r4 = "android.os.SystemProperties"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: all -> 0x0088
            java.lang.String r5 = "getBoolean"
            r6 = 2
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch: all -> 0x0088
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            r9 = 0
            r7[r9] = r8     // Catch: all -> 0x0088
            java.lang.Class r8 = java.lang.Boolean.TYPE     // Catch: all -> 0x0088
            r10 = 1
            r7[r10] = r8     // Catch: all -> 0x0088
            java.lang.reflect.Method r5 = r4.getMethod(r5, r7)     // Catch: all -> 0x0088
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch: all -> 0x0088
            java.lang.String r8 = "persist.sys.assert.panic"
            r7[r9] = r8     // Catch: all -> 0x0088
            java.lang.Boolean r8 = java.lang.Boolean.FALSE     // Catch: all -> 0x0088
            r7[r10] = r8     // Catch: all -> 0x0088
            java.lang.Object r7 = r5.invoke(r4, r7)     // Catch: all -> 0x0088
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: all -> 0x0088
            java.lang.String r11 = "persist.sys.assert.enable"
            r6[r9] = r11     // Catch: all -> 0x0088
            r6[r10] = r8     // Catch: all -> 0x0088
            java.lang.Object r4 = r5.invoke(r4, r6)     // Catch: all -> 0x0088
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x0088
            r5.<init>(r3)     // Catch: all -> 0x0088
            r5.append(r7)     // Catch: all -> 0x0088
            java.lang.String r3 = ", qeOffMtk = "
            r5.append(r3)     // Catch: all -> 0x0088
            r5.append(r4)     // Catch: all -> 0x0088
            java.lang.String r3 = r5.toString()     // Catch: all -> 0x0088
            printV(r1, r3)     // Catch: all -> 0x0088
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r0)     // Catch: all -> 0x0088
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: all -> 0x0088
            boolean r3 = r7.booleanValue()     // Catch: all -> 0x0088
            if (r3 != 0) goto L_0x006e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)     // Catch: all -> 0x0088
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: all -> 0x0088
            boolean r0 = r4.booleanValue()     // Catch: all -> 0x0088
            if (r0 != 0) goto L_0x006e
            boolean r0 = com.oplus.aisubsystem.sdk.common.utils.SDKLog.b     // Catch: all -> 0x0088
            if (r0 == 0) goto L_0x0070
        L_0x006e:
            com.oplus.aisubsystem.sdk.common.utils.SDKLog.f1619a = r10     // Catch: all -> 0x0088
        L_0x0070:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x0088
            r0.<init>(r2)     // Catch: all -> 0x0088
            boolean r2 = com.oplus.aisubsystem.sdk.common.utils.SDKLog.f1619a     // Catch: all -> 0x0088
            r0.append(r2)     // Catch: all -> 0x0088
            java.lang.String r0 = r0.toString()     // Catch: all -> 0x0088
            printI(r1, r0)     // Catch: all -> 0x0088
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0088
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x0088
            goto L_0x0093
        L_0x0088:
            r0 = move-exception
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x0093:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x009e
            java.lang.String r2 = "refreshLogSwitch exception"
            android.util.Log.e(r1, r2, r0)
        L_0x009e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aisubsystem.sdk.common.utils.SDKLog.refreshLogSwitch$aiunit_sdk_aisubsystem_release():void");
    }

    @JvmStatic
    public static final void startDebugMode$aiunit_sdk_aisubsystem_release() {
        c = true;
    }

    @JvmStatic
    public static final String toString(Throwable th) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(th, "throwable");
        StringBuilder sb = new StringBuilder();
        sb.append(th.toString());
        sb.append("\n");
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.checkNotNull(stackTrace);
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append(stackTraceElement.getClassName());
            sb.append(".");
            sb.append(stackTraceElement.getMethodName());
            if (stackTraceElement.isNativeMethod()) {
                str2 = "(Native Method)";
            } else {
                if (stackTraceElement.getFileName() != null) {
                    int lineNumber = stackTraceElement.getLineNumber();
                    sb.append("(");
                    if (lineNumber >= 0) {
                        sb.append(stackTraceElement.getFileName());
                        str = EventType.EventAssociationExtra.JOINT;
                    } else {
                        sb.append(stackTraceElement.getFileName());
                        sb.append(")");
                        sb.append("\n");
                    }
                } else if (stackTraceElement.getLineNumber() >= 0) {
                    str = "(Unknown Source:";
                } else {
                    str2 = "(Unknown Source)";
                }
                sb.append(str);
                sb.append(stackTraceElement.getLineNumber());
                sb.append(")");
                sb.append("\n");
            }
            sb.append(str2);
            sb.append("\n");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final void v(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (b || c) {
            printV(str, str2);
        }
    }

    @JvmStatic
    public static final void w(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        printW(str, str2);
    }

    @JvmStatic
    public static final void wtf(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Log.e(f + Soundex.SILENT_MARKER + str, str2);
    }

    public final boolean getDebugMode() {
        return c;
    }

    public final boolean isDebugging() {
        return b;
    }

    public final boolean isLogOn() {
        return f1619a;
    }

    public final void setDebugMode(boolean z) {
        c = z;
    }

    @JvmStatic
    public static final void d(String str, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, NotificationCompat.CATEGORY_MESSAGE);
        SDKLog sDKLog = INSTANCE;
        if (sDKLog.isDebugging() || sDKLog.getDebugMode()) {
            printD(str, function0.invoke());
        }
    }

    @JvmStatic
    public static final void e(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkNotNullParameter(th, "tr");
        printE(str, str2 + ", " + toString(th));
    }

    @JvmStatic
    public static final String getStackTrace(Thread thread) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        StackTraceElement[] stackTrace = thread.getStackTrace();
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNull(stackTrace);
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append("\nat ");
            sb.append(stackTraceElement);
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    @JvmStatic
    public static final void i(String str, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, NotificationCompat.CATEGORY_MESSAGE);
        SDKLog sDKLog = INSTANCE;
        if (sDKLog.isLogOn() || sDKLog.getDebugMode()) {
            printI(str, function0.invoke());
        }
    }

    @JvmStatic
    public static final void v(String str, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, NotificationCompat.CATEGORY_MESSAGE);
        SDKLog sDKLog = INSTANCE;
        if (sDKLog.isDebugging() || sDKLog.getDebugMode()) {
            printV(str, function0.invoke());
        }
    }

    @JvmStatic
    public static final void w(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkNotNullParameter(th, "tr");
        printW(str, str2 + ", " + toString(th));
    }

    @JvmStatic
    public static final void wtf(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.checkNotNullParameter(th, "tr");
        wtf(str, str2 + ", " + toString(th));
    }

    @JvmStatic
    public static final void e(String str, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, NotificationCompat.CATEGORY_MESSAGE);
        printE(str, function0.invoke());
    }

    @JvmStatic
    public static final void w(String str, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, NotificationCompat.CATEGORY_MESSAGE);
        printW(str, function0.invoke());
    }

    @JvmStatic
    public static final void wtf(String str, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(function0, NotificationCompat.CATEGORY_MESSAGE);
        wtf(str, function0.invoke());
    }
}
