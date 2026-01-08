package com.oplus.aiunit.vision;

import com.oplus.gallery.common.playbackcontrol.PlaybackState;
import com.oplus.gallery.framework.abilities.hardware.audio.IAudioVolumeController;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLocalPlaybackControl.kt */
/* loaded from: classes8.dex */
public final class z2g implements AVController.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x2g f12818a;

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12819a;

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
            f12819a = iArr;
        }
    }

    /* compiled from: PhotoLocalPlaybackControl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPlaybackStateChanged] delayed, isPlayingBeforeSeeking = true";
        }
    }

    public z2g(x2g x2g) {
        this.f12818a = x2g;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void a(AVController aVController, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(str, "details");
        x2g x2g = this.f12818a;
        if (!Intrinsics.areEqual(x2g.f11945a, aVController)) {
            kg8.e(x2g.s(), "[onError] received move out AVController", null);
        } else if (!x2g.i) {
            kg8.e(x2g.s(), "[onError] avController not active", null);
        } else {
            AVController.c cVar = x2g.b;
            if (cVar != null) {
                cVar.a(aVController, i, i2, str);
            }
            zr2.e(bl2.a("[onError] what=", i, ", extra=", i2, ", details="), str, x2g.s(), null);
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void b(AVController aVController, AVController.PlaybackState playbackState) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(playbackState, "state");
        x2g x2g = this.f12818a;
        if (!Intrinsics.areEqual(x2g.f11945a, aVController)) {
            kg8.e(x2g.s(), "[onPlaybackStateChanged] received moved out AVController", null);
        } else if (!x2g.i) {
            kg8.e(x2g.s(), "[onPlaybackStateChanged] avController not active", null);
        } else {
            AVController.c cVar = x2g.b;
            if (cVar != null) {
                cVar.b(aVController, playbackState);
            }
            kg8.e(x2g.s(), "[onPlaybackStateChanged] state=" + playbackState, null);
            tia q = x2g.q();
            if (q != null) {
                q.c();
            }
            int i = a.f12819a[playbackState.ordinal()];
            Lazy lazy = x2g.o;
            switch (i) {
                case 1:
                    AVController.d c = x2g.f11945a.c();
                    if (c.d >= c.c) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        x2g.f11945a.a(0, AVController.SeekType.NORMAL);
                        tia q2 = x2g.q();
                        if (q2 != null) {
                            q2.b();
                        }
                        x2g.j(PlaybackState.PAUSED, null);
                    } else {
                        tia q3 = x2g.q();
                        if (q3 != null) {
                            q3.a();
                        }
                    }
                    IAudioVolumeController iAudioVolumeController = (IAudioVolumeController) lazy.getValue();
                    if (iAudioVolumeController != null) {
                        iAudioVolumeController.g();
                    }
                    if (x2g.k) {
                        kg8.c("PhotoLocalPlaybackControl", 3, b.INSTANCE);
                        x2g.m = true;
                        return;
                    }
                    return;
                case 2:
                    tia q4 = x2g.q();
                    if (q4 != null) {
                        q4.b();
                    }
                    IAudioVolumeController iAudioVolumeController2 = (IAudioVolumeController) lazy.getValue();
                    if (iAudioVolumeController2 != null) {
                        iAudioVolumeController2.f();
                        return;
                    }
                    return;
                case 3:
                case 4:
                case 5:
                case 6:
                    tia q5 = x2g.q();
                    if (q5 != null) {
                        q5.b();
                    }
                    IAudioVolumeController iAudioVolumeController3 = (IAudioVolumeController) lazy.getValue();
                    if (iAudioVolumeController3 != null) {
                        iAudioVolumeController3.f();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bc  */
    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(com.oplus.gallery.standard_lib.codec.player.AVController r9, int r10, int r11, java.lang.String r12) {
        /*
        // Method dump skipped, instructions count: 269
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z2g.c(com.oplus.gallery.standard_lib.codec.player.AVController, int, int, java.lang.String):void");
    }
}
