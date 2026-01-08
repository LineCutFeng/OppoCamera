package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.TypedArrayUtils;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.rippleutil.COUIRippleDrawableUtil;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.textviewcompatutil.COUITextViewCompatUtil;
import com.support.appcompat.R$attr;
import com.support.preference.R$dimen;
import com.support.preference.R$id;
import com.support.preference.R$layout;
import com.support.preference.R$styleable;

/* loaded from: classes5.dex */
public class COUIPreferenceCategory extends PreferenceCategory {
    public static final int MARGIN_TYPE_LARGE = 0;
    public static final int MARGIN_TYPE_SMALL = 1;
    public static final int MARGIN_TYPE_ZERO = 2;
    private static final String TAG = "COUIPreferenceCategory";
    private static final float TITLE_LARGE_TEXTSIZE = 16.0f;
    public static final int TITLE_MARGIN_START_TYPE_LARGE = 1;
    public static final int TITLE_MARGIN_START_TYPE_SMALL = 0;
    private static final float TITLE_MEDIUM_TEXTSIZE = 14.0f;
    private static final float TITLE_SMALL_TEXTSIZE = 12.0f;
    public static final int TITLE_TYPE_LARGE = 2;
    public static final int TITLE_TYPE_MEDIUM = 1;
    public static final int TITLE_TYPE_SMALL = 0;
    private Context mContext;
    private IGetWidgetLayoutListener mGetWidgetLayoutListener;
    private int mHorizontalMarginType;
    private int mIconInRight;
    private int mIconWithTitle;
    private View.OnClickListener mItemviewClickListener;
    private int mLayoutTitleMarginEndLarge;
    private int mLayoutTitleMarginStartLarge;
    private int mLayoutTitleMarginStartSmall;
    private ArrayMap<Integer, Integer> mMarginEndMap;
    private int mMarginTopType;
    private COUIMaskRippleDrawable mMaskRippleDrawable;
    private String mRightIconContentDescription;
    private String mTextInReddot;
    private String mTextInRight;
    private View.OnClickListener mTitleIconClickListener;
    private String mTitleIconContentDescription;
    private int mTitleType;
    private View mWidgetLayout;
    private View.OnClickListener mWidgetLayoutClickListener;
    private int mWidgetLayoutRes;
    private TextView mTitleTextView = null;
    private boolean mTitleOnly = false;

    /* loaded from: classes5.dex */
    public interface IGetWidgetLayoutListener {
        void widgetInflated(View view);
    }

    public COUIPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mHorizontalMarginType = 1;
        this.mTitleType = 0;
        this.mMarginTopType = 0;
        this.mContext = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPreferenceCategory, 0, 0);
        this.mTextInRight = obtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_text_in_right);
        this.mIconInRight = obtainStyledAttributes.getResourceId(R$styleable.COUIPreferenceCategory_icon_in_right, 0);
        this.mIconWithTitle = obtainStyledAttributes.getResourceId(R$styleable.COUIPreferenceCategory_icon_with_title, 0);
        this.mTextInReddot = obtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_text_in_reddot);
        this.mHorizontalMarginType = obtainStyledAttributes.getInteger(R$styleable.COUIPreferenceCategory_title_margin_start_type, this.mHorizontalMarginType);
        this.mTitleType = obtainStyledAttributes.getInteger(R$styleable.COUIPreferenceCategory_title_type, this.mTitleType);
        this.mMarginTopType = obtainStyledAttributes.getInteger(R$styleable.COUIPreferenceCategory_top_margin_type, this.mMarginTopType);
        this.mTitleIconContentDescription = obtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_icon_with_title_content_description);
        this.mRightIconContentDescription = obtainStyledAttributes.getString(R$styleable.COUIPreferenceCategory_icon_in_right_content_description);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R.styleable.Preference, 0, 0);
        this.mWidgetLayoutRes = TypedArrayUtils.getResourceId(obtainStyledAttributes2, R.styleable.Preference_widgetLayout, R.styleable.Preference_android_widgetLayout, 0);
        obtainStyledAttributes2.recycle();
        this.mLayoutTitleMarginStartLarge = context.getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_start_large);
        this.mLayoutTitleMarginStartSmall = context.getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_start_small);
        this.mLayoutTitleMarginEndLarge = context.getResources().getDimensionPixelSize(R$dimen.support_preference_category_layout_title_margin_end_large);
        ArrayMap<Integer, Integer> arrayMap = new ArrayMap<>();
        this.mMarginEndMap = arrayMap;
        arrayMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_checkbox), 0);
        this.mMarginEndMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_loading), 0);
        this.mMarginEndMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_singleicon), Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_Loading_marginend)));
        this.mMarginEndMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_textbutton), Integer.valueOf(context.getResources().getDimensionPixelSize(R$dimen.coui_preference_category_textbutton_marginend)));
        this.mMarginEndMap.put(Integer.valueOf(R$layout.coui_preference_category_widget_layout_textwithicon), 0);
        ensureMaskRippleDrawable();
    }

    private void ensureMaskRippleDrawable() {
        if (this.mMaskRippleDrawable == null) {
            COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(getContext());
            this.mMaskRippleDrawable = cOUIMaskRippleDrawable;
            cOUIMaskRippleDrawable.setCircleRippleMask(getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_widget_layout_single_icon_radius));
        }
    }

    private void initEndRect(PreferenceViewHolder preferenceViewHolder) {
        TextView textView;
        TextView textView2;
        int i;
        int i2;
        View findViewById = preferenceViewHolder.findViewById(16908312);
        if (this.mWidgetLayoutRes != 0) {
            if (findViewById instanceof LinearLayout) {
                LinearLayout linearLayout = (LinearLayout) findViewById;
                if (linearLayout != null && linearLayout.getChildCount() > 0) {
                    linearLayout.removeAllViews();
                }
                View inflate = LayoutInflater.from(this.mContext).inflate(this.mWidgetLayoutRes, (ViewGroup) linearLayout, false);
                this.mWidgetLayout = inflate;
                if (inflate == null) {
                    Log.e(TAG, "inflate mWidgetLayoutRes failed");
                    return;
                }
                this.mTitleOnly = false;
                if (inflate.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mWidgetLayout.getLayoutParams();
                    if (this.mHorizontalMarginType == 0) {
                        if (marginLayoutParams.getMarginEnd() != this.mMarginEndMap.get(Integer.valueOf(this.mWidgetLayoutRes)).intValue()) {
                            marginLayoutParams.setMarginEnd(this.mMarginEndMap.get(Integer.valueOf(this.mWidgetLayoutRes)).intValue());
                            this.mWidgetLayout.setLayoutParams(marginLayoutParams);
                        }
                    } else if (marginLayoutParams.getMarginEnd() != this.mMarginEndMap.get(Integer.valueOf(this.mWidgetLayoutRes)).intValue() + this.mLayoutTitleMarginEndLarge) {
                        marginLayoutParams.setMarginEnd(this.mMarginEndMap.get(Integer.valueOf(this.mWidgetLayoutRes)).intValue() + this.mLayoutTitleMarginEndLarge);
                        this.mWidgetLayout.setLayoutParams(marginLayoutParams);
                    }
                }
                if (this.mGetWidgetLayoutListener != null) {
                    this.mWidgetLayout.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.preference.COUIPreferenceCategory.1
                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewAttachedToWindow(View view) {
                            COUIPreferenceCategory.this.mWidgetLayout.post(new Runnable() { // from class: com.coui.appcompat.preference.COUIPreferenceCategory.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    COUIPreferenceCategory.this.mGetWidgetLayoutListener.widgetInflated(COUIPreferenceCategory.this.mWidgetLayout);
                                }
                            });
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewDetachedFromWindow(View view) {
                            view.removeOnAttachStateChangeListener(this);
                        }
                    });
                }
                if (this.mWidgetLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mWidgetLayout.getLayoutParams();
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(marginLayoutParams2.width, marginLayoutParams2.height);
                    layoutParams.gravity = 16;
                    layoutParams.setMarginStart(marginLayoutParams2.getMarginStart());
                    layoutParams.topMargin = marginLayoutParams2.topMargin;
                    layoutParams.setMarginEnd(marginLayoutParams2.getMarginEnd());
                    layoutParams.bottomMargin = marginLayoutParams2.bottomMargin;
                    linearLayout.addView(this.mWidgetLayout, layoutParams);
                    linearLayout.setVisibility(0);
                    if (this.mWidgetLayoutClickListener != null) {
                        if (this.mWidgetLayoutRes == R$layout.coui_preference_category_widget_layout_singleicon) {
                            ensureMaskRippleDrawable();
                            linearLayout.getChildAt(0).setBackground(this.mMaskRippleDrawable);
                        } else {
                            COUITextViewCompatUtil.setPressRippleDrawable(this.mWidgetLayout, false);
                        }
                        this.mWidgetLayout.setOnClickListener(this.mWidgetLayoutClickListener);
                    } else {
                        View.OnClickListener onClickListener = this.mItemviewClickListener;
                        if (onClickListener != null) {
                            preferenceViewHolder.itemView.setOnClickListener(onClickListener);
                            COUIRippleDrawableUtil.setPressRippleDrawable(preferenceViewHolder.itemView, 0, false);
                        }
                    }
                    int i3 = this.mWidgetLayoutRes;
                    if (i3 == R$layout.coui_preference_category_widget_layout_textwithicon) {
                        textView2 = (TextView) linearLayout.findViewById(R$id.text_in_composition);
                        if (textView2 != null && !TextUtils.isEmpty(this.mTextInRight)) {
                            textView2.setText(this.mTextInRight);
                            textView2.setVisibility(0);
                        }
                        if (this.mWidgetLayoutClickListener == null || rightTextfixSecondaryColor()) {
                            textView2.setTextColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorSecondNeutral, 0));
                        } else {
                            textView2.setTextColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPrimaryNeutral, 0));
                        }
                        ImageView imageView = (ImageView) linearLayout.findViewById(R$id.icon_in_composition);
                        if (!(imageView == null || (i2 = this.mIconInRight) == 0)) {
                            imageView.setImageResource(i2);
                            imageView.setVisibility(0);
                        }
                    } else if (i3 == R$layout.coui_preference_category_widget_layout_textbutton) {
                        textView2 = (TextView) linearLayout.findViewById(R$id.text_button);
                        if (textView2 != null && !TextUtils.isEmpty(this.mTextInRight)) {
                            textView2.setText(this.mTextInRight);
                            textView2.setVisibility(0);
                            COUITextViewCompatUtil.setPressRippleDrawable(textView2);
                        }
                    } else {
                        if (i3 == R$layout.coui_preference_category_widget_layout_singleicon) {
                            ImageView imageView2 = (ImageView) linearLayout.findViewById(R$id.singleIcon);
                            if (!(imageView2 == null || (i = this.mIconInRight) == 0)) {
                                imageView2.setImageResource(i);
                                imageView2.setVisibility(0);
                                if (!TextUtils.isEmpty(this.mRightIconContentDescription)) {
                                    imageView2.setContentDescription(this.mRightIconContentDescription);
                                }
                            }
                        } else if (i3 == R$layout.coui_preference_category_widget_layout_loading) {
                            textView2 = (TextView) this.mWidgetLayout.findViewById(R$id.text_in_loading);
                        }
                        textView2 = null;
                    }
                    if (textView2 != null) {
                        if (this.mTitleType == 0) {
                            textView2.setTextSize(2, 12.0f);
                        } else {
                            textView2.setTextSize(2, 14.0f);
                            linearLayout.getChildAt(0).setMinimumHeight(getContext().getResources().getDimensionPixelSize(R$dimen.coui_preference_widget_layout_min_height_when_title_isnot_small));
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } else if (findViewById != null) {
            findViewById.setVisibility(8);
        }
        if (this.mTitleOnly && (textView = this.mTitleTextView) != null && (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.mTitleTextView.getLayoutParams();
            marginLayoutParams3.setMarginEnd(marginLayoutParams3.getMarginStart());
            this.mTitleTextView.setLayoutParams(marginLayoutParams3);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x023c  */
    /* JADX WARNING: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void initStartRect(androidx.preference.PreferenceViewHolder r10) {
        /*
        // Method dump skipped, instructions count: 639
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.preference.COUIPreferenceCategory.initStartRect(androidx.preference.PreferenceViewHolder):void");
    }

    public void getWidgetLayout(IGetWidgetLayoutListener iGetWidgetLayoutListener) {
        View view = this.mWidgetLayout;
        if (view != null) {
            iGetWidgetLayoutListener.widgetInflated(view);
        } else {
            this.mGetWidgetLayoutListener = iGetWidgetLayoutListener;
        }
    }

    @Override // androidx.preference.PreferenceCategory, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        initStartRect(preferenceViewHolder);
        initEndRect(preferenceViewHolder);
    }

    public boolean rightTextfixSecondaryColor() {
        return false;
    }

    public void setHorizontalMarginType(int i) {
        if (this.mHorizontalMarginType != i) {
            this.mHorizontalMarginType = i;
            notifyChanged();
        }
    }

    public void setIconInRight(int i) {
        if (this.mIconInRight != i) {
            this.mIconInRight = i;
            notifyChanged();
        }
    }

    public void setIconWithTitle(int i) {
        this.mIconWithTitle = i;
    }

    public void setItemViewLayoutClickListener(View.OnClickListener onClickListener) {
        this.mItemviewClickListener = onClickListener;
    }

    public void setMarginTopType(int i) {
        if (this.mMarginTopType != i) {
            this.mMarginTopType = i;
            notifyChanged();
        }
    }

    public void setRightIconContentDescription(String str) {
        this.mRightIconContentDescription = str;
        notifyChanged();
    }

    public void setTextInReddot(String str) {
        this.mTextInReddot = str;
    }

    public void setTextInRight(String str) {
        if (!TextUtils.equals(str, this.mTextInRight)) {
            this.mTextInRight = str;
            notifyChanged();
        }
    }

    public void setTitleIconClickListener(View.OnClickListener onClickListener) {
        this.mTitleIconClickListener = onClickListener;
    }

    public void setTitleIconContentDescription(String str) {
        this.mTitleIconContentDescription = str;
        notifyChanged();
    }

    public void setTitleType(int i) {
        if (this.mTitleType != i) {
            this.mTitleType = i;
            notifyChanged();
        }
    }

    public void setWidgetLayoutClickListener(View.OnClickListener onClickListener) {
        this.mWidgetLayoutClickListener = onClickListener;
    }

    public void setWidgetLayoutRes(int i) {
        this.mWidgetLayoutRes = i;
    }

    public View getWidgetLayout() {
        return this.mWidgetLayout;
    }
}
