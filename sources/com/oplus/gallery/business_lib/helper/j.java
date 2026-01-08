package com.oplus.gallery.business_lib.helper;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.ba2;
import com.oplus.aiunit.vision.cxc;
import com.oplus.aiunit.vision.fa2;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.nrj;
import com.oplus.aiunit.vision.rkb;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class j extends Lambda implements Function2<Integer, cxc, Unit> {
    final /* synthetic */ fue $albumPath;
    final /* synthetic */ BottomMenuHelper.LifecycleCallbackWrapper $callbackWrapper;
    final /* synthetic */ String $currentPage;
    final /* synthetic */ BaseFragment $fragment;
    final /* synthetic */ int $imageCount;
    final /* synthetic */ int $oliveCount;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ int $videoCount;
    final /* synthetic */ BottomMenuHelper this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(BottomMenuHelper bottomMenuHelper, fue fue, TrackCallerEntry trackCallerEntry, String str, int i, int i2, int i3, BaseFragment baseFragment, BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper) {
        super(2);
        this.this$0 = bottomMenuHelper;
        this.$albumPath = fue;
        this.$trackCallerEntry = trackCallerEntry;
        this.$currentPage = str;
        this.$imageCount = i;
        this.$videoCount = i2;
        this.$oliveCount = i3;
        this.$fragment = baseFragment;
        this.$callbackWrapper = lifecycleCallbackWrapper;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, cxc cxc) {
        invoke(num.intValue(), cxc);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, cxc cxc) {
        nrj nrj;
        Unit unit;
        boolean z;
        Unit unit2;
        nrj nrj2;
        BaseActivity baseActivity;
        Resources resources;
        Unit unit3;
        Unit unit4;
        nrj nrj3;
        Unit unit5;
        nrj nrj4;
        Intrinsics.checkNotNullParameter(cxc, MapController.ITEM_LAYER_TAG);
        BottomMenuHelper bottomMenuHelper = this.this$0;
        fue fue = this.$albumPath;
        TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
        String str = this.$currentPage;
        Triple triple = new Triple(Integer.valueOf(this.$imageCount), Integer.valueOf(this.$videoCount), Integer.valueOf(this.$oliveCount));
        BaseFragment baseFragment = this.$fragment;
        BottomMenuHelper.LifecycleCallbackWrapper lifecycleCallbackWrapper = this.$callbackWrapper;
        Lazy<Integer> lazy = BottomMenuHelper.o;
        bottomMenuHelper.getClass();
        int i2 = cxc.f3034a;
        if (i2 == R$string.base_trim_item) {
            bottomMenuHelper.F(baseFragment, str, trackCallerEntry);
            return;
        }
        int i3 = R$string.base_convert_photo_to_pdf_photopage;
        WeakReference<nrj> weakReference = bottomMenuHelper.b;
        if (i2 == i3) {
            rkb.b("32", trackCallerEntry.getTrackAlbumPageInfo(), ((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).intValue(), null, 48);
            if (weakReference != null && (nrj4 = weakReference.get()) != null) {
                nrj4.submitSelection(new fa2(bottomMenuHelper, baseFragment, trackCallerEntry));
            }
        } else if (i2 == R$string.base_move_to_gallery) {
            if (fue != null) {
                rkb.b("3", trackCallerEntry.getTrackAlbumPageInfo(), ((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).intValue(), null, 48);
                bottomMenuHelper.o(baseFragment, fue, trackCallerEntry, false, lifecycleCallbackWrapper);
                unit5 = Unit.INSTANCE;
            } else {
                unit5 = null;
            }
            if (unit5 == null) {
                kg8.l("BottomMenuHelper", 3, "doMoreMenu, action_append_to path = null", null);
            }
        } else if (i2 == R$string.base_safe_encryption_nemu) {
            Context context = baseFragment.getContext();
            Lifecycle lifecycle = baseFragment.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            BottomMenuHelper.C(bottomMenuHelper, context, lifecycle, null, trackCallerEntry, lifecycleCallbackWrapper, 4);
            rkb.b("2", trackCallerEntry.getTrackAlbumPageInfo(), ((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).intValue(), null, 48);
        } else if (i2 == R$string.base_copy_to) {
            if (fue != null) {
                rkb.b("30", trackCallerEntry.getTrackAlbumPageInfo(), ((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).intValue(), null, 48);
                bottomMenuHelper.j = new gxc.a();
                if (lifecycleCallbackWrapper != null) {
                    lifecycleCallbackWrapper.b(null, 1);
                }
                if (weakReference == null || (nrj3 = weakReference.get()) == null) {
                    unit4 = null;
                } else {
                    nrj3.submitSelection(new e(bottomMenuHelper, baseFragment, fue, trackCallerEntry, lifecycleCallbackWrapper));
                    unit4 = Unit.INSTANCE;
                }
                if (unit4 == null) {
                    kg8.l("BottomMenuHelper", 3, "doCopyToAction, album path = null", null);
                }
                unit3 = Unit.INSTANCE;
            } else {
                unit3 = null;
            }
            if (unit3 == null) {
                kg8.l("BottomMenuHelper", 3, "doMoreMenu, action_copy_to path = null", null);
            }
        } else if (i2 == R$string.base_export_video) {
            if (fue != null) {
                rkb.b("33", trackCallerEntry.getTrackAlbumPageInfo(), ((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).intValue(), null, 48);
                if (((Number) triple.getThird()).intValue() > 50) {
                    WeakReference<BaseActivity> weakReference2 = bottomMenuHelper.f13559a;
                    kim.h((weakReference2 == null || (baseActivity = weakReference2.get()) == null || (resources = baseActivity.getResources()) == null) ? null : resources.getQuantityString(R$plurals.base_single_saved_video_max_limit_toast, 50, 50));
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    bottomMenuHelper.j = new gxc.a();
                    if (lifecycleCallbackWrapper != null) {
                        lifecycleCallbackWrapper.b(null, 1);
                    }
                    if (weakReference == null || (nrj2 = weakReference.get()) == null) {
                        unit2 = null;
                    } else {
                        nrj2.submitSelection(new f(baseFragment, fue, trackCallerEntry, bottomMenuHelper, lifecycleCallbackWrapper));
                        unit2 = Unit.INSTANCE;
                    }
                    if (unit2 == null) {
                        kg8.l("BottomMenuHelper", 3, "doExportToVideoAction, album path = null", null);
                    }
                    unit = Unit.INSTANCE;
                } else {
                    return;
                }
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.l("BottomMenuHelper", 3, "doMoreMenu, action_export_to_video path = null", null);
            }
        } else if (i2 == R$string.gif_synthesis_item_gif_composition) {
            if (!(weakReference == null || (nrj = weakReference.get()) == null)) {
                nrj.submitSelection(new ba2(bottomMenuHelper, baseFragment, str, trackCallerEntry));
            }
            rkb.b("29", baseFragment.d2(), ((Number) triple.getFirst()).intValue(), ((Number) triple.getSecond()).intValue(), null, 48);
        }
    }
}
