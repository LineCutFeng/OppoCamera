package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoMenuRemoveFromLabelActionRule.kt */
/* loaded from: classes8.dex */
public final class ncg extends j3g {
    public final BottomMenuHelper k;
    public tm1<? extends Object> l;
    public final Object m = new Object();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ncg(@IdRes int i, PhotoViewModel photoViewModel, BottomMenuHelper bottomMenuHelper) {
        super("PhotoMenuRemoveFromLabelActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(bottomMenuHelper, "bottomMenuHelper");
        this.k = bottomMenuHelper;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Integer num;
        String str;
        boolean z;
        BaseActivity baseActivity;
        BaseActivity baseActivity2;
        Resources resources;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        tm1<? extends Object> tm1 = null;
        j3g.p(this, "26", null, null, 6);
        PhotoViewModel photoViewModel = this.c;
        PhotoInputArgumentsViewModel.DataSource value = photoViewModel.J().f.getValue();
        if (value == null || (str3 = value.b) == null) {
            num = null;
        } else {
            String e = jyl.e(str3);
            Intrinsics.checkNotNullExpressionValue(e, "getPathSuffix(...)");
            num = Integer.valueOf(Integer.parseInt(e));
        }
        PhotoInputArgumentsViewModel.h value2 = photoViewModel.J().h.getValue();
        if (value2 != null) {
            str = value2.f;
        } else {
            str = null;
        }
        if (!(num == null || num.intValue() == -1)) {
            boolean z2 = false;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                fue b = fue.b(photoItemViewData.c);
                Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                if (photoItemViewData.i == 1) {
                    z2 = true;
                }
                int intValue = num.intValue();
                TrackCallerEntry h = h();
                mcg mcg = new mcg(this, function0);
                BottomMenuHelper bottomMenuHelper = this.k;
                bottomMenuHelper.getClass();
                Intrinsics.checkNotNullParameter(b, "itemPath");
                Intrinsics.checkNotNullParameter(str, "labelName");
                Intrinsics.checkNotNullParameter(h, "trackCallerEntry");
                Intrinsics.checkNotNullParameter(mcg, "onCompleted");
                WeakReference<BaseActivity> weakReference = bottomMenuHelper.f13559a;
                if (!(weakReference == null || (baseActivity2 = weakReference.get()) == null || (resources = baseActivity2.getResources()) == null)) {
                    String string = resources.getString(R$string.base_side_pane_remove);
                    if (z2) {
                        str2 = resources.getString(R$string.base_characters_album_remove_selection_this_photo);
                    } else {
                        str2 = resources.getString(R$string.base_characters_album_remove_selection_this_video);
                    }
                    Intrinsics.checkNotNull(string);
                    tm1<? extends Object> a0 = BottomMenuHelper.a0(bottomMenuHelper, string, null, str2, "action_not_this_label", new ga2(mcg, bottomMenuHelper, b, intValue, h), 10);
                    if (a0 != null) {
                        tm1 = a0;
                        this.l = tm1;
                        return;
                    }
                }
                mcg.invoke((mcg) "result_failed", (String) null);
                StringBuilder sb = new StringBuilder("doRemoveFromLabelAction: Activity get is ");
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
        }
        kg8.K("PhotoMenuRemoveFromLabelActionRule", "[execute] labelId or labelName is invalid.", null);
        function0.invoke();
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void m(jj5 jj5) {
        tm1<? extends Object> tm1;
        Intrinsics.checkNotNullParameter(jj5, "diffedFocusViewData");
        synchronized (this.m) {
            if (jj5.a() && (tm1 = this.l) != null) {
                tm1.a();
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
