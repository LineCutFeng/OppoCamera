package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes5.dex */
public class FullScreenCarouselStrategy extends CarouselStrategy {
    @Override // com.google.android.material.carousel.CarouselStrategy
    @NonNull
    public KeylineState onFirstChildMeasuredWithMargins(@NonNull Carousel carousel, @NonNull View view) {
        float f;
        int i;
        int i2;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (carousel.isHorizontal()) {
            f = (float) carousel.getContainerWidth();
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            i = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        } else {
            f = (float) carousel.getContainerHeight();
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            i = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        float f2 = (float) (i2 + i);
        return CarouselStrategyHelper.createLeftAlignedKeylineState(view.getContext(), f2, f, new Arrangement(0, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, Math.min(f + f2, f), 1, f));
    }
}
