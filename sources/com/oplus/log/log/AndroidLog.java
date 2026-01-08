package com.oplus.log.log;

import android.util.Log;
import com.oplus.aiunit.vision.kbo;
import com.oplus.log.Logger;

/* loaded from: classes11.dex */
public class AndroidLog extends kbo {
    @Override // com.oplus.aiunit.vision.kbo
    public void checkAndLog(String str, String str2, boolean z, byte b) {
        if ((b < getConsoleLogLevel() && getConsoleLogLevel() == -1) || !z) {
            return;
        }
        if (!Logger.isDebug() && !Logger.isPrint()) {
            return;
        }
        if (b == 1) {
            Log.v(str, str2);
        } else if (b == 2) {
            Log.d(str, str2);
        } else if (b == 3) {
            Log.i(str, str2);
        } else if (b == 4) {
            Log.w(str, str2);
        } else if (b == 5) {
            Log.e(str, str2);
        }
    }
}
