package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuSetContactActionRule.kt */
/* loaded from: classes8.dex */
public final class aeg extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ PhotoItemViewData $viewData;
    final /* synthetic */ beg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aeg(beg beg, PhotoItemViewData photoItemViewData, Function0<Unit> function0) {
        super(0);
        this.this$0 = beg;
        this.$viewData = photoItemViewData;
        this.$onDone = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        beg beg = this.this$0;
        PhotoItemViewData photoItemViewData = this.$viewData;
        Function0<Unit> function0 = this.$onDone;
        beg.getClass();
        a1k a1k = new a1k();
        BaseActivity baseActivity = beg.k;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        a1k.e = baseActivity;
        fue b = fue.b(photoItemViewData.c);
        Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
        Intrinsics.checkNotNullParameter(b, "path");
        a1k.d = b;
        a1k.f8198a = beg.h();
        jxc.e(15, a1k.a(), null, null);
        function0.invoke();
    }
}
