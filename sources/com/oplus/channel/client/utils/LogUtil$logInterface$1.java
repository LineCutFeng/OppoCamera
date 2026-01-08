package com.oplus.channel.client.utils;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J$\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J$\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J$\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J$\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\r"}, d2 = {"com/oplus/channel/client/utils/LogUtil$logInterface$1", "Lcom/oplus/channel/client/utils/LogInterface;", "d", "", TriggerEvent.NOTIFICATION_TAG, "", NotificationCompat.CATEGORY_MESSAGE, "th", "", "e", "i", "v", "w", "client_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class LogUtil$logInterface$1 implements LogInterface {
    @Override // com.oplus.channel.client.utils.LogInterface
    public void d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (LogUtil.debuggable) {
            String stringPlus = Intrinsics.stringPlus(LogUtil.head, str);
            Log.d(stringPlus, "(" + ((Object) Thread.currentThread().getName()) + ')' + str2);
        }
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (LogUtil.debuggable) {
            String stringPlus = Intrinsics.stringPlus(LogUtil.head, str);
            Log.e(stringPlus, "(" + ((Object) Thread.currentThread().getName()) + ')' + str2);
            return;
        }
        Log.e(Intrinsics.stringPlus(LogUtil.head, str), str2);
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (LogUtil.debuggable) {
            String stringPlus = Intrinsics.stringPlus(LogUtil.head, str);
            Log.i(stringPlus, "(" + ((Object) Thread.currentThread().getName()) + ')' + str2);
            return;
        }
        Log.i(Intrinsics.stringPlus(LogUtil.head, str), str2);
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void v(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (LogUtil.debuggable) {
            String stringPlus = Intrinsics.stringPlus(LogUtil.head, str);
            Log.v(stringPlus, "(" + ((Object) Thread.currentThread().getName()) + ')' + str2);
        }
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void w(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (LogUtil.debuggable) {
            String stringPlus = Intrinsics.stringPlus(LogUtil.head, str);
            Log.w(stringPlus, "(" + ((Object) Thread.currentThread().getName()) + ')' + str2);
            return;
        }
        Log.w(Intrinsics.stringPlus(LogUtil.head, str), str2);
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void d(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (LogUtil.debuggable) {
            String stringPlus = Intrinsics.stringPlus(" exception:", th == null ? "" : th.getMessage());
            String stringPlus2 = Intrinsics.stringPlus(LogUtil.head, str);
            Log.d(stringPlus2, "(" + ((Object) Thread.currentThread().getName()) + ')' + str2 + stringPlus);
        }
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void e(String str, String str2, Throwable th) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        String stringPlus = Intrinsics.stringPlus(" exception:", th == null ? "" : th.getMessage());
        if (LogUtil.debuggable) {
            str3 = Intrinsics.stringPlus(LogUtil.head, str);
            str4 = "(" + ((Object) Thread.currentThread().getName()) + ')' + str2 + stringPlus;
        } else {
            str3 = Intrinsics.stringPlus(LogUtil.head, str);
            str4 = Intrinsics.stringPlus(str2, stringPlus);
        }
        Log.e(str3, str4);
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void i(String str, String str2, Throwable th) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        String stringPlus = Intrinsics.stringPlus(" exception:", th == null ? "" : th.getMessage());
        if (LogUtil.debuggable) {
            str3 = Intrinsics.stringPlus(LogUtil.head, str);
            str4 = "(" + ((Object) Thread.currentThread().getName()) + ')' + str2 + stringPlus;
        } else {
            str3 = Intrinsics.stringPlus(LogUtil.head, str);
            str4 = Intrinsics.stringPlus(str2, stringPlus);
        }
        Log.i(str3, str4);
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void v(String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        if (LogUtil.debuggable) {
            String stringPlus = Intrinsics.stringPlus(" exception:", th == null ? "" : th.getMessage());
            String stringPlus2 = Intrinsics.stringPlus(LogUtil.head, str);
            Log.v(stringPlus2, "(" + ((Object) Thread.currentThread().getName()) + ')' + str2 + stringPlus);
        }
    }

    @Override // com.oplus.channel.client.utils.LogInterface
    public void w(String str, String str2, Throwable th) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        String stringPlus = Intrinsics.stringPlus(" exception:", th == null ? "" : th.getMessage());
        if (LogUtil.debuggable) {
            str3 = Intrinsics.stringPlus(LogUtil.head, str);
            str4 = "(" + ((Object) Thread.currentThread().getName()) + ')' + str2 + stringPlus;
        } else {
            str3 = Intrinsics.stringPlus(LogUtil.head, str);
            str4 = Intrinsics.stringPlus(str2, stringPlus);
        }
        Log.w(str3, str4);
    }
}
