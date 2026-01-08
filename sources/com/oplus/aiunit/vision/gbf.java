package com.oplus.aiunit.vision;

import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.oplus.gallery.sharedalbumpage.view.SharedAlbumStatementBuilder;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController;
import com.oplus.gallery.videoeditorpage.video.business.music.a;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class gbf implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4508a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gbf(Object obj, int i) {
        this.f4508a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog alertDialog;
        int i = this.f4508a;
        Object obj = this.b;
        switch (i) {
            case 0:
                kbf kbf = (kbf) obj;
                Intrinsics.checkNotNullParameter(kbf, "this$0");
                Function0<Integer> function0 = kbf.h;
                if (function0 != null) {
                    kbf.b.invoke(Integer.valueOf(function0.invoke().intValue()));
                    return;
                }
                return;
            case 1:
                bj6 bj6 = (bj6) obj;
                Intrinsics.checkNotNullParameter(bj6, "this$0");
                if (!e8k.g()) {
                    bj6.G0();
                    return;
                }
                return;
            case 2:
                SharedAlbumStatementBuilder sharedAlbumStatementBuilder = (SharedAlbumStatementBuilder) obj;
                int i2 = SharedAlbumStatementBuilder.e;
                Intrinsics.checkNotNullParameter(sharedAlbumStatementBuilder, "this$0");
                if (bc3.a()) {
                    SharedAlbumStatementBuilder.a aVar = sharedAlbumStatementBuilder.d;
                    if (aVar != null) {
                        aVar.b();
                    }
                    if (!sharedAlbumStatementBuilder.a() && (alertDialog = sharedAlbumStatementBuilder.c) != null) {
                        alertDialog.dismiss();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                EditorSongUIController editorSongUIController = (EditorSongUIController) obj;
                Intrinsics.checkNotNullParameter(editorSongUIController, "this$0");
                a aVar2 = editorSongUIController.T;
                Intrinsics.checkNotNull(aVar2, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.video.business.music.EditorSongState");
                if (aVar2.h1()) {
                    kg8.l("EditorSongUIController", 3, "[OnClick] mBinding.songMenuCut return", null);
                    return;
                }
                EditorSongUIController.a aVar3 = editorSongUIController.U;
                if (aVar3 != null) {
                    aVar3.o();
                }
                VideoEditorTrackerHelper.b("203", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                return;
            default:
                ClipViewWrapper clipViewWrapper = (ClipViewWrapper) obj;
                int i3 = ClipViewWrapper.H;
                clipViewWrapper.getClass();
                VideoEditorTrackerHelper.b("111", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                clipViewWrapper.w.n(clipViewWrapper.z, false);
                return;
        }
    }
}
