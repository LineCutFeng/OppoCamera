package com.heytap.accessory.nfc.sdk.logger;

import android.util.Log;
import com.heytap.accessory.nfc.sdk.logger.Logger;
import com.heytap.accessory.nfc.sdk.logger.a;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f1494a;
    public final Logger b;

    public b(String str, Logger logger) {
        this.f1494a = str;
        this.b = logger;
    }

    public final void a(String str, Logger.Level level) {
        if (str == null) {
            str = "empty";
        }
        ((a) this.b).getClass();
        int i = a.C0071a.f1493a[level.ordinal()];
        int i2 = 3;
        if (i != 1) {
            if (i == 2) {
                i2 = 4;
            } else if (i == 3) {
                i2 = 5;
            } else if (i == 4) {
                i2 = 6;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        Log.println(i2, this.f1494a, str);
    }
}
