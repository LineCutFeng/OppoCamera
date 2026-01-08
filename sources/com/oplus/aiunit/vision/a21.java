package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.graphics.lowlatency.LowLatencyCanvasView;
import androidx.viewpager.widget.ViewPager;
import com.coloros.gallery3d.app.sidepane.ui.SidePaneLayout;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.PhotoModule;
import com.oplus.gallery.photoeditor.editingvvm.olive.e;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.databinding.VideoeditorMusicLibraryFragmentBinding;
import com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog;
import com.oplus.tbl.exoplayer2.source.hls.HlsSampleStreamWrapper;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a21 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1756a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a21(Object obj, int i) {
        this.f1756a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        View view;
        int i = this.f1756a;
        Context context = null;
        boolean z = false;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                AppCompatDelegate.syncRequestedAndStoredLocales((Context) obj2);
                return;
            case 1:
                LowLatencyCanvasView.b((LowLatencyCanvasView) obj2);
                return;
            case 2:
                SidePaneLayout.b((SidePaneLayout) obj2);
                return;
            case 3:
                cnn cnn = (cnn) obj2;
                PathInterpolator pathInterpolator = cnn.j;
                Intrinsics.checkNotNullParameter(cnn, "this$0");
                cnn.f2916a.setVisibility(8);
                cnn.f = false;
                return;
            case 4:
                kmg.a((Function1) obj2);
                return;
            case 5:
                boolean z2 = au3.p;
                ((au3) obj2).x();
                return;
            case 6:
                PhotoModule photoModule = (PhotoModule) obj2;
                Intrinsics.checkNotNullParameter(photoModule, "this$0");
                Application application = photoModule.f15340a;
                if (bq4.e("feature_is_support_ocs_auth", false, 6)) {
                    long currentTimeMillis = System.currentTimeMillis();
                    long g = bq4.g("ocs_auth_time_millis", 0);
                    if (g == 0 || g > currentTimeMillis || g < currentTimeMillis - SystemClock.elapsedRealtime()) {
                        z = true;
                    }
                    if (z) {
                        kg8.c("PhotoModule", 3, kfg.INSTANCE);
                        try {
                            Result.Companion companion = Result.Companion;
                            obj = Result.m99constructorimpl(im5.d(application).addOnConnectionSucceedListener((n9e) new n9e(application) { // from class: com.oplus.aiunit.vision.ifg
                                public final /* synthetic */ Context b;

                                {
                                    this.b = r2;
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r4v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
                                /* JADX WARN: Type inference failed for: r4v9 */
                                @Override // com.oplus.aiunit.vision.n9e
                                public final void a() {
                                    GalleryApplication galleryApplication;
                                    Object obj3;
                                    PhotoModule photoModule2 = PhotoModule.this;
                                    Intrinsics.checkNotNullParameter(photoModule2, "this$0");
                                    Context context2 = this.b;
                                    Intrinsics.checkNotNullParameter(context2, "$appContext");
                                    photoModule2.getClass();
                                    Context applicationContext = context2.getApplicationContext();
                                    Throwable th = null;
                                    if (applicationContext instanceof GalleryApplication) {
                                        galleryApplication = (GalleryApplication) applicationContext;
                                    } else {
                                        galleryApplication = th;
                                    }
                                    if (galleryApplication != 0) {
                                        obj3 = galleryApplication.a(yla.class);
                                    } else {
                                        obj3 = th;
                                    }
                                    yla yla = (yla) obj3;
                                    if (yla != null) {
                                        try {
                                            yla.Z6(System.currentTimeMillis());
                                            Unit unit = Unit.INSTANCE;
                                        } finally {
                                            try {
                                                throw th;
                                            } finally {
                                            }
                                        }
                                    }
                                    kg8.c("PhotoModule", 3, lfg.INSTANCE);
                                }
                            }).addOnConnectionFailedListener((m9e) new jfg()));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable r10 = Result.m102exceptionOrNullimpl(obj);
                        if (r10 != null) {
                            kg8.s("PhotoModule", 3, null, new nfg(r10), 4);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                e eVar = (e) obj2;
                Intrinsics.checkNotNullParameter(eVar, "this$0");
                ega video = eVar.b.getVideo();
                if (video != null && (view = video.getView()) != null) {
                    view.requestLayout();
                    return;
                }
                return;
            case 8:
                TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = (TimeLineHeaderCloudSyncTipsContainer) obj2;
                TimeLineHeaderCloudSyncTipsContainer.c cVar = TimeLineHeaderCloudSyncTipsContainer.x;
                Intrinsics.checkNotNullParameter(timeLineHeaderCloudSyncTipsContainer, "this$0");
                timeLineHeaderCloudSyncTipsContainer.u();
                return;
            case 9:
                SongLibraryDialog songLibraryDialog = (SongLibraryDialog) obj2;
                int i2 = SongLibraryDialog.m;
                Intrinsics.checkNotNullParameter(songLibraryDialog, "this$0");
                VideoeditorMusicLibraryFragmentBinding videoeditorMusicLibraryFragmentBinding = songLibraryDialog.i;
                if (videoeditorMusicLibraryFragmentBinding != null) {
                    videoeditorMusicLibraryFragmentBinding.b.setOnClickListener(new em2(songLibraryDialog, 5));
                    videoeditorMusicLibraryFragmentBinding.f15640a.setBackground((MaterialShapeDrawable) songLibraryDialog.d.getValue());
                    COUISegmentButtonLayout cOUISegmentButtonLayout = videoeditorMusicLibraryFragmentBinding.d;
                    cOUISegmentButtonLayout.setSegmentButtonDrawDelegate(songLibraryDialog);
                    cOUISegmentButtonLayout.setSegmentButtons(new String[]{songLibraryDialog.getString(R$string.videoeditor_music_library), songLibraryDialog.getString(R$string.videoeditor_music_import_music)});
                    Context context2 = cOUISegmentButtonLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    cOUISegmentButtonLayout.setSegmentSelectedTextColor(e0m.a(context2));
                    Context context3 = zt4.f13129a;
                    if (context3 != null) {
                        context = context3;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    cOUISegmentButtonLayout.setSegmentUnselectedTextColor(ContextCompat.getColor(context, R$color.white));
                    cOUISegmentButtonLayout.setOnSelectedSegmentChangeListener(new COUISegmentButtonLayout.OnSelectedSegmentChangeListener(videoeditorMusicLibraryFragmentBinding, songLibraryDialog) { // from class: com.oplus.aiunit.vision.u0l

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ SongLibraryDialog f10607a;
                        public final /* synthetic */ VideoeditorMusicLibraryFragmentBinding b;

                        {
                            this.f10607a = r2;
                            this.b = r1;
                        }

                        @Override // com.coui.appcompat.segmentbutton.COUISegmentButtonLayout.OnSelectedSegmentChangeListener
                        public final void onSelectedSegmentChange(int i3, int i4, float f) {
                            boolean z3;
                            ch6 ch6;
                            int i5 = SongLibraryDialog.m;
                            SongLibraryDialog songLibraryDialog2 = this.f10607a;
                            Intrinsics.checkNotNullParameter(songLibraryDialog2, "this$0");
                            VideoeditorMusicLibraryFragmentBinding videoeditorMusicLibraryFragmentBinding2 = this.b;
                            Intrinsics.checkNotNullParameter(videoeditorMusicLibraryFragmentBinding2, "$it");
                            if (songLibraryDialog2.getFragmentManager() != null && songLibraryDialog2.getActivity() != null) {
                                FragmentActivity activity = songLibraryDialog2.getActivity();
                                boolean z4 = true;
                                if (activity == null || !activity.isFinishing()) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                if (!z3) {
                                    ch6 ch62 = songLibraryDialog2.e;
                                    if (ch62 == null || !ch62.J()) {
                                        z4 = false;
                                    }
                                    if (z4 && (ch6 = songLibraryDialog2.e) != null) {
                                        ch6.n0();
                                    }
                                    songLibraryDialog2.h = i4;
                                    videoeditorMusicLibraryFragmentBinding2.c.setCurrentItem(i4, false);
                                }
                            }
                        }
                    });
                    cOUISegmentButtonLayout.invalidate();
                    FragmentManager childFragmentManager = songLibraryDialog.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                    SongLibraryDialog.c cVar2 = new SongLibraryDialog.c(songLibraryDialog, childFragmentManager);
                    songLibraryDialog.g = cVar2;
                    ViewPager viewPager = videoeditorMusicLibraryFragmentBinding.c;
                    viewPager.setAdapter(cVar2);
                    viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener(songLibraryDialog) { // from class: com.oplus.gallery.videoeditorpage.video.business.music.source.SongLibraryDialog$initView$1$3$1
                        public final /* synthetic */ SongLibraryDialog b;

                        {
                            this.b = r2;
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrollStateChanged(int i3) {
                            VideoeditorMusicLibraryFragmentBinding.this.d.onPageScrollStateChanged(i3);
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageScrolled(int i3, float f, int i4) {
                            VideoeditorMusicLibraryFragmentBinding.this.d.onPageScrolled(i3, f, i4);
                        }

                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                        public final void onPageSelected(int i3) {
                            int i4;
                            int i5;
                            Fragment fragment;
                            SongLibraryDialog songLibraryDialog2 = this.b;
                            SongLibraryDialog.c cVar3 = songLibraryDialog2.g;
                            if (cVar3 != null && (i4 = songLibraryDialog2.h) >= 0) {
                                if (cVar3 != null) {
                                    i5 = cVar3.getCount();
                                } else {
                                    i5 = 0;
                                }
                                if (i4 < i5) {
                                    SongLibraryDialog.c cVar4 = songLibraryDialog2.g;
                                    SongLibraryDialog.b bVar = null;
                                    if (cVar4 != null) {
                                        fragment = cVar4.getItem(songLibraryDialog2.h);
                                    } else {
                                        fragment = null;
                                    }
                                    if (fragment instanceof SongLibraryDialog.b) {
                                        bVar = (SongLibraryDialog.b) fragment;
                                    }
                                    if (bVar != null) {
                                        bVar.onChange();
                                    }
                                    songLibraryDialog2.h = i3;
                                    VideoeditorMusicLibraryFragmentBinding.this.d.onPageSelected(i3);
                                }
                            }
                        }
                    });
                    viewPager.setCurrentItem(songLibraryDialog.h);
                }
                songLibraryDialog.M1();
                return;
            case 10:
                ((HlsSampleStreamWrapper.Callback) obj2).onPrepared();
                return;
            default:
                PaintView.a((PaintView) obj2);
                return;
        }
    }
}
