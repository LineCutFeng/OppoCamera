package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.concisephotopage.ui.section.playback.PhotoConcisePlaybackSection;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.settingpage.CloudStorageSpacePreference;
import com.oplus.gallery.sharedalbumpage.view.SharedAlbumStatementBuilder;
import com.oplus.gallery.videoeditorpage.memories.util.VideoEditorTrackerHelper;
import com.oplus.gallery.videoeditorpage.video.business.music.EditorSongUIController;
import com.oplus.gallery.videoeditorpage.video.business.track.view.ClipViewWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ref implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9400a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ref(Object obj, int i) {
        this.f9400a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        AlertDialog alertDialog;
        int i = this.f9400a;
        boolean z = true;
        Object obj = this.b;
        switch (i) {
            case 0:
                PhotoConcisePlaybackSection photoConcisePlaybackSection = (PhotoConcisePlaybackSection) obj;
                COUIEaseInterpolator cOUIEaseInterpolator = PhotoConcisePlaybackSection.n;
                Intrinsics.checkNotNullParameter(photoConcisePlaybackSection, "this$0");
                if (photoConcisePlaybackSection.c0().q()) {
                    photoConcisePlaybackSection.c0().w();
                    return;
                } else if (!photoConcisePlaybackSection.b0().n()) {
                    photoConcisePlaybackSection.f0();
                    return;
                } else {
                    vch vch = photoConcisePlaybackSection.j;
                    if (vch == null || vch.f) {
                        z = false;
                    }
                    if (z) {
                        kg8.i("PhotoConcisePlaybackSection", vef.INSTANCE, 2);
                        return;
                    }
                    Context B = photoConcisePlaybackSection.B();
                    if (B != null) {
                        vch vch2 = new vch(B, (PhotoViewModel) photoConcisePlaybackSection.f13946a.B0());
                        photoConcisePlaybackSection.j = vch2;
                        vch2.c = new wef(photoConcisePlaybackSection);
                        vch2.a();
                        return;
                    }
                    return;
                }
            case 1:
                CloudStorageSpacePreference cloudStorageSpacePreference = (CloudStorageSpacePreference) obj;
                Intrinsics.checkNotNullParameter(cloudStorageSpacePreference, "this$0");
                Function1<? super CloudStorageSpacePreference.FunctionType, Unit> function1 = cloudStorageSpacePreference.e;
                if (function1 != null) {
                    function1.invoke(cloudStorageSpacePreference.d);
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
                        aVar.a();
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
                t3a z0 = editorSongUIController.z0();
                if (z0 == null) {
                    kg8.l("EditorSongUIController", 3, "mBinding.songMenuBeat.setOnClickListener: audioClip is null", null);
                    return;
                }
                EditorSongUIController.a aVar2 = editorSongUIController.U;
                if (aVar2 != null) {
                    aVar2.e(z0);
                }
                VideoEditorTrackerHelper.b("206", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                return;
            default:
                ClipViewWrapper clipViewWrapper = (ClipViewWrapper) obj;
                int i3 = ClipViewWrapper.H;
                clipViewWrapper.getClass();
                VideoEditorTrackerHelper.b("111", VideoEditorTrackerHelper.MenuLevelType.SECONDARY_LEVEL);
                clipViewWrapper.w.n(clipViewWrapper.z, true);
                return;
        }
    }
}
