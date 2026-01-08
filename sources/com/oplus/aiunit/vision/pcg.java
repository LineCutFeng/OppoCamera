package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuRemoveFromPersonActionRule.kt */
/* loaded from: classes8.dex */
public final class pcg extends j3g {
    public final BottomMenuHelper k;
    public tm1<? extends Object> l;
    public final Object m = new Object();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pcg(@IdRes int i, PhotoViewModel photoViewModel, BottomMenuHelper bottomMenuHelper) {
        super("PhotoMenuRemoveFromPersonActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bottomMenuHelper, "bottomMenuHelper");
        this.k = bottomMenuHelper;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        co7 co7;
        Long l;
        fue fue;
        fue fue2;
        boolean z;
        int i;
        BaseActivity baseActivity;
        BaseActivity baseActivity2;
        Resources resources;
        String str;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        tm1<? extends Object> tm1 = null;
        if (qlc instanceof co7) {
            co7 = (co7) qlc;
        } else {
            co7 = null;
        }
        if (co7 != null) {
            l = Long.valueOf(co7.q0);
        } else {
            l = null;
        }
        if (l != null) {
            co7 co72 = (co7) qlc;
            qwb l0 = co72.l0();
            if (l0 != null) {
                fue = l0.b;
            } else {
                fue = null;
            }
            if (fue != null) {
                kg8.e("PhotoMenuRemoveFromPersonActionRule", "[execute] id = " + photoItemViewData.c + ", personId = " + l, null);
                qwb l02 = co72.l0();
                if (l02 != null && (fue2 = l02.b) != null) {
                    if (photoItemViewData.i == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long longValue = l.longValue();
                    if (qlc instanceof h4f) {
                        i = 1;
                    } else if (qlc instanceof f2f) {
                        i = 2;
                    } else {
                        i = 0;
                    }
                    TrackCallerEntry h = h();
                    ocg ocg = new ocg(this, function0);
                    BottomMenuHelper bottomMenuHelper = this.k;
                    bottomMenuHelper.getClass();
                    Intrinsics.checkNotNullParameter(fue2, "itemPath");
                    Intrinsics.checkNotNullParameter(h, "trackCallerEntry");
                    Intrinsics.checkNotNullParameter(ocg, "onCompleted");
                    WeakReference<BaseActivity> weakReference = bottomMenuHelper.f13559a;
                    if (!(weakReference == null || (baseActivity2 = weakReference.get()) == null || (resources = baseActivity2.getResources()) == null)) {
                        if (z) {
                            str = resources.getString(R$string.base_characters_album_remove_selection_this_photo);
                        } else {
                            str = resources.getString(R$string.base_characters_album_remove_selection_this_video);
                        }
                        Intrinsics.checkNotNull(str);
                        String string = resources.getString(R$string.base_side_pane_remove);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        tm1<? extends Object> a0 = BottomMenuHelper.a0(bottomMenuHelper, string, null, str, "action_not_this_person", new aa2(ocg, bottomMenuHelper, fue2, longValue, h, i), 10);
                        if (a0 != null) {
                            tm1 = a0;
                            this.l = tm1;
                            return;
                        }
                    }
                    ocg.invoke((ocg) "result_failed", (String) null);
                    StringBuilder sb = new StringBuilder("doFreeSingleFaceAction: Activity get is ");
                    if (weakReference != null) {
                        baseActivity = weakReference.get();
                    } else {
                        baseActivity = null;
                    }
                    sb.append(baseActivity);
                    kg8.l("BottomMenuHelper", 3, sb.toString(), null);
                    this.l = tm1;
                    return;
                }
                return;
            }
        }
        kg8.o("PhotoMenuRemoveFromPersonActionRule", "[execute] personId is null || path is null", null);
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void m(jj5 jj5) {
        Intrinsics.checkNotNullParameter(jj5, "diffedFocusViewData");
        synchronized (this.m) {
            if (jj5.a()) {
                tm1<? extends Object> tm1 = this.l;
                if (tm1 != null) {
                    tm1.a();
                }
                this.l = null;
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
