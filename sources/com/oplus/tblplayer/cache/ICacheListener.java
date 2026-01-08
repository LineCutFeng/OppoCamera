package com.oplus.tblplayer.cache;

import com.oplus.tblplayer.misc.MediaUrl;

/* loaded from: classes9.dex */
public interface ICacheListener {
    void onCacheError(MediaUrl mediaUrl, int i, String str);

    void onCacheFinish(MediaUrl mediaUrl, long j, long j2, long j3, long j4);

    void onCacheStart(MediaUrl mediaUrl);

    default void onCacheCancel(MediaUrl mediaUrl) {
    }
}
