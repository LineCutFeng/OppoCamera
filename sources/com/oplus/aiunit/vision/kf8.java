package com.oplus.aiunit.vision;

import android.view.animation.PathInterpolator;
import androidx.graphics.lowlatency.GLFrontBufferedRenderer$mSurfaceCallbacks$1;
import com.oplus.aiunit.vision.itl;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.PullLayout;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoThumbLineSection;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.j0;
import com.oplus.gallery.pictureeditorpage.PhotoEditModule;
import com.oplus.gallery.sharedalbumpage.ui.BaseSharedAlbumTabListFragment;
import com.oplus.gallery.standard_lib.baselist.view.BaseListAdapter;
import com.oplus.supertext.ostatic.SuperTextStatic;
import com.oua.classifier.core.Classifier;
import java.util.concurrent.CountDownLatch;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class kf8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6283a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kf8(Object obj, int i) {
        this.f6283a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i = this.f6283a;
        j0 j0Var = null;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                GLFrontBufferedRenderer$mSurfaceCallbacks$1.surfaceRedrawNeeded$lambda$1((CountDownLatch) obj2);
                return;
            case 1:
                cnn cnn = (cnn) obj2;
                PathInterpolator pathInterpolator = cnn.j;
                Intrinsics.checkNotNullParameter(cnn, "this$0");
                cnn.e = true;
                return;
            case 2:
                itl.b.a((itl) obj2);
                return;
            case 3:
                hq2 hq2 = (hq2) obj2;
                Intrinsics.checkNotNullParameter(hq2, "this$0");
                hq2.b.setChecked(hq2.d);
                return;
            case 4:
                PhotoThumbLineSection photoThumbLineSection = (PhotoThumbLineSection) obj2;
                Intrinsics.checkNotNullParameter(photoThumbLineSection, "this$0");
                j0 j0Var2 = photoThumbLineSection.k;
                if (j0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("thumbLineWindowLoadingStrategy");
                } else {
                    j0Var = j0Var2;
                }
                j0Var.t();
                return;
            case 5:
                PhotoEditModule photoEditModule = (PhotoEditModule) obj2;
                Intrinsics.checkNotNullParameter(photoEditModule, "this$0");
                photoEditModule.getClass();
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new nrf(null), 2, null);
                return;
            case 6:
                PullLayout pullLayout = (PullLayout) obj2;
                int i2 = BaseSharedAlbumTabListFragment.T;
                Intrinsics.checkNotNullParameter(pullLayout, "$it");
                pullLayout.b();
                return;
            case 7:
                BaseListAdapter baseListAdapter = (BaseListAdapter) obj2;
                int i3 = BaseListAdapter.A;
                Intrinsics.checkNotNullParameter(baseListAdapter, "this$0");
                try {
                    Result.Companion companion = Result.Companion;
                    baseListAdapter.notifyDataSetChanged();
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    kg8.s(baseListAdapter.K(), 3, null, new wq1(r0), 4);
                    return;
                }
                return;
            case 8:
            default:
                ((Classifier) obj2).close();
                return;
            case 9:
                SuperTextStatic superTextStatic = (SuperTextStatic) obj2;
                Intrinsics.checkNotNullParameter(superTextStatic, "this$0");
                ((ysd) superTextStatic.c.getValue()).g();
                ((ukh) superTextStatic.d.getValue()).g();
                return;
        }
    }
}
