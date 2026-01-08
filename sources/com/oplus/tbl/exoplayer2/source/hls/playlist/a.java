package com.oplus.tbl.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.oplus.tbl.exoplayer2.source.hls.playlist.DefaultHlsPlaylistTracker;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultHlsPlaylistTracker.MediaPlaylistBundle f16165a;
    public final /* synthetic */ Uri b;

    public /* synthetic */ a(DefaultHlsPlaylistTracker.MediaPlaylistBundle mediaPlaylistBundle, Uri uri) {
        this.f16165a = mediaPlaylistBundle;
        this.b = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f16165a.lambda$loadPlaylistInternal$0(this.b);
    }
}
