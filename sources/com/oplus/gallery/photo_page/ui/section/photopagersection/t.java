package com.oplus.gallery.photo_page.ui.section.photopagersection;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.bzg;
import com.oplus.aiunit.vision.cdf;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.etk;
import com.oplus.aiunit.vision.fdf;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.tjf;
import com.oplus.aiunit.vision.tv5;
import com.oplus.aiunit.vision.v2h;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zu5;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photopager.PhotoPager;
import com.oplus.gallery.photopager.d;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class t extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t(PhotoPagerSection photoPagerSection) {
        super(1);
        this.this$0 = photoPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        boolean z;
        ViewParent parent;
        PhotoItemViewData a2;
        PhotoPagerSection photoPagerSection = this.this$0;
        PathInterpolator pathInterpolator = PhotoPagerSection.X;
        if (photoPagerSection.Z()) {
            fdf fdf = (fdf) PhotoPagerSection.a0(this.this$0).X().a(fdf.class);
            PhotoPager photoPager = this.this$0.d;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            fdf.getClass();
            Intrinsics.checkNotNullParameter(photoPager, "view");
            MutableLiveData<Boolean> mutableLiveData = fdf.f;
            Boolean value = mutableLiveData.getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                kg8.e("PhotoCommonViewModel", "[notifyStartDragAndDrop] repeat to drag, is dragging now!", null);
                return;
            }
            PhotoViewModel photoViewModel = fdf.c;
            v2h i2 = e7j.i(photoViewModel.H());
            if (i2 == null || (a2 = i2.a(i)) == null) {
                kg8.o("PhotoCommonViewModel", "[notifyStartDragAndDrop] ignore, can't get dragging viewData", null);
                return;
            }
            kg8.i("PhotoCommonViewModel", new cdf(a2), 2);
            mutableLiveData.setValue(bool);
            tjf.t(photoViewModel.E(), a2, new etk.b(3), null, new tv5(a2, photoPager) { // from class: com.oplus.aiunit.vision.ucf
                public final /* synthetic */ PhotoItemViewData b;
                public final /* synthetic */ View c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.vision.tv5
                public final void a(Drawable drawable) {
                    Unit unit;
                    View view = this.c;
                    fdf fdf2 = fdf.this;
                    Intrinsics.checkNotNullParameter(fdf2, "this$0");
                    PhotoItemViewData photoItemViewData = this.b;
                    Intrinsics.checkNotNullParameter(photoItemViewData, "$draggingViewData");
                    Intrinsics.checkNotNullParameter(view, "$view");
                    if (drawable == null) {
                        fdf2.f.setValue(Boolean.FALSE);
                        kg8.o("PhotoCommonViewModel", "[notifyStartDragAndDrop] drawable is null, draggingViewData: " + photoItemViewData, null);
                        return;
                    }
                    VibratorUtils.d(fdf2.c.getContext(), VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
                    v8a v8a = (v8a) fdf2.e.getValue();
                    if (v8a != null) {
                        v8a.y3(view, zu5.c(fdf2.c.getContext()), new kue(CollectionsKt.listOf(fue.b(photoItemViewData.c)), new ddf(drawable)), u8a.INSTANCE, new edf(view, fdf2));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.o("PhotoCommonViewModel", "[notifyStartDragAndDrop] fail to get Ability.", null);
                    }
                }
            }, 28);
            return;
        }
        if (!this.this$0.l0()) {
            bzg bzg = (bzg) ((PhotoViewModel) this.this$0.f13946a.B0()).S().h0.getValue();
            if (!bzg.b) {
                z = false;
            } else {
                if (!e01.n().c()) {
                    kim.g(R$string.main_multi_screen_service_initializing);
                } else {
                    Set<fue> invoke = bzg.f2598a.invoke();
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    if (!zu5.a(invoke.size(), context)) {
                        kg8.o("PhotoSynergyTouchInterceptor", "onLongPress, Exceeded the limit of number of shares!", null);
                    } else if (!invoke.isEmpty()) {
                        e01.n().a(invoke);
                    }
                }
                z = true;
            }
            if (z) {
                d e0 = this.this$0.e0(i);
                if (e0 != null && e0.c != null && (parent = e0.f().getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            }
        }
        Iterator it = this.this$0.o.iterator();
        while (it.hasNext()) {
            ((Boolean) ((Function1) it.next()).invoke(Integer.valueOf(i))).booleanValue();
        }
    }
}
