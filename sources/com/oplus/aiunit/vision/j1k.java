package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity;
import com.oplus.gallery.videoeditorpage.video.business.music.beat.EditorMusicTrackBeatUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class j1k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5717a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j1k(Object obj, int i) {
        this.f5717a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z;
        int i = this.f5717a;
        Object obj = this.b;
        switch (i) {
            case 0:
                SetAsWallpaperActivity.o.invoke$lambda$1$lambda$0((SetAsWallpaperActivity) obj, view);
                return;
            default:
                EditorMusicTrackBeatUIController editorMusicTrackBeatUIController = (EditorMusicTrackBeatUIController) obj;
                Intrinsics.checkNotNullParameter(editorMusicTrackBeatUIController, "this$0");
                EditorMusicTrackBeatUIController.a aVar = editorMusicTrackBeatUIController.C;
                if (aVar != null) {
                    if (editorMusicTrackBeatUIController.H == null) {
                        kg8.K("EditorMusicTrackBeatUIController", "getOrLog: [initListner] audio clip is null is null.", null);
                    }
                    t3a t3a = editorMusicTrackBeatUIController.H;
                    if (t3a != null) {
                        long B = editorMusicTrackBeatUIController.e.f.B();
                        long inPoint = t3a.getInPoint();
                        long outPoint = t3a.getOutPoint();
                        if (inPoint > B || B > outPoint) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            kg8.l("EditorMusicTrackBeatUIController", 3, "[setScrollViewScrollTo]: not in range", null);
                            return;
                        }
                        if (editorMusicTrackBeatUIController.G) {
                            aVar.k(B);
                        } else {
                            aVar.n(B);
                        }
                        kg8.b("EditorMusicTrackBeatUIController", 3, "[setScrollViewScrollTo]: it= " + t3a + ", " + B);
                        editorMusicTrackBeatUIController.q0(B);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
