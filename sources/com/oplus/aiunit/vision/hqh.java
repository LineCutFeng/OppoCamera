package com.oplus.aiunit.vision;

import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PresentationPlaybackControl.kt */
/* loaded from: classes8.dex */
public final class hqh implements AVController.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ gqh f5180a;

    /* compiled from: PresentationPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5181a;

        static {
            int[] iArr = new int[AVController.PlaybackState.values().length];
            try {
                iArr[AVController.PlaybackState.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AVController.PlaybackState.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AVController.PlaybackState.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AVController.PlaybackState.STOPPED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AVController.PlaybackState.END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AVController.PlaybackState.ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f5181a = iArr;
        }
    }

    public hqh(gqh gqh) {
        this.f5180a = gqh;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void a(AVController aVController, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(str, "details");
        gqh gqh = this.f5180a;
        boolean areEqual = Intrinsics.areEqual(gqh.f4704a, aVController);
        String str2 = gqh.e;
        if (!areEqual) {
            kg8.e(str2, "[onError] received move out AVController", null);
        } else if (!gqh.f) {
            kg8.e(str2, "[onError] avController not active", null);
        } else {
            AVController.c cVar = gqh.b;
            if (cVar != null) {
                cVar.a(aVController, i, i2, str);
            }
            zr2.e(bl2.a("[onError] what=", i, ", extra=", i2, ", details="), str, str2, null);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void b(AVController aVController, AVController.PlaybackState playbackState) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(playbackState, "state");
        gqh gqh = this.f5180a;
        boolean areEqual = Intrinsics.areEqual(gqh.f4704a, aVController);
        String str = gqh.e;
        if (!areEqual) {
            kg8.e(str, "[onPlaybackStateChanged] received moved out AVController", null);
        } else if (!gqh.f) {
            kg8.e(str, "[onPlaybackStateChanged] avController not active", null);
        } else {
            AVController.c cVar = gqh.b;
            if (cVar != null) {
                cVar.b(aVController, playbackState);
            }
            kg8.e(str, "[onPlaybackStateChanged] state=" + playbackState, null);
            tia q = gqh.q();
            if (q != null) {
                q.c();
            }
            int i = a.f5181a[playbackState.ordinal()];
            IAudioVolumeController iAudioVolumeController = gqh.c;
            switch (i) {
                case 1:
                    AVController.d c = gqh.f4704a.c();
                    if (c.d >= c.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        gqh.r();
                    } else {
                        tia q2 = gqh.q();
                        if (q2 != null) {
                            q2.a();
                        }
                    }
                    if (iAudioVolumeController != null) {
                        iAudioVolumeController.g();
                        return;
                    }
                    return;
                case 2:
                    tia q3 = gqh.q();
                    if (q3 != null) {
                        q3.b();
                    }
                    aVController.a(0, AVController.SeekType.NORMAL);
                    if (iAudioVolumeController != null) {
                        iAudioVolumeController.f();
                        return;
                    }
                    return;
                case 3:
                case 4:
                case 5:
                case 6:
                    tia q4 = gqh.q();
                    if (q4 != null) {
                        q4.b();
                    }
                    if (iAudioVolumeController != null) {
                        iAudioVolumeController.f();
                        return;
                    }
                    return;
                default:
                    kg8.e("PresentationPlaybackControl", "[onPlaybackStateChanged] ignore playbackState: " + playbackState, null);
                    return;
            }
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void c(AVController aVController, int i, int i2, String str) {
        IAudioVolumeController.AudioState audioState;
        boolean z;
        long j;
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(str, "details");
        gqh gqh = this.f5180a;
        boolean areEqual = Intrinsics.areEqual(gqh.f4704a, aVController);
        String str2 = gqh.e;
        if (!areEqual) {
            kg8.e(str2, "[onInfo] received move out AVController", null);
        } else if (!gqh.f) {
            kg8.e(str2, "[onInfo] avController not active", null);
        } else {
            AVController.c cVar = gqh.b;
            if (cVar != null) {
                cVar.c(aVController, i, i2, str);
            }
            tia q = gqh.q();
            if (q != null) {
                q.c();
            }
            if (i == -16777209) {
                kg8.e(str2, "[onInfo] sound", null);
            } else if (i != -1048568) {
                sum.a("[onInfo] what=", i, str2, null);
            } else {
                kg8.e(str2, "[onInfo] ready, autoPlay=" + zbn.b(), null);
                IAudioVolumeController iAudioVolumeController = gqh.c;
                if (iAudioVolumeController != null) {
                    audioState = iAudioVolumeController.c();
                } else {
                    audioState = null;
                }
                if (audioState == IAudioVolumeController.AudioState.AUDIO_STATE_MUTE) {
                    z = true;
                } else {
                    z = false;
                }
                aVController.b(z);
                Long l = gqh.l;
                if (l != null) {
                    j = l.longValue();
                } else {
                    j = 0;
                }
                gqh.a(j, null);
                gqh.l = null;
                gqh.j(PlaybackState.PLAYING, null);
            }
        }
    }
}
