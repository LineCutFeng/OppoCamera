package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.ComputableLiveData;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.timeline.viewmodel.f;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCOEView;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.processing.AIBestTakeCapsuleStateView;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class uo4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10908a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uo4(Object obj, int i) {
        this.f10908a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AIBestTakeCOEView aIBestTakeCOEView;
        int i = this.f10908a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ComputableLiveData.b((ComputableLiveData) obj);
                return;
            case 1:
                f fVar = (f) obj;
                int i2 = f.D;
                Intrinsics.checkNotNullParameter(fVar, "this$0");
                kg8.c(fVar.s(), 3, new f.c(fVar.g(fVar.v.b)));
                return;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj;
                KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
                Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
                recyclerView.smoothScrollToPosition(0);
                return;
            case 3:
                Context context = (Context) obj;
                Intrinsics.checkNotNullParameter(context, "$context");
                Activity activity = (Activity) context;
                if (yt4.a(activity)) {
                    kg8.H("SyncStateInfoCreator", 3, new SyncStateInfoCreator.r.a.b(context));
                    return;
                } else {
                    bt3.b(activity, SyncStateInfoCreator.r.a.c.INSTANCE, 4);
                    return;
                }
            case 4:
                PhotoBrightenSection photoBrightenSection = (PhotoBrightenSection) obj;
                int i3 = PhotoBrightenSection.r;
                Intrinsics.checkNotNullParameter(photoBrightenSection, "this$0");
                if (photoBrightenSection.b.getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0 && photoBrightenSection.i0()) {
                    Float value = photoBrightenSection.D().C().F.getValue();
                    if (value == null) {
                        value = Float.valueOf(1.0f);
                    }
                    if (value.floatValue() <= 1.001f) {
                        kg8.H("PhotoBrightenSection", 3, w7f.INSTANCE);
                        photoBrightenSection.j0(false);
                        PhotoPager d0 = photoBrightenSection.d0();
                        if (d0 != null) {
                            d0.postOnAnimation(new b41(photoBrightenSection, 6));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                AIBestTakeSection aIBestTakeSection = (AIBestTakeSection) obj;
                doj doj = AIBestTakeSection.l0;
                Intrinsics.checkNotNullParameter(aIBestTakeSection, "this$0");
                AIBestTakeCapsuleStateView aIBestTakeCapsuleStateView = aIBestTakeSection.H;
                if (aIBestTakeCapsuleStateView != null) {
                    aIBestTakeCapsuleStateView.d();
                }
                v0 v0Var = aIBestTakeSection.F;
                if (!(v0Var == null || (aIBestTakeCOEView = v0Var.b) == null)) {
                    aIBestTakeCOEView.setVisibility(8);
                    aIBestTakeCOEView.releaseEngine();
                    aIBestTakeCOEView.onDestroy();
                }
                han.e(aIBestTakeSection.j, "OperatingVM/Action", new qde(R$id.action_finish_strategy, "doExitDelay"));
                return;
            default:
                cf6 cf6 = (cf6) obj;
                Intrinsics.checkNotNullParameter(cf6, "this$0");
                cf6.i0(cf6.D, false);
                cf6.D = null;
                return;
        }
    }
}
