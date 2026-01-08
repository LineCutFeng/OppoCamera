package android.hardware.cabc;

import android.util.Log;
import com.oplus.aiunit.vision.zr2;

/* loaded from: classes.dex */
public class CabcManager {
    private static final boolean DEBUG = true;
    public static final int OFF_MODE = 0;
    public static final int PIC_MODE = 2;
    private static final String TAG = "CabcManager";
    public static final int UI_MODE = 1;
    public static final int VIDEO_MODE = 3;
    private static volatile CabcManager sCabcManagerInstance;

    private CabcManager() {
    }

    public static CabcManager getCabcManagerInstance() {
        if (sCabcManagerInstance == null) {
            synchronized (CabcManager.class) {
                if (sCabcManagerInstance == null) {
                    sCabcManagerInstance = new CabcManager();
                }
            }
        }
        return sCabcManagerInstance;
    }

    public void closeCabc() {
        Log.d(TAG, "closeCabc========");
    }

    public int getMode() {
        return 3;
    }

    public void openCabc() {
        Log.d(TAG, "openCabc========");
    }

    public void setMode(int i) {
        zr2.c("setMode======mode = ", i, TAG);
    }
}
