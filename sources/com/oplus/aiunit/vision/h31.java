package com.oplus.aiunit.vision;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.Choreographer;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.coloros.gallery3d.app.manager.AppModule;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;
import com.coui.appcompat.button.SingleButtonWrap;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.gallery.business_lib.ui.fragment.TimeNodeFragment;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector.FilterSelector;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicSection;
import com.oplus.gallery.photoeditor.widget.layout.ControlledRelativeLayout;
import com.oplus.gallery.sharedalbumpage.ui.widget.ChipEditText;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class h31 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4897a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h31(Object obj, int i) {
        this.f4897a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FragmentActivity activity;
        Unit unit;
        int i = this.f4897a;
        LinearLayout linearLayout = null;
        Object obj = this.b;
        switch (i) {
            case 0:
                AppModule appModule = (AppModule) obj;
                Intrinsics.checkNotNullParameter(appModule, "this$0");
                f8h f8h = f8h.f4037a;
                Context applicationContext = appModule.f15340a.getApplicationContext();
                f8h.getClass();
                f8h.a(applicationContext);
                return;
            case 1:
                SingleButtonWrap.a((SingleButtonWrap) obj);
                return;
            case 2:
                tc4.a((uc4) obj);
                return;
            case 3:
                TimeNodeFragment timeNodeFragment = (TimeNodeFragment) obj;
                int i2 = TimeNodeFragment.j1;
                Intrinsics.checkNotNullParameter(timeNodeFragment, "this$0");
                if (timeNodeFragment.isResumed() && (activity = timeNodeFragment.getActivity()) != null) {
                    activity.onBackPressed();
                    return;
                }
                return;
            case 4:
                em8 em8 = (em8) obj;
                int i3 = em8.m;
                Intrinsics.checkNotNullParameter(em8, "this$0");
                em8.i = Choreographer.getInstance();
                return;
            case 5:
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = (PhotoCastingDeviceListDialog) obj;
                PathInterpolator pathInterpolator = PhotoCastingDeviceListDialog.A;
                Intrinsics.checkNotNullParameter(photoCastingDeviceListDialog, "this$0");
                photoCastingDeviceListDialog.j();
                int size = photoCastingDeviceListDialog.e.size();
                sum.a("onHandleSearchOverTimeRunnable SEARCH_TIME_LIMIT_MAX size=", size, "CastListDialog", null);
                if (size <= 0) {
                    COUIToolbar cOUIToolbar = photoCastingDeviceListDialog.m;
                    if (cOUIToolbar != null) {
                        cOUIToolbar.setTitle(R$string.picture_cast_search_device);
                    }
                    fbf fbf = new fbf(photoCastingDeviceListDialog);
                    ValueAnimator valueAnimator = photoCastingDeviceListDialog.y;
                    valueAnimator.addListener(fbf);
                    valueAnimator.reverse();
                    photoCastingDeviceListDialog.f(true, false);
                    return;
                }
                return;
            case 6:
                FilterSelector filterSelector = (FilterSelector) obj;
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = FilterSelector.t;
                Intrinsics.checkNotNullParameter(filterSelector, "this$0");
                ViewGroup viewGroup = filterSelector.c;
                if (viewGroup != null) {
                    viewGroup.setAlpha(0.0f);
                    viewGroup.animate().alpha(1.0f).setDuration(200).setInterpolator(new COUIEaseInterpolator()).withStartAction(new krk(viewGroup, 3)).start();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    kg8.s("FilterSelector", 3, null, FilterSelector.f.INSTANCE, 4);
                    return;
                }
                return;
            case 7:
                MosaicSection mosaicSection = (MosaicSection) obj;
                COUIEaseInterpolator cOUIEaseInterpolator = MosaicSection.m0;
                Intrinsics.checkNotNullParameter(mosaicSection, "this$0");
                LinearLayout linearLayout2 = mosaicSection.W;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("llPrivacyMosaicLayout");
                } else {
                    linearLayout = linearLayout2;
                }
                MosaicSection.Z0(linearLayout, mosaicSection.x0(mosaicSection.J0()));
                return;
            case 8:
                ig6 ig6 = (ig6) obj;
                float[] fArr = ig6.c0;
                ControlledRelativeLayout controlledRelativeLayout = ig6.g;
                controlledRelativeLayout.setPadding(controlledRelativeLayout.getPaddingLeft(), 0, ig6.g.getPaddingRight(), 0);
                return;
            case 9:
                ni6 ni6 = (ni6) obj;
                Intrinsics.checkNotNullParameter(ni6, "this$0");
                if (ni6.Y() != null) {
                    kim.g(com.oplus.gallery.basebiz.R$string.common_saving_failure);
                    return;
                }
                return;
            default:
                ChipEditText chipEditText = (ChipEditText) obj;
                int i4 = ChipEditText.e;
                Intrinsics.checkNotNullParameter(chipEditText, "this$0");
                chipEditText.getSelectionStart();
                chipEditText.getClass();
                return;
        }
    }
}
