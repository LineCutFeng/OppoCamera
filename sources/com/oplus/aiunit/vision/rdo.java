package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: SimpleLog.java */
/* loaded from: classes.dex */
public final class rdo extends kbo {

    /* renamed from: a  reason: collision with root package name */
    public final ado f9390a;

    public rdo(ndo ndo) {
        this.f9390a = ndo;
    }

    @Override // com.oplus.aiunit.vision.kbo
    public final void checkAndLog(String str, String str2, boolean z, byte b) {
        ado ado;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (getFileLogLevel() != -1 && b >= getFileLogLevel() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (ado = this.f9390a) != null) {
                ((ndo) ado).b(str, str2, b, getLogType());
            }
            if (z && getConsoleLogLevel() != -1 && b >= getConsoleLogLevel()) {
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
    }
}
