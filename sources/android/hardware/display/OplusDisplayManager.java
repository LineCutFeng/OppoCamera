package android.hardware.display;

import android.os.Bundle;
import com.oplus.aiunit.vision.q8j;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.yge;

/* loaded from: classes.dex */
public class OplusDisplayManager {
    private static final boolean DEBUG = true;
    private static final String TAG = "OplusDisplayManager";

    /* loaded from: classes.dex */
    public static class LazyHolder {
        private static final OplusDisplayManager INSTANCE = new OplusDisplayManager();

        private LazyHolder() {
        }
    }

    public static OplusDisplayManager getInstance() {
        return LazyHolder.INSTANCE;
    }

    public Bundle getScreenMultiBitsSupport() {
        q8j.f(TAG, "getScreenMultiBitsSupport", null);
        return null;
    }

    public Bundle getScreenProductionTime() {
        q8j.f(TAG, "getScreenProductionTime", null);
        return null;
    }

    public void setFakeLux(int i, boolean z, int i2, int i3) {
        StringBuilder sb = new StringBuilder("setFakeLux, displayId= ");
        sb.append(i);
        sb.append(",on= ");
        sb.append(z);
        sb.append(",type= ");
        q8j.f(TAG, yge.a(sb, i2, ",fakeLux=", i3), null);
    }

    public void setSpecBrightness(int i, String str, int i2) {
        StringBuilder b = s13.b("setSpecBrightness, gear= ", i, ",reason= ", str, ",rate=");
        b.append(i2);
        q8j.f(TAG, b.toString(), null);
    }

    private OplusDisplayManager() {
    }
}
