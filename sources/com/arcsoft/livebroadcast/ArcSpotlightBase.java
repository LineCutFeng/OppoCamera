package com.arcsoft.livebroadcast;

/* loaded from: classes.dex */
abstract class ArcSpotlightBase {
    public static final int ASL_MERR_BAD_STATE = 5;
    public static final int ASL_MERR_BOUNDID_ERROR = 32768;
    public static final int ASL_MERR_EXPIRED = 7;
    public static final int ASL_MERR_FILE_NOT_FOUND = 6;
    public static final int ASL_MERR_INVALID_PARAM = 2;
    public static final int ASL_MERR_NO_MEMORY = 4;
    public static final int ASL_MERR_UNKNOWN = 1;
    public static final int ASL_MERR_UNSUPPORTED = 3;
    private static final int MERR_BASIC_BASE = 1;
    protected long nativeObjectRef;

    static {
        System.loadLibrary("mpbase");
        System.loadLibrary("arcsoft_beauty_ex");
    }

    public ArcSpotlightVersion getVersion() {
        return (ArcSpotlightVersion) nativeGetVersion(this.nativeObjectRef);
    }

    public abstract Object nativeGetVersion(long j);
}
