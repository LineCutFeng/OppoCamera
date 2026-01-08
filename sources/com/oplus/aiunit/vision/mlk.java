package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.R$id;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ISidePaneAnimation.kt */
/* loaded from: classes8.dex */
public final class mlk extends Lambda implements Function1<View, Unit> {
    public static final mlk INSTANCE = new mlk();

    public mlk() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke(view);
        return Unit.INSTANCE;
    }

    public final void invoke(View view) {
        Integer num = null;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            Object tag = viewGroup.getTag(R$id.base_clip_to_padding);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            viewGroup.setClipToPadding(bool != null ? bool.booleanValue() : true);
        }
        ViewGroup.LayoutParams layoutParams = view != null ? view.getLayoutParams() : null;
        if (layoutParams != null) {
            Object tag2 = view != null ? view.getTag(R$id.base_view_width) : null;
            if (tag2 instanceof Integer) {
                num = (Integer) tag2;
            }
            if (num == null) {
                num = -1;
            }
            layoutParams.width = num.intValue();
        }
    }
}
