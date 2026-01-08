package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuOpenInSystemPlayerActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuOpenInSystemPlayerActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuOpenInSystemPlayerActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuOpenInSystemPlayerActionRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
/* loaded from: classes8.dex */
public final class ccg extends j3g {
    public final BaseActivity k;
    public Function0<Unit> l;
    public final Object m = new Object();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ccg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity) {
        super("PhotoMenuOpenInSystemPlayerActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        long j;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        j3g.p(this, "38", null, null, 6);
        synchronized (this.m) {
            this.l = function0;
            Unit unit = Unit.INSTANCE;
        }
        if (!t0d.g(qlc.F)) {
            kg8.G(3, "PhotoMenuOpenInSystemPlayerActionRule", "disableDolbyIfNeed. codecType: " + qlc.F);
        } else {
            this.c.C().i.postValue(Boolean.TRUE);
        }
        qch value = this.c.U().h.getValue();
        if (value != null) {
            j = (long) (((double) value.i) * value.j);
        } else {
            j = 0;
        }
        bde bde = new bde();
        BaseActivity baseActivity = this.k;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        bde.d = new WeakReference<>(baseActivity);
        bde.f = vlc.f(qlc);
        bde.e = j;
        bde.f8198a = h();
        jxc.f(52, bde.a(), new bcg(this), 8);
    }
}
