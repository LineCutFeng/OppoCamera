package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.MediaSourceState;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class qch {

    /* renamed from: a  reason: collision with root package name */
    public final int f8926a;
    public final int b;
    public final float c;
    public final boolean d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final long i;
    public final double j;
    public final boolean k;
    public final boolean l;
    public final MediaSourceState m;
    public final int n;
    public final boolean o;
    public final AVController.LoadingState p;
    public final boolean q;
    public final boolean r;
    public final AVController.PlaybackState s;

    public qch(int i, int i2, float f, boolean z, int i3, boolean z2, boolean z3, boolean z4, long j, double d, boolean z5, boolean z6, MediaSourceState mediaSourceState, int i4, boolean z7, AVController.LoadingState loadingState, boolean z8, boolean z9, AVController.PlaybackState playbackState) {
        Intrinsics.checkNotNullParameter(mediaSourceState, "mediaSourceState");
        Intrinsics.checkNotNullParameter(loadingState, "playerState");
        Intrinsics.checkNotNullParameter(playbackState, "playbackState");
        this.f8926a = i;
        this.b = i2;
        this.c = f;
        this.d = z;
        this.e = i3;
        this.f = z2;
        this.g = z3;
        this.h = z4;
        this.i = j;
        this.j = d;
        this.k = z5;
        this.l = z6;
        this.m = mediaSourceState;
        this.n = i4;
        this.o = z7;
        this.p = loadingState;
        this.q = z8;
        this.r = z9;
        this.s = playbackState;
    }

    public final boolean a(qch qch) {
        if (qch != null && this.n == qch.n && this.m == qch.m && this.g == qch.g && this.p == qch.p && this.q == qch.q && this.f8926a == qch.f8926a && this.b == qch.b && this.f == qch.f && this.k == qch.k) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        qch qch;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof qch) && this.f8926a == (qch = (qch) obj).f8926a && this.b == qch.b && Float.compare(this.c, qch.c) == 0 && this.d == qch.d && this.e == qch.e && this.f == qch.f && this.g == qch.g && this.h == qch.h && this.i == qch.i && Double.compare(this.j, qch.j) == 0 && this.k == qch.k && this.l == qch.l && this.m == qch.m && this.n == qch.n && this.o == qch.o && this.p == qch.p && this.q == qch.q && this.r == qch.r && this.s == qch.s) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = rd5.a(this.l, rd5.a(this.k, k3f.a(this.j, u8b.a(this.i, rd5.a(this.h, rd5.a(this.g, rd5.a(this.f, l65.a(this.e, rd5.a(this.d, ym4.a(this.c, l65.a(this.b, Integer.hashCode(this.f8926a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int a3 = rd5.a(this.o, l65.a(this.n, (this.m.hashCode() + a2) * 31, 31), 31);
        return this.s.hashCode() + rd5.a(this.r, rd5.a(this.q, (this.p.hashCode() + a3) * 31, 31), 31);
    }

    public final String toString() {
        return "PlaybackInfo(videoWidth=" + this.f8926a + ", videoHeight=" + this.b + ", videoFps=" + this.c + ", shouldPlayAfterPrepared=" + this.d + ", playerToken=" + this.e + ", isMuted=" + this.f + ", isPlaying=" + this.g + ", isSeeking=" + this.h + ", duration=" + this.i + ", positionInPercent=" + this.j + ", isAudioValid=" + this.k + ", isHDRVideo=" + this.l + ", mediaSourceState=" + this.m + ", localFileStatus=" + this.n + ", shouldSliceForceInvalidate=" + this.o + ", playerState=" + this.p + ", isValidPlayer=" + this.q + ", isPlaybackAt120Fps=" + this.r + ", playbackState=" + this.s + ')';
    }

    public qch() {
        this(0, 0, 0.0f, false, 0, false, false, false, 0, 0.0d, true, false, MediaSourceState.UNKNOWN, 8, false, AVController.LoadingState.INIT, true, false, AVController.PlaybackState.IDLE);
    }
}
