package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: SlidingShowPhotoPagerViewModel.kt */
/* loaded from: classes10.dex */
public final /* synthetic */ class muk extends FunctionReferenceImpl implements Function1<Integer, Drawable> {
    public muk(Object obj) {
        super(1, obj, ouk.class, "requestDrawable", "requestDrawable(I)Landroid/graphics/drawable/Drawable;", 0);
    }

    public final Drawable invoke(int i) {
        return ((ouk) this.receiver).h(i);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Drawable invoke(Integer num) {
        return invoke(num.intValue());
    }
}
