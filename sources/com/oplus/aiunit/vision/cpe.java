package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.editingvvm.pagecontainer.PageContainerSection;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* compiled from: PageContainerSection.kt */
/* loaded from: classes10.dex */
public final class cpe extends Lambda implements Function4<Integer, Integer, Integer, Integer, Unit> {
    final /* synthetic */ PageContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cpe(PageContainerSection pageContainerSection) {
        super(4);
        this.this$0 = pageContainerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
        invoke(num.intValue(), num2.intValue(), num3.intValue(), num4.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, int i3, int i4) {
        View view = this.this$0.v;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            PageContainerSection pageContainerSection = this.this$0;
            marginLayoutParams.setMargins(i, i2, i3, i4);
            View view2 = pageContainerSection.v;
            if (view2 != null) {
                view2.setLayoutParams(marginLayoutParams);
            }
        }
    }
}
