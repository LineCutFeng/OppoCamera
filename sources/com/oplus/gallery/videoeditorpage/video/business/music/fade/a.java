package com.oplus.gallery.videoeditorpage.video.business.music.fade;

import android.content.Context;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.okn;
import com.oplus.aiunit.vision.t3a;
import com.oplus.aiunit.vision.u3a;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicFadeLayoutBinding;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.music.fade.EditorMusicFadeUIController;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorMusicFadeState.kt */
@SourceDebugExtension({"SMAP\nEditorMusicFadeState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorMusicFadeState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/fade/EditorMusicFadeState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,211:1\n288#2,2:212\n*S KotlinDebug\n*F\n+ 1 EditorMusicFadeState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/fade/EditorMusicFadeState\n*L\n190#1:212,2\n*E\n"})
/* loaded from: classes11.dex */
public final class a extends du6<EditorMusicFadeUIController> implements EditorMusicFadeUIController.a {
    public t3a w;
    public long x;
    public long y;
    public boolean z;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, EditorControlView editorControlView, WeakReference<igm> weakReference, t3a t3a) {
        super("MusicFadeState", context, editorControlView, weakReference);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        this.w = t3a;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.fade.EditorMusicFadeUIController.a
    public final void J(boolean z) {
        t3a t3a = this.w;
        if (t3a != null) {
            long inPoint = t3a.getInPoint();
            if (!z) {
                inPoint += t3a.getDuration() / ((long) 2);
            }
            this.f.m0(inPoint, t3a.getOutPoint());
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        super.N();
        s(this.x, this.y);
        this.z = false;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        jge jge;
        String str;
        super.O();
        if (this.z && (jge = this.g) != null) {
            OperationType operationType = OperationType.MUSIC_FADE;
            t3a t3a = this.w;
            if (t3a != null) {
                str = t3a.q();
            } else {
                str = null;
            }
            jge.d(operationType, str);
        }
        this.z = false;
        this.f.O(true);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        a1();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorBaseUIController Q() {
        igm igm;
        Context context = this.b;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        EditorControlView editorControlView = this.c;
        Intrinsics.checkNotNullExpressionValue(editorControlView, "getEditorControlView(...)");
        WeakReference<igm> weakReference = this.q;
        if (weakReference != null) {
            igm = weakReference.get();
        } else {
            igm = null;
        }
        return new EditorMusicFadeUIController(context, this, editorControlView, this, igm);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final PageLevelEnum X() {
        return PageLevelEnum.PAGE_LEVEL_SECOND;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final d6a Z() {
        return this.w;
    }

    public final void a1() {
        t3a t3a = this.w;
        if (t3a != null) {
            this.x = t3a.R0();
            this.y = t3a.g0();
            int duration = (int) (t3a.getDuration() / ((long) 2));
            kg8.b("MusicFadeState", 3, "updateFadeSeekBar,maxFadeDuration= " + duration);
            long R0 = t3a.R0();
            long g0 = t3a.g0();
            StringBuilder a2 = gq.a("updateFadeSeekBar,fadeInDuration= ", R0, ", fadeOutDuration= ");
            a2.append(g0);
            kg8.b("MusicFadeState", 3, a2.toString());
            int i = (int) R0;
            int i2 = (int) g0;
            VideoeditorMusicFadeLayoutBinding videoeditorMusicFadeLayoutBinding = ((EditorMusicFadeUIController) this.f3646a).A;
            if (videoeditorMusicFadeLayoutBinding != null) {
                COUISeekBar cOUISeekBar = videoeditorMusicFadeLayoutBinding.c;
                cOUISeekBar.setMax(duration);
                cOUISeekBar.setProgress(i);
                COUISeekBar cOUISeekBar2 = videoeditorMusicFadeLayoutBinding.d;
                cOUISeekBar2.setMax(duration);
                cOUISeekBar2.setProgress(i2);
                videoeditorMusicFadeLayoutBinding.e.setText(okn.d((long) i));
                videoeditorMusicFadeLayoutBinding.f.setText(okn.d((long) i2));
            }
            kg8.b("MusicFadeState", 3, "[init],curAudioClip= " + this.w);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final VideoClipPlaybackMode b0() {
        return VideoClipPlaybackMode.SINGLE_VIDEO_CLIP;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean g0() {
        N();
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void h0(ITimeline iTimeline, boolean z) {
        t3a t3a;
        u3a audioTrack;
        List<t3a> s;
        Object obj;
        boolean z2;
        super.h0(iTimeline, z);
        if (iTimeline != null && (t3a = this.w) != null && (audioTrack = iTimeline.getAudioTrack(t3a.getTrackIndex())) != null && (s = audioTrack.s()) != null) {
            Iterator<T> it = s.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((t3a) obj).getInPoint() == t3a.getInPoint()) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (z2) {
                    break;
                }
            }
            t3a t3a2 = (t3a) obj;
            if (t3a2 != null) {
                this.w = t3a2;
                a1();
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.fade.EditorMusicFadeUIController.a
    public final void s(long j, long j2) {
        boolean z;
        t3a t3a = this.w;
        if (t3a != null) {
            if (j == this.x && j2 == this.y) {
                z = false;
            } else {
                z = true;
            }
            this.z = z;
            t3a.u(j);
            t3a.i(j2);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }
}
