package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.ColorStateList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoTopMenuDecoration.kt */
/* loaded from: classes9.dex */
public final class p1h extends Lambda implements Function1<Integer, ColorStateList> {
    final /* synthetic */ m1h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p1h(m1h m1h) {
        super(1);
        this.this$0 = m1h;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ ColorStateList invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final ColorStateList invoke(int i) {
        Context P = this.this$0.f7006a.P();
        if (P != null) {
            return P.getColorStateList(i);
        }
        return null;
    }
}
