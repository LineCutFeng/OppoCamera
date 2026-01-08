package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.lifecycle.DispatchQueue;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.coui.appcompat.bottomfloatingtoolbar.ItemViewAnimatorImpl;
import com.oplus.gallery.business_lib.ui.fragment.BaseListFragment;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview.view.CapsuleView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ll5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6823a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ll5(int i, Object obj, Object obj2) {
        this.f6823a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RelativeLayout.LayoutParams layoutParams;
        boolean z;
        j3a<RectF> j3a;
        RectF a2;
        int i = this.f6823a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                DispatchQueue.a((DispatchQueue) obj2, (Runnable) obj);
                return;
            case 1:
                ItemViewAnimatorImpl.b((ItemViewAnimatorImpl) obj2, (Runnable) obj);
                return;
            case 2:
                BaseListFragment baseListFragment = (BaseListFragment) obj2;
                fue fue = (fue) obj;
                KProperty<Object>[] kPropertyArr = BaseListFragment.B0;
                Intrinsics.checkNotNullParameter(baseListFragment, "this$0");
                if (baseListFragment.n0) {
                    Context context = baseListFragment.getContext();
                    String str = baseListFragment.d0;
                    if (context == null) {
                        kg8.o(str, "onAllSelectionChange. Fragment " + baseListFragment + " not attached to a context.", null);
                        return;
                    }
                    if (!baseListFragment.O3().h.c()) {
                        if (bi8.f2380a) {
                            kg8.e(str, "onSelectionChange trigger notifyItemRangeChanged, thread:" + Thread.currentThread().getId() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + Thread.currentThread().getName() + " item:" + fue, null);
                        }
                        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseListFragment), tfj.i(Dispatchers.INSTANCE).plus(tfj.f10336a), null, new BaseListFragment.j(fue, baseListFragment, null), 2, null);
                    }
                    baseListFragment.k4();
                    return;
                }
                return;
            case 3:
                Context context2 = (Context) obj2;
                SyncStateInfoCreator.x xVar = (SyncStateInfoCreator.x) obj;
                Intrinsics.checkNotNullParameter(context2, "$context");
                Intrinsics.checkNotNullParameter(xVar, "this$0");
                Activity activity = (Activity) context2;
                if (yt4.a(activity)) {
                    kg8.H("SyncStateInfoCreator", 3, new SyncStateInfoCreator.x.b.C0820b(context2));
                    return;
                }
                kg8.b("SyncStateInfoCreator", 3, "SyncAlbumDirGuideInfo.performAction, go_setting");
                Application application = activity.getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                SyncStateInfoCreator.x.h(application, xVar);
                do3.f3355a.getClass();
                do3.f(activity);
                return;
            case 4:
                i5.a((v0) obj2, (AIBestTakeSection) obj);
                return;
            default:
                c03 c03 = (c03) obj2;
                CapsuleView capsuleView = (CapsuleView) obj;
                Intrinsics.checkNotNullParameter(c03, "this$0");
                Intrinsics.checkNotNullParameter(capsuleView, "$it");
                c03.getClass();
                ViewGroup.LayoutParams layoutParams2 = capsuleView.getLayoutParams();
                if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                    layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
                } else {
                    layoutParams = null;
                }
                if (layoutParams == null) {
                    kg8.o("CapsuleViewController", "[updateCapsuleViewPosition] error, can't find layoutParams", null);
                    return;
                }
                e03 e03 = new e03(c03);
                ala<EditingFragment, EditingVM> ala = c03.f2605a;
                Resources resources = ala.e().getResources();
                AppUiResponder.b k = ala.Y().k();
                boolean t = kw6.t(k);
                if (!c03.b) {
                    int h = c03.h();
                    if (k.g.f14056a == AppUiResponder.ScreenMode.LARGE) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (t || z) {
                        layoutParams.width = h;
                        layoutParams.removeRule(14);
                        layoutParams.removeRule(3);
                        layoutParams.addRule(9);
                        layoutParams.addRule(8, R$id.default_preview_area);
                        layoutParams.leftMargin = e03.invoke().intValue() - (layoutParams.width / 2);
                        layoutParams.topMargin = 0;
                        layoutParams.bottomMargin = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_capsule_margin_bottom);
                    } else {
                        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_capsule_margin_top);
                        mth mth = (mth) han.b(ala.K(), "PreviewVM/PreviewAnimationProperties");
                        if (mth == null || (j3a = mth.e) == null || (a2 = j3a.a()) == null) {
                            kg8.s("CapsuleViewController", 3, null, f03.INSTANCE, 4);
                            return;
                        }
                        layoutParams.width = h;
                        layoutParams.removeRule(9);
                        layoutParams.removeRule(8);
                        layoutParams.removeRule(3);
                        layoutParams.addRule(14);
                        layoutParams.leftMargin = 0;
                        layoutParams.topMargin = ((int) a2.bottom) + dimensionPixelSize;
                        layoutParams.bottomMargin = 0;
                    }
                } else if (t) {
                    layoutParams.removeRule(14);
                    layoutParams.removeRule(3);
                    layoutParams.addRule(9);
                    layoutParams.addRule(2, R$id.title_bar_container);
                    layoutParams.leftMargin = e03.invoke().intValue() - (layoutParams.width / 2);
                    layoutParams.topMargin = 0;
                    layoutParams.bottomMargin = 0;
                } else {
                    int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.picture3d_editor_image_quality_enhance_capsule_vertical_margin_bottom);
                    layoutParams.removeRule(9);
                    layoutParams.removeRule(8);
                    layoutParams.removeRule(3);
                    layoutParams.addRule(14);
                    layoutParams.addRule(2, R$id.title_bar_container);
                    layoutParams.leftMargin = 0;
                    layoutParams.topMargin = 0;
                    layoutParams.bottomMargin = dimensionPixelSize2;
                }
                capsuleView.setLayoutParams(layoutParams);
                capsuleView.bringToFront();
                return;
        }
    }
}
