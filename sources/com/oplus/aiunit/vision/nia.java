package com.oplus.aiunit.vision;

import com.oplus.gallery.common.playbackcontrol.PlaybackRequest;
import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.standard_lib.codec.player.AVController;

/* compiled from: IPhotoPlaybackControl.kt */
/* loaded from: classes8.dex */
public interface nia {
    void a(long j, AVController.SeekType seekType);

    void b(boolean z);

    AVController.d c();

    boolean d();

    void e();

    boolean f();

    int g();

    long getCurrentPosition();

    long getDuration();

    boolean h();

    void i(AVController aVController);

    boolean isPlaying();

    void j(PlaybackState playbackState, PlaybackRequest playbackRequest);

    void k(AVController aVController);

    void l(boolean z);

    void m();

    void n(Long l);

    boolean o();

    void p(boolean z, boolean z2);

    void setLooping(boolean z);
}
