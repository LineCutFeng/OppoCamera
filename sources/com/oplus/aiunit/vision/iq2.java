package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.weh;
import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.PullLayout;
import com.oplus.gallery.photo_page.PhotoModule;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class iq2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5599a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iq2(Object obj, int i) {
        this.f5599a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5599a;
        Object obj = this.b;
        switch (i) {
            case 0:
                CShotPagerSection cShotPagerSection = (CShotPagerSection) obj;
                Intrinsics.checkNotNullParameter(cShotPagerSection, "this$0");
                StringBuilder sb = new StringBuilder("[setupPagerAdapter] notifyDataSetChanged, currentSlot=");
                Integer value = cShotPagerSection.D().x.getValue();
                if (value == null) {
                    value = -1;
                }
                sb.append(value.intValue());
                kg8.e("CShotPagerSection", sb.toString(), null);
                gq2 gq2 = cShotPagerSection.j;
                if (gq2 != null) {
                    gq2.f13059a.a(umg.INSTANCE);
                }
                PhotoPager photoPager = cShotPagerSection.e;
                if (photoPager != null) {
                    photoPager.addOnLayoutChangeListener(new CShotPagerSection.c(cShotPagerSection));
                    return;
                }
                return;
            case 1:
                PhotoModule photoModule = (PhotoModule) obj;
                Intrinsics.checkNotNullParameter(photoModule, "this$0");
                if (bq4.e("feature_is_support_quick_photo_public", false, 6)) {
                    mj8 mj8 = new mj8(photoModule.f15340a);
                    nt ntVar = nt.f7752a;
                    nt.a(mj8);
                    if (nt.c()) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.h(Dispatchers.INSTANCE), null, new nj8(mj8, null), 2, null);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                weh.a.invoke$lambda$0((r52) obj);
                return;
            case 3:
                BaseSharedAlbumTabListFragment baseSharedAlbumTabListFragment = (BaseSharedAlbumTabListFragment) obj;
                int i2 = BaseSharedAlbumTabListFragment.T;
                Intrinsics.checkNotNullParameter(baseSharedAlbumTabListFragment, "this$0");
                PullLayout pullLayout = baseSharedAlbumTabListFragment.H;
                if (pullLayout != null) {
                    pullLayout.b();
                    return;
                }
                return;
            default:
                TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer = (TimeLineHeaderCloudSyncTipsContainer) obj;
                TimeLineHeaderCloudSyncTipsContainer.c cVar = TimeLineHeaderCloudSyncTipsContainer.x;
                Intrinsics.checkNotNullParameter(timeLineHeaderCloudSyncTipsContainer, "this$0");
                timeLineHeaderCloudSyncTipsContainer.u();
                return;
        }
    }
}
