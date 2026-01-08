package com.oplus.aiunit.vision;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.g8b;
import com.oplus.aiunit.vision.rco;
import com.oplus.tbl.exoplayer2.MediaItem;
import com.oplus.tbl.exoplayer2.drm.DrmSessionManager;
import com.oplus.tbl.exoplayer2.drm.DrmSessionManagerProvider;
import com.oplus.tbl.exoplayer2.source.dash.DashMediaSource;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.input.UncheckedBufferedReader;
import org.apache.commons.io.output.UncheckedFilterWriter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class rnk implements ListenerSet.Event, bkl, DrmSessionManagerProvider, g8b.a, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9554a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rnk(Object obj, int i) {
        this.f9554a = i;
        this.b = obj;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        int i = this.f9554a;
        Object obj2 = this.b;
        switch (i) {
            case 5:
                return UncheckedBufferedReader.s((UncheckedBufferedReader) obj2, ((Long) obj).longValue());
            default:
                return UncheckedFilterWriter.X((UncheckedFilterWriter) obj2, ((Character) obj).charValue());
        }
    }

    @Override // com.oplus.tbl.exoplayer2.drm.DrmSessionManagerProvider
    public final DrmSessionManager get(MediaItem mediaItem) {
        return DashMediaSource.Factory.lambda$setDrmSessionManager$0((DrmSessionManager) this.b, mediaItem);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$37((SimpleBasePlayer.State) this.b, (Player.Listener) obj);
    }

    @Override // com.oplus.aiunit.vision.g8b.a
    public final void onClick(int i) {
        z7b z7b = (z7b) this.b;
        if (i == -2) {
            if (z7b != null) {
                z7b.onClickDownloadAndInstallNegativeButton();
            }
            ((rco.a) ceo.f2766a).a();
        } else if (i == -1) {
            if (z7b != null) {
                z7b.onClickDownloadAndInstallPositiveButton();
            }
            ((rco.a) ceo.f2766a).d();
        }
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return sn4.a("intent getStringArrayListExtra exception:", (Exception) this.b);
    }
}
