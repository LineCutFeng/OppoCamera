package com.oplus.aiunit.vision;

import com.oplus.gallery.cshot_page.ui.section.cshotindicatorsection.CShotIndicatorSection;
import com.oplus.gallery.photopagerindicator.PhotoPagerIndicator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotIndicatorSection.kt */
/* loaded from: classes8.dex */
public final class qo2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ CShotIndicatorSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qo2(CShotIndicatorSection cShotIndicatorSection) {
        super(1);
        this.this$0 = cShotIndicatorSection;
    }

    public static final void invoke$lambda$0(CShotIndicatorSection cShotIndicatorSection, Integer num) {
        int i;
        Intrinsics.checkNotNullParameter(cShotIndicatorSection, "this$0");
        wp2 Y = cShotIndicatorSection.D().Y();
        Intrinsics.checkNotNull(num);
        if (num.intValue() < 0) {
            i = 0;
        } else {
            i = num.intValue();
        }
        Y.f.f = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        CShotIndicatorSection cShotIndicatorSection = this.this$0;
        PhotoPagerIndicator photoPagerIndicator = cShotIndicatorSection.d;
        if (photoPagerIndicator != null) {
            photoPagerIndicator.postDelayed(new k8d(1, cShotIndicatorSection, num), 300);
        }
    }
}
