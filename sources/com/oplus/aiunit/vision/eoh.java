package com.oplus.aiunit.vision;

import com.oplus.gallery.photopager.viewpager.widget.ViewPager;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationContentView.kt */
/* loaded from: classes8.dex */
public final class eoh extends Lambda implements Function1<Pair<? extends Integer, ? extends Integer>, Unit> {
    final /* synthetic */ ynh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eoh(ynh ynh) {
        super(1);
        this.this$0 = ynh;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Pair<? extends Integer, ? extends Integer> pair) {
        invoke((Pair<Integer, Integer>) pair);
        return Unit.INSTANCE;
    }

    public final void invoke(Pair<Integer, Integer> pair) {
        int intValue = pair.getSecond().intValue();
        ViewPager viewPager = this.this$0.h;
        if (viewPager != null) {
            viewPager.scrollTo(intValue, 0);
        }
    }
}
