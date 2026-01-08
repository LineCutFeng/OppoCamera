package com.oplus.aiunit.vision;

import android.widget.ImageView;
import com.oplus.gallery.cshot_page.ui.section.cshotindicatorsection.CShotIndicatorSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotIndicatorSection.kt */
/* loaded from: classes8.dex */
public final class ro2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ CShotIndicatorSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ro2(CShotIndicatorSection cShotIndicatorSection) {
        super(1);
        this.this$0 = cShotIndicatorSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num);
        return Unit.INSTANCE;
    }

    public final void invoke(Integer num) {
        ImageView imageView = this.this$0.e;
        if (imageView != null) {
            Intrinsics.checkNotNull(num);
            imageView.setSelected(num.intValue() > 0);
        }
    }
}
