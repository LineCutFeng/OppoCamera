package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.standard_lib.ui.bottomnavigation.BottomNavigationView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBottomMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class l7f extends Lambda implements Function1<Integer, View> {
    final /* synthetic */ y6f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l7f(y6f y6f) {
        super(1);
        this.this$0 = y6f;
    }

    public final View invoke(int i) {
        BottomNavigationView bottomNavigationView = this.this$0.f;
        if (bottomNavigationView != null) {
            return bottomNavigationView.findViewById(i);
        }
        return null;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ View invoke(Integer num) {
        return invoke(num.intValue());
    }
}
