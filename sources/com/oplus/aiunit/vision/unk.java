package com.oplus.aiunit.vision;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.g8b;
import com.oplus.aiunit.vision.rco;
import com.oplus.tbl.exoplayer2.MediaItem;
import com.oplus.tbl.exoplayer2.drm.DrmSessionManager;
import com.oplus.tbl.exoplayer2.drm.DrmSessionManagerProvider;
import com.oplus.tbl.exoplayer2.source.hls.HlsMediaSource;
import org.apache.commons.io.function.IOPredicate;
import org.apache.commons.io.function.IOTriFunction;
import org.apache.commons.io.output.UncheckedFilterWriter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class unk implements ListenerSet.Event, DrmSessionManagerProvider, g8b.a, IOPredicate, IOTriFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f10900a;

    public /* synthetic */ unk(Object obj) {
        this.f10900a = obj;
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public final Object apply(Object obj, Object obj2, Object obj3) {
        return UncheckedFilterWriter.a((UncheckedFilterWriter) this.f10900a, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
    }

    @Override // com.oplus.tbl.exoplayer2.drm.DrmSessionManagerProvider
    public final DrmSessionManager get(MediaItem mediaItem) {
        return HlsMediaSource.Factory.a((DrmSessionManager) this.f10900a, mediaItem);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$40((SimpleBasePlayer.State) this.f10900a, (Player.Listener) obj);
    }

    @Override // com.oplus.aiunit.vision.g8b.a
    public final void onClick(int i) {
        z7b z7b = (z7b) this.f10900a;
        if (i == -2) {
            if (z7b != null) {
                z7b.onClickOnlyInstallNegativeButton();
            }
            ((rco.a) ceo.f2766a).a();
        } else if (i == -1) {
            if (z7b != null) {
                z7b.onClickOnlyInstallPositiveButton();
            }
            ((rco.a) ceo.f2766a).b();
        }
    }

    @Override // org.apache.commons.io.function.IOPredicate
    public final boolean test(Object obj) {
        return IOPredicate.m((IOPredicate) this.f10900a, obj);
    }
}
