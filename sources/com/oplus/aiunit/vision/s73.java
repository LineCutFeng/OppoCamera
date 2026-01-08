package com.oplus.aiunit.vision;

import android.os.Handler;
import com.oplus.aiunit.vision.udh;
import com.oplus.gallery.framework.abilities.cast.action.CastSlideTo;
import com.oplus.gallery.framework.abilities.cast.action.PlayerOperation;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* compiled from: CastPlayer.kt */
/* loaded from: classes9.dex */
public final class s73 implements AVController {

    /* renamed from: a  reason: collision with root package name */
    public final x5a f9781a;
    public final AVController.d b = new AVController.d(0);
    public boolean c;
    public AVController.c d;

    public s73(x5a x5a) {
        this.f9781a = x5a;
        AVController.PlaybackState playbackState = AVController.PlaybackState.IDLE;
    }

    public static void e(AVController.PlaybackState playbackState) {
        Intrinsics.checkNotNullParameter(playbackState, "<set-?>");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void a(long j, AVController.SeekType seekType) {
        kg8.e("CastPlayer", "seekTo, position=" + j + " seekType=" + seekType, null);
        x5a x5a = this.f9781a;
        if (x5a != null) {
            AVController.SeekType seekType2 = AVController.SeekType.ENABLE_PREVIEW;
            AVController.d dVar = this.b;
            if (seekType2 == seekType) {
                dVar.f = true;
                int i = (int) j;
                udh.a aVar = new udh.a();
                aVar.b(PlayerOperation.SEEK_FROM);
                aVar.c = i;
                x5a.C6(aVar.a(), null);
                return;
            }
            dVar.f = false;
            dVar.d = j;
            int i2 = (int) j;
            udh.a aVar2 = new udh.a();
            aVar2.b(PlayerOperation.SEEK_TO);
            aVar2.b = i2;
            x5a.C6(aVar2.a(), null);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final AVController.d c() {
        AVController.d dVar = new AVController.d(0);
        AVController.d dVar2 = this.b;
        dVar.d = dVar2.d;
        dVar.c = dVar2.c;
        dVar.e = dVar2.e;
        dVar.g = false;
        dVar.f = false;
        return dVar;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final boolean d() {
        return false;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void g(LongRange longRange) {
        boolean z = this.c;
        x5a x5a = this.f9781a;
        if (z) {
            kg8.e("CastPlayer", "play, replay when completed", null);
            if (x5a != null) {
                x5a.C6(n73.b(CastSlideTo.SLIDE_TO_NONE, true, true, 0, 24), null);
            }
        } else if (x5a != null) {
            udh.a aVar = new udh.a();
            aVar.b(PlayerOperation.PLAY);
            x5a.C6(aVar.a(), null);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final long getCurrentPosition() {
        return this.b.d;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final long getDuration() {
        return this.b.c;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void h(AVController.c cVar, Handler handler, boolean z) {
        Intrinsics.checkNotNullParameter(cVar, "listener");
        this.d = cVar;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void i(AVController.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "listener");
        this.d = null;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final boolean isPlaying() {
        return this.b.e;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void l(AVPlayer.VideoPlayType videoPlayType) {
        Intrinsics.checkNotNullParameter(videoPlayType, "type");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void pause() {
        x5a x5a = this.f9781a;
        if (x5a != null) {
            udh.a aVar = new udh.a();
            aVar.b(PlayerOperation.PAUSE);
            x5a.C6(aVar.a(), null);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void setVideoEffects(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "effectKeys");
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void stop() {
        x5a x5a = this.f9781a;
        if (x5a != null) {
            udh.a aVar = new udh.a();
            aVar.b(PlayerOperation.PAUSE);
            x5a.C6(aVar.a(), null);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void b(boolean z) {
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController
    public final void setLooping(boolean z) {
    }
}
