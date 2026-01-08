package com.oplus.tbl.exoplayer2.ext.av1;

import com.oplus.tbl.exoplayer2.ExoPlayerLibraryInfo;
import com.oplus.tbl.exoplayer2.util.LibraryLoader;

/* loaded from: classes11.dex */
public final class Gav1Library {
    private static final LibraryLoader LOADER = new LibraryLoader("gav1JNI");

    static {
        ExoPlayerLibraryInfo.registerModule("goog.exo.gav1");
    }

    private Gav1Library() {
    }

    public static boolean isAvailable() {
        return LOADER.isAvailable();
    }
}
