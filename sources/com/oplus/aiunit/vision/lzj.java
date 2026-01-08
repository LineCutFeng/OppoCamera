package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.android.material.search.SearchBar;
import com.heytap.cloudkit.libsync.cloudswitch.device.CloudSyncSwitchOpenDeviceManager;
import com.oplus.aiunit.vision.em8;
import com.oplus.aiunit.vision.ih5;
import com.oplus.gallery.business_lib.ui.fragment.SidePaneAnimationController;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListAdapter;
import com.oplus.gallery.photo_page.ui.section.playback.AlterPlaybackThumbProgressController;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.ShadowScrollView;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.GalleryVideoThumbnailView;
import com.oplus.gallery.videoeditorpage.widget.VideoTrimTouchView;
import com.oplus.tblplayer.IMediaPlayer;
import com.oplus.tblplayer.TBLPlayerManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class lzj implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6987a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lzj(Object obj, int i) {
        this.f6987a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6987a;
        GalleryVideoThumbnailView galleryVideoThumbnailView = null;
        Resources resources = null;
        boolean z = true;
        Object obj = this.b;
        switch (i) {
            case 0:
                mzj mzj = (mzj) obj;
                mzj.h = true;
                mzj.a();
                return;
            case 1:
                ((SearchBar) obj).lambda$startOnLoadAnimation$1();
                return;
            case 2:
                CloudSyncSwitchOpenDeviceManager.a((CloudSyncSwitchOpenDeviceManager.ICloudSyncSwitchOpenDeviceListCallback) obj);
                return;
            case 3:
                Function0 function0 = (Function0) obj;
                int i2 = vye.A;
                Intrinsics.checkNotNullParameter(function0, "$callback");
                function0.invoke();
                return;
            case 4:
                SidePaneAnimationController sidePaneAnimationController = (SidePaneAnimationController) obj;
                Intrinsics.checkNotNullParameter(sidePaneAnimationController, "this$0");
                sidePaneAnimationController.b.setLayoutEnabled(true);
                return;
            case 5:
                em8 em8 = (em8) obj;
                int i3 = em8.m;
                Intrinsics.checkNotNullParameter(em8, "this$0");
                IMediaPlayer iMediaPlayer = em8.g;
                if (iMediaPlayer == null) {
                    iMediaPlayer = TBLPlayerManager.createPlayer(em8.f3754a);
                }
                em8.g = iMediaPlayer;
                if (iMediaPlayer != null) {
                    iMediaPlayer.setOnPlayerEventListener(em8.l);
                }
                IMediaPlayer iMediaPlayer2 = em8.g;
                if (iMediaPlayer2 != null) {
                    iMediaPlayer2.setOnInfoListener(new IMediaPlayer.OnInfoListener() { // from class: com.oplus.aiunit.vision.zl8
                        @Override // com.oplus.tblplayer.IMediaPlayer.OnInfoListener
                        public final boolean onInfo(IMediaPlayer iMediaPlayer3, int i4, Object[] objArr) {
                            em8 em82 = em8.this;
                            Intrinsics.checkNotNullParameter(em82, "this$0");
                            if (i4 != 20003) {
                                return false;
                            }
                            kg8.c("GalleryPickerSurfaceController", 3, em8.f.INSTANCE);
                            em82.e.setPlaybackState(em82.h, 101, (Bundle) null);
                            return false;
                        }
                    });
                }
                IMediaPlayer iMediaPlayer3 = em8.g;
                if (iMediaPlayer3 != null) {
                    iMediaPlayer3.setOnSeekCompleteListener(new IMediaPlayer.OnSeekCompleteListener() { // from class: com.oplus.aiunit.vision.am8
                        @Override // com.oplus.tblplayer.IMediaPlayer.OnSeekCompleteListener
                        public final void onSeekComplete(IMediaPlayer iMediaPlayer4) {
                            em8 em82 = em8.this;
                            Intrinsics.checkNotNullParameter(em82, "this$0");
                            em82.e();
                        }
                    });
                }
                IMediaPlayer iMediaPlayer4 = em8.g;
                if (iMediaPlayer4 != null) {
                    iMediaPlayer4.setLooping(em8.c);
                }
                em8.d();
                kg8.c("GalleryPickerSurfaceController", 3, em8.g.INSTANCE);
                return;
            case 6:
                PhotoCastingDeviceListAdapter.b bVar = (PhotoCastingDeviceListAdapter.b) obj;
                Intrinsics.checkNotNullParameter(bVar, "$this_apply");
                View view = bVar.itemView;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = -2;
                view.setLayoutParams(layoutParams);
                return;
            case 7:
                qq0.a((AlterPlaybackThumbProgressController) obj);
                return;
            case 8:
                FrameLayout frameLayout = (FrameLayout) obj;
                Intrinsics.checkNotNullParameter(frameLayout, "$it");
                frameLayout.setVisibility(0);
                return;
            case 9:
                ih5 ih5 = (ih5) obj;
                Intrinsics.checkNotNullParameter(ih5, "this$0");
                ih5.a aVar = new ih5.a(ih5);
                View view2 = ih5.f;
                if (view2 == null) {
                    aVar.invoke((ih5.a) Boolean.FALSE);
                    return;
                }
                ala<EditingFragment, EditingVM> ala = ih5.f5497a;
                Context context = ala.Y().getContext();
                if (context != null) {
                    resources = context.getResources();
                }
                if (resources == null) {
                    aVar.invoke((ih5.a) Boolean.FALSE);
                    return;
                }
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                int i4 = R$id.title_bar_container;
                layoutParams2.addRule(2, i4);
                AppUiResponder.b k = ala.Y().k();
                boolean t = kw6.t(k);
                if (k.g.f14056a != AppUiResponder.ScreenMode.LARGE) {
                    z = false;
                }
                if (t || z) {
                    layoutParams2.removeRule(14);
                    layoutParams2.addRule(9);
                    int width = view2.getWidth();
                    View findViewById = ala.e().findViewById(R$id.default_preview_area);
                    layoutParams2.leftMargin = ((findViewById.getRight() + findViewById.getLeft()) / 2) - (width / 2);
                    layoutParams2.height = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_hint_height_landscape);
                    layoutParams2.bottomMargin = 0;
                } else {
                    layoutParams2.removeRule(9);
                    layoutParams2.addRule(14);
                    layoutParams2.leftMargin = 0;
                    layoutParams2.height = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_hint_height);
                    layoutParams2.bottomMargin = -((RelativeLayout) ala.e().findViewById(i4)).getPaddingTop();
                }
                aVar.invoke((ih5.a) Boolean.TRUE);
                view2.setLayoutParams(layoutParams2);
                return;
            case 10:
                ShadowScrollView shadowScrollView = (ShadowScrollView) obj;
                int i5 = ShadowScrollView.e;
                Intrinsics.checkNotNullParameter(shadowScrollView, "this$0");
                shadowScrollView.b = shadowScrollView.canScrollVertically(-1);
                shadowScrollView.c = shadowScrollView.canScrollVertically(1);
                shadowScrollView.postInvalidate();
                return;
            case 11:
                ig6 ig6 = (ig6) obj;
                ig6.U = true;
                ig6.B.zoomEnd();
                ig6.Q.K();
                ig6.Q.N();
                return;
            default:
                EditorWallpaperTrimUIController editorWallpaperTrimUIController = (EditorWallpaperTrimUIController) obj;
                int i6 = EditorWallpaperTrimUIController.b0;
                Intrinsics.checkNotNullParameter(editorWallpaperTrimUIController, "this$0");
                kg8.c("EditorWallpaperTrimUIController", 3, EditorWallpaperTrimUIController.f.INSTANCE);
                try {
                    Result.Companion companion = Result.Companion;
                    GalleryVideoThumbnailView galleryVideoThumbnailView2 = editorWallpaperTrimUIController.U;
                    if (galleryVideoThumbnailView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                        galleryVideoThumbnailView2 = null;
                    }
                    galleryVideoThumbnailView2.b();
                    Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                d6a p0 = editorWallpaperTrimUIController.p0();
                if (p0 != null) {
                    p0.x(0, true);
                    p0.S(editorWallpaperTrimUIController.G * ((long) 1000), true);
                }
                GalleryVideoThumbnailView galleryVideoThumbnailView3 = editorWallpaperTrimUIController.U;
                if (galleryVideoThumbnailView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                    galleryVideoThumbnailView3 = null;
                }
                long min = (long) Math.min((double) editorWallpaperTrimUIController.R, (double) editorWallpaperTrimUIController.G);
                VideoTrimTouchView videoTrimTouchView = editorWallpaperTrimUIController.V;
                if (videoTrimTouchView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                    videoTrimTouchView = null;
                }
                editorWallpaperTrimUIController.t.k0(galleryVideoThumbnailView3, min, videoTrimTouchView.getTrimSpaceMargin());
                GalleryVideoThumbnailView galleryVideoThumbnailView4 = editorWallpaperTrimUIController.U;
                if (galleryVideoThumbnailView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                    galleryVideoThumbnailView4 = null;
                }
                galleryVideoThumbnailView4.setScrollListener(editorWallpaperTrimUIController.F);
                long j = editorWallpaperTrimUIController.Y;
                long j2 = editorWallpaperTrimUIController.G;
                long min2 = Math.min(j, j2 - ((long) Math.min((double) editorWallpaperTrimUIController.R, (double) j2)));
                editorWallpaperTrimUIController.Y = min2;
                double d = (double) (min2 * ((long) 1000));
                GalleryVideoThumbnailView galleryVideoThumbnailView5 = editorWallpaperTrimUIController.U;
                if (galleryVideoThumbnailView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                    galleryVideoThumbnailView5 = null;
                }
                int pixelPerMicrosecond = (int) (galleryVideoThumbnailView5.getPixelPerMicrosecond() * d);
                GalleryVideoThumbnailView galleryVideoThumbnailView6 = editorWallpaperTrimUIController.U;
                if (galleryVideoThumbnailView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("thumbScrollView");
                } else {
                    galleryVideoThumbnailView = galleryVideoThumbnailView6;
                }
                galleryVideoThumbnailView.scrollTo(pixelPerMicrosecond, 0);
                return;
        }
    }
}
