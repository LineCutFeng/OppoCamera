package com.oplus.gallery.videoeditorpage.widget.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;

/* loaded from: classes11.dex */
public abstract class IntercepableBaseView extends View {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15909a = false;

    public IntercepableBaseView(Context context) {
        super(context);
    }

    public void setClickDoNothing(boolean z) {
        this.f15909a = z;
    }

    public IntercepableBaseView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public IntercepableBaseView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
