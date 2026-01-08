package com.heytap.cloudkit.libpay.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.tabs.TabLayout;
import com.heytap.cloudkit.libpay.R$color;
import com.heytap.cloudkit.libpay.R$style;

/* loaded from: classes6.dex */
public class CloudPayTabLayout extends TabLayout implements TabLayout.OnTabSelectedListener {
    public CloudPayTabLayout(@NonNull Context context) {
        super(context);
    }

    @Override // com.google.android.material.tabs.TabLayout, android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        addOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
    }

    @Override // com.google.android.material.tabs.TabLayout, android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnTabSelectedListener((TabLayout.OnTabSelectedListener) this);
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabSelected(TabLayout.Tab tab) {
        View customView = tab.getCustomView();
        if (customView != null) {
            TextView textView = (TextView) customView.findViewById(16908310);
            TextViewCompat.setTextAppearance(textView, R$style.CloudTextHeadlineXS);
            TextView textView2 = (TextView) customView.findViewById(16908304);
            TextViewCompat.setTextAppearance(textView2, R$style.CloudTextButtonS);
            int color = ContextCompat.getColor(getContext(), R$color.cloudkit_color_label_primary);
            textView.setTextColor(color);
            textView2.setTextColor(color);
        }
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
        View customView = tab.getCustomView();
        if (customView != null) {
            TextView textView = (TextView) customView.findViewById(16908310);
            TextViewCompat.setTextAppearance(textView, R$style.CloudTextBodyL);
            TextView textView2 = (TextView) customView.findViewById(16908304);
            TextViewCompat.setTextAppearance(textView2, R$style.CloudTextBodyXS);
            int color = ContextCompat.getColor(getContext(), R$color.cloudkit_color_label_secondary);
            textView.setTextColor(color);
            textView2.setTextColor(color);
        }
    }

    public CloudPayTabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CloudPayTabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }
}
