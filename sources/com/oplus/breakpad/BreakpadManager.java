package com.oplus.breakpad;

import com.oplus.aiunit.vision.tsb;

/* loaded from: classes7.dex */
public class BreakpadManager {
    static {
        tsb.b("media_breakpad_jni");
    }

    public static native void fakeCrash(String str, String str2);

    public static native int getNativeTid();

    public static native synchronized void guardScene(String str, String str2);

    public static native synchronized void guardSceneWithTid(int i, String str, String str2);

    public static native void registerBreakpad(String str);

    public static native void registerBreakpadWithSignals(String str, int[] iArr);

    public static native void setCachedFile(String str);

    public static native void setCrashFolder(String str);

    public static native void setFilePath(String str);

    public static native void setRename(boolean z);

    public static native void testCrash();

    public static native synchronized void unguardScene(String str, String str2);

    public static native synchronized void unguardSceneWithTid(int i, String str, String str2);
}
