package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.ju6;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.uikit.responsiveui.c;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorBaseState.java */
/* loaded from: classes11.dex */
public abstract class ee6<T extends EditorBaseUIController> implements c {

    /* renamed from: a  reason: collision with root package name */
    public T f3646a;
    public final Context b;
    public final EditorControlView c;
    public EditorPreviewView d;
    public FrameLayout e;
    public final ch6 f;
    public final jge g;
    public final p87 h;
    public final String i;
    public boolean j = false;
    public Object k;

    public ee6(String str, Context context, EditorControlView editorControlView) {
        this.i = str;
        this.b = context;
        this.c = editorControlView;
        this.f = editorControlView.getEditorEngine();
        this.g = editorControlView.getOperationSaveHelper();
        this.h = editorControlView.getEnginePlayingTimeManager();
    }

    public void N() {
        kg8.d("EditorBaseState", "clickCancel, name = " + this.i + ", this = " + this);
        v0();
        T t = this.f3646a;
        if (t != null) {
            t.getClass();
            if (t instanceof EditorTransformUIController) {
                kg8.I("EditorBaseState", "mUIController is busying now, do not response click cancel!");
                return;
            }
        }
        this.c.getEditorStateManager().b(this);
    }

    public void O() {
        kg8.d("EditorBaseState", "clickDone, name = " + this.i + ", this = " + this);
        v0();
        T t = this.f3646a;
        if (t != null) {
            t.getClass();
            if (t instanceof EditorTransformUIController) {
                kg8.I("EditorBaseState", "mUIController is busying now, do not response click done!");
                return;
            }
        }
        this.c.getEditorStateManager().b(this);
    }

    @CallSuper
    public void P() {
        kg8.e("EditorBaseState", "create, name = " + this.i + ", this = " + this, null);
        T Q = Q();
        this.f3646a = Q;
        if (Q != null) {
            Q.O();
        }
    }

    public abstract T Q();

    @CallSuper
    public void R() {
        kg8.d("EditorBaseState", "destroy, name = " + this.i + ", mIsDestroy = " + this.j + ", this = " + this);
        if (!this.j) {
            v0();
            T t = this.f3646a;
            if (t != null) {
                t.P();
            }
            this.j = true;
        }
    }

    public ITimeline S() {
        return null;
    }

    public List<i9a> T() {
        return null;
    }

    public final List<ipa> U() {
        ch6 ch6 = this.f;
        if (ch6 == null) {
            kg8.o("EditorBaseState", "editor engine is null", null);
            return null;
        }
        MeicamTimeline t = ch6.t();
        if (t == null) {
            kg8.o("EditorBaseState", "timeline is null", null);
            return null;
        }
        spa videoTrack = t.getVideoTrack(0);
        if (videoTrack != null) {
            return videoTrack.s();
        }
        kg8.o("EditorBaseState", "video track is null", null);
        return null;
    }

    public EditorTrackScene V() {
        return EditorTrackScene.NONE;
    }

    public final ju6 W() {
        EditorTrackScene V = V();
        Intrinsics.checkNotNullParameter(V, "trackScene");
        switch (iu6.f5636a[V.ordinal()]) {
            case 1:
                return new ju6(true, true, true, true, true, new ju6.a(true, true, false, true, false, 0, true, V, 368), new ju6.a(false, false, false, false, false, 0, false, V, 511), V, true, 4320);
            case 2:
                return new ju6(false, false, false, true, true, new ju6.a(false, true, true, false, false, 0, false, V, Downloads.Impl.STATUS_TOO_MANY_REDIRECTS), new ju6.a(false, false, false, false, false, 0, false, V, 511), V, false, 6375);
            case 3:
                return new ju6(false, false, false, true, true, new ju6.a(false, false, false, true, false, 0, true, V, 375), new ju6.a(false, false, false, false, false, 0, false, V, 511), V, false, 6375);
            case 4:
                return new ju6(false, false, false, true, true, new ju6.a(false, false, false, true, false, 0, false, V, 503), new ju6.a(true, false, false, true, true, 50, false, V, 402), V, true, 4327);
            case 5:
            case 6:
                return new ju6(false, false, false, true, true, new ju6.a(false, false, false, true, false, 0, false, V, 503), new ju6.a(false, false, false, false, false, 0, false, V, 511), V, true, 4327);
            case 7:
                return new ju6(false, false, false, true, true, new ju6.a(false, false, false, true, false, 0, false, V, 503), new ju6.a(true, false, false, true, true, 0, false, V, 470), V, true, 4327);
            case 8:
                return new ju6(false, false, false, true, true, new ju6.a(false, false, false, true, false, 0, false, V, 503), new ju6.a(false, false, false, false, false, 0, false, V, 511), V, false, 6375);
            default:
                return new ju6(false, false, false, false, false, new ju6.a(false, false, false, false, false, 0, false, V, 511), new ju6.a(false, false, false, false, false, 0, false, V, 511), V, false, 2303);
        }
    }

    public PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_FIRST;
    }

    public Pair<Long, Long> Y(long j) {
        return null;
    }

    public d6a Z() {
        return null;
    }

    @Override // com.oplus.gallery.foundation.uikit.responsiveui.c
    public void a(@NonNull AppUiResponder.b bVar) {
        T t = this.f3646a;
        if (t != null) {
            t.d0(bVar);
        }
    }

    public List<IBaseClip> a0() {
        return null;
    }

    public VideoClipPlaybackMode b0() {
        return VideoClipPlaybackMode.MULTI_VIDEO_CLIPS;
    }

    public boolean c0() {
        return this instanceof ef6;
    }

    public final boolean d0() {
        if (X() != PageLevelEnum.PAGE_LEVEL_FIRST || ((!(this instanceof pf6) && !(this instanceof db6) && !(this instanceof ci6)) || !a0().stream().anyMatch(new bu0(this, 1)))) {
            return false;
        }
        return true;
    }

    public boolean e0() {
        return this instanceof uh6;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ee6)) {
            return false;
        }
        String str = this.i;
        if (TextUtils.isEmpty(str) || !str.equals(((ee6) obj).i)) {
            return false;
        }
        return true;
    }

    public boolean g0() {
        kg8.d("EditorBaseState", "onBackPressed");
        N();
        return true;
    }

    @CallSuper
    public void h0(ITimeline iTimeline, boolean z) {
        T t;
        if (iTimeline != null && (t = this.f3646a) != null) {
            t.g0(iTimeline);
        }
    }

    public final int hashCode() {
        String str = this.i;
        if (!TextUtils.isEmpty(str)) {
            return str.hashCode();
        }
        return 0;
    }

    @CallSuper
    public void n0(boolean z) {
        kg8.d("EditorBaseState", "pause, name = " + this.i + ", isActivityPause = " + z + ", this = " + this);
        v0();
        T t = this.f3646a;
        if (t != null) {
            t.f0(z);
        }
    }

    public void o0() {
        p87 p87;
        Pair<Long, Long> pair;
        boolean z;
        d6a d6a = null;
        ch6 ch6 = this.f;
        if (ch6 == null) {
            kg8.l("EditorBaseState", 3, "editorEngine is null", null);
            return;
        }
        long B = ch6.B();
        MeicamTimeline t = ch6.t();
        if (t == null) {
            kg8.l("EditorBaseState", 3, "timeline is null", null);
            return;
        }
        if (B >= t.getDuration() - 110000) {
            B = 0;
        }
        Pair<Long, Long> Y = Y(B);
        if (Y == null && (p87 = this.h) != null) {
            StringBuilder a2 = gq.a("[playbackTimeline] position:", B, ",duration:");
            a2.append(t.getDuration());
            kg8.b("EditorBaseState", 3, a2.toString());
            d6a d6a2 = p87.b;
            if (d6a2 != null) {
                if (d6a2.getInPoint() < 0 || d6a2.getDuration() <= 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    d6a = d6a2;
                }
                if (d6a != null) {
                    long inPoint = d6a.getInPoint() + d6a.getDuration();
                    kg8.c("EnginePlaybackManager", 3, new o87(B, -1, d6a));
                    if (B <= 0 || B >= inPoint - 110000) {
                        pair = new Pair<>(Long.valueOf(d6a.getInPoint()), Long.valueOf(inPoint));
                    } else {
                        pair = new Pair<>(Long.valueOf(B), Long.valueOf(inPoint));
                    }
                    Y = pair;
                }
            }
            pair = new Pair<>(Long.valueOf(B), -1L);
            Y = pair;
        }
        if (Y != null) {
            ch6.m0(Y.getFirst().longValue(), Y.getSecond().longValue());
        }
    }

    public final EditorActivity p0() {
        Context context = this.b;
        if (context instanceof EditorActivity) {
            return (EditorActivity) context;
        }
        throw new IllegalStateException("EditorBaseState require EditorActivity");
    }

    @CallSuper
    public void q0(boolean z) {
        boolean z2;
        kg8.e("EditorBaseState", "resume, name = " + this.i + ", isActivityResume = " + z + ", this = " + this, null);
        T t = this.f3646a;
        if (t != null) {
            t.h0(z);
            ch6 ch6 = this.f;
            if (ch6 == null) {
                kg8.o("EditorBaseState", "engine is null", null);
                return;
            } else if (ch6.t() == null) {
                kg8.o("EditorBaseState", "timeline is null", null);
                return;
            }
        }
        EditorControlView editorControlView = this.c;
        if (editorControlView != null) {
            FrameLayout frameLayout = this.e;
            if (frameLayout == null || frameLayout.getVisibility() != 0) {
                boolean c = rgj.c();
                if (z || c0()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                editorControlView.a(this, c, z2);
                return;
            }
            editorControlView.postDelayed(new rd6(), 100);
        }
    }

    public final void r0(OperationType operationType) {
        jge jge = this.g;
        if (jge != null) {
            jge.d(operationType, null);
        }
    }

    public final void s0(long j, boolean z) {
        kg8.b("EditorBaseState", 3, "[seekTimeline] position = " + j + ", flag = 0, scrollTimelineView = " + z + ", state = " + getClass().getSimpleName());
        EditorControlView editorControlView = this.c;
        if (editorControlView != null) {
            editorControlView.b(j, z);
        } else {
            kg8.l("EditorBaseState", 3, "seekTimeline: controlView is null.", null);
        }
    }

    public final void t0(boolean z) {
        nl.f("setMute, isMuteHandle : ", z, "EditorBaseState", null);
        MeicamTimeline t = this.f.t();
        if (t != null) {
            spa videoTrack = t.getVideoTrack(0);
            if (videoTrack == null) {
                kg8.o("EditorBaseState", "main track is null!", null);
                return;
            }
            videoTrack.k(z);
            List<ipa> s = videoTrack.s();
            if (s != null && s.size() > 0) {
                for (ipa ipa : s) {
                    if (ipa != null) {
                        ipa.k(z);
                    }
                }
            }
            if (z) {
                r0(OperationType.SILENCE);
            } else {
                r0(OperationType.ORIGINAL_AUDIO);
            }
        }
    }

    public abstract boolean u0();

    public final void v0() {
        ch6 ch6 = this.f;
        if (ch6 != null && ch6.J()) {
            ch6.n0();
        }
    }

    public void l0() {
    }

    public void w0() {
    }

    public void M(boolean z) {
    }

    public void i0(long j) {
    }

    public void j0(long j) {
    }

    public void k0(boolean z) {
    }

    public void m0(long j) {
    }

    public void x0(boolean z, sbj sbj) {
    }

    public void f0(int i, int i2, Intent intent) {
    }
}
