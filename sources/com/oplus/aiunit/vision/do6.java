package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Size;
import android.widget.FrameLayout;
import com.oplus.aiunit.vision.ch6;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.business.preview.ui.PlayAndPauseButton;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorPlayerManager.kt */
/* loaded from: classes11.dex */
public final class do6 implements rpa, jla, ch6.a {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference<Context> f3361a;
    public final WeakReference<ch6> b;
    public final WeakReference<is6> c;
    public boolean d;
    public long e = -1;
    public long f = -1;
    public long g = -1;
    public long h = -1;
    public long i = -1;
    public long j = -1;
    public long k = -1;
    public final Handler l = new Handler(Looper.getMainLooper());
    public final a m = new a(this);

    /* compiled from: EditorPlayerManager.kt */
    /* loaded from: classes11.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ do6 f3362a;

        public a(do6 do6) {
            this.f3362a = do6;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j;
            double d;
            do6 do6 = this.f3362a;
            if (do6.d) {
                long currentTimeMillis = System.currentTimeMillis();
                long j2 = currentTimeMillis - do6.h;
                if (do6.j == -1) {
                    do6.j = do6.e;
                }
                long j3 = do6.j;
                long j4 = do6.f;
                long j5 = j3 - j4;
                long j6 = do6.k;
                if (j6 == -1) {
                    j = j2;
                } else {
                    j = currentTimeMillis - j6;
                }
                if (j5 <= 0) {
                    d = 1000.0d;
                } else {
                    d = ((double) j5) / ((double) j2);
                }
                double d2 = (d + ((double) 1000)) / ((double) 2);
                long j7 = j4 + ((long) (((double) j2) * d2));
                long j8 = do6.g;
                if (j7 > j8) {
                    j7 = j8;
                }
                StringBuilder sb = new StringBuilder("[mPlaySupplyRunnable] lastSupply: ");
                sb.append(do6.j);
                sb.append(", real: ");
                sb.append(do6.e);
                sb.append(", gap: ");
                sb.append(do6.j - do6.e);
                sb.append(", newSupply: ");
                sb.append(j7);
                sb.append(", timeInterval: ");
                sb.append(j2);
                ogc.b(sb, "ms, fpsInterval: ", j, "ms, fpsDuration: ");
                sb.append(j7 - j3);
                sb.append(", speed: ");
                sb.append(d2);
                kg8.b("EditorPlayerManager", 3, sb.toString());
                do6.l.postDelayed(this, do6.i);
                do6.h(j7);
                do6.k = currentTimeMillis;
                do6.j = j7;
                return;
            }
            kg8.G(3, "EditorPlayerManager", "[mPlaySupplyRunnable] removed");
            do6.l.removeCallbacks(this);
        }
    }

    public do6(WeakReference<Context> weakReference, WeakReference<ch6> weakReference2, WeakReference<is6> weakReference3) {
        Intrinsics.checkNotNullParameter(weakReference, "weakContext");
        Intrinsics.checkNotNullParameter(weakReference2, "weakEngine");
        Intrinsics.checkNotNullParameter(weakReference3, "weakStateManager");
        this.f3361a = weakReference;
        this.b = weakReference2;
        this.c = weakReference3;
        ch6 c = c();
        if (c != null) {
            c.c(this);
        }
        ch6 c2 = c();
        if (c2 != null) {
            c2.a(this);
        }
        ch6 c3 = c();
        if (c3 != null) {
            c3.e.add(this);
        }
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void L(long j, boolean z) {
        kg8.G(3, "EditorPlayerManager", "[onPlayDelayed] delayTimeInMs: " + j + ", isVideo: " + z);
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void Q0(long j) {
        boolean z = this.d;
        if (!z) {
            h(j);
        } else if (z) {
            this.e = j;
            int i = (this.j > -1 ? 1 : (this.j == -1 ? 0 : -1));
            Handler handler = this.l;
            a aVar = this.m;
            if (i == 0 || !handler.hasCallbacks(aVar)) {
                this.h = System.currentTimeMillis();
                StringBuilder a2 = gq.a("[updateSupply] begin post. realPosition: ", j, ", supplyPosition: ");
                a2.append(this.j);
                kg8.b("EditorPlayerManager", 3, a2.toString());
                handler.removeCallbacks(aVar);
                aVar.run();
                return;
            }
            StringBuilder a3 = gq.a("[updateSupply] real post. realPosition: ", j, ", supplyPosition: ");
            a3.append(this.j);
            kg8.b("EditorPlayerManager", 3, a3.toString());
        }
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void U() {
        EditorActivity editorActivity;
        Context b = b();
        if (b instanceof EditorActivity) {
            editorActivity = (EditorActivity) b;
        } else {
            editorActivity = null;
        }
        if (editorActivity != null) {
            editorActivity.q0(0);
        }
    }

    @Override // com.oplus.aiunit.vision.jla
    public final void a(long j) {
        Long l;
        ee6 d;
        StringBuilder a2 = gq.a("[onSeekPosition] seekPosition: ", j, ", currentPosition: ");
        ch6 c = c();
        EditorActivity editorActivity = null;
        if (c != null) {
            l = Long.valueOf(c.B());
        } else {
            l = null;
        }
        a2.append(l);
        kg8.b("EditorPlayerManager", 3, a2.toString());
        if (this.d) {
            f();
        }
        Context b = b();
        if (b instanceof EditorActivity) {
            editorActivity = (EditorActivity) b;
        }
        if (!(editorActivity == null || editorActivity.A == null)) {
            editorActivity.z0(editorActivity.B.a(), editorActivity.B.b());
        }
        is6 d2 = d();
        if (d2 != null && (d = d2.d()) != null) {
            d.m0(j);
        }
    }

    public final Context b() {
        return this.f3361a.get();
    }

    public final ch6 c() {
        return this.b.get();
    }

    public final is6 d() {
        return this.c.get();
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void d1(long j, long j2, boolean z) {
        ee6 d;
        FrameLayout frameLayout;
        boolean z2;
        EditorPreviewView editorPreviewView;
        boolean z3;
        f();
        ch6 c = c();
        EditorActivity editorActivity = null;
        if (c == null) {
            kg8.l("EditorPlayerManager", 3, "[startSupply] engine is null", null);
        } else {
            boolean z4 = bi8.q;
            if (z4) {
                z3 = z;
            } else {
                z3 = false;
            }
            this.d = z3;
            StringBuilder a2 = ddo.a("[startSupply] player success: ", z, ", enable supply: ");
            a2.append(this.d);
            a2.append(", debug_supply: ");
            a2.append(z4);
            kg8.b("EditorPlayerManager", 3, a2.toString());
            int fps = c.t().getFps();
            long j3 = 1000 / ((long) fps);
            this.i = j3;
            if (fps <= 30) {
                this.i = j3 / ((long) 3);
            } else if (fps <= 60) {
                this.i = j3 / ((long) 2);
            }
            this.f = j;
            this.g = j2;
        }
        Context b = b();
        if (b instanceof EditorActivity) {
            editorActivity = (EditorActivity) b;
        }
        if (editorActivity != null && editorActivity.A.J()) {
            cb6 cb6 = editorActivity.e0;
            if (!(cb6 == null || (frameLayout = cb6.b) == null || frameLayout.getVisibility() != 0)) {
                if (cb6.f == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && z && (editorPreviewView = cb6.c) != null) {
                    editorPreviewView.setMaskFrameVisibility(8);
                }
            }
            PlayAndPauseButton playAndPauseButton = editorActivity.T;
            if (playAndPauseButton != null) {
                playAndPauseButton.setImageResource(R$drawable.editor_pause_button);
                playAndPauseButton.f15773a = 0;
            }
        }
        d();
        is6 d2 = d();
        if (d2 != null && (d = d2.d()) != null) {
            d.k0(z);
        }
    }

    public final void e() {
        f();
        ch6 c = c();
        if (c != null) {
            c.T(this);
        }
        ch6 c2 = c();
        if (c2 != null) {
            c2.d.remove(this);
        }
        ch6 c3 = c();
        if (c3 != null) {
            c3.e.remove(this);
        }
    }

    public final void f() {
        this.d = false;
        this.i = -1;
        this.j = -1;
        this.h = -1;
        this.k = -1;
        this.e = -1;
        this.f = -1;
        this.g = -1;
        this.l.removeCallbacks(this.m);
    }

    public final void g(long j, boolean z) {
        ee6 ee6;
        ch6 c = c();
        com.oplus.gallery.videoeditorpage.video.business.trim.a aVar = null;
        if (c == null) {
            kg8.l("EditorPlayerManager", 3, "[seekPosition] engine is null", null);
            return;
        }
        kg8.b("EditorPlayerManager", 3, "[seekTimeline] position = " + j + ", flag = 0, scrollTimelineView =" + z + ' ');
        long min = Math.min(j, c.C());
        c.a0(0, min);
        if (z) {
            h(j);
            is6 d = d();
            if (d != null) {
                ee6 = d.d();
            } else {
                ee6 = null;
            }
            if (ee6 instanceof com.oplus.gallery.videoeditorpage.video.business.trim.a) {
                aVar = (com.oplus.gallery.videoeditorpage.video.business.trim.a) ee6;
            }
            if (aVar != null && min == 0) {
                aVar.d1();
            }
        }
    }

    public final void h(long j) {
        ee6 d;
        EditorActivity editorActivity = null;
        if (j == -1) {
            kg8.l("EditorPlayerManager", 3, "[updatePosition] position is invalid", null);
            return;
        }
        Context b = b();
        if (b instanceof EditorActivity) {
            editorActivity = (EditorActivity) b;
        }
        if (!(editorActivity == null || editorActivity.A == null)) {
            editorActivity.z0(editorActivity.B.a(), editorActivity.B.b());
        }
        d();
        is6 d2 = d();
        if (d2 != null && (d = d2.d()) != null) {
            d.j0(j);
        }
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void onHardwareError(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "stringInfo");
        kg8.l("EditorPlayerManager", 3, "[onHardwareError] errorType: " + i + ", stringInfo: " + str, null);
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void p() {
        EditorActivity editorActivity;
        ee6 d;
        FrameLayout frameLayout;
        boolean z;
        EditorPreviewView editorPreviewView;
        boolean z2 = false;
        if (!this.d) {
            f();
        } else {
            ch6 c = c();
            if (c == null) {
                kg8.l("EditorPlayerManager", 3, "[endSupply] engine is null", null);
                f();
            } else {
                this.d = false;
                long j = this.j;
                long B = c.B();
                int f = (int) xmm.f(B);
                int f2 = (int) xmm.f(this.e);
                int f3 = (int) xmm.f(j);
                if (f3 != f && j > -1) {
                    z2 = true;
                }
                StringBuilder sb = new StringBuilder("[onPlaybackStopped]  realPosition: ");
                sb.append(this.e);
                sb.append(", realX: ");
                sb.append(f2);
                ogc.b(sb, ", supplyPosition: ", j, ", supplyX: ");
                sb.append(f3);
                sb.append(", currentPosition: ");
                sb.append(B);
                sb.append(", currentX: ");
                sb.append(f);
                sb.append(", playerDuration: ");
                sb.append(this.g - this.f);
                sb.append("us, supplyDuration: ");
                sb.append(System.currentTimeMillis() - this.h);
                sb.append("ms, needSeek: ");
                sb.append(z2);
                kg8.b("EditorPlayerManager", 3, sb.toString());
                if (z2) {
                    this.l.post(new fr6(this, j, 1));
                } else {
                    f();
                }
            }
        }
        Context b = b();
        if (b instanceof EditorActivity) {
            editorActivity = (EditorActivity) b;
        } else {
            editorActivity = null;
        }
        if (editorActivity != null && !editorActivity.A.J()) {
            is6 is6 = editorActivity.F.d;
            if (is6.d() != null) {
                is6.d().getClass();
            }
            editorActivity.q0(1);
            if (editorActivity.O > 0) {
                editorActivity.O = -1;
            }
            cb6 cb6 = editorActivity.e0;
            if (!(cb6 == null || (frameLayout = cb6.b) == null || frameLayout.getVisibility() != 0)) {
                if (cb6.f == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && (editorPreviewView = cb6.c) != null) {
                    editorPreviewView.setMaskFrameVisibility(0);
                }
            }
            PlayAndPauseButton playAndPauseButton = editorActivity.T;
            if (playAndPauseButton != null) {
                playAndPauseButton.setImageResource(R$drawable.editor_play_button);
                playAndPauseButton.f15773a = 1;
            }
        }
        d();
        is6 d2 = d();
        if (d2 != null && (d = d2.d()) != null) {
            d.l0();
        }
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void s0(long j) {
        EditorActivity editorActivity;
        ee6 d;
        Context b = b();
        if (b instanceof EditorActivity) {
            editorActivity = (EditorActivity) b;
        } else {
            editorActivity = null;
        }
        if (editorActivity != null) {
            editorActivity.A.r0(new Pair<>(Long.valueOf(j), Long.valueOf(editorActivity.A.B())));
            editorActivity.q0(3);
            editorActivity.z0(editorActivity.B.a(), editorActivity.B.b());
        }
        d();
        is6 d2 = d();
        if (d2 != null && (d = d2.d()) != null) {
            d.i0(j);
        }
    }

    @Override // com.oplus.aiunit.vision.rpa
    public final void u1(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "exceptionString");
        kg8.l("EditorPlayerManager", 3, "[onPlayException] exceptionType: " + i + ", exceptionString: " + str, null);
        f();
    }

    @Override // com.oplus.aiunit.vision.ch6.a
    public final void w(ITimeline iTimeline, boolean z) {
        long j;
        EditorActivity editorActivity;
        ee6 d;
        List<ipa> s;
        ch6 c = c();
        if (c != null) {
            j = c.B();
        } else {
            j = -1;
        }
        vp1.d("[onCurrentTimelineChanged] position: ", j, "EditorPlayerManager", 3);
        if (z) {
            h(j);
        }
        Context b = b();
        List<ipa> list = null;
        if (b instanceof EditorActivity) {
            editorActivity = (EditorActivity) b;
        } else {
            editorActivity = null;
        }
        if (editorActivity != null) {
            kg8.b("EditorActivity_TAG", 3, "onCurrentTimelineChanged,");
            if (iTimeline == null) {
                kg8.K("EditorActivity_TAG", "onCurrentTimelineChanged timeline is null, updateTimelineView = " + z, null);
            } else {
                iTimeline.trimAudioToVideo();
                editorActivity.H.f(iTimeline);
                Intrinsics.checkNotNullParameter(iTimeline, "timeline");
                spa videoTrack = iTimeline.getVideoTrack(0);
                if (!(videoTrack == null || (s = videoTrack.s()) == null)) {
                    if (!s.isEmpty()) {
                        list = s;
                    }
                    if (list != null) {
                        Size size = new Size(iTimeline.getWidth(), iTimeline.getHeight());
                        for (ipa ipa : list) {
                            Size W = ipa.W();
                            if (W != null) {
                                float min = Math.min(((float) size.getWidth()) / ((float) W.getWidth()), ((float) size.getHeight()) / ((float) W.getHeight()));
                                kg8.c("VideoClipUtils", 3, new gcn(min, size, W));
                                ipa.r(min);
                            }
                        }
                    }
                }
            }
        }
        is6 d2 = d();
        if (!(d2 == null || (d = d2.d()) == null)) {
            d.h0(iTimeline, z);
        }
    }
}
