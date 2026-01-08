package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.R$id;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ISidePaneAnimation.kt */
/* loaded from: classes8.dex */
public final class nlk extends Lambda implements Function1<View, Unit> {
    public static final nlk INSTANCE = new nlk();

    public nlk() {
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
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.setTag(R$id.base_clip_to_padding, Boolean.valueOf(viewGroup.getClipToPadding()));
            viewGroup.setClipToPadding(false);
        }
        if (view != null) {
            int i = R$id.base_view_width;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            view.setTag(i, Integer.valueOf(layoutParams != null ? layoutParams.width : view.getWidth()));
        }
    }
}
