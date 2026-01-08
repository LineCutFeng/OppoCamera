package com.coui.appcompat.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.cardlist.COUICardListSelectedItemLayout;
import com.coui.appcompat.poplist.PreciseClickHelper;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;

/* loaded from: classes5.dex */
public class COUISwitchWithDividerPreference extends COUISwitchPreference {
    private OnMainLayoutClickListener mClickListener;
    private LinearLayout mMainLayout;
    private PreciseClickHelper mPreciseHelper;
    private PreciseClickHelper.OnPreciseClickListener mPreciseListener;
    private LinearLayout mSwitchLayout;

    /* loaded from: classes5.dex */
    public interface OnMainLayoutClickListener {
        void onMainLayoutClick();
    }

    public COUISwitchWithDividerPreference(Context context) {
        this(context, null);
    }

    private void initPreciseHelper() {
        if (this.mMainLayout != null && this.mPreciseListener != null) {
            removePreciseClickListener();
            PreciseClickHelper preciseClickHelper = new PreciseClickHelper(this.mMainLayout, new PreciseClickHelper.OnPreciseClickListener() { // from class: com.coui.appcompat.preference.COUISwitchWithDividerPreference.3
                @Override // com.coui.appcompat.poplist.PreciseClickHelper.OnPreciseClickListener
                public void onClick(View view, int i, int i2) {
                    COUISwitchWithDividerPreference.this.mPreciseListener.onClick(view, i, i2);
                    if (COUISwitchWithDividerPreference.this.mMainLayout != null && COUISwitchWithDividerPreference.this.mClickListener != null) {
                        COUISwitchWithDividerPreference.this.mClickListener.onMainLayoutClick();
                    }
                }
            });
            this.mPreciseHelper = preciseClickHelper;
            preciseClickHelper.setup();
        }
    }

    public OnMainLayoutClickListener getOnMainLayoutClickListener() {
        return this.mClickListener;
    }

    @Override // com.coui.appcompat.preference.COUISwitchPreference, androidx.preference.SwitchPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        LinearLayout linearLayout = (LinearLayout) preferenceViewHolder.itemView.findViewById(R$id.main_layout);
        this.mMainLayout = linearLayout;
        View view = preferenceViewHolder.itemView;
        if ((view instanceof COUICardListSelectedItemLayout) && linearLayout != null) {
            ((COUICardListSelectedItemLayout) view).setMainLayoutToSetExtraPadding(linearLayout);
        }
        super.onBindViewHolder(preferenceViewHolder);
        initPreciseHelper();
        LinearLayout linearLayout2 = this.mMainLayout;
        if (linearLayout2 != null) {
            if (this.mPreciseListener == null) {
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.preference.COUISwitchWithDividerPreference.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (COUISwitchWithDividerPreference.this.mClickListener != null) {
                            COUISwitchWithDividerPreference.this.mClickListener.onMainLayoutClick();
                        }
                    }
                });
            }
            this.mMainLayout.setClickable(isSelectable());
        }
        LinearLayout linearLayout3 = (LinearLayout) preferenceViewHolder.itemView.findViewById(R$id.switch_layout);
        this.mSwitchLayout = linearLayout3;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.preference.COUISwitchWithDividerPreference.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    COUISwitchWithDividerPreference.super.onClick();
                }
            });
            this.mSwitchLayout.setClickable(isSelectable());
        }
    }

    public void removePreciseClickListener() {
        PreciseClickHelper preciseClickHelper = this.mPreciseHelper;
        if (preciseClickHelper != null) {
            preciseClickHelper.unSet();
            this.mPreciseHelper = null;
        }
        LinearLayout linearLayout = this.mMainLayout;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.preference.COUISwitchWithDividerPreference.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (COUISwitchWithDividerPreference.this.mClickListener != null) {
                        COUISwitchWithDividerPreference.this.mClickListener.onMainLayoutClick();
                    }
                }
            });
        }
    }

    public void setOnMainLayoutListener(OnMainLayoutClickListener onMainLayoutClickListener) {
        this.mClickListener = onMainLayoutClickListener;
    }

    public void setOnPreciseClickListener(PreciseClickHelper.OnPreciseClickListener onPreciseClickListener) {
        this.mPreciseListener = onPreciseClickListener;
        initPreciseHelper();
    }

    public COUISwitchWithDividerPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSwitchWithDividerPreferenceStyle);
    }

    public COUISwitchWithDividerPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUISwitchWithDividerPreference);
    }

    public COUISwitchWithDividerPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
