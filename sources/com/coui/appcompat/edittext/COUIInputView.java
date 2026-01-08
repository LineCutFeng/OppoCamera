package com.coui.appcompat.edittext;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.uiutil.UIUtil;
import com.oplus.aiunit.vision.nk2;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import com.support.appcompat.R$attr;
import com.support.input.R$dimen;
import com.support.input.R$id;
import com.support.input.R$layout;
import com.support.input.R$style;
import com.support.input.R$styleable;
import java.util.Locale;

/* loaded from: classes5.dex */
public class COUIInputView extends ConstraintLayout {
    private static final int APPEAR_DURATION = 217;
    private static final int BUTTON_LAYOUT_MORE_PADDING = 3;
    private static final int COUNT_TEXTVIEW_MORE_PADDING = 10;
    private static final int COUNT_VIEW_PADDING = 8;
    private static final int DISAPPEAR_DURATION = 283;
    public static final int INPUT_TYPE_NUMBER = 1;
    public static final int INPUT_TYPE_NUMBER_PASSWORD = 2;
    public static final int INPUT_TYPE_TEXT = 0;
    private static final int MAX_BUTTON_ICON_COUNT = 2;
    private static final int MAX_LINE = 5;
    private static final int PASSWORD_STATUES_TYPE_CLOSE = 1;
    private static final int PASSWORD_STATUES_TYPE_OPEN = 0;
    private static final int SPACE_STEP = 4;
    protected View mButtonLayout;
    private ErrorStateChangeCallback mCallback;
    private Paint mCountPaint;
    protected TextView mCountTextView;
    private boolean mCustomFormat;
    private ImageButton mDeleteButton;
    private int mDeleteIconMarginEndWithPsd;
    private boolean mEditLineColor;
    protected COUIEditText mEditText;
    private LinearLayout mEdittextContainer;
    private boolean mEnableError;
    protected boolean mEnableInputCount;
    private boolean mEnablePassword;
    private TextView mErrorText;
    private ValueAnimator mHideErrorTextAnimator;
    private CharSequence mHint;
    protected int mInputType;
    protected int mMaxCount;
    protected OnEditTextChangeListener mOnEditTextChangeListener;
    private View.OnFocusChangeListener mOnFocusChangeListener;
    CheckBox mPasswordButton;
    private int mPasswordType;
    private PathInterpolator mPathInterpolator;
    private ValueAnimator mShowErrorTextAnimator;
    private String mSpaceString;
    private int mTextMinHeightInInputView;
    private TextWatcher mTextWatcher;
    protected CharSequence mTitle;
    protected TextView mTitleTextView;
    private Runnable mUpdateRunnable;
    private String replaceString;

    /* loaded from: classes5.dex */
    public interface ErrorStateChangeCallback {
        void callback(boolean z);
    }

    /* loaded from: classes5.dex */
    public interface OnEditTextChangeListener {
        void afterTextChange(Editable editable);
    }

    public COUIInputView(Context context) {
        this(context, null);
    }

    private int getCountTextWidth() {
        if (!this.mEnableInputCount) {
            return 0;
        }
        if (this.mCountPaint == null) {
            Paint paint = new Paint();
            this.mCountPaint = paint;
            paint.setTextSize(this.mCountTextView.getTextSize());
        }
        return ((int) this.mCountPaint.measureText((String) this.mCountTextView.getText())) + 8;
    }

    private int getCustomButtonShowNum() {
        TextView textView;
        View view = this.mButtonLayout;
        if (!(view instanceof ViewGroup)) {
            return 0;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i = 0;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (!(childAt.getVisibility() != 0 || (textView = this.mCountTextView) == null || textView.getId() == childAt.getId())) {
                i++;
            }
        }
        return i;
    }

    /* access modifiers changed from: private */
    public void handleCustomStyleText(CharSequence charSequence) {
        if (Locale.getDefault().getLanguage().equals("zh")) {
            String str = this.mSpaceString;
            if (str == null || !str.equals(charSequence.toString())) {
                this.mSpaceString = charSequence.toString();
                boolean isCnMobileExact = RegexUtils.isCnMobileExact(charSequence);
                boolean isCnBankCardId = RegexUtils.isCnBankCardId(charSequence);
                if (isCnMobileExact || isCnBankCardId) {
                    this.replaceString = charSequence.toString();
                    SpannableString spannableString = new SpannableString(charSequence);
                    int length = spannableString.length() / 4;
                    for (int i = 0; i < length; i++) {
                        if (isCnMobileExact) {
                            int i2 = (i + 1) * 4;
                            spannableString.setSpan(new CustomEditTextSpan(), i2 - 2, i2 - 1, 17);
                        } else {
                            int i3 = (i + 1) * 4;
                            spannableString.setSpan(new CustomEditTextSpan(), i3 - 1, i3, 17);
                        }
                    }
                    int selectionStart = this.mEditText.getSelectionStart();
                    this.mEditText.setText(spannableString);
                    COUIEditText cOUIEditText = this.mEditText;
                    cOUIEditText.setSelection(Math.min(selectionStart, cOUIEditText.getText().length()));
                    return;
                }
                resetCustomStyleText(charSequence);
            }
        }
    }

    private void handleWithError() {
        if (this.mEnableError) {
            if (!TextUtils.isEmpty(this.mErrorText.getText())) {
                this.mErrorText.setVisibility(0);
            }
            this.mEditText.addOnErrorStateChangedListener(new COUIEditText.OnErrorStateChangedListener() { // from class: com.coui.appcompat.edittext.COUIInputView.3
                @Override // com.coui.appcompat.edittext.COUIEditText.OnErrorStateChangedListener
                public void onErrorStateChanged(boolean z) {
                    COUIInputView.this.mEditText.setSelectAllOnFocus(z);
                    if (z) {
                        COUIInputView.this.showErrorMsgAnim();
                    } else {
                        COUIInputView.this.hideErrorMsgAnim();
                    }
                    if (COUIInputView.this.mCallback != null) {
                        COUIInputView.this.mCallback.callback(z);
                    }
                }

                @Override // com.coui.appcompat.edittext.COUIEditText.OnErrorStateChangedListener
                public void onErrorStateChangeAnimationEnd(boolean z) {
                }
            });
            return;
        }
        this.mErrorText.setVisibility(8);
    }

    private void handleWithTitle() {
        if (!TextUtils.isEmpty(this.mTitle)) {
            this.mTitleTextView.setText(this.mTitle);
            this.mTitleTextView.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public void hideErrorMsgAnim() {
        ValueAnimator valueAnimator = this.mShowErrorTextAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mShowErrorTextAnimator.cancel();
        }
        if (this.mHideErrorTextAnimator == null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.mHideErrorTextAnimator = ofFloat;
            ofFloat.setDuration(283L).setInterpolator(this.mPathInterpolator);
            this.mHideErrorTextAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.edittext.COUIInputView.9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    COUIInputView.this.mErrorText.setAlpha(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                }
            });
            this.mHideErrorTextAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.edittext.COUIInputView.10
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    COUIInputView.this.mErrorText.setVisibility(8);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    COUIInputView.this.mErrorText.setVisibility(8);
                }
            });
        }
        if (this.mHideErrorTextAnimator.isStarted()) {
            this.mHideErrorTextAnimator.cancel();
        }
        this.mHideErrorTextAnimator.start();
    }

    private void init() {
        handleWithTitle();
        this.mEditText.setTopHint(this.mHint);
        if (this.mEditLineColor) {
            this.mEditText.setDefaultStrokeColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPrimary));
        }
        handleWithCount();
        handleWithPassword();
        handleWithError();
        initDeleteButton();
        updatePadding(false);
    }

    private void initDeleteButton() {
        if (this.mDeleteButton != null && !this.mEditText.isShowDeleteIcon()) {
            this.mDeleteButton.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.edittext.COUIInputView.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (COUIInputView.this.mEditText.getTextDeleteListener() == null || !COUIInputView.this.mEditText.getTextDeleteListener().onTextDeleted()) {
                        COUIInputView.this.mEditText.onFastDelete();
                    }
                }
            });
        }
    }

    private void initListener() {
        View view = this.mButtonLayout;
        if (view != null) {
            view.addOnLayoutChangeListener(new nk2(this, 0));
        }
    }

    private boolean isEnablePassword() {
        if (this.mPasswordButton.getVisibility() == 0) {
            return this.mEnablePassword;
        }
        if (!this.mEnablePassword || getCustomButtonShowNum() >= 2) {
            return false;
        }
        return true;
    }

    private boolean isShowDeleteButton() {
        if (this.mDeleteButton.getVisibility() == 0) {
            return this.mEditText.isFastDeletable();
        }
        if (!this.mEditText.isFastDeletable() || getCustomButtonShowNum() >= 2) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$0(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i7 - i5 != i3 - i) {
            updatePadding(true);
        }
    }

    private void resetCustomStyleText(CharSequence charSequence) {
        if (this.replaceString != null) {
            String valueOf = String.valueOf(charSequence);
            int selectionStart = this.mEditText.getSelectionStart();
            this.mEditText.setText(valueOf);
            COUIEditText cOUIEditText = this.mEditText;
            cOUIEditText.setSelection(Math.min(selectionStart, cOUIEditText.getText().length()));
            this.replaceString = null;
        }
    }

    private void setInputType() {
        int i = this.mInputType;
        if (i != -1) {
            if (i == 0) {
                this.mEditText.setInputType(1);
            } else if (i == 1) {
                this.mEditText.setInputType(2);
            } else if (i != 2) {
                this.mEditText.setInputType(0);
            } else {
                this.mEditText.setInputType(18);
            }
        }
    }

    /* access modifiers changed from: private */
    public void showErrorMsgAnim() {
        ValueAnimator valueAnimator = this.mHideErrorTextAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mHideErrorTextAnimator.cancel();
        }
        this.mErrorText.setVisibility(0);
        if (this.mShowErrorTextAnimator == null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mShowErrorTextAnimator = ofFloat;
            ofFloat.setDuration(217L).setInterpolator(this.mPathInterpolator);
            this.mShowErrorTextAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.edittext.COUIInputView.8
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    COUIInputView.this.mErrorText.setAlpha(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                }
            });
        }
        if (this.mShowErrorTextAnimator.isStarted()) {
            this.mShowErrorTextAnimator.cancel();
        }
        this.mShowErrorTextAnimator.start();
    }

    /* access modifiers changed from: private */
    public void updateDeleteButton(boolean z) {
        if (this.mDeleteButton == null) {
            return;
        }
        if (!isShowDeleteButton() || !z || TextUtils.isEmpty(this.mEditText.getText().toString())) {
            this.mDeleteButton.setVisibility(8);
        } else if (!UIUtil.isInVisibleRect(this.mDeleteButton)) {
            this.mDeleteButton.setVisibility(4);
            post(new Runnable() { // from class: com.coui.appcompat.edittext.COUIInputView.6
                @Override // java.lang.Runnable
                public void run() {
                    COUIInputView.this.mDeleteButton.setVisibility(0);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void updatePadding(boolean z) {
        if (z) {
            this.mEditText.removeCallbacks(this.mUpdateRunnable);
            this.mEditText.post(this.mUpdateRunnable);
            return;
        }
        this.mUpdateRunnable.run();
    }

    public void addCustomButton(View view) {
        View view2 = this.mButtonLayout;
        if (view2 != null && view != null && (view2 instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view2;
            if (getCustomButtonShowNum() < 2) {
                int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_inputview_custom_button_size);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                layoutParams.setMarginStart(this.mDeleteIconMarginEndWithPsd);
                layoutParams.setMarginEnd(0);
                viewGroup.addView(view, layoutParams);
                updatePadding(true);
            }
        }
    }

    public TextView getCountTextView() {
        return this.mCountTextView;
    }

    public COUIEditText getEditText() {
        return this.mEditText;
    }

    public int getEdittextPaddingBottom() {
        int dimension = (int) getResources().getDimension(com.support.appcompat.R$dimen.coui_input_edit_text_no_title_padding_bottom);
        if (!TextUtils.isEmpty(this.mTitle)) {
            return getResources().getDimensionPixelSize(R$dimen.coui_input_edit_error_text_has_title_padding_bottom);
        }
        return dimension;
    }

    public int getEdittextPaddingEnd() {
        return this.mButtonLayout.getWidth();
    }

    public int getEdittextPaddingTop() {
        int dimension = (int) getResources().getDimension(com.support.appcompat.R$dimen.coui_input_edit_text_no_title_padding_top);
        if (!TextUtils.isEmpty(this.mTitle)) {
            return getResources().getDimensionPixelSize(R$dimen.coui_input_edit_text_has_title_padding_top);
        }
        return dimension;
    }

    public CharSequence getHint() {
        return this.mHint;
    }

    public int getLayoutResId() {
        return R$layout.coui_input_view;
    }

    public int getMaxCount() {
        return this.mMaxCount;
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public int getTitlePaddingTop() {
        return getResources().getDimensionPixelSize(R$dimen.coui_input_preference_title_padding_top);
    }

    public void handleWithCount() {
        handleWithCountTextView();
        if (this.mTextWatcher == null) {
            AnonymousClass4 r0 = new TextWatcher() { // from class: com.coui.appcompat.edittext.COUIInputView.4
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    COUIInputView cOUIInputView = COUIInputView.this;
                    if (cOUIInputView.mEnableInputCount && cOUIInputView.mMaxCount > 0) {
                        OnEditTextChangeListener onEditTextChangeListener = cOUIInputView.mOnEditTextChangeListener;
                        if (onEditTextChangeListener != null) {
                            onEditTextChangeListener.afterTextChange(editable);
                        } else {
                            int length = editable.length();
                            COUIInputView cOUIInputView2 = COUIInputView.this;
                            if (length < cOUIInputView2.mMaxCount) {
                                TextView textView = cOUIInputView2.mCountTextView;
                                textView.setText(length + "/" + COUIInputView.this.mMaxCount);
                                COUIInputView cOUIInputView3 = COUIInputView.this;
                                cOUIInputView3.mCountTextView.setTextColor(COUIContextUtil.getAttrColor(cOUIInputView3.getContext(), R$attr.couiColorHintNeutral));
                            } else {
                                TextView textView2 = cOUIInputView2.mCountTextView;
                                textView2.setText(COUIInputView.this.mMaxCount + "/" + COUIInputView.this.mMaxCount);
                                COUIInputView cOUIInputView4 = COUIInputView.this;
                                cOUIInputView4.mCountTextView.setTextColor(COUIContextUtil.getAttrColor(cOUIInputView4.getContext(), R$attr.couiColorError));
                                COUIInputView cOUIInputView5 = COUIInputView.this;
                                int i = cOUIInputView5.mMaxCount;
                                if (length > i) {
                                    cOUIInputView5.mEditText.setText(editable.subSequence(0, i));
                                }
                            }
                        }
                    }
                    COUIInputView cOUIInputView6 = COUIInputView.this;
                    cOUIInputView6.updateDeleteButton(cOUIInputView6.hasFocus());
                    COUIInputView.this.updatePadding(true);
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    if (COUIInputView.this.isIsCardSingleInput() && COUIInputView.this.mCustomFormat) {
                        COUIInputView.this.handleCustomStyleText(charSequence);
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }
            };
            this.mTextWatcher = r0;
            this.mEditText.addTextChangedListener(r0);
        }
        if (this.mOnFocusChangeListener == null) {
            AnonymousClass5 r02 = new View.OnFocusChangeListener() { // from class: com.coui.appcompat.edittext.COUIInputView.5
                @Override // android.view.View.OnFocusChangeListener
                public void onFocusChange(View view, boolean z) {
                    COUIInputView.this.updateDeleteButton(z);
                    COUIInputView.this.updatePadding(true);
                }
            };
            this.mOnFocusChangeListener = r02;
            this.mEditText.setOnFocusChangeListener(r02);
        }
    }

    public void handleWithCountTextView() {
        if (!this.mEnableInputCount || this.mMaxCount <= 0) {
            this.mCountTextView.setVisibility(8);
            return;
        }
        this.mCountTextView.setVisibility(0);
        TextView textView = this.mCountTextView;
        textView.setText(this.mEditText.getText().length() + "/" + this.mMaxCount);
    }

    public void handleWithPassword() {
        if (isEnablePassword()) {
            this.mPasswordButton.setVisibility(0);
            if (this.mPasswordType == 1) {
                this.mPasswordButton.setChecked(false);
                int i = this.mInputType;
                if (i == 1 || i == 2) {
                    this.mEditText.setInputType(18);
                } else {
                    this.mEditText.setInputType(TsExtractor.TS_STREAM_TYPE_AC3);
                }
            } else {
                this.mPasswordButton.setChecked(true);
                int i2 = this.mInputType;
                if (i2 == 1 || i2 == 2) {
                    this.mEditText.setInputType(2);
                } else {
                    this.mEditText.setInputType(145);
                }
            }
            this.mPasswordButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.coui.appcompat.edittext.COUIInputView.7
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (z) {
                        COUIInputView cOUIInputView = COUIInputView.this;
                        int i3 = cOUIInputView.mInputType;
                        if (i3 == 1 || i3 == 2) {
                            cOUIInputView.mEditText.setInputType(2);
                        } else {
                            cOUIInputView.mEditText.setInputType(145);
                        }
                    } else {
                        COUIInputView cOUIInputView2 = COUIInputView.this;
                        int i4 = cOUIInputView2.mInputType;
                        if (i4 == 1 || i4 == 2) {
                            cOUIInputView2.mEditText.setInputType(18);
                        } else {
                            cOUIInputView2.mEditText.setInputType(TsExtractor.TS_STREAM_TYPE_AC3);
                        }
                    }
                }
            });
            return;
        }
        this.mPasswordButton.setVisibility(8);
        setInputType();
    }

    public COUIEditText instanceCOUIEditText(Context context, AttributeSet attributeSet) {
        context.getTheme().applyStyle(R$style.COUIInputViewStyle, true);
        COUIEditText cOUIEditText = new COUIEditText(context, attributeSet, com.support.input.R$attr.couiInputPreferenceEditTextStyle);
        cOUIEditText.setShowDeleteIcon(false);
        cOUIEditText.setVerticalScrollBarEnabled(false);
        cOUIEditText.setMinHeight(this.mTextMinHeightInInputView);
        return cOUIEditText;
    }

    public boolean isEnableInputCount() {
        return this.mEnableInputCount;
    }

    public boolean isIsCardSingleInput() {
        return false;
    }

    public void lazyInit(Context context, AttributeSet attributeSet) {
        COUIEditText instanceCOUIEditText = instanceCOUIEditText(context, attributeSet);
        this.mEditText = instanceCOUIEditText;
        instanceCOUIEditText.setMaxLines(5);
        this.mEdittextContainer.addView(this.mEditText, -1, -2);
        init();
    }

    public void nowInit(Context context, AttributeSet attributeSet) {
        lazyInit(context, attributeSet);
    }

    public void removeCustomButton(View view) {
        View view2 = this.mButtonLayout;
        if (view2 != null && view != null && (view2 instanceof ViewGroup)) {
            ((ViewGroup) view2).removeView(view);
            updatePadding(true);
        }
    }

    public void setCustomFormat(Boolean bool) {
        this.mCustomFormat = bool.booleanValue();
        if (this.mEditText.getText() != null) {
            if (!isIsCardSingleInput() || !this.mCustomFormat) {
                resetCustomStyleText(this.mEditText.getText());
            } else {
                handleCustomStyleText(this.mEditText.getText());
            }
        }
    }

    public void setEnableError(boolean z) {
        if (this.mEnableError != z) {
            this.mEnableError = z;
            handleWithError();
            updatePadding(false);
        }
    }

    public void setEnableInputCount(boolean z) {
        this.mEnableInputCount = z;
        handleWithCount();
        updatePadding(true);
    }

    public void setEnablePassword(boolean z) {
        if (this.mEnablePassword != z) {
            this.mEnablePassword = z;
            handleWithPassword();
            updatePadding(true);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.mEditText.setEnabled(z);
        this.mTitleTextView.setEnabled(z);
        this.mButtonLayout.setEnabled(z);
        this.mPasswordButton.setEnabled(z);
        this.mCountTextView.setEnabled(z);
    }

    public void setErrorStateChangeCallBack(ErrorStateChangeCallback errorStateChangeCallback) {
        this.mCallback = errorStateChangeCallback;
    }

    public void setHint(CharSequence charSequence) {
        this.mHint = charSequence;
        this.mEditText.setTopHint(charSequence);
    }

    public void setMaxCount(int i) {
        this.mMaxCount = i;
        handleWithCount();
    }

    public void setOnEditTextChangeListener(OnEditTextChangeListener onEditTextChangeListener) {
        this.mOnEditTextChangeListener = onEditTextChangeListener;
    }

    public void setPasswordType(int i) {
        if (this.mPasswordType != i) {
            this.mPasswordType = i;
            handleWithPassword();
            updatePadding(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null && !charSequence.equals(this.mTitle)) {
            this.mTitle = charSequence;
            handleWithTitle();
            updatePadding(false);
        }
    }

    public void showError(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.mEditText.setErrorState(false);
        } else {
            this.mEditText.setErrorState(true);
            if (this.mEnableError) {
                this.mErrorText.setVisibility(0);
            }
        }
        this.mErrorText.setText(charSequence);
    }

    public COUIInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUIInputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOnEditTextChangeListener = null;
        this.mPathInterpolator = new COUIEaseInterpolator();
        this.mCountPaint = null;
        this.mEditLineColor = false;
        this.mCustomFormat = true;
        this.mUpdateRunnable = new Runnable() { // from class: com.coui.appcompat.edittext.COUIInputView.1
            @Override // java.lang.Runnable
            public void run() {
                COUIInputView cOUIInputView = COUIInputView.this;
                cOUIInputView.mEditText.setPaddingRelative(0, cOUIInputView.getEdittextPaddingTop(), COUIInputView.this.getEdittextPaddingEnd(), COUIInputView.this.getEdittextPaddingBottom());
                TextView textView = COUIInputView.this.mTitleTextView;
                textView.setPaddingRelative(textView.getPaddingStart(), COUIInputView.this.getTitlePaddingTop(), COUIInputView.this.mTitleTextView.getPaddingEnd(), COUIInputView.this.mTitleTextView.getPaddingBottom());
                UIUtil.setMargin(COUIInputView.this.mButtonLayout, 1, (COUIInputView.this.getEdittextPaddingTop() - COUIInputView.this.getEdittextPaddingBottom()) / 2);
            }
        };
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInputView, i, 0);
        this.mTitle = obtainStyledAttributes.getText(R$styleable.COUIInputView_couiTitle);
        this.mHint = obtainStyledAttributes.getText(R$styleable.COUIInputView_couiHint);
        this.mEnablePassword = obtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnablePassword, false);
        this.mPasswordType = obtainStyledAttributes.getInt(R$styleable.COUIInputView_couiPasswordType, 0);
        this.mEnableError = obtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnableError, false);
        this.mMaxCount = obtainStyledAttributes.getInt(R$styleable.COUIInputView_couiInputMaxCount, 0);
        this.mEnableInputCount = obtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEnableInputCount, false);
        this.mInputType = obtainStyledAttributes.getInt(R$styleable.COUIInputView_couiInputType, -1);
        this.mCustomFormat = obtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiInputCustomFormat, true);
        this.mEditLineColor = obtainStyledAttributes.getBoolean(R$styleable.COUIInputView_couiEditLineColor, false);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), (ViewGroup) this, true);
        this.mTitleTextView = (TextView) findViewById(R$id.title);
        this.mCountTextView = (TextView) findViewById(R$id.input_count);
        this.mErrorText = (TextView) findViewById(R$id.text_input_error);
        this.mButtonLayout = findViewById(R$id.button_layout);
        this.mEdittextContainer = (LinearLayout) findViewById(R$id.edittext_container);
        this.mDeleteButton = (ImageButton) findViewById(R$id.delete_button);
        this.mPasswordButton = (CheckBox) findViewById(R$id.checkbox_password);
        this.mDeleteIconMarginEndWithPsd = getResources().getDimensionPixelSize(R$dimen.coui_inputview_delete_button_margin_end_with_passwordicon);
        this.mTextMinHeightInInputView = getResources().getDimensionPixelOffset(R$dimen.coui_inputView_edittext_content_minheight);
        nowInit(context, attributeSet);
        initListener();
    }
}
