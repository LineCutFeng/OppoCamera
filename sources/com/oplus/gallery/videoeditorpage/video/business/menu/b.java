package com.oplus.gallery.videoeditorpage.video.business.menu;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bm9;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.ci6;
import com.oplus.aiunit.vision.db6;
import com.oplus.aiunit.vision.ee6;
import com.oplus.aiunit.vision.ef6;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.is6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pf6;
import com.oplus.channel.client.data.Action;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.business.menu.EditorMenuUIController;
import com.oplus.gallery.videoeditorpage.video.business.preview.EditorPreviewView;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.gallery.videoeditorpage.video.business.trim.a;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;

/* compiled from: EditorMenuState.java */
/* loaded from: classes11.dex */
public final class b extends ee6<EditorMenuUIController> implements EditorMenuUIController.a, EditorMenuUIController.b {
    public b(Context context, EditorControlView editorControlView) {
        super("EditorPreviewState", context, editorControlView);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void N() {
        super.N();
        kg8.d("EditorPreviewState", "clickCancel");
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void O() {
        super.O();
        kg8.d("EditorPreviewState", "clickDone");
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void P() {
        super.P();
        kg8.e("EditorPreviewState", Action.LIFE_CIRCLE_VALUE_CREATE, null);
    }

    /* Return type fixed from 'com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseUIController' to match base method */
    @Override // com.oplus.aiunit.vision.ee6
    public final EditorMenuUIController Q() {
        EditorMenuUIController editorMenuUIController = new EditorMenuUIController(this.b, this.c, this);
        editorMenuUIController.w = this;
        synchronized (editorMenuUIController.v) {
            if (!editorMenuUIController.v.contains(this)) {
                editorMenuUIController.v.add(this);
            }
        }
        return editorMenuUIController;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final void R() {
        super.R();
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final EditorTrackScene V() {
        T t = this.f3646a;
        if (t == 0 || !((EditorMenuUIController) t).j0()) {
            return EditorTrackScene.NONE;
        }
        return EditorTrackScene.TRIM;
    }

    @Override // com.oplus.gallery.videoeditorpage.video.business.menu.EditorMenuUIController.b
    public final void c(int i, View view, Object obj) {
        kg8.K("EditorPreviewState", "onItemSelected.switchState position = " + i, null);
        z0(view.getId(), null);
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean c0() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.ee6
    public final boolean u0() {
        return true;
    }

    public final ipa y0(int i) {
        ch6 ch6 = this.f;
        if (ch6 == null) {
            return null;
        }
        MeicamTimeline t = ch6.t();
        if (t != null && t.getVideoTrack(0) != null) {
            return (ipa) t.getVideoTrack(0).O3(i);
        }
        kg8.o("EditorPreviewState", "getCurrentClipFromIndex: iTimeline or videoTrack is null", null);
        return null;
    }

    public final void z0(@IdRes int i, @Nullable String str) {
        boolean z;
        a aVar;
        a aVar2;
        ch6 ch6 = this.f;
        if (ch6 != null && ch6.J()) {
            ch6.n0();
        }
        int i2 = R$id.id_editor_preview_montage;
        Context context = this.b;
        EditorControlView editorControlView = this.c;
        if (i == i2) {
            kg8.K("EditorPreviewState", "switchState.id_editor_preview_montage", null);
            VideoEditorTrackerHelper.b("1", VideoEditorTrackerHelper.MenuLevelType.FIRST_LEVEL);
            EditorMenuUIController editorMenuUIController = (EditorMenuUIController) this.f3646a;
            editorMenuUIController.getClass();
            a aVar3 = new a(context, editorControlView, new WeakReference(editorMenuUIController.z));
            z = true;
            aVar = aVar3;
        } else {
            if (i == R$id.id_editor_preview_music) {
                kg8.K("EditorPreviewState", "switchState.id_editor_preview_music", null);
                VideoEditorTrackerHelper.b("2", VideoEditorTrackerHelper.MenuLevelType.FIRST_LEVEL);
                EditorMenuUIController editorMenuUIController2 = (EditorMenuUIController) this.f3646a;
                editorMenuUIController2.getClass();
                com.oplus.gallery.videoeditorpage.video.business.music.a aVar4 = new com.oplus.gallery.videoeditorpage.video.business.music.a(context, editorControlView, new WeakReference(editorMenuUIController2.z));
                aVar4.g1(false);
                aVar2 = aVar4;
            } else if (i == R$id.id_editor_preview_adjust) {
                kg8.K("EditorPreviewState", "switchState.id_editor_preview_adjust", null);
                VideoEditorTrackerHelper.b("4", VideoEditorTrackerHelper.MenuLevelType.FIRST_LEVEL);
                EditorMenuUIController editorMenuUIController3 = (EditorMenuUIController) this.f3646a;
                editorMenuUIController3.getClass();
                aVar2 = new db6(context, editorControlView, new WeakReference(editorMenuUIController3.z));
            } else if (i == R$id.id_editor_preview_filter) {
                kg8.K("EditorPreviewState", "switchState.id_editor_preview_filter", null);
                VideoEditorTrackerHelper.b(TrackHelper.VALUE_SOURCE_QQ_0, VideoEditorTrackerHelper.MenuLevelType.FIRST_LEVEL);
                EditorMenuUIController editorMenuUIController4 = (EditorMenuUIController) this.f3646a;
                editorMenuUIController4.getClass();
                aVar2 = new ci6(context, editorControlView, new WeakReference(editorMenuUIController4.z));
            } else if (i == R$id.id_editor_preview_caption) {
                kg8.K("EditorPreviewState", "switchState.id_editor_preview_caption", null);
                VideoEditorTrackerHelper.b("3", VideoEditorTrackerHelper.MenuLevelType.FIRST_LEVEL);
                EditorPreviewView editorPreviewView = this.d;
                EditorMenuUIController editorMenuUIController5 = (EditorMenuUIController) this.f3646a;
                editorMenuUIController5.getClass();
                aVar2 = new pf6(context, editorControlView, editorPreviewView, new WeakReference(editorMenuUIController5.z));
            } else if (i == R$id.id_editor_preview_canvas) {
                kg8.b("EditorPreviewState", 3, "switchState.id_editor_preview_canvas");
                VideoEditorTrackerHelper.b(TrackHelper.VALUE_SOURCE_QQ_1, VideoEditorTrackerHelper.MenuLevelType.FIRST_LEVEL);
                aVar2 = new ef6(context, editorControlView);
            } else {
                aVar2 = null;
            }
            z = false;
            aVar = aVar2;
        }
        if (aVar != null) {
            aVar.k = str;
            FrameLayout frameLayout = this.e;
            EditorPreviewView editorPreviewView2 = this.d;
            aVar.e = frameLayout;
            aVar.d = editorPreviewView2;
            is6 is6 = editorControlView.d;
            b bVar = is6.f5618a;
            if (is6.d() != null) {
                is6.d().w0();
            }
            kg8.b("EditorPreviewState", 3, "[switchState] changeState to " + aVar);
            editorControlView.getEditorStateManager().a(aVar);
            if (z) {
                editorControlView.setPipRectVisible(0);
            } else {
                editorControlView.setPipRectVisible(8);
            }
        } else {
            bm9.a("switchToStateById error, state is null for viewId = ", i, "EditorPreviewState", null);
        }
    }
}
