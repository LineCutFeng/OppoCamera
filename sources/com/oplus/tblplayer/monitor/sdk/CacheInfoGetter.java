package com.oplus.tblplayer.monitor.sdk;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.oplus.tblplayer.config.Globals;

/* loaded from: classes10.dex */
public class CacheInfoGetter {
    public static long getCachedBytes(@Nullable String str, Uri uri) {
        Globals.getGlobalPreCache();
        if (str != null) {
            return 0;
        }
        uri.toString();
        return 0;
    }
}
