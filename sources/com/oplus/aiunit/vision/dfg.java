package com.oplus.aiunit.vision;

import android.widget.Toast;
import androidx.annotation.IdRes;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuToPdfActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuToPdfActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuToPdfActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuToPdfActionRule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
/* loaded from: classes8.dex */
public final class dfg extends j3g {
    public final BaseActivity k;
    public nxc l;
    public Function0<Unit> m;
    public final Object n = new Object();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dfg(@IdRes int i, PhotoViewModel photoViewModel, BaseActivity baseActivity) {
        super("PhotoMenuToPdfActionRule", i, photoViewModel, (int[]) null, 24);
        Intrinsics.checkNotNullParameter(photoViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        this.k = baseActivity;
    }

    @Override // com.oplus.aiunit.vision.j3g
    public final void b(qlc qlc, PhotoItemViewData photoItemViewData, Function0 function0) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(function0, "onDone");
        j3g.p(this, "35", null, null, 6);
        if (a(photoItemViewData, qlc)) {
            kg8.c("PhotoMenuToPdfActionRule", 3, zeg.INSTANCE);
            kim.g(R$string.base_loading_photo_tip);
            function0.invoke();
            return;
        }
        String w = qlc.w();
        if (vlc.x(qlc)) {
            BaseActivity baseActivity = this.k;
            Toast.makeText(baseActivity, baseActivity.getString(R$string.enter_error_has_video_tip), 0).show();
            kg8.l("PhotoMenuToPdfActionRule", 3, "[execute] Video cannot to pdf", null);
            function0.invoke();
        } else if (w == null) {
            kg8.l("PhotoMenuToPdfActionRule", 3, "[execute] path is null", null);
            function0.invoke();
        } else {
            synchronized (this.n) {
                this.m = function0;
                Unit unit = Unit.INSTANCE;
            }
            boolean e = bq4.e("get_super_text_v3_jump_ocr_scanner_supported", false, 6);
            kg8.c("PhotoMenuToPdfActionRule", 3, new afg(e));
            if (e) {
                x0h x0h = new x0h();
                BaseActivity baseActivity2 = this.k;
                Intrinsics.checkNotNullParameter(baseActivity2, "activity");
                x0h.d = baseActivity2;
                x0h.e = Boolean.TRUE;
                List<fue> listOf = CollectionsKt.listOf(qlc.b);
                Intrinsics.checkNotNullParameter(listOf, "mediaIds");
                x0h.g = listOf;
                x0h.f8198a = h();
                this.l = jxc.f(53, x0h.a(), new bfg(this), 8);
                return;
            }
            f1h f1h = new f1h();
            BaseActivity baseActivity3 = this.k;
            Intrinsics.checkNotNullParameter(baseActivity3, "context");
            f1h.d = baseActivity3;
            List<String> listOf2 = CollectionsKt.listOf(qlc.w());
            Intrinsics.checkNotNullParameter(listOf2, "currentFileList");
            f1h.e = listOf2;
            List<fue> listOf3 = CollectionsKt.listOf(qlc.b);
            Intrinsics.checkNotNullParameter(listOf3, "pathList");
            f1h.f = listOf3;
            f1h.f8198a = h();
            this.l = jxc.f(49, f1h.a(), new cfg(this), 8);
        }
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
