package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: MusicTimelineEditor.kt */
/* loaded from: classes11.dex */
public final class med {

    /* renamed from: a  reason: collision with root package name */
    public final EditorSongUIController f7151a;
    public final ch6 b;
    public a c;

    /* compiled from: MusicTimelineEditor.kt */
    /* loaded from: classes11.dex */
    public interface a {
        void a(t3a t3a, String str);

        void b(t3a t3a, String str);

        void c(t3a t3a, String str);
    }

    public med(EditorSongUIController editorSongUIController, ch6 ch6) {
        Intrinsics.checkNotNullParameter(editorSongUIController, "editorSongUIController");
        this.f7151a = editorSongUIController;
        this.b = ch6;
    }

    public static fb1 a(t3a t3a) {
        fb1 fb1 = new fb1(t3a.s(), t3a.E());
        fb1.f4061a = t3a.getFilePath();
        fb1.c = t3a.getMusicId();
        fb1.b = t3a.I0();
        fb1.d = t3a.getInPoint();
        fb1.g = t3a.c();
        Intrinsics.checkNotNullExpressionValue(fb1, "setFileSystemPath(...)");
        return fb1;
    }

    public static t3a b(u3a u3a, t3a t3a, long j, long j2, long j3, int i) {
        long j4;
        long j5;
        fb1 fb1 = new fb1(j2, j3);
        fb1.f4061a = t3a.getFilePath();
        fb1.c = t3a.getMusicId();
        fb1.b = t3a.I0();
        fb1.d = j;
        fb1.g = t3a.c();
        mpc L1 = u3a.L1(fb1);
        if (L1 == null) {
            kg8.l("MusicTimelineEditor", 3, "getClip: new clip is null", null);
            return null;
        }
        L1.k(t3a.m());
        L1.a1(t3a.V().a(), t3a.V().b());
        L1.b1(t3a);
        L1.j = t3a.n();
        L1.c1(t3a);
        L1.l(t3a.t(), t3a.l0());
        L1.d1(t3a);
        L1.k = t3a.getTrackIndex();
        L1.o = t3a.a0();
        long duration = L1.getDuration();
        int i2 = (duration > 0 ? 1 : (duration == 0 ? 0 : -1));
        if (i2 <= 0) {
            kg8.l("MusicTimelineEditor", 3, "getClip: invalid audio duration " + duration + ')', null);
            return null;
        }
        long R0 = t3a.R0();
        long g0 = t3a.g0();
        if (i2 > 0) {
            j4 = duration / ((long) 2);
        } else {
            j4 = 0;
        }
        StringBuilder a2 = gq.a("getClip fadeInDur= ", R0, ", fadeOutDur= ");
        a2.append(g0);
        ogc.b(a2, ", dur= ", duration, ", inheritFade= ");
        a2.append(i);
        a2.append(", maxFadeDur= ");
        a2.append(j4);
        kg8.b("MusicTimelineEditor", 3, a2.toString());
        if (i == 1) {
            if (j4 > 0) {
                j5 = RangesKt.coerceAtMost(R0, j4);
            } else {
                j5 = 0;
            }
            L1.u(j5);
            L1.i(0);
        } else if (i != 2) {
            kg8.G(3, "MusicTimelineEditor", "getClip: unknown inheritFade value: " + i);
            L1.u(0);
            L1.i(0);
        } else {
            long j6 = 0;
            L1.u(0);
            if (j4 > 0) {
                j6 = RangesKt.coerceAtMost(g0, j4);
            }
            L1.i(j6);
        }
        return L1;
    }

    public final String c(t3a t3a) {
        boolean z;
        ITimeline d = d();
        if (d == null || d.getAudioTrackCount() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            kg8.b("MusicTimelineEditor", 3, "getItemIndex, data null");
            return "-1,-1";
        }
        String q = t3a.q();
        if (q == null) {
            return "-1,-1";
        }
        return q;
    }

    public final ITimeline d() {
        ch6 ch6 = this.b;
        if (ch6 != null) {
            return ch6.t();
        }
        return null;
    }
}
