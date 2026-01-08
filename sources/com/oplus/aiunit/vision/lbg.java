package com.oplus.aiunit.vision;

import android.net.Uri;
import androidx.annotation.IdRes;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSMenuAction;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSSaveResultCode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PhotoMenuLnSActionRule.kt */
/* loaded from: classes8.dex */
public final class lbg extends j3g {
    public final BaseFragment k;
    public final BaseActivity l;

    /* compiled from: PhotoMenuLnSActionRule.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6699a;

        static {
            int[] iArr = new int[LnSMenuAction.values().length];
            try {
                iArr[LnSMenuAction.SAVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LnSMenuAction.SHARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LnSMenuAction.COPY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f6699a = iArr;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lbg(@IdRes int i, PhotoViewModel photoViewModel, BaseFragment baseFragment, BaseActivity baseActivity, csf csf, int[] iArr) {
        super("PhotoMenuLnSActionRule", i, photoViewModel, iArr, csf);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseFragment, "fragment");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseFragment;
        this.l = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        PhotoViewModel photoViewModel = this.c;
        mrb value = photoViewModel.K().u.getValue();
        if (value == null) {
            function0.invoke();
            kg8.K("PhotoMenuLnSActionRule", "[execute] lnsMenuState is null, can't response for menu action", null);
            return;
        }
        Uri uri = value.b;
        if (uri == null) {
            kg8.u("PhotoMenuLnSActionRule", null, sbg.INSTANCE, 2);
            r();
            function0.invoke();
            return;
        }
        int i = a.f6699a[value.f7298a.ordinal()];
        if (i == 1) {
            String packageName = this.l.getPackageName();
            if (packageName == null) {
                kg8.u("PhotoMenuLnSActionRule", null, qbg.INSTANCE, 2);
                r();
                function0.invoke();
                return;
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(photoViewModel), tfj.i(Dispatchers.INSTANCE), null, new pbg(this, packageName, uri, function0, null), 2, null);
        } else if (i == 2) {
            Job unused2 = BuildersKt__Builders_commonKt.launch$default(this.c, tfj.b(Dispatchers.INSTANCE), null, new rbg(this, uri, function0, null), 2, null);
        } else if (i != 3) {
            function0.invoke();
        } else {
            Job unused3 = BuildersKt__Builders_commonKt.launch$default(this.c, tfj.b(Dispatchers.INSTANCE), null, new obg(this, uri, function0, null), 2, null);
        }
    }

    public final void r() {
        MutableLiveData<mrb> mutableLiveData = this.c.K().u;
        mrb value = mutableLiveData.getValue();
        if (value != null) {
            bd2.f(mutableLiveData, new mrb(value.f7298a, null, LnSSaveResultCode.PARAMS_ERROR));
        }
    }
}
