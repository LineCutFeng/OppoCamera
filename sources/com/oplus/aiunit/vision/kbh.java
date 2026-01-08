package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ehm;
import com.oplus.gallery.cobox.components.PlaybackState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Playback.kt */
/* loaded from: classes8.dex */
public final class kbh extends nn4<kbh> {
    public static final a g = new a();
    public ehm c;
    public ehm d;
    public PlaybackState b = PlaybackState.Pause;
    public int e = -1;
    public final a f = g;

    /* compiled from: Playback.kt */
    /* loaded from: classes8.dex */
    public static final class a implements co4<kbh> {
    }

    public kbh() {
        ehm.b bVar = ehm.b.f3695a;
        this.c = bVar;
        this.d = bVar;
    }

    @Override // com.oplus.aiunit.vision.nn4
    public final co4<kbh> a() {
        return this.f;
    }

    public final void b(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, "<set-?>");
        this.d = ehm;
    }

    public final void c(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, "<set-?>");
        this.c = ehm;
    }

    public final void d(PlaybackState playbackState) {
        Intrinsics.checkNotNullParameter(playbackState, "<set-?>");
        this.b = playbackState;
    }
}
