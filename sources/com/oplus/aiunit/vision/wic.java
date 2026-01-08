package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.bv4;
import com.oplus.tblplayer.misc.MediaUrl;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class wic implements ListenerSet.Event, bv4.b, MediaUrl.CacheKeyFactory {
    @Override // com.oplus.tblplayer.misc.MediaUrl.CacheKeyFactory
    public final String buildCacheKey(Uri uri) {
        return MediaUrl.b(uri);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onRenderedFirstFrame();
    }

    @Override // com.oplus.aiunit.vision.bv4.b
    public final void b(Long l) {
    }
}
