package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.support.preference.R$dimen;
import com.support.preference.R$id;

/* loaded from: classes5.dex */
public class COUIPreferenceUtils {
    static final int DEFALUT_RADIUS = 14;
    static final int DELAY_TIME = 70;
    public static final int ICON_SIZE_DP_LARGE = 50;
    public static final int ICON_SIZE_DP_MEDIUM = 32;
    public static final int ICON_SIZE_DP_MEDIUM_LARGE = 36;
    public static final int ICON_SIZE_DP_SMALL = 24;

    public static void bindAssignmentView(PreferenceViewHolder preferenceViewHolder, CharSequence charSequence, int i) {
        TextView textView = (TextView) preferenceViewHolder.findViewById(R$id.assignment);
        if (textView == null) {
            return;
        }
        if (!TextUtils.isEmpty(charSequence)) {
            textView.setText(charSequence);
            textView.setVisibility(0);
            if (i != 0) {
                textView.setTextColor(i);
                return;
            }
            return;
        }
        textView.setVisibility(8);
    }

    public static void bindView(PreferenceViewHolder preferenceViewHolder, Drawable drawable, CharSequence charSequence, CharSequence charSequence2) {
        bindView(preferenceViewHolder, drawable, charSequence, charSequence2, 0);
    }

    public static void setIconStyle(PreferenceViewHolder preferenceViewHolder, Context context, int i, boolean z, int i2, boolean z2) {
        View findViewById = preferenceViewHolder.findViewById(16908294);
        if (findViewById != null && (findViewById instanceof COUIRoundImageView)) {
            if (z2) {
                COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) findViewById;
                cOUIRoundImageView.setHasBorder(z);
                cOUIRoundImageView.setBorderRectRadius(0);
                cOUIRoundImageView.setType(i2);
                return;
            }
            COUIRoundImageView cOUIRoundImageView2 = (COUIRoundImageView) findViewById;
            Drawable drawable = cOUIRoundImageView2.getDrawable();
            if (drawable != null && i == 14) {
                i = drawable.getIntrinsicHeight() / 6;
                Resources resources = context.getResources();
                int i3 = R$dimen.coui_preference_icon_min_radius;
                if (i < resources.getDimensionPixelOffset(i3)) {
                    i = context.getResources().getDimensionPixelOffset(i3);
                } else {
                    Resources resources2 = context.getResources();
                    int i4 = R$dimen.coui_preference_icon_max_radius;
                    if (i > resources2.getDimensionPixelOffset(i4)) {
                        i = context.getResources().getDimensionPixelOffset(i4);
                    }
                }
            }
            cOUIRoundImageView2.setHasBorder(z);
            cOUIRoundImageView2.setBorderRectRadius(i);
            cOUIRoundImageView2.setType(i2);
        }
    }

    public static void setSummaryView(Context context, PreferenceViewHolder preferenceViewHolder) {
        final TextView textView = (TextView) preferenceViewHolder.findViewById(16908304);
        if (textView != null) {
            textView.setHighlightColor(context.getResources().getColor(17170445));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setOnTouchListener(new View.OnTouchListener() { // from class: com.coui.appcompat.preference.COUIPreferenceUtils.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    boolean z;
                    int actionMasked = motionEvent.getActionMasked();
                    int selectionStart = textView.getSelectionStart();
                    int selectionEnd = textView.getSelectionEnd();
                    int offsetForPosition = textView.getOffsetForPosition(motionEvent.getX(), motionEvent.getY());
                    if (selectionStart == selectionEnd || offsetForPosition <= selectionStart || offsetForPosition >= selectionEnd) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (actionMasked != 0) {
                        if (actionMasked == 1 || actionMasked == 3) {
                            textView.setPressed(false);
                            textView.postInvalidateDelayed(70);
                        }
                    } else if (z) {
                        return false;
                    } else {
                        textView.setPressed(true);
                        textView.invalidate();
                    }
                    return false;
                }
            });
        }
    }

    public static void setSummaryViewColor(PreferenceViewHolder preferenceViewHolder, ColorStateList colorStateList) {
        TextView textView = (TextView) preferenceViewHolder.findViewById(16908304);
        if (textView != null && colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static void setTitleViewColor(Context context, PreferenceViewHolder preferenceViewHolder, ColorStateList colorStateList) {
        View findViewById = preferenceViewHolder.findViewById(16908310);
        if (findViewById != null && colorStateList != null) {
            ((TextView) findViewById).setTextColor(colorStateList);
        }
    }

    public static void bindView(PreferenceViewHolder preferenceViewHolder, Drawable drawable, CharSequence charSequence, CharSequence charSequence2, int i) {
        ImageView imageView = (ImageView) preferenceViewHolder.findViewById(R$id.coui_preference_widget_jump);
        if (imageView != null) {
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        View findViewById = preferenceViewHolder.findViewById(16908294);
        View findViewById2 = preferenceViewHolder.findViewById(R$id.img_layout);
        if (findViewById2 != null) {
            if (findViewById != null) {
                findViewById2.setVisibility(findViewById.getVisibility());
            } else {
                findViewById2.setVisibility(8);
            }
        }
        TextView textView = (TextView) preferenceViewHolder.findViewById(R$id.coui_statusText1);
        if (textView != null) {
            if (!TextUtils.isEmpty(charSequence)) {
                textView.setText(charSequence);
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
        bindAssignmentView(preferenceViewHolder, charSequence2, i);
    }
}
