package com.coui.appcompat.edittext;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.roundRect.COUIShapePath;
import com.support.appcompat.R$attr;
import com.support.input.R$color;
import com.support.input.R$dimen;
import com.support.input.R$id;
import com.support.input.R$layout;
import com.support.input.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes5.dex */
public class COUICodeInputView extends RelativeLayout {
    private final int CELL_COUNT;
    private final int DEFAULT_SCREEN_WIDTH_DP;
    private List<CodeItemView> codeViews;
    private List<String> codes;
    private int mCellCount;
    private int mCellHeight;
    private int mCellMarginHorizontal;
    private int mCellWidth;
    private LinearLayout mCodeViewsContainer;
    private int mCodeViewsContainerMarginHorizontal;
    private EditText mEditText;
    private boolean mIsEnableSecurity;
    private int mMaxCellMarginHorizontal;
    private int mMinCellMarginHorizontal;
    private UpdateItemWidthRunnable mUpdateItemWidthRunnable;
    private OnInputListener onInputListener;

    /* loaded from: classes5.dex */
    public static class CodeItemView extends View {
        private boolean mIsEnableSecurity;
        private boolean mIsSelected;
        private int mTextSize = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_text_size);
        private int mRadius = COUIContextUtil.getAttrDimens(getContext(), R$attr.couiRoundCornerS);
        private int strokeWidth = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_stroke_width);
        private int mCircleRadius = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_security_circle_radius);
        private int mCircleColor = COUIContextUtil.getColor(getContext(), R$color.coui_code_input_security_circle_color);
        private TextPaint mNumberTextPaint = new TextPaint();
        private Paint mPaint = new Paint();
        private Paint mStrokePaint = new Paint();
        private Paint mCirclePaint = new Paint();
        private Path mPath = new Path();
        private String mNumber = "";
        private COUICodeInputHelper codeInputHelper = new COUICodeInputHelper(this);

        public CodeItemView(Context context) {
            super(context);
            this.mNumberTextPaint.setTextSize((float) this.mTextSize);
            this.mNumberTextPaint.setAntiAlias(true);
            this.mNumberTextPaint.setColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPrimaryNeutral));
            this.mPaint.setColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorCardBackground));
            this.mStrokePaint.setColor(COUIContextUtil.getAttrColor(getContext(), R$attr.couiColorPrimary));
            this.mStrokePaint.setStyle(Paint.Style.STROKE);
            this.mStrokePaint.setStrokeWidth((float) this.strokeWidth);
            this.mCirclePaint.setColor(this.mCircleColor);
            this.mCirclePaint.setAntiAlias(true);
        }

        private float getDrawTextStartX(int i, String str) {
            return ((float) (i / 2)) - (this.mNumberTextPaint.measureText(str) / 2.0f);
        }

        private float getDrawTextStartY(int i) {
            Paint.FontMetricsInt fontMetricsInt = this.mNumberTextPaint.getFontMetricsInt();
            return (float) ((i / 2) - ((fontMetricsInt.descent + fontMetricsInt.ascent) / 2));
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            float f;
            float f2;
            int width = getWidth();
            int height = getHeight();
            Path roundRectPath = COUIShapePath.getRoundRectPath(this.mPath, new RectF(0.0f, 0.0f, (float) width, (float) height), (float) this.mRadius);
            this.mPath = roundRectPath;
            canvas.drawPath(roundRectPath, this.mPaint);
            if (this.mIsSelected || this.codeInputHelper.isInboxAnimatorRuning()) {
                int i = this.strokeWidth >> 1;
                float f3 = (float) i;
                RectF rectF = new RectF(f3, f3, (float) (width - i), (float) (height - i));
                this.mStrokePaint.setAlpha((int) (this.codeInputHelper.getCurrentInboxAlpha() * 255.0f));
                Path roundRectPath2 = COUIShapePath.getRoundRectPath(this.mPath, rectF, (float) this.mRadius);
                this.mPath = roundRectPath2;
                canvas.drawPath(roundRectPath2, this.mStrokePaint);
            }
            if (TextUtils.isEmpty(this.mNumber) && !this.codeInputHelper.isNumberAnimatorRuning()) {
                return;
            }
            if (this.mIsEnableSecurity) {
                canvas.drawCircle((float) (width / 2), (float) (height / 2), (float) this.mCircleRadius, this.mCirclePaint);
            } else if (this.codeInputHelper.isNumberAnimatorRuning()) {
                float currentNumberAlpha = this.codeInputHelper.getCurrentNumberAlpha();
                String str = this.mNumber;
                this.mNumberTextPaint.setAlpha((int) (currentNumberAlpha * 255.0f));
                if (this.codeInputHelper.isCurrentNumberAppear()) {
                    f2 = getDrawTextStartX(width, str);
                    f = getDrawTextStartY(height);
                    float currentNumberScale = this.codeInputHelper.getCurrentNumberScale();
                    canvas.scale(currentNumberScale, currentNumberScale, f2, f);
                } else {
                    str = this.codeInputHelper.getAnimatorNumber();
                    f2 = getDrawTextStartX(width, str);
                    f = getDrawTextStartY(height);
                }
                canvas.drawText(str, f2, f, this.mNumberTextPaint);
            } else {
                float drawTextStartX = getDrawTextStartX(width, this.mNumber);
                float drawTextStartY = getDrawTextStartY(height);
                this.mNumberTextPaint.setAlpha(255);
                canvas.drawText(this.mNumber, drawTextStartX, drawTextStartY, this.mNumberTextPaint);
            }
        }

        public void setEnableSecurity(boolean z) {
            this.mIsEnableSecurity = z;
        }

        public void setIsSelected(boolean z) {
            if (z != this.mIsSelected) {
                this.codeInputHelper.startInboxAnimator(z);
            }
            this.mIsSelected = z;
        }

        public void setNumber(String str) {
            if (!this.mIsEnableSecurity) {
                if (!TextUtils.isEmpty(this.mNumber) && TextUtils.isEmpty(str)) {
                    this.codeInputHelper.startNumberAnimator(false, this.mNumber);
                } else if (TextUtils.isEmpty(this.mNumber) && !TextUtils.isEmpty(str)) {
                    this.codeInputHelper.startNumberAnimator(true, str);
                }
            }
            this.mNumber = str;
        }
    }

    /* loaded from: classes5.dex */
    public interface OnInputListener {
        void onInput();

        void onSuccess(String str);
    }

    /* loaded from: classes5.dex */
    public static class UpdateItemWidthRunnable implements Runnable {
        private View codeViewsContainer;

        private UpdateItemWidthRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.codeViewsContainer;
            if (view != null) {
                view.requestLayout();
                this.codeViewsContainer = null;
            }
        }

        public void setCodeViewsContainer(View view) {
            this.codeViewsContainer = view;
        }
    }

    public COUICodeInputView(Context context) {
        this(context, null);
    }

    /* access modifiers changed from: private */
    public void callBack() {
        if (this.onInputListener != null) {
            if (this.codes.size() == this.mCellCount) {
                this.onInputListener.onSuccess(getPhoneCode());
            } else {
                this.onInputListener.onInput();
            }
        }
    }

    private int getCellMarginHorizontal(int i, int i2) {
        int min = Math.min(Math.max(Math.round(((float) ((i - (this.codeViews.size() * i2)) - (this.mCodeViewsContainerMarginHorizontal * 2))) / ((float) ((this.codeViews.size() * 2) - 2))), this.mMinCellMarginHorizontal), this.mMaxCellMarginHorizontal);
        this.mCellMarginHorizontal = min;
        return min;
    }

    private void initResource() {
        this.mCellWidth = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_width);
        this.mCellMarginHorizontal = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_margin_horizontal);
        this.mCellHeight = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_height);
        this.mMaxCellMarginHorizontal = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_max_margin_horizontal);
        this.mMinCellMarginHorizontal = getResources().getDimensionPixelSize(R$dimen.coui_code_input_cell_min_margin_horizontal);
        this.mCodeViewsContainerMarginHorizontal = getResources().getDimensionPixelSize(R$dimen.coui_code_input_layout_margin_start);
    }

    private void initView(View view) {
        this.mCodeViewsContainer = (LinearLayout) view.findViewById(R$id.code_container_layout);
        for (int i = 0; i < this.mCellCount; i++) {
            CodeItemView codeItemView = new CodeItemView(getContext());
            codeItemView.setEnableSecurity(this.mIsEnableSecurity);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.mCellWidth, -1);
            layoutParams.setMarginStart(this.mCellMarginHorizontal);
            layoutParams.setMarginEnd(this.mCellMarginHorizontal);
            this.mCodeViewsContainer.addView(codeItemView, layoutParams);
            this.codeViews.add(codeItemView);
        }
        this.codeViews.get(0).setIsSelected(true);
        EditText editText = (EditText) view.findViewById(R$id.code_container_edittext);
        this.mEditText = editText;
        editText.requestFocus();
        this.mEditText.addTextChangedListener(new TextWatcher() { // from class: com.coui.appcompat.edittext.COUICodeInputView.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable != null && editable.length() > 0) {
                    COUICodeInputView.this.mEditText.setText("");
                    if (COUICodeInputView.this.codes.size() < COUICodeInputView.this.mCellCount) {
                        String trim = editable.toString().trim();
                        if (trim.length() > 1) {
                            if (trim.length() > COUICodeInputView.this.mCellCount) {
                                trim = trim.substring(0, COUICodeInputView.this.mCellCount);
                            }
                            List asList = Arrays.asList(trim.split(""));
                            COUICodeInputView.this.codes = new ArrayList(asList);
                        } else {
                            COUICodeInputView.this.codes.add(trim);
                        }
                    }
                    COUICodeInputView.this.updateViewsByCodesChange();
                    COUICodeInputView.this.callBack();
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }
        });
        this.mEditText.setOnKeyListener(new View.OnKeyListener() { // from class: com.coui.appcompat.edittext.COUICodeInputView.2
            @Override // android.view.View.OnKeyListener
            public boolean onKey(View view2, int i2, KeyEvent keyEvent) {
                COUICodeInputView cOUICodeInputView = COUICodeInputView.this;
                if (!cOUICodeInputView.isNotEmpty(cOUICodeInputView.codes) || i2 != 67 || keyEvent.getAction() != 0 || COUICodeInputView.this.codes.size() <= 0) {
                    return false;
                }
                COUICodeInputView.this.codes.remove(COUICodeInputView.this.codes.size() - 1);
                COUICodeInputView.this.updateViewsByCodesChange();
                COUICodeInputView.this.callBack();
                return true;
            }
        });
        this.mEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.coui.appcompat.edittext.COUICodeInputView.3
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view2, boolean z) {
                CodeItemView codeItemView2 = (CodeItemView) COUICodeInputView.this.codeViews.get(Math.min(COUICodeInputView.this.codes.size(), COUICodeInputView.this.mCellCount - 1));
                codeItemView2.setIsSelected(z);
                codeItemView2.invalidate();
            }
        });
    }

    /* access modifiers changed from: private */
    public boolean isNotEmpty(List<String> list) {
        if (list.isEmpty()) {
            return false;
        }
        return true;
    }

    private void setCodeItemWidth(int i) {
        double min = Math.min((double) getResources().getConfiguration().screenWidthDp, 360.0d) / 360.0d;
        int i2 = (int) (((double) this.mCellWidth) * min);
        int i3 = (int) (((double) this.mCellHeight) * min);
        this.mCellMarginHorizontal = getCellMarginHorizontal(i, i2);
        for (int i4 = 0; i4 < this.mCodeViewsContainer.getChildCount(); i4++) {
            View childAt = this.mCodeViewsContainer.getChildAt(i4);
            if (childAt != null && (childAt instanceof CodeItemView)) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                layoutParams.width = i2;
                layoutParams.height = i3;
                if (i4 == 0) {
                    layoutParams.setMarginStart(0);
                } else {
                    layoutParams.setMarginStart(this.mCellMarginHorizontal);
                }
                if (i4 == this.mCellCount - 1) {
                    layoutParams.setMarginEnd(0);
                } else {
                    layoutParams.setMarginEnd(this.mCellMarginHorizontal);
                }
                childAt.setLayoutParams(layoutParams);
            }
        }
        this.mUpdateItemWidthRunnable.setCodeViewsContainer(this.mCodeViewsContainer);
        post(this.mUpdateItemWidthRunnable);
    }

    /* access modifiers changed from: private */
    public void updateViewsByCodesChange() {
        String str;
        int size = this.codes.size();
        for (int i = 0; i < this.mCellCount; i++) {
            if (size > i) {
                str = this.codes.get(i);
            } else {
                str = "";
            }
            CodeItemView codeItemView = this.codeViews.get(i);
            codeItemView.setNumber(str);
            int i2 = this.mCellCount;
            boolean z = true;
            if (size == i2 && i == i2 - 1) {
                codeItemView.setIsSelected(true);
            } else {
                if (size != i) {
                    z = false;
                }
                codeItemView.setIsSelected(z);
            }
            codeItemView.invalidate();
        }
    }

    public void clearAll() {
        this.mEditText.setText("");
        this.codes.clear();
        updateViewsByCodesChange();
    }

    public String getPhoneCode() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.codes) {
            sb.append(str);
        }
        return sb.toString();
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        UpdateItemWidthRunnable updateItemWidthRunnable = this.mUpdateItemWidthRunnable;
        if (updateItemWidthRunnable != null) {
            removeCallbacks(updateItemWidthRunnable);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            setCodeItemWidth(i);
        }
    }

    public void setOnInputListener(OnInputListener onInputListener) {
        this.onInputListener = onInputListener;
    }

    public COUICodeInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUICodeInputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.CELL_COUNT = 6;
        this.DEFAULT_SCREEN_WIDTH_DP = 360;
        this.mIsEnableSecurity = false;
        this.codes = new ArrayList();
        this.codeViews = new ArrayList();
        this.mUpdateItemWidthRunnable = new UpdateItemWidthRunnable();
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICodeInputView, i, 0);
        this.mCellCount = obtainStyledAttributes.getInteger(R$styleable.COUICodeInputView_couiCodeInputCount, 6);
        this.mIsEnableSecurity = obtainStyledAttributes.getBoolean(R$styleable.COUICodeInputView_couiEnableSecurityInput, false);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(context).inflate(R$layout.coui_phone_code_layout, this);
        initResource();
        initView(inflate);
    }
}
