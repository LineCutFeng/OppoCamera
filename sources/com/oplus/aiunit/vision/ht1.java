package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.gallery.business_lib.ui.fragment.BasePreferenceWithAppbarFragment;
import com.support.toolbar.R$dimen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BasePreferenceWithAppbarFragment.kt */
/* loaded from: classes8.dex */
public final class ht1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f5215a;
    public final /* synthetic */ BasePreferenceWithAppbarFragment b;

    /* compiled from: BasePreferenceWithAppbarFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $topPadding;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Integer num) {
            super(0);
            this.$topPadding = num;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "refreshRecycleViewTopPadding and set header height, topPadding =" + this.$topPadding;
        }
    }

    public ht1(RecyclerView recyclerView, BasePreferenceWithAppbarFragment basePreferenceWithAppbarFragment) {
        this.f5215a = recyclerView;
        this.b = basePreferenceWithAppbarFragment;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Integer num;
        RecyclerView recyclerView = this.f5215a;
        View childAt = recyclerView.getChildAt(0);
        if (childAt != null && (childAt instanceof FrameLayout)) {
            BasePreferenceWithAppbarFragment basePreferenceWithAppbarFragment = this.b;
            AppBarLayout appBarLayout = basePreferenceWithAppbarFragment.d;
            if (appBarLayout != null) {
                num = Integer.valueOf(appBarLayout.getMeasuredHeight() - basePreferenceWithAppbarFragment.getResources().getDimensionPixelSize(R$dimen.toolbar_divider_height));
            } else {
                num = null;
            }
            if (num != null && num.intValue() > 0) {
                FrameLayout frameLayout = (FrameLayout) childAt;
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                if (((ViewGroup.MarginLayoutParams) layoutParams2).height != num.intValue()) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = num.intValue();
                    frameLayout.setLayoutParams(layoutParams2);
                    kg8.c("BasePreferenceWithAppbarFragment", 3, new a(num));
                }
            }
            recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }
}
