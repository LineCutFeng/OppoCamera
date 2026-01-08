package com.oplus.gallery.videoeditorpage.video.business.music.volume;

import android.content.Context;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.du6;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nnn;
import com.oplus.aiunit.vision.poa;
import com.oplus.aiunit.vision.spa;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController;
import com.oplus.gallery.videoeditorpage.video.business.base.PageLevelEnum;
import com.oplus.gallery.videoeditorpage.video.business.music.volume.EditorVolumeUIController;
import com.oplus.gallery.videoeditorpage.video.business.output.OperationType;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EditorMusicTrackVolumeState.kt */
@SourceDebugExtension({"SMAP\nEditorMusicTrackVolumeState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorMusicTrackVolumeState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/volume/EditorMusicTrackVolumeState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,193:1\n1#2:194\n288#3,2:195\n*S KotlinDebug\n*F\n+ 1 EditorMusicTrackVolumeState.kt\ncom/oplus/gallery/videoeditorpage/video/business/music/volume/EditorMusicTrackVolumeState\n*L\n174#1:195,2\n*E\n"})
/* loaded from: classes11.dex */
public final class a extends du6<EditorVolumeUIController> implements EditorVolumeUIController.a {
    public d6a w;
    public float x;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, EditorControlView editorControlView, d6a d6a) {
        super("EditorMusicTrackVolumeState", context, editorControlView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        this.w = d6a;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        super.N();
        d6a d6a = this.w;
        if (d6a != null) {
            float f = this.x;
            d6a.a1(f, f);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        float f;
        String str;
        int i;
        super.O();
        T t = this.f3646a;
        boolean z = false;
        if (t != 0) {
            COUISeekBar cOUISeekBar = ((EditorVolumeUIController) t).B;
            if (cOUISeekBar != null) {
                i = cOUISeekBar.getProgress();
            } else {
                i = 0;
            }
            f = ((float) i) / ((float) 100);
        } else {
            f = this.x;
        }
        kg8.b("EditorMusicTrackVolumeState", 3, "[handleAudioVolume]: finalAudioVolume = " + f);
        if (Math.abs(f - this.x) < 0.001f) {
            z = true;
        } else {
            d6a d6a = this.w;
            if (d6a != null) {
                d6a.a1(f, f);
            }
        }
        if (!z) {
            ITimeline L0 = L0();
            if (L0 != null) {
                V0(L0);
            }
            jge jge = this.g;
            if (jge != null) {
                OperationType operationType = OperationType.MUSIC_VOLUME;
                d6a d6a2 = this.w;
                if (d6a2 != null) {
                    str = d6a2.q();
                } else {
                    str = null;
                }
                jge.d(operationType, str);
            }
        }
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
        WeakReference<igm> weakReference = this.q;
        if (weakReference != null) {
            igm = weakReference.get();
        } else {
            igm = null;
        }
        EditorVolumeUIController editorVolumeUIController = new EditorVolumeUIController(this.b, this.c, this, igm, this.w);
        editorVolumeUIController.A = this;
        return editorVolumeUIController;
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
        float f;
        nnn V;
        d6a d6a = this.w;
        float f2 = 0.0f;
        if (d6a == null || (V = d6a.V()) == null) {
            f = 0.0f;
        } else {
            f = V.a();
        }
        this.x = f;
        kg8.b("EditorMusicTrackVolumeState", 3, "[init], oldClipVolume= " + f + ",curClip= " + this.w);
        d6a d6a2 = this.w;
        boolean z = false;
        if (d6a2 != null && d6a2.m()) {
            z = true;
        }
        if (!z) {
            f2 = f;
        }
        COUISeekBar cOUISeekBar = ((EditorVolumeUIController) this.f3646a).B;
        if (cOUISeekBar != null) {
            cOUISeekBar.setProgress((int) ((f2 * 100.0f) + 0.5f));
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
        d6a d6a;
        poa poa;
        List<d6a> e3;
        Object obj;
        boolean z2;
        super.h0(iTimeline, z);
        if (iTimeline != null && (d6a = this.w) != null) {
            if (d6a instanceof ipa) {
                poa = iTimeline.getVideoTrack(d6a.getTrackIndex());
            } else {
                poa = iTimeline.getAudioTrack(d6a.getTrackIndex());
            }
            if (poa != null && (e3 = poa.e3()) != null) {
                Iterator<T> it = e3.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((d6a) obj).getInPoint() == d6a.getInPoint()) {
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
                d6a d6a2 = (d6a) obj;
                if (d6a2 != null) {
                    this.w = d6a2;
                    a1();
                }
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.volume.EditorVolumeUIController.a
    public final void m(float f) {
        kg8.b("EditorMusicTrackVolumeState", 3, "[onChangeVolume]: volume is " + f);
        d6a d6a = this.w;
        if (d6a != null) {
            d6a.a1(f, f);
        }
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.music.volume.EditorVolumeUIController.a
    public final void v() {
        boolean z;
        int i;
        if (this.w instanceof ipa) {
            spa O0 = O0();
            boolean z2 = false;
            if (O0 == null || !O0.m()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                COUISeekBar cOUISeekBar = ((EditorVolumeUIController) this.f3646a).B;
                if (cOUISeekBar != null) {
                    i = cOUISeekBar.getProgress();
                } else {
                    i = 0;
                }
                if (((float) i) <= 0.001f) {
                    z2 = true;
                }
                t0(z2);
            }
        }
        if (!this.f.J()) {
            o0();
        }
    }
}
