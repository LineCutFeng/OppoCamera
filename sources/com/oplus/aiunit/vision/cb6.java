package com.oplus.aiunit.vision;

import android.animation.ArgbEvaluator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.collection.ArrayMap;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;

/* compiled from: EditorActivityPanelWrapper.java */
/* loaded from: classes11.dex */
public final class cb6 {

    /* renamed from: a  reason: collision with root package name */
    public final EditorControlView f2704a;
    public final FrameLayout b;
    public EditorPreviewView c;
    public View[] d;
    public int e;
    public final int f = 1;

    public cb6(FrameLayout frameLayout, EditorControlView editorControlView) {
        new ArgbEvaluator();
        new ArrayMap();
        this.f2704a = editorControlView;
        this.b = frameLayout;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new bb6());
        }
    }

    public final void a(una una, boolean z) {
        EditorControlView editorControlView;
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            int b = rgj.b(una);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 0, b);
            frameLayout.setLayoutParams(marginLayoutParams);
            if (frameLayout.getVisibility() == 0 && (editorControlView = this.f2704a) != null) {
                if (z) {
                    if (b > 0) {
                        this.e += b;
                    } else {
                        this.e -= rgj.a(una);
                    }
                }
                kg8.d("EditorActivityPanelWrapper", "refreshLayoutparams mNormalControlHeight:" + this.e);
                if (editorControlView.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) editorControlView.getLayoutParams();
                    layoutParams.height = this.e + 0;
                    editorControlView.setLayoutParams(layoutParams);
                    TrackLayout trackLayout = (TrackLayout) editorControlView.findViewById(R$id.editor_track_layout);
                    if (trackLayout != null) {
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) trackLayout.getLayoutParams();
                        layoutParams2.topMargin = 0;
                        layoutParams2.height = wc3.a(true) + zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_82);
                        trackLayout.setLayoutParams(layoutParams2);
                        trackLayout.i();
                    }
                }
                View[] viewArr = this.d;
                if (viewArr != null) {
                    for (View view : viewArr) {
                        view.setVisibility(4);
                    }
                }
            }
        }
    }
}
