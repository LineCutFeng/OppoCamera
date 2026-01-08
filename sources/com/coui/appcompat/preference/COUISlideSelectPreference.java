package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.support.preference.R$attr;
import com.support.preference.R$id;
import com.support.preference.R$style;
import com.support.preference.R$styleable;

/* loaded from: classes5.dex */
public class COUISlideSelectPreference extends COUIPreference {
    public static final int FORCE_CLICK = 1;
    public static final int FORCE_UNCLICK = 2;
    public static final int NORMAL = 0;
    private int mClickStyle;
    Context mContext;
    CharSequence mSelectionText;
    private TextView mStatus1;

    public COUISlideSelectPreference(Context context) {
        this(context, null);
    }

    public CharSequence getSelectionText() {
        CharSequence charSequence = this.mSelectionText;
        if (charSequence != null) {
            return charSequence;
        }
        return "";
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View findViewById = preferenceViewHolder.findViewById(R$id.coui_preference);
        if (findViewById != null) {
            findViewById.setTag(new Object());
            int i = this.mClickStyle;
            if (i == 1) {
                findViewById.setClickable(false);
            } else if (i == 2) {
                findViewById.setClickable(true);
            }
        }
        View findViewById2 = preferenceViewHolder.findViewById(R$id.coui_statusText_select);
        if (findViewById2 != null && (findViewById2 instanceof TextView)) {
            this.mStatus1 = (TextView) findViewById2;
            CharSequence charSequence = this.mSelectionText;
            if (!TextUtils.isEmpty(charSequence)) {
                this.mStatus1.setText(charSequence);
                this.mStatus1.setVisibility(0);
                return;
            }
            this.mStatus1.setVisibility(8);
        }
    }

    public void setSelectionText(CharSequence charSequence) {
        if ((charSequence == null && this.mSelectionText != null) || (charSequence != null && !charSequence.equals(this.mSelectionText))) {
            this.mSelectionText = charSequence;
            notifyChanged();
        }
    }

    public void setStatusText(CharSequence charSequence) {
        if ((charSequence == null && this.mSelectionText != null) || (charSequence != null && !charSequence.equals(this.mSelectionText))) {
            this.mSelectionText = charSequence;
            notifyChanged();
        }
    }

    public COUISlideSelectPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSlideSelectPreferenceStyle);
    }

    public COUISlideSelectPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Preference_COUI_COUISelectPreference);
    }

    public COUISlideSelectPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.mClickStyle = 0;
        this.mContext = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISlideSelectPreference, i, i2);
        this.mSelectionText = obtainStyledAttributes.getText(R$styleable.COUISlideSelectPreference_coui_select_status1);
        obtainStyledAttributes.recycle();
    }

    public void setBlurView(View view) {
    }
}
