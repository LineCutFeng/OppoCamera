package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPagerIndicator.kt */
/* loaded from: classes10.dex */
public final class z0b extends RecyclerView {

    /* renamed from: a  reason: collision with root package name */
    public float f12788a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z0b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        float f = this.f12788a;
        float f2 = (float) 1;
        return super.fling((int) (((float) i) / (f + f2)), (int) (((float) i2) / (f + f2)));
    }
}
