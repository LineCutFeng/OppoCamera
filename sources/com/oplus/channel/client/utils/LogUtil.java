package com.oplus.channel.client.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.apache.commons.io.FilenameUtils;

@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0007J$\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u0012\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0007J\u001a\u0010\u001b\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0007J$\u0010\u001b\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u001a\u0010\u001c\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0007J$\u0010\u001c\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u001a\u0010 \u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0007J$\u0010 \u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u001a\u0010!\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0007J$\u0010!\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/oplus/channel/client/utils/LogUtil;", "", "()V", "HEAD", "", "ON", "PARAM_LOG_SWITCH_STATUS", "TAG", "debugSwitchObserver", "Landroid/database/ContentObserver;", "debuggable", "", "head", "logInterface", "com/oplus/channel/client/utils/LogUtil$logInterface$1", "Lcom/oplus/channel/client/utils/LogUtil$logInterface$1;", "logSwitchStatusUri", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "d", "", TriggerEvent.NOTIFICATION_TAG, NotificationCompat.CATEGORY_MESSAGE, "th", "", "dynamicUpdateDebugSwitch", "uri", "e", "i", "registerDebugContentObserver", "context", "Landroid/content/Context;", "v", "w", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class LogUtil {
    private static final String ON = "1";
    private static final String PARAM_LOG_SWITCH_STATUS = "log_switch_status";
    private static final String TAG = "ChannelClientLogUtil";
    private static ContentObserver debugSwitchObserver;
    private static boolean debuggable;
    public static final LogUtil INSTANCE = new LogUtil();
    private static final String HEAD = "Channel.Client[1000028]";
    private static String head = HEAD;
    private static final Uri logSwitchStatusUri = Uri.parse("content://com.oplus.pantanal.ums.decision/log_switch_status");
    private static final LogUtil$logInterface$1 logInterface = new LogUtil$logInterface$1();

    private LogUtil() {
    }

    @JvmStatic
    public static final void d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        logInterface.d(str, str2);
    }

    @JvmStatic
    public static final void dynamicUpdateDebugSwitch(Uri uri) {
        if (uri != null) {
            debuggable = Intrinsics.areEqual(uri.getQueryParameter(PARAM_LOG_SWITCH_STATUS), "1");
        }
    }

    @JvmStatic
    public static final void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        logInterface.e(str, str2);
    }

    @JvmStatic
    public static final void i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        logInterface.i(str, str2);
    }

    @JvmStatic
    public static final void registerDebugContentObserver(Context context) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            debugSwitchObserver = new ContentObserver() { // from class: com.oplus.channel.client.utils.LogUtil$registerDebugContentObserver$1$1
                @Override // android.database.ContentObserver
                public void onChange(boolean z, Uri uri) {
                    super.onChange(z, uri);
                    LogUtil.dynamicUpdateDebugSwitch(uri);
                    LogUtil.i("ChannelClientLogUtil", Intrinsics.stringPlus("onChange: debuggable = ", Boolean.valueOf(LogUtil.debuggable)));
                }
            };
            String packageName = context.getPackageName();
            StringBuilder sb = new StringBuilder(HEAD);
            Intrinsics.checkNotNullExpressionValue(packageName, "pkg");
            String substring = packageName.substring(StringsKt__StringsKt.lastIndexOf$default(packageName, ".", 0, false, 6, (Object) null), packageName.length());
            Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(substring);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            head = sb.toString();
            ContentObserver contentObserver = debugSwitchObserver;
            if (contentObserver == null) {
                unit = null;
            } else {
                context.getContentResolver().registerContentObserver(logSwitchStatusUri, false, contentObserver);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            e(TAG, "registerContentObserver error", r4);
        }
    }

    @JvmStatic
    public static final void v(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        logInterface.v(str, str2);
    }

    @JvmStatic
    public static final void w(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        logInterface.w(str, str2);
    }

    @JvmStatic
    public static final void d(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        logInterface.d(str, str2, th);
    }

    @JvmStatic
    public static final void e(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        logInterface.e(str, str2, th);
    }

    @JvmStatic
    public static final void i(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        logInterface.i(str, str2, th);
    }

    @JvmStatic
    public static final void v(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        logInterface.v(str, str2, th);
    }

    @JvmStatic
    public static final void w(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        logInterface.w(str, str2, th);
    }
}
