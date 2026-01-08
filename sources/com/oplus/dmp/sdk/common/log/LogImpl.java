package com.oplus.dmp.sdk.common.log;

import android.util.Log;
import com.oplus.dmp.sdk.common.Const;
import java.util.Locale;

/* access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class LogImpl implements ILogger {
    private static final String LOG_TAG = "DmpSdk";
    private final int mLogLevel;

    public LogImpl(boolean z) {
        if (z) {
            this.mLogLevel = 2;
        } else {
            this.mLogLevel = getLogLevel();
        }
    }

    private int getLogLevel() {
        if (Log.isLoggable(LOG_TAG, 2)) {
            return 2;
        }
        if (Log.isLoggable(LOG_TAG, 3)) {
            return 3;
        }
        return 4;
    }

    private String getLogStr(String str, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return str;
        }
        return String.format(Locale.US, str, objArr);
    }

    @Override // com.oplus.dmp.sdk.common.log.ILogger
    public void d(String str, String str2, Object... objArr) {
        if (this.mLogLevel <= 3) {
            Log.d(Const.getLogTag(str), getLogStr(str2, objArr));
        }
    }

    @Override // com.oplus.dmp.sdk.common.log.ILogger
    public void e(String str, String str2, Object... objArr) {
        Log.e(Const.getLogTag(str), getLogStr(str2, objArr));
    }

    @Override // com.oplus.dmp.sdk.common.log.ILogger
    public void i(String str, String str2, Object... objArr) {
        Log.i(Const.getLogTag(str), getLogStr(str2, objArr));
    }

    @Override // com.oplus.dmp.sdk.common.log.ILogger
    public void v(String str, String str2, Object... objArr) {
        if (this.mLogLevel <= 2) {
            Log.v(Const.getLogTag(str), getLogStr(str2, objArr));
        }
    }

    @Override // com.oplus.dmp.sdk.common.log.ILogger
    public void w(String str, String str2, Object... objArr) {
        Log.w(Const.getLogTag(str), getLogStr(str2, objArr));
    }
}
