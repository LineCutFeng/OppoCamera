package com.oplus.aiunit.vision;

import androidx.core.os.BundleKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import java.lang.ref.WeakReference;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSetWallpaperActionRule.kt */
/* loaded from: classes8.dex */
public final class geg extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ PhotoItemViewData $viewData;
    final /* synthetic */ heg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public geg(heg heg, PhotoItemViewData photoItemViewData, Function0<Unit> function0) {
        super(0);
        this.this$0 = heg;
        this.$viewData = photoItemViewData;
        this.$onDone = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        heg heg = this.this$0;
        PhotoItemViewData photoItemViewData = this.$viewData;
        Function0<Unit> function0 = this.$onDone;
        heg.getClass();
        if (photoItemViewData.i == 3) {
            function0.invoke();
            PhotoMenuControlViewModel.v(heg.c.L(), R$id.action_edit, false, BundleKt.bundleOf(TuplesKt.to("isVideoWallPaperCut", Boolean.TRUE)), 2);
            return;
        }
        p1k p1k = new p1k();
        BaseActivity baseActivity = heg.k;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        p1k.d = new WeakReference<>(baseActivity);
        fue b = fue.b(photoItemViewData.c);
        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
        Intrinsics.checkNotNullParameter(b, "imgPath");
        p1k.e = b;
        p1k.f8198a = heg.h();
        jxc.e(16, p1k.a(), new eeg(function0), null);
    }
}
