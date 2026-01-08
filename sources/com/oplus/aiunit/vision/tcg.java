package com.oplus.aiunit.vision;

import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuRenameFileActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuRenameFileActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuRenameFileActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuRenameFileActionRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
/* loaded from: classes8.dex */
public final class tcg extends j3g {
    public final BaseActivity k;
    public nxc l;
    public Function0<Unit> m;
    public final Object n = new Object();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tcg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity) {
        super("PhotoMenuRenameFileActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        fue fue;
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        j3g.p(this, "28", null, null, 6);
        qwb z = vlc.z(qlc);
        if (z != null) {
            fue = z.b;
        } else {
            fue = null;
        }
        if (fue == null) {
            kg8.o("PhotoMenuRenameFileActionRule", "[execute] path is null", null);
            return;
        }
        synchronized (this.n) {
            this.m = function0;
            Unit unit = Unit.INSTANCE;
        }
        vqi vqi = new vqi();
        BaseActivity baseActivity = this.k;
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        vqi.d = baseActivity;
        Intrinsics.checkNotNullParameter(fue, "currentPath");
        vqi.e = fue;
        vqi.f = Boolean.valueOf(this.k.k().h.f14056a.booleanValue());
        vqi.f8198a = h();
        this.l = jxc.f(34, vqi.a(), new scg(this), 8);
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final boolean j() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void l() {
        super.l();
        nxc nxc = this.l;
        if (nxc != null) {
            nxc.a();
        }
        Function0<Unit> function0 = this.m;
        if (function0 != null) {
            function0.invoke();
        }
        this.m = null;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void m(jj5 jj5) {
        Intrinsics.checkNotNullParameter(jj5, "diffedFocusViewData");
        synchronized (this.n) {
            if (jj5.a()) {
                nxc nxc = this.l;
                if (nxc != null) {
                    nxc.a();
                }
                Function0<Unit> function0 = this.m;
                if (function0 != null) {
                    function0.invoke();
                }
                this.m = null;
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
