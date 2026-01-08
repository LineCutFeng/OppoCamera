package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import android.view.View;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbLineLayoutManager.kt */
/* loaded from: classes9.dex */
public final class b0 extends Lambda implements Function1<Integer, Integer> {
    final /* synthetic */ ThumbLineLayoutManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b0(ThumbLineLayoutManager thumbLineLayoutManager) {
        super(1);
        this.this$0 = thumbLineLayoutManager;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
        return invoke(num.intValue());
    }

    public final Integer invoke(int i) {
        int childCount = this.this$0.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.this$0.getChildAt(i2);
            if (childAt != null) {
                ThumbLineLayoutManager thumbLineLayoutManager = this.this$0;
                if (thumbLineLayoutManager.k.e != 1 || i >= thumbLineLayoutManager.getPosition(childAt)) {
                    ThumbLineLayoutManager thumbLineLayoutManager2 = this.this$0;
                    if (thumbLineLayoutManager2.k.e == -1 && i > thumbLineLayoutManager2.getPosition(childAt)) {
                    }
                }
                return Integer.valueOf(i2);
            }
        }
        return Integer.MAX_VALUE;
    }
}
