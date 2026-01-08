package com.oplus.aiunit.vision;

import android.app.Application;
import com.coloros.gallery3d.app.manager.AppModule;
import com.coui.appcompat.animation.COUIOutEaseInterpolator;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.heytap.cloudkit.libsync.cloudswitch.CloudSwitchManager;
import com.oplus.aiunit.aikit.base.utils.Tracker;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.business_lib.ui.fragment.BaseTimeNodeFragment;
import com.oplus.gallery.foundation.tracing.TrackConfigBean;
import com.oplus.gallery.foundation.tracing.a;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photo_page.ui.section.playback.AlterPlaybackThumbProgressController;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveTrimView;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController;
import com.oplus.gallery.videoeditorpage.widget.VideoTrimTouchView;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class c31 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2629a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c31(Object obj, int i) {
        this.f2629a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        Object obj;
        boolean z = false;
        VideoTrimTouchView videoTrimTouchView = null;
        switch (this.f2629a) {
            case 0:
                AppModule appModule = (AppModule) this.b;
                Intrinsics.checkNotNullParameter(appModule, "this$0");
                appModule.getClass();
                boolean d = vid.d();
                kom.f6412a.getClass();
                kom.k = d;
                if (d) {
                    System.currentTimeMillis();
                    rkb.f9520a.getClass();
                    Application application = appModule.f15340a;
                    boolean z2 = bi8.f2380a;
                    boolean z3 = !z2;
                    if (z2) {
                        z = ((Boolean) ci8.C2.getValue()).booleanValue();
                    }
                    bmm bmm = new bmm(new j75(application, z3, z), g41.INSTANCE, 5);
                    Intrinsics.checkNotNullParameter(application, "app");
                    Intrinsics.checkNotNullParameter(bmm, "config");
                    a aVar = kom.h;
                    if (aVar != null) {
                        application.unregisterActivityLifecycleCallbacks(aVar);
                    }
                    a aVar2 = new a(bmm.f2434a);
                    application.registerActivityLifecycleCallbacks(aVar2);
                    kom.h = aVar2;
                    kom.c = bmm.c;
                    kom.i = bmm.d;
                    knm knm = kom.d;
                    knm.getClass();
                    dlm dlm = bmm.b;
                    Intrinsics.checkNotNullParameter(dlm, "<set-?>");
                    knm.f6397a = dlm;
                }
                TrackConfigBean trackConfigBean = new TrackConfigBean(MapsKt.mapOf(TuplesKt.to(Constants.MessagerConstants.INTENT_GET_FD_FILE_PATH, CollectionsKt.listOf("PathMask")), TuplesKt.to("video_name", CollectionsKt.listOf("PathMask")), TuplesKt.to("video_path", CollectionsKt.listOf("PathMask")), TuplesKt.to("new_path", CollectionsKt.listOf("PathMask")), TuplesKt.to("path", CollectionsKt.listOf("PathMask")), TuplesKt.to("non_system_app_album", CollectionsKt.listOf("PathMask")), TuplesKt.to("target_album", CollectionsKt.listOf("PathMask")), TuplesKt.to("memory_name", CollectionsKt.listOf("PathMask")), TuplesKt.to("root", CollectionsKt.listOf("PathMask")), TuplesKt.to("title", CollectionsKt.listOf("DisplayNameMask")), TuplesKt.to("photo_name", CollectionsKt.listOf("PathMask")), TuplesKt.to("photo_path", CollectionsKt.listOf("PathMask")), TuplesKt.to("album_name", CollectionsKt.listOf("PathMask")), TuplesKt.to("photo_address", CollectionsKt.listOf("PathMask")), TuplesKt.to("back_title", CollectionsKt.listOf("PathMask"))), true, true, true, null, 16, null);
                Intrinsics.checkNotNullParameter(trackConfigBean, "bean");
                kom.f = trackConfigBean.getEnableSingleTrack();
                kom.g = trackConfigBean.getEnableStatisticTrack();
                Set<String> disableTrackTypes = trackConfigBean.getDisableTrackTypes();
                if (disableTrackTypes == null) {
                    disableTrackTypes = SetsKt.emptySet();
                }
                kom.e = disableTrackTypes;
                pp0 pp0 = new pp0(trackConfigBean.getMaskConfig());
                knm knm2 = kom.d;
                knm2.getClass();
                Intrinsics.checkNotNullParameter(pp0, "<set-?>");
                knm2.b = pp0;
                try {
                    Result.Companion companion = Result.Companion;
                    kom.j.countDown();
                    kg8.e(Tracker.TAG, "config: end", null);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    kg8.o(Tracker.TAG, "config: ", r0);
                    return;
                }
                return;
            case 1:
                ((FeedbackActivity.feedbackf) this.b).feedbacka();
                return;
            case 2:
                CloudSwitchManager.a((CloudSwitchManager) this.b);
                return;
            case 3:
                BaseTimeNodeFragment.r.a((BaseTimeNodeFragment) this.b);
                return;
            case 4:
                PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = (PhotoBrightenSectionCompatLHDR) this.b;
                Intrinsics.checkNotNullParameter(photoBrightenSectionCompatLHDR, "this$0");
                COUIOutEaseInterpolator cOUIOutEaseInterpolator = PhotoBrightenSectionCompatLHDR.H;
                photoBrightenSectionCompatLHDR.j0("default");
                return;
            case 5:
                AlterPlaybackThumbProgressController alterPlaybackThumbProgressController = (AlterPlaybackThumbProgressController) this.b;
                Intrinsics.checkNotNullParameter(alterPlaybackThumbProgressController, "this$0");
                qch value = alterPlaybackThumbProgressController.b().U().h.getValue();
                if (value != null) {
                    alterPlaybackThumbProgressController.c(value);
                    return;
                }
                return;
            case 6:
                OLiveTrimView.b((OLiveTrimView) this.b);
                return;
            default:
                EditorWallpaperTrimUIController editorWallpaperTrimUIController = (EditorWallpaperTrimUIController) this.b;
                int i = EditorWallpaperTrimUIController.b0;
                Intrinsics.checkNotNullParameter(editorWallpaperTrimUIController, "this$0");
                VideoTrimTouchView videoTrimTouchView2 = editorWallpaperTrimUIController.V;
                if (videoTrimTouchView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                    videoTrimTouchView2 = null;
                }
                long j = editorWallpaperTrimUIController.Q;
                long j2 = editorWallpaperTrimUIController.R;
                long j3 = editorWallpaperTrimUIController.G;
                videoTrimTouchView2.getClass();
                videoTrimTouchView2.Q = (long) Math.min((double) j2, (double) j3);
                long max = (long) Math.max(1000.0d, (double) j);
                long j4 = videoTrimTouchView2.Q;
                if (1000 + max > j4) {
                    max = j4;
                }
                if (max >= j4) {
                    f = 1.0f;
                } else {
                    f = ((float) max) / ((float) j4);
                }
                videoTrimTouchView2.f = f;
                int width = videoTrimTouchView2.getWidth() - (videoTrimTouchView2.d * 2);
                videoTrimTouchView2.O = width;
                int i2 = width - (videoTrimTouchView2.H * 2);
                videoTrimTouchView2.p = i2;
                videoTrimTouchView2.e = (float) ((int) Math.floor((double) ((((float) i2) * videoTrimTouchView2.f) + 0.5f)));
                videoTrimTouchView2.i = 0.0f;
                videoTrimTouchView2.g = 0.0f;
                videoTrimTouchView2.h = (float) videoTrimTouchView2.O;
                VideoTrimTouchView videoTrimTouchView3 = editorWallpaperTrimUIController.V;
                if (videoTrimTouchView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoTrimView");
                } else {
                    videoTrimTouchView = videoTrimTouchView3;
                }
                float f2 = editorWallpaperTrimUIController.S;
                float f3 = editorWallpaperTrimUIController.T;
                float f4 = (float) videoTrimTouchView.p;
                videoTrimTouchView.g = f2 * f4;
                videoTrimTouchView.h = (f3 * f4) + ((float) (videoTrimTouchView.H * 2));
                editorWallpaperTrimUIController.q0();
                if (editorWallpaperTrimUIController.Z) {
                    editorWallpaperTrimUIController.Z = false;
                    editorWallpaperTrimUIController.s0();
                    return;
                }
                return;
        }
    }
}
