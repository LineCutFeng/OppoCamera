package com.oplus.gallery.videoeditorpage.video.business.preview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.oplus.aiunit.vision.ab6;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import java.util.List;

/* compiled from: EditorPreviewView.java */
/* loaded from: classes11.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorPreviewView f15772a;

    public b(EditorPreviewView editorPreviewView) {
        this.f15772a = editorPreviewView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        EditorPreviewView.d dVar = this.f15772a.p;
        if (dVar != null) {
            ((ab6) dVar).f1847a.A.n();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditorPreviewView editorPreviewView = this.f15772a;
        EditorPreviewView.d dVar = editorPreviewView.p;
        if (dVar != null) {
            kg8.b("EditorActivity_TAG", 3, "livewindow onAnimationEnd");
            EditorActivity editorActivity = ((ab6) dVar).f1847a;
            editorActivity.A.n();
            MeicamTimeline t = editorActivity.A.t();
            if (t == null) {
                ch6 ch6 = editorActivity.A;
                ch6.a0(0, ch6.B());
            } else {
                List<BaseCaption> captionList = t.getCaptionList();
                if (captionList != null && !captionList.isEmpty()) {
                    ch6 ch62 = editorActivity.A;
                    ch62.a0(0, ch62.B());
                    if (editorActivity.b0) {
                        editorActivity.b0 = false;
                        editorActivity.A.m0(0, editorActivity.B.b());
                    }
                } else if (editorActivity.b0) {
                    editorActivity.b0 = false;
                    editorActivity.A.m0(0, editorActivity.B.b());
                } else {
                    ch6 ch63 = editorActivity.A;
                    ch63.a0(0, ch63.B());
                }
            }
        }
        editorPreviewView.d();
        editorPreviewView.e();
    }
}
