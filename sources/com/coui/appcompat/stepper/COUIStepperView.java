package com.coui.appcompat.stepper;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.state.COUIMaskEffectDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;
import com.coui.appcompat.state.COUIStrokeDrawable;
import com.coui.appcompat.stepper.COUIStepperView;
import com.oplus.aiunit.vision.am2;
import com.oplus.aiunit.vision.bm2;
import com.support.stepper.R$attr;
import com.support.stepper.R$dimen;
import com.support.stepper.R$id;
import com.support.stepper.R$layout;
import com.support.stepper.R$style;
import com.support.stepper.R$styleable;
import java.util.Observable;
import java.util.Observer;

/* loaded from: classes5.dex */
public class COUIStepperView extends ConstraintLayout implements IStepper, Observer {
    private final String TAG;
    private Context mContext;
    private OnStepChangeListener mListener;
    private ImageView mMinusImage;
    private LongPressProxy mMinusLongPressProxy;
    private final Runnable mMinusRunnable;
    private ImageView mPlusImage;
    private LongPressProxy mPlusLongPressProxy;
    private final Runnable mPlusRunnable;
    private ObservableStep mStep;
    private int mStyle;
    private int mUnit;
    private TextView mValueText;

    public COUIStepperView(@NonNull Context context) {
        this(context, null);
    }

    private void configEffectDrawableForButton() {
        configEffectDrawableForButton(this.mMinusImage, this.mMinusLongPressProxy);
        configEffectDrawableForButton(this.mPlusImage, this.mPlusLongPressProxy);
    }

    private int getNumForMaxWidth() {
        int i = 1;
        float f = 0.0f;
        for (int i2 = 0; i2 < 10; i2++) {
            float measureText = this.mValueText.getPaint().measureText(String.valueOf(i2));
            if (measureText > f) {
                i = i2;
                f = measureText;
            }
        }
        return i;
    }

    private void initAttr(TypedArray typedArray) {
        try {
            int resourceId = typedArray.getResourceId(R$styleable.COUIStepperView_couiStepperTextStyle, 0);
            int resourceId2 = typedArray.getResourceId(R$styleable.COUIStepperView_couiStepperPlusImage, 0);
            int resourceId3 = typedArray.getResourceId(R$styleable.COUIStepperView_couiStepperMinusImage, 0);
            if (resourceId != 0) {
                this.mValueText.setTextAppearance(resourceId);
            }
            if (resourceId2 != 0) {
                this.mPlusImage.setImageDrawable(ContextCompat.getDrawable(getContext(), resourceId2));
            }
            if (resourceId3 != 0) {
                this.mMinusImage.setImageDrawable(ContextCompat.getDrawable(getContext(), resourceId3));
            }
            configEffectDrawableForButton();
        } catch (Resources.NotFoundException e) {
            Log.e("COUIStepperView", e.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$configEffectDrawableForButton$2(COUIStateEffectDrawable cOUIStateEffectDrawable, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            cOUIStateEffectDrawable.setTouched(true);
        }
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            cOUIStateEffectDrawable.setTouched(false);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        performHapticFeedback(308, 0);
        plus();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        performHapticFeedback(308, 0);
        minus();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getCurStep() {
        return this.mStep.getStep();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getMaximum() {
        return this.mStep.getMaximum();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getMinimum() {
        return this.mStep.getMinimum();
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public int getUnit() {
        return this.mUnit;
    }

    public void init(@Nullable AttributeSet attributeSet, int i) {
        int i2 = R$style.COUIStepperViewDefStyle;
        this.mStyle = i2;
        LayoutInflater.from(getContext()).inflate(R$layout.coui_stepper_view, this);
        this.mPlusImage = (ImageView) findViewById(R$id.plus);
        this.mMinusImage = (ImageView) findViewById(R$id.minus);
        this.mValueText = (TextView) findViewById(R$id.indicator);
        this.mPlusLongPressProxy = new LongPressProxy(this.mPlusImage, this.mPlusRunnable);
        this.mMinusLongPressProxy = new LongPressProxy(this.mMinusImage, this.mMinusRunnable);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIStepperView, i, i2);
        int i3 = obtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiMaximum, ObservableStep.MAX_VALUE);
        int i4 = obtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiMinimum, ObservableStep.MIN_VALUE);
        int i5 = obtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiDefStep, 0);
        this.mUnit = obtainStyledAttributes.getInt(R$styleable.COUIStepperView_couiUnit, 1);
        initAttr(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        ObservableStep observableStep = new ObservableStep();
        this.mStep = observableStep;
        observableStep.addObserver(this);
        setMaximum(i3);
        setMinimum(i4);
        setCurStep(i5);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void minus() {
        ObservableStep observableStep = this.mStep;
        observableStep.setStep(observableStep.getStep() - getUnit());
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int numForMaxWidth = getNumForMaxWidth();
        String[] split = String.valueOf(getMaximum()).split("");
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < split.length; i3++) {
            sb.append(numForMaxWidth);
        }
        this.mValueText.setWidth(Math.round(this.mValueText.getPaint().measureText(sb.toString())));
        super.onMeasure(i, i2);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void plus() {
        ObservableStep observableStep = this.mStep;
        observableStep.setStep(getUnit() + observableStep.getStep());
    }

    public void refresh() {
        TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(null, R$styleable.COUIStepperView, 0, this.mStyle);
        if (obtainStyledAttributes != null) {
            initAttr(obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }
    }

    public void release() {
        this.mPlusLongPressProxy.release();
        this.mMinusLongPressProxy.release();
        this.mStep.deleteObservers();
        this.mListener = null;
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setCurStep(int i) {
        this.mStep.setStep(i);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setMaximum(int i) {
        this.mStep.setMaximum(i);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setMinimum(int i) {
        this.mStep.setMinimum(i);
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setOnStepChangeListener(OnStepChangeListener onStepChangeListener) {
        this.mListener = onStepChangeListener;
    }

    @Override // com.coui.appcompat.stepper.IStepper
    public void setUnit(int i) {
        this.mUnit = i;
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        boolean z;
        int step = ((ObservableStep) observable).getStep();
        int intValue = ((Integer) obj).intValue();
        ImageView imageView = this.mPlusImage;
        boolean z2 = true;
        if (step >= getMaximum() || !isEnabled()) {
            z = false;
        } else {
            z = true;
        }
        imageView.setEnabled(z);
        ImageView imageView2 = this.mMinusImage;
        if (step <= getMinimum() || !isEnabled()) {
            z2 = false;
        }
        imageView2.setEnabled(z2);
        this.mValueText.setText(String.valueOf(step));
        OnStepChangeListener onStepChangeListener = this.mListener;
        if (onStepChangeListener != null) {
            onStepChangeListener.onStepChanged(step, intValue);
        }
    }

    public COUIStepperView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiStepperViewStyle);
    }

    public COUIStepperView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "COUIStepperView";
        this.mPlusRunnable = new am2(this, 0);
        this.mMinusRunnable = new bm2(this, 0);
        this.mContext = context;
        init(attributeSet, i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void configEffectDrawableForButton(ImageView imageView, LongPressProxy longPressProxy) {
        float dimension = getContext().getResources().getDimension(R$dimen.stepper_button_size);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        RectF rectF = new RectF(0.0f, 0.0f, dimension, dimension);
        shapeDrawable.getPaint().setColor(COUIContextUtil.getAttrColor(getContext(), com.support.appcompat.R$attr.couiColorPressBackground));
        int i = (int) dimension;
        shapeDrawable.setBounds(0, 0, i, i);
        COUIMaskEffectDrawable cOUIMaskEffectDrawable = new COUIMaskEffectDrawable(getContext(), 0);
        float f = dimension / 2.0f;
        cOUIMaskEffectDrawable.setMaskRect(rectF, f, f);
        COUIStrokeDrawable cOUIStrokeDrawable = new COUIStrokeDrawable(getContext());
        cOUIStrokeDrawable.setStrokeRect(rectF, f, f);
        COUIStateEffectDrawable cOUIStateEffectDrawable = new COUIStateEffectDrawable(new Drawable[]{shapeDrawable, cOUIMaskEffectDrawable, cOUIStrokeDrawable});
        cOUIStateEffectDrawable.enableScaleEffect(imageView, 2);
        imageView.setBackground(cOUIStateEffectDrawable);
        longPressProxy.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.cm2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return COUIStepperView.lambda$configEffectDrawableForButton$2(COUIStateEffectDrawable.this, view, motionEvent);
            }
        });
    }
}
