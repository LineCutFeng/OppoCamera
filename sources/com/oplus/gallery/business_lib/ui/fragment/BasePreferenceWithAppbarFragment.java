package com.oplus.gallery.business_lib.ui.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceScreen;
import androidx.preference.PreferenceViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.oplus.aiunit.vision.ht1;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.v28;
import com.oplus.gallery.basebiz.R$id;
import com.support.appcompat.R$color;
import com.support.preference.R$drawable;
import com.support.toolbar.R$dimen;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BasePreferenceWithAppbarFragment.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment;", "Lcom/coui/appcompat/preference/COUIPreferenceWithAppbarFragment;", "<init>", "()V", "LocalPreferenceGroupAdapter", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class BasePreferenceWithAppbarFragment extends COUIPreferenceWithAppbarFragment {
    public AppBarLayout d;
    public RecyclerView e;
    public View f;

    /* compiled from: BasePreferenceWithAppbarFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/business_lib/ui/fragment/BasePreferenceWithAppbarFragment$LocalPreferenceGroupAdapter;", "Landroidx/preference/PreferenceGroupAdapter;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    @SuppressLint({"RestrictedApi"})
    /* loaded from: classes8.dex */
    public final class LocalPreferenceGroupAdapter extends PreferenceGroupAdapter {
        public LocalPreferenceGroupAdapter(PreferenceScreen preferenceScreen) {
            super(preferenceScreen);
        }

        @Override // androidx.preference.PreferenceGroupAdapter
        public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder, int i) {
            Intrinsics.checkNotNullParameter(preferenceViewHolder, "holder");
            super.onBindViewHolder(preferenceViewHolder, i);
            View view = preferenceViewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            if (view instanceof FrameLayout) {
                BasePreferenceWithAppbarFragment basePreferenceWithAppbarFragment = BasePreferenceWithAppbarFragment.this;
                AppBarLayout appBarLayout = basePreferenceWithAppbarFragment.d;
                Integer valueOf = appBarLayout != null ? Integer.valueOf(appBarLayout.getMeasuredHeight() - basePreferenceWithAppbarFragment.getResources().getDimensionPixelSize(R$dimen.toolbar_divider_height)) : null;
                FrameLayout frameLayout = (FrameLayout) view;
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                if (valueOf != null && ((ViewGroup.MarginLayoutParams) layoutParams2).height != valueOf.intValue()) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = valueOf.intValue();
                    frameLayout.setLayoutParams(layoutParams2);
                }
            }
        }
    }

    public final void M1() {
        boolean z;
        AppBarLayout appBarLayout = this.d;
        if (appBarLayout != null) {
            View childAt = appBarLayout.getChildAt(0);
            if (childAt != null) {
                Intrinsics.checkNotNull(childAt);
                z = childAt instanceof ImageView;
            } else {
                z = false;
            }
            Configuration configuration = requireActivity().getResources().getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
            boolean b = v28.b(configuration);
            if (b && z) {
                appBarLayout.removeViewAt(0);
            } else if (!b && !z) {
                View statusBarView = getStatusBarView();
                appBarLayout.addView(statusBarView, 0, statusBarView.getLayoutParams());
            }
        }
    }

    public final void N1(Configuration configuration) {
        Window window;
        View decorView;
        Window window2;
        View decorView2;
        if (v28.b(configuration)) {
            FragmentActivity activity = getActivity();
            if (!(activity == null || (window2 = activity.getWindow()) == null || (decorView2 = window2.getDecorView()) == null)) {
                decorView2.setBackgroundResource(R$color.coui_color_background_elevatedWithCard);
            }
            COUIToolbar toolbar = getToolbar();
            if (toolbar != null) {
                toolbar.setBackgroundResource(R$color.coui_color_background_elevatedWithCard);
            }
            AppBarLayout appBarLayout = this.d;
            if (appBarLayout != null) {
                appBarLayout.setBackgroundResource(R$color.coui_color_background_elevatedWithCard);
                return;
            }
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (!(activity2 == null || (window = activity2.getWindow()) == null || (decorView = window.getDecorView()) == null)) {
            decorView.setBackgroundResource(R$drawable.coui_window_background_with_card_selector);
        }
        COUIToolbar toolbar2 = getToolbar();
        if (toolbar2 != null) {
            toolbar2.setBackgroundResource(R$drawable.coui_window_background_with_card_selector);
        }
        AppBarLayout appBarLayout2 = this.d;
        if (appBarLayout2 != null) {
            appBarLayout2.setBackgroundResource(R$drawable.coui_window_background_with_card_selector);
        }
    }

    public final View getStatusBarView() {
        int i;
        ImageView imageView = new ImageView(getActivity());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        Context context = imageView.getContext();
        if (context != null) {
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, i));
                return imageView;
            }
        } else {
            kg8.o("WindowInsetsUtils", "getStatusBarHeight, context is null, return 0", null);
        }
        i = 0;
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, i));
        return imageView;
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
    public String getTitle() {
        return "";
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ht1(recyclerView, this));
        }
        M1();
        N1(configuration);
    }

    @Override // androidx.preference.PreferenceFragmentCompat
    public RecyclerView.Adapter<?> onCreateAdapter(PreferenceScreen preferenceScreen) {
        return new LocalPreferenceGroupAdapter(preferenceScreen);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View view2;
        COUIToolbar cOUIToolbar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        AppBarLayout appBarLayout = (AppBarLayout) view.findViewById(R$id.appbar_layout);
        this.d = appBarLayout;
        if (appBarLayout == null || (cOUIToolbar = (COUIToolbar) appBarLayout.findViewById(R$id.toolbar)) == null) {
            view2 = null;
        } else {
            view2 = cOUIToolbar.getTitleView();
        }
        if (view2 != null) {
            view2.setTextDirection(2);
        }
        this.e = getListView();
        this.f = view.findViewById(R$id.divider_line);
        M1();
        Configuration configuration = getResources().getConfiguration();
        Intrinsics.checkNotNullExpressionValue(configuration, "getConfiguration(...)");
        N1(configuration);
    }
}
