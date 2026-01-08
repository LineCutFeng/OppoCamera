package com.oplus.aiunit.vision;

import android.view.View;
import androidx.annotation.VisibleForTesting;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photopagerindicator.PhotoPagerIndicator;
import com.oplus.gallery.slidingshow_page.R$id;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SlidingShowIndicatorSection.kt */
@VisibleForTesting
@ExperimentalUnsignedTypes
/* loaded from: classes10.dex */
public final class stk extends puk {
    public final String c = "SlidingShowIndicatorSection";
    public PhotoPagerIndicator d;

    @Override // com.oplus.aiunit.vision.puk
    public final String b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.puk
    public final void c(View view) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        View findViewById = view.findViewById(R$id.photo_indicator);
        PhotoPagerIndicator photoPagerIndicator = (PhotoPagerIndicator) findViewById;
        ptk ptk = new ptk(a().C3());
        rtk rtk = new rtk(this);
        Intrinsics.checkNotNullParameter(rtk, "<set-?>");
        ptk.c = rtk;
        photoPagerIndicator.setAdapter(ptk);
        View childAt = photoPagerIndicator.getChildAt(0);
        if (childAt instanceof RecyclerView) {
            recyclerView = (RecyclerView) childAt;
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        photoPagerIndicator.setExtraFriction(2.0f);
        photoPagerIndicator.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.qtk
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9;
                int i10;
                stk stk = stk.this;
                Intrinsics.checkNotNullParameter(stk, "this$0");
                if (i != i5 || i3 != i7) {
                    kg8.e("SlidingShowIndicatorSection", "onIndicatorLayoutChanged", null);
                    PhotoPagerIndicator photoPagerIndicator2 = stk.d;
                    if (photoPagerIndicator2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("indicator");
                        photoPagerIndicator2 = null;
                    }
                    int itemWidth = photoPagerIndicator2.getItemWidth();
                    PhotoPagerIndicator photoPagerIndicator3 = stk.d;
                    if (photoPagerIndicator3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("indicator");
                        photoPagerIndicator3 = null;
                    }
                    int itemSpacing = photoPagerIndicator3.getItemSpacing() + itemWidth;
                    PhotoPagerIndicator photoPagerIndicator4 = stk.d;
                    if (photoPagerIndicator4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("indicator");
                        photoPagerIndicator4 = null;
                    }
                    int measuredWidth = photoPagerIndicator4.getMeasuredWidth();
                    if (itemSpacing > 0) {
                        i9 = (int) Math.ceil(((double) measuredWidth) / ((double) itemSpacing));
                    } else {
                        i9 = 0;
                    }
                    vtk vtk = stk.a().C3().e;
                    int i11 = vtk.f11414a;
                    if (i11 != i9) {
                        if (i11 != i9) {
                            vtk.f11414a = i9;
                            if (i9 <= 20) {
                                i10 = (i9 << 1) + i9;
                            } else {
                                i10 = i9 + 40;
                            }
                            vtk.b = i10;
                        }
                        sum.a("[updateVisibleItemCount] count: ", i9, "SlidingShowViewModel", null);
                    }
                    sum.a("[updateVisibleItemCount] count: ", i9, "SlidingShowIndicatorSection", null);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(findViewById, "apply(...)");
        this.d = photoPagerIndicator;
    }
}
