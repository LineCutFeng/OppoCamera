package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.HorizontalScrollView;

/* loaded from: classes11.dex */
public class CustomHorizontalScrollView extends HorizontalScrollView {

    /* renamed from: a  reason: collision with root package name */
    public a f15873a;

    /* loaded from: classes11.dex */
    public interface a {
        void o(int i, Object obj);
    }

    public CustomHorizontalScrollView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a aVar = this.f15873a;
        if (aVar != null) {
            aVar.o(i, this);
        }
    }

    public void setOnCustomScrollViewListener(a aVar) {
        this.f15873a = aVar;
    }

    public CustomHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
