package com.oplus.aiunit.vision;

import com.oplus.gallery.cshot_page.ui.section.cshotpagersection.CShotPagerSection;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotPagerSection.kt */
/* loaded from: classes8.dex */
public final class vq2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ CShotPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vq2(CShotPagerSection cShotPagerSection) {
        super(1);
        this.this$0 = cShotPagerSection;
    }

    public static final void invoke$lambda$1$lambda$0(PhotoPager photoPager, Integer num) {
        Intrinsics.checkNotNullParameter(photoPager, "$photoPager");
        Intrinsics.checkNotNull(num);
        photoPager.o(num.intValue(), true);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        PhotoPager photoPager = this.this$0.e;
        if (photoPager != null) {
            int currentSelection = photoPager.getCurrentSelection();
            if (num == null || currentSelection != num.intValue()) {
                photoPager.post(new aqi(1, photoPager, num));
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
