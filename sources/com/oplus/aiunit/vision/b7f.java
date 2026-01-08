package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBottomMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class b7f extends Lambda implements Function1<Integer, ColorStateList> {
    final /* synthetic */ y6f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b7f(y6f y6f) {
        super(1);
        this.this$0 = y6f;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ ColorStateList invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final ColorStateList invoke(int i) {
        Context P = this.this$0.f12427a.P();
        if (P != null) {
            return P.getColorStateList(i);
        }
        return null;
    }
}
