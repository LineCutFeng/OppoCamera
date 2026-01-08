package com.oplus.gallery.photopagerindicator;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearSmoothScroller;
import com.oplus.aiunit.vision.n85;
import com.oplus.aiunit.vision.ygj;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerIndicator.kt */
/* loaded from: classes10.dex */
public final class PhotoPagerIndicator$scrollEventListener$1 implements ygj {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PhotoPagerIndicator f15235a;
    public final /* synthetic */ Context b;

    /* compiled from: PhotoPagerIndicator.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $pagerScrollState;
        final /* synthetic */ int $pagerSelection;
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, int i3) {
            super(0);
            this.$position = i;
            this.$pagerSelection = i2;
            this.$pagerScrollState = i3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPagerSelected] indicator=" + this.$position + ", pagerSelection=" + this.$pagerSelection + ", pagerScrollState=" + this.$pagerScrollState;
        }
    }

    public PhotoPagerIndicator$scrollEventListener$1(Context context, PhotoPagerIndicator photoPagerIndicator) {
        this.f15235a = photoPagerIndicator;
        this.b = context;
    }

    @Override // com.oplus.aiunit.vision.ygj
    public final void a(int i) {
        PhotoPager photoPager;
        PhotoPagerIndicator photoPagerIndicator = this.f15235a;
        PhotoPager photoPager2 = photoPagerIndicator.d;
        if (photoPager2 != null) {
            int scrollState = photoPager2.getScrollState();
            PhotoPager photoPager3 = photoPagerIndicator.d;
            if (photoPager3 != null) {
                int currentSelection = photoPager3.getCurrentSelection();
                n85.b("PhotoPagerIndicator", new a(i, currentSelection, scrollState));
                if (currentSelection != i && scrollState == 0 && (photoPager = photoPagerIndicator.d) != null) {
                    photoPager.o(i, false);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ygj
    public final boolean b(int i) {
        PhotoPagerIndicator photoPagerIndicator = this.f15235a;
        if (i == photoPagerIndicator.getCurrentItem()) {
            return false;
        }
        photoPagerIndicator.i = i;
        n85.a("PhotoPagerIndicator", "[onCurrentItemChanged] currentItem: " + i);
        return true;
    }

    @Override // com.oplus.aiunit.vision.ygj
    public final void c(int i) {
        Context context = this.b;
        PhotoPagerIndicator photoPagerIndicator = this.f15235a;
        PhotoPagerIndicator$scrollEventListener$1$onIndicatorSmoothScroll$scroller$1 photoPagerIndicator$scrollEventListener$1$onIndicatorSmoothScroll$scroller$1 = new LinearSmoothScroller(context, photoPagerIndicator) { // from class: com.oplus.gallery.photopagerindicator.PhotoPagerIndicator$scrollEventListener$1$onIndicatorSmoothScroll$scroller$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ PhotoPagerIndicator f15236a;

            {
                this.f15236a = r2;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                return this.f15236a.getExtraFriction() * super.calculateSpeedPerPixel(displayMetrics);
            }
        };
        photoPagerIndicator$scrollEventListener$1$onIndicatorSmoothScroll$scroller$1.setTargetPosition(i);
        photoPagerIndicator.f15230a.startSmoothScroll(photoPagerIndicator$scrollEventListener$1$onIndicatorSmoothScroll$scroller$1);
        n85.a("PhotoPagerIndicator", "[onIndicatorSmoothScroll] position: " + i);
    }

    @Override // com.oplus.aiunit.vision.ygj
    public final void d(float f, int i) {
        PhotoPagerIndicator photoPagerIndicator = this.f15235a;
        int itemSpacing = (int) (((float) (photoPagerIndicator.getItemSpacing() + photoPagerIndicator.getItemWidth())) * f);
        photoPagerIndicator.f15230a.scrollToPositionWithOffset(photoPagerIndicator.getCurrentItem(), -itemSpacing);
        n85.a("PhotoPagerIndicator", "[onIndicatorScrolled] (scrollToPositionWithOffset) position: " + i + ", offset: " + itemSpacing);
    }

    public final void e(PhotoPagerIndicator$ScrollHelper$indicatorScrollListener$1 photoPagerIndicator$ScrollHelper$indicatorScrollListener$1) {
        Intrinsics.checkNotNullParameter(photoPagerIndicator$ScrollHelper$indicatorScrollListener$1, "listener");
        this.f15235a.c.addOnScrollListener(photoPagerIndicator$ScrollHelper$indicatorScrollListener$1);
    }
}
