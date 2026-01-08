package com.oplus.gallery.settingpage;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.ez9;
import com.oplus.aiunit.vision.j8d;
import com.support.appcompat.R$attr;
import com.support.toolbar.R$dimen;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HighlightPreferenceGroupAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/settingpage/HighlightPreferenceGroupAdapter;", "Landroidx/preference/PreferenceGroupAdapter;", "settingpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SuppressLint({"RestrictedApi"})
/* loaded from: classes10.dex */
public final class HighlightPreferenceGroupAdapter extends PreferenceGroupAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final String f15395a;
    public boolean b;
    public final AppBarLayout c;
    public final int d;
    public final int f;
    public boolean g;
    public int e = -1;
    public final WeakHashMap<View, ValueAnimator> h = new WeakHashMap<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public HighlightPreferenceGroupAdapter(PreferenceGroup preferenceGroup, String str, boolean z, AppBarLayout appBarLayout) {
        super(preferenceGroup);
        Intrinsics.checkNotNullParameter(preferenceGroup, "preferenceGroup");
        this.f15395a = str;
        this.b = z;
        this.c = appBarLayout;
        this.f = COUIContextUtil.getAttrColor(preferenceGroup.getContext(), R$attr.couiColorCardBackground);
        this.d = COUIContextUtil.getAttrColor(preferenceGroup.getContext(), R$attr.couiColorCardPressed);
    }

    public final void z(View view) {
        view.setTag(-10001, Boolean.FALSE);
        ValueAnimator remove = this.h.remove(view);
        if (remove != null && remove.isRunning()) {
            remove.cancel();
        }
        if (view instanceof COUICardListSelectedItemLayout) {
            ((COUICardListSelectedItemLayout) view).refreshCardBg(this.f);
        }
    }

    @Override // androidx.preference.PreferenceGroupAdapter
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder, int i) {
        Intrinsics.checkNotNullParameter(preferenceViewHolder, "holder");
        super.onBindViewHolder(preferenceViewHolder, i);
        View view = preferenceViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        if (view instanceof FrameLayout) {
            AppBarLayout appBarLayout = this.c;
            Integer valueOf = appBarLayout != null ? Integer.valueOf(appBarLayout.getMeasuredHeight() - ((FrameLayout) view).getContext().getResources().getDimensionPixelSize(R$dimen.toolbar_divider_height)) : null;
            FrameLayout frameLayout = (FrameLayout) view;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
            if (!(valueOf == null || ((ViewGroup.MarginLayoutParams) layoutParams2).height == valueOf.intValue())) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = valueOf.intValue();
                frameLayout.setLayoutParams(layoutParams2);
            }
        }
        View view2 = preferenceViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view2, "itemView");
        if (i == this.e) {
            view2.setTag(-10001, Boolean.TRUE);
            if (this.g) {
                view2.postDelayed(new j8d(1, this, view2), 1000);
                return;
            }
            this.g = true;
            if (view2 instanceof COUICardListSelectedItemLayout) {
                ValueAnimator ofInt = ValueAnimator.ofInt(this.f, this.d);
                ofInt.setDuration(1450L);
                ofInt.setEvaluator(new ArgbEvaluator());
                ofInt.setInterpolator(new ez9());
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(ofInt, (COUICardListSelectedItemLayout) view2) { // from class: com.oplus.aiunit.vision.fz9

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ ValueAnimator f4350a;
                    public final /* synthetic */ COUICardListSelectedItemLayout b;

                    {
                        this.f4350a = r1;
                        this.b = r2;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        COUICardListSelectedItemLayout cOUICardListSelectedItemLayout = this.b;
                        Intrinsics.checkNotNullParameter(cOUICardListSelectedItemLayout, "$view");
                        Intrinsics.checkNotNullParameter(valueAnimator, "it");
                        if (this.f4350a.isRunning()) {
                            Object animatedValue = valueAnimator.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                            cOUICardListSelectedItemLayout.refreshCardBg(((Integer) animatedValue).intValue());
                        }
                    }
                });
                Intrinsics.checkNotNull(ofInt);
                this.h.put(view2, ofInt);
                ofInt.start();
                view2.postDelayed(new j8d(1, this, view2), 1000);
            }
        } else if (Intrinsics.areEqual(view2.getTag(-10001), Boolean.TRUE)) {
            z(view2);
        }
    }
}
