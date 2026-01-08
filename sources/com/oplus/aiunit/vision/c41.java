package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.coloros.gallery3d.app.manager.AppModule;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libpay.upgrade.http.CloudUpgradeRepository;
import com.heytap.cloudkit.libpay.upgrade.http.response.RecommendedSpaceProductResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.SpaceProductBaseInfo;
import com.heytap.cloudkit.libpay.upgrade.viewmodel.CloudPayRecommendedViewModel;
import com.oplus.aiunit.vision.c03;
import com.oplus.aiunit.vision.uo3;
import com.oplus.gallery.framework.abilities.hardware.f;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection;
import com.oplus.gallery.photoeditor.editingvvm.airepair.AIRepairSection;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.ICapsuleViewController;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class c41 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2637a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c41(Object obj, int i) {
        this.f2637a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v10 */
    @Override // java.lang.Runnable
    public final void run() {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        f v5;
        PhotoPager d0;
        int i = this.f2637a;
        Object obj = this.b;
        switch (i) {
            case 0:
                AppModule appModule = (AppModule) obj;
                Intrinsics.checkNotNullParameter(appModule, "this$0");
                Context applicationContext = appModule.f15340a.getApplicationContext();
                Throwable th = null;
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = th;
                }
                if (galleryApplication != 0) {
                    autoCloseable = galleryApplication.a(pba.class);
                } else {
                    autoCloseable = th;
                }
                try {
                    pba pba = (pba) autoCloseable;
                    if (!(pba == null || (v5 = pba.v5()) == null)) {
                        v5.n();
                    }
                    Unit unit = Unit.INSTANCE;
                    return;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(autoCloseable, th2);
                    }
                }
            case 1:
                CloudPayRecommendedViewModel cloudPayRecommendedViewModel = (CloudPayRecommendedViewModel) obj;
                cloudPayRecommendedViewModel.getClass();
                CloudBaseResponse<RecommendedSpaceProductResponse> recommendSpaceProductInfo = CloudUpgradeRepository.getRecommendSpaceProductInfo();
                el3.a("CloudPayRecommendedViewModel", "getRecommendSpaceProductInfo " + recommendSpaceProductInfo);
                RecommendedSpaceProductResponse recommendedSpaceProductResponse = recommendSpaceProductInfo.data;
                if (recommendedSpaceProductResponse != null) {
                    SpaceProductBaseInfo.TipsVO tips = recommendedSpaceProductResponse.getTips();
                    if (tips != null) {
                        cloudPayRecommendedViewModel.z(new uo3.a(tips.getTitle(), tips.getContent()));
                        return;
                    }
                    RecommendedSpaceProductResponse recommendedSpaceProductResponse2 = recommendSpaceProductInfo.data;
                    cloudPayRecommendedViewModel.z(new uo3.d(recommendedSpaceProductResponse2, recommendedSpaceProductResponse2.getHasMore().booleanValue()));
                    return;
                }
                cloudPayRecommendedViewModel.z(new uo3.b());
                return;
            case 2:
                PhotoBrightenSection photoBrightenSection = (PhotoBrightenSection) obj;
                int i2 = PhotoBrightenSection.r;
                Intrinsics.checkNotNullParameter(photoBrightenSection, "this$0");
                if (photoBrightenSection.b.getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0 && photoBrightenSection.i0()) {
                    boolean f0 = photoBrightenSection.f0();
                    photoBrightenSection.j0(f0);
                    if (f0 && (d0 = photoBrightenSection.d0()) != null) {
                        d0.postDelayed(new uo4(photoBrightenSection, 4), 500);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                AIRepairSection aIRepairSection = (AIRepairSection) obj;
                doj doj = AIRepairSection.y;
                Intrinsics.checkNotNullParameter(aIRepairSection, "this$0");
                aIRepairSection.y0();
                return;
            default:
                c03 c03 = (c03) obj;
                Intrinsics.checkNotNullParameter(c03, "this$0");
                kg8.i("CapsuleViewController", new c03.f(c03), 2);
                c03.l = ICapsuleViewController.EnhanceEvent.ENHANCE_IDLE;
                c03.j();
                return;
        }
    }
}
