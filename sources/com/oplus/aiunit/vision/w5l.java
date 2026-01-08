package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.MediaItem;
import com.oplus.tbl.exoplayer2.drm.DrmSessionManager;
import com.oplus.tbl.exoplayer2.drm.DrmSessionManagerProvider;
import com.oplus.tbl.exoplayer2.source.smoothstreaming.SsMediaSource;
import java.net.URL;
import org.apache.commons.io.function.IOSupplier;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class w5l implements DrmSessionManagerProvider, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f11573a;

    public /* synthetic */ w5l(Object obj) {
        this.f11573a = obj;
    }

    @Override // com.oplus.tbl.exoplayer2.drm.DrmSessionManagerProvider
    public final DrmSessionManager get(MediaItem mediaItem) {
        return SsMediaSource.Factory.a((DrmSessionManager) this.f11573a, mediaItem);
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return ((URL) this.f11573a).openStream();
    }
}
