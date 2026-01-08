package com.oplus.cardwidget.util;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import com.oplus.aiunit.vision.d61;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0003J\b\u0010\u000f\u001a\u00020\u0004H\u0003J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004J\u001e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0016\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004J\u001e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004J\u0016\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004J\u001e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/oplus/cardwidget/util/Logger;", "", "()V", "DEBUG_TAG", "", "HEAD_TAG", "KEY_DEBUG_SWITCHER", "TAG", "VERSION_CODE", "debugSwitchObserver", "Landroid/database/ContentObserver;", "isDebuggable", "", "buildLogMsg", "content", "buildMsgSuffix", "d", "", TriggerEvent.NOTIFICATION_TAG, "debug", "widgetCode", "dynamicUpdateDebugSwitch", "context", "Landroid/content/Context;", "e", "error", "i", "info", "registerDebugSwitchObserver", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class Logger {
    private static final String DEBUG_TAG = "DEBUG_";
    private static final String HEAD_TAG = "CardWidget.";
    public static final Logger INSTANCE = new Logger();
    private static final String KEY_DEBUG_SWITCHER = "log_switch_type";
    private static final String TAG = "Logger";
    private static final String VERSION_CODE = "2000005";
    private static ContentObserver debugSwitchObserver;
    private static boolean isDebuggable;

    /* loaded from: classes7.dex */
    public static final class a extends ContentObserver {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f13260a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(null);
            this.f13260a = context;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            Logger.dynamicUpdateDebugSwitch(this.f13260a);
            Logger.INSTANCE.d(Logger.TAG, Intrinsics.stringPlus("onChange: isDebuggable = ", Boolean.valueOf(Logger.isDebuggable)));
        }
    }

    private Logger() {
    }

    @JvmStatic
    private static final String buildLogMsg(String str) {
        StringBuilder a2 = d61.a(str, FileHighlighter.PARAMS_DIVIDER);
        a2.append(buildMsgSuffix());
        return a2.toString();
    }

    @JvmStatic
    private static final String buildMsgSuffix() {
        return "[sdk:v2000005]";
    }

    @JvmStatic
    public static final void dynamicUpdateDebugSwitch(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        if (Settings.System.getInt(context.getContentResolver(), KEY_DEBUG_SWITCHER, 0) == 1) {
            z = true;
        }
        isDebuggable = z;
    }

    @JvmStatic
    public static final void registerDebugSwitchObserver(Context context) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            debugSwitchObserver = new a(context);
            Uri uriFor = Settings.System.getUriFor(KEY_DEBUG_SWITCHER);
            ContentObserver contentObserver = debugSwitchObserver;
            if (contentObserver == null) {
                unit = null;
            } else {
                context.getContentResolver().registerContentObserver(uriFor, false, contentObserver);
                contentObserver.onChange(false);
                unit = Unit.INSTANCE;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            INSTANCE.e(TAG, Intrinsics.stringPlus("registerDebugSwitchObserver error: ", r3));
        }
    }

    public final void d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "content");
        if (isDebuggable) {
            Log.d(Intrinsics.stringPlus(HEAD_TAG, str), buildLogMsg(str2));
        }
    }

    public final void debug(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "widgetCode");
        Intrinsics.checkNotNullParameter(str3, "content");
        d(str, "[DEBUG_" + str2 + ']' + buildLogMsg(str3));
    }

    public final void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "content");
        Log.e(Intrinsics.stringPlus(HEAD_TAG, str), buildLogMsg(str2));
    }

    public final void error(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "widgetCode");
        Intrinsics.checkNotNullParameter(str3, "content");
        e(str, "[DEBUG_" + str2 + ']' + buildLogMsg(str3));
    }

    public final void i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "content");
        Log.i(Intrinsics.stringPlus(HEAD_TAG, str), buildLogMsg(str2));
    }

    public final void info(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, "widgetCode");
        Intrinsics.checkNotNullParameter(str3, "content");
        i(str, "[DEBUG_" + str2 + ']' + buildLogMsg(str3));
    }
}
