package com.coui.appcompat.picker;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.baidu.mapauto.auth.net.a;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.picker.COUINumberPicker;
import com.oplus.aiunit.vision.zm7;
import com.support.picker.R$array;
import com.support.picker.R$attr;
import com.support.picker.R$dimen;
import com.support.picker.R$id;
import com.support.picker.R$layout;
import com.support.picker.R$string;
import com.support.picker.R$style;
import com.support.picker.R$styleable;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes5.dex */
public class COUITimeLimitPicker extends FrameLayout {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final boolean DEFAULT_ENABLED_STATE = true;
    private static final int HOURS_IN_HALF_DAY = 12;
    private static final int LONGPRESS_UPDATE_INTERVAL = 100;
    private static final int MAX_MINUTE = 59;
    private static final int MIN_BACKGROUND_DIVIDER_HEIGHT = 1;
    private static final OnTimeChangedListener NO_OP_CHANGE_LISTENER = new OnTimeChangedListener() { // from class: com.coui.appcompat.picker.COUITimeLimitPicker.1
        @Override // com.coui.appcompat.picker.COUITimeLimitPicker.OnTimeChangedListener
        public void onTimeChanged(COUITimeLimitPicker cOUITimeLimitPicker, int i, int i2) {
        }
    };
    private final Button mAmPmButton;
    private final String[] mAmPmStrings;
    private int mBackgroundDividerHeight;
    private int mBackgroundLeft;
    private int mBackgroundRadius;
    private final COUINumberPicker mCOUIAmPmSpinner;
    private final COUINumberPicker mCOUIHourSpinner;
    private final COUINumberPicker mCOUIMinuteSpinner;
    private Context mContext;
    private Locale mCurrentLocale;
    private TextView mHourText;
    private boolean mIs24HourView;
    private boolean mIsAm;
    private boolean mIsEnabled;
    int mLeftPickerPosition;
    private int mMaxWidth;
    private TextView mMinuteText;
    private OnTimeChangedListener mOnTimeChangedListener;
    private LinearLayout mPickerLayout;
    int mRightPickerPosition;
    private Calendar mTempCalendar;

    /* loaded from: classes5.dex */
    public interface OnTimeChangedListener {
        void onTimeChanged(COUITimeLimitPicker cOUITimeLimitPicker, int i, int i2);
    }

    public COUITimeLimitPicker(Context context) {
        this(context, null);
    }

    /* access modifiers changed from: private */
    public void announceForAccessibility() {
        String str;
        String str2;
        if (this.mIsAm) {
            str = this.mAmPmStrings[0];
        } else {
            str = this.mAmPmStrings[1];
        }
        if (this.mIs24HourView) {
            str2 = this.mCOUIHourSpinner.getCurrentText() + this.mContext.getString(R$string.coui_hour_abbreviation) + "," + this.mCOUIMinuteSpinner.getCurrentText() + this.mContext.getString(R$string.coui_minute_abbreviation);
        } else {
            StringBuilder b = zm7.b(str, ",");
            b.append(this.mCOUIHourSpinner.getCurrentText());
            b.append(this.mContext.getString(R$string.coui_hour_abbreviation));
            b.append(",");
            b.append(this.mCOUIMinuteSpinner.getCurrentText());
            b.append(this.mContext.getString(R$string.coui_minute_abbreviation));
            str2 = b.toString();
        }
        announceForAccessibility(str2);
    }

    private void measureChildConstrained(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
    }

    /* access modifiers changed from: private */
    public void onTimeChanged() {
        OnTimeChangedListener onTimeChangedListener = this.mOnTimeChangedListener;
        if (onTimeChangedListener != null) {
            onTimeChangedListener.onTimeChanged(this, getCurrentHour().intValue(), getCurrentMinute().intValue());
        }
    }

    private void reorderSpinners() {
        COUINumberPicker cOUINumberPicker;
        if (!DateFormat.getBestDateTimePattern(Locale.getDefault(), "hm").startsWith(a.b) && (cOUINumberPicker = this.mCOUIAmPmSpinner) != null) {
            ViewGroup viewGroup = (ViewGroup) cOUINumberPicker.getParent();
            viewGroup.removeView(this.mCOUIAmPmSpinner);
            viewGroup.addView(this.mCOUIAmPmSpinner);
        }
    }

    private void setCurrentLocale(Locale locale) {
        if (!locale.equals(this.mCurrentLocale)) {
            this.mCurrentLocale = locale;
            this.mTempCalendar = Calendar.getInstance(locale);
        }
    }

    /* access modifiers changed from: private */
    public void updateAmPmControl() {
        if (is24HourView()) {
            COUINumberPicker cOUINumberPicker = this.mCOUIAmPmSpinner;
            if (cOUINumberPicker != null) {
                cOUINumberPicker.setVisibility(8);
            } else {
                this.mAmPmButton.setVisibility(8);
            }
        } else {
            int i = !this.mIsAm ? 1 : 0;
            COUINumberPicker cOUINumberPicker2 = this.mCOUIAmPmSpinner;
            if (cOUINumberPicker2 != null) {
                cOUINumberPicker2.setValue(i);
                this.mCOUIAmPmSpinner.setVisibility(0);
                return;
            }
            this.mAmPmButton.setText(this.mAmPmStrings[i]);
            this.mAmPmButton.setVisibility(0);
        }
    }

    private void updateHourControl() {
        if (is24HourView()) {
            this.mCOUIHourSpinner.setMinValue(0);
            this.mCOUIHourSpinner.setMaxValue(23);
            this.mCOUIHourSpinner.setTwoDigitFormatter();
        } else {
            this.mCOUIHourSpinner.setMinValue(1);
            this.mCOUIHourSpinner.setMaxValue(12);
        }
        this.mCOUIHourSpinner.setWrapSelectorWheel(true);
        this.mCOUIMinuteSpinner.setWrapSelectorWheel(true);
    }

    @Override // android.view.View, android.view.ViewGroup
    public void dispatchDraw(Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(this.mCOUIHourSpinner.getBackgroundColor());
        int height = (int) ((((float) getHeight()) / 2.0f) - ((float) this.mBackgroundRadius));
        canvas.drawRect((float) this.mBackgroundLeft, (float) height, (float) (getWidth() - this.mBackgroundLeft), (float) (height + this.mBackgroundDividerHeight), paint);
        int height2 = (int) ((((float) getHeight()) / 2.0f) + ((float) this.mBackgroundRadius));
        canvas.drawRect((float) this.mBackgroundLeft, (float) height2, (float) (getWidth() - this.mBackgroundLeft), (float) (height2 + this.mBackgroundDividerHeight), paint);
        super.dispatchDraw(canvas);
    }

    public COUINumberPicker getAmPmSpinner() {
        return this.mCOUIAmPmSpinner;
    }

    @Override // android.view.View
    public int getBaseline() {
        return this.mCOUIHourSpinner.getBaseline();
    }

    public Integer getCurrentHour() {
        int value = this.mCOUIHourSpinner.getValue();
        if (is24HourView()) {
            return Integer.valueOf(value);
        }
        if (this.mIsAm) {
            return Integer.valueOf(value % 12);
        }
        return Integer.valueOf((value % 12) + 12);
    }

    public Integer getCurrentMinute() {
        return Integer.valueOf(this.mCOUIMinuteSpinner.getValue());
    }

    public COUINumberPicker getHourSpinner() {
        return this.mCOUIHourSpinner;
    }

    public COUINumberPicker getMinuteSpinner() {
        return this.mCOUIMinuteSpinner;
    }

    public boolean is24HourView() {
        return this.mIs24HourView;
    }

    @Override // android.view.View
    public boolean isEnabled() {
        return this.mIsEnabled;
    }

    public boolean isLayoutRtl() {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setCurrentLocale(configuration.locale);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.mMaxWidth;
        if (i3 > 0 && size > i3) {
            size = i3;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, mode);
        this.mLeftPickerPosition = -1;
        for (int i4 = 0; i4 < this.mPickerLayout.getChildCount(); i4++) {
            View childAt = this.mPickerLayout.getChildAt(i4);
            if ((childAt instanceof COUINumberPicker) && childAt.getVisibility() == 0) {
                if (this.mLeftPickerPosition == -1) {
                    this.mLeftPickerPosition = i4;
                }
                this.mRightPickerPosition = i4;
                ((COUINumberPicker) childAt).clearNumberPickerPadding();
                measureChildConstrained(childAt, i, i2);
                size -= childAt.getMeasuredWidth();
            }
        }
        int i5 = size / 2;
        if (isLayoutRtl()) {
            int i6 = this.mLeftPickerPosition;
            this.mLeftPickerPosition = this.mRightPickerPosition;
            this.mRightPickerPosition = i6;
        }
        if (this.mPickerLayout.getChildAt(this.mLeftPickerPosition) instanceof COUINumberPicker) {
            ((COUINumberPicker) this.mPickerLayout.getChildAt(this.mLeftPickerPosition)).setNumberPickerPaddingLeft(i5);
        }
        if (this.mPickerLayout.getChildAt(this.mRightPickerPosition) instanceof COUINumberPicker) {
            ((COUINumberPicker) this.mPickerLayout.getChildAt(this.mRightPickerPosition)).setNumberPickerPaddingRight(i5);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentHour(Integer.valueOf(savedState.getHour()));
        setCurrentMinute(Integer.valueOf(savedState.getMinute()));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), getCurrentHour().intValue(), getCurrentMinute().intValue());
    }

    public void refresh() {
        COUINumberPicker cOUINumberPicker = this.mCOUIHourSpinner;
        if (cOUINumberPicker != null) {
            cOUINumberPicker.refresh();
        }
        COUINumberPicker cOUINumberPicker2 = this.mCOUIMinuteSpinner;
        if (cOUINumberPicker2 != null) {
            cOUINumberPicker2.refresh();
        }
        COUINumberPicker cOUINumberPicker3 = this.mCOUIAmPmSpinner;
        if (cOUINumberPicker3 != null) {
            cOUINumberPicker3.refresh();
        }
    }

    public void scrollForceFinished() {
        COUINumberPicker cOUINumberPicker = this.mCOUIHourSpinner;
        if (cOUINumberPicker != null) {
            cOUINumberPicker.scrollForceFinished();
        }
        COUINumberPicker cOUINumberPicker2 = this.mCOUIMinuteSpinner;
        if (cOUINumberPicker2 != null) {
            cOUINumberPicker2.scrollForceFinished();
        }
        COUINumberPicker cOUINumberPicker3 = this.mCOUIAmPmSpinner;
        if (cOUINumberPicker3 != null) {
            cOUINumberPicker3.scrollForceFinished();
        }
    }

    public void setCurrentData(Integer num, @NonNull Integer num2) {
        if (!num2.equals(getCurrentMinute()) || !num.equals(getCurrentHour())) {
            int intValue = num.intValue();
            if (!is24HourView()) {
                if (num.intValue() >= 12) {
                    this.mIsAm = false;
                    if (num.intValue() > 12) {
                        intValue = num.intValue() - 12;
                    }
                } else {
                    this.mIsAm = true;
                    if (num.intValue() == 0) {
                        intValue = 12;
                    }
                }
                updateAmPmControl();
            }
            this.mCOUIHourSpinner.setValue(intValue);
            this.mCOUIMinuteSpinner.setValue(num2.intValue());
            onTimeChanged();
        }
    }

    public void setCurrentHour(Integer num) {
        if (num != null && num.intValue() != getCurrentHour().intValue()) {
            if (!is24HourView()) {
                if (num.intValue() >= 12) {
                    this.mIsAm = false;
                    if (num.intValue() > 12) {
                        num = Integer.valueOf(num.intValue() - 12);
                    }
                } else {
                    this.mIsAm = true;
                    if (num.intValue() == 0) {
                        num = 12;
                    }
                }
                updateAmPmControl();
            }
            this.mCOUIHourSpinner.setValue(num.intValue());
            onTimeChanged();
        }
    }

    public void setCurrentMinute(@NonNull Integer num) {
        if (!num.equals(getCurrentMinute())) {
            this.mCOUIMinuteSpinner.setValue(num.intValue());
            onTimeChanged();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (this.mIsEnabled != z) {
            super.setEnabled(z);
            this.mCOUIMinuteSpinner.setEnabled(z);
            this.mCOUIHourSpinner.setEnabled(z);
            COUINumberPicker cOUINumberPicker = this.mCOUIAmPmSpinner;
            if (cOUINumberPicker != null) {
                cOUINumberPicker.setEnabled(z);
            } else {
                this.mAmPmButton.setEnabled(z);
            }
            this.mIsEnabled = z;
        }
    }

    public void setIs24HourView(Boolean bool) {
        if (this.mIs24HourView != bool.booleanValue()) {
            int intValue = getCurrentHour().intValue();
            this.mIs24HourView = bool.booleanValue();
            updateHourControl();
            setCurrentHour(Integer.valueOf(intValue));
            updateAmPmControl();
            this.mCOUIHourSpinner.requestLayout();
        }
    }

    public void setNormalTextColor(int i) {
        COUINumberPicker cOUINumberPicker = this.mCOUIHourSpinner;
        if (cOUINumberPicker != null) {
            cOUINumberPicker.setNormalTextColor(i);
        }
        COUINumberPicker cOUINumberPicker2 = this.mCOUIMinuteSpinner;
        if (cOUINumberPicker2 != null) {
            cOUINumberPicker2.setNormalTextColor(i);
        }
        COUINumberPicker cOUINumberPicker3 = this.mCOUIAmPmSpinner;
        if (cOUINumberPicker3 != null) {
            cOUINumberPicker3.setNormalTextColor(i);
        }
    }

    public void setOnTimeChangedListener(OnTimeChangedListener onTimeChangedListener) {
        this.mOnTimeChangedListener = onTimeChangedListener;
    }

    public void setRowNumber(int i) {
        COUINumberPicker cOUINumberPicker;
        if (i > 0 && (cOUINumberPicker = this.mCOUIHourSpinner) != null && this.mCOUIMinuteSpinner != null && this.mCOUIAmPmSpinner != null) {
            cOUINumberPicker.setPickerRowNumber(i);
            this.mCOUIMinuteSpinner.setPickerRowNumber(i);
            this.mCOUIAmPmSpinner.setPickerRowNumber(i);
        }
    }

    public void setTextVisibility(boolean z) {
        if (z) {
            this.mMinuteText.setVisibility(0);
            this.mHourText.setVisibility(0);
            return;
        }
        this.mMinuteText.setVisibility(8);
        this.mHourText.setVisibility(8);
    }

    public void setUnitVisible(boolean z) {
        if (z) {
            this.mCOUIHourSpinner.setUnitText(getContext().getString(R$string.coui_hour_abbreviation));
            this.mCOUIMinuteSpinner.setUnitText(getContext().getString(R$string.coui_minute_abbreviation));
            return;
        }
        this.mCOUIHourSpinner.setUnitText("");
        this.mCOUIMinuteSpinner.setUnitText("");
    }

    public void setVibrateIntensity(float f) {
        this.mCOUIHourSpinner.setVibrateIntensity(f);
        this.mCOUIMinuteSpinner.setVibrateIntensity(f);
        this.mCOUIAmPmSpinner.setVibrateIntensity(f);
    }

    public void setVibrateLevel(int i) {
        this.mCOUIHourSpinner.setVibrateLevel(i);
        this.mCOUIMinuteSpinner.setVibrateLevel(i);
        this.mCOUIAmPmSpinner.setVibrateLevel(i);
    }

    /* loaded from: classes5.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.coui.appcompat.picker.COUITimeLimitPicker.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        private final int mHour;
        private final int mMinute;

        public int getHour() {
            return this.mHour;
        }

        public int getMinute() {
            return this.mMinute;
        }

        @Override // android.view.View.BaseSavedState, android.os.Parcelable, android.view.AbsSavedState
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mHour);
            parcel.writeInt(this.mMinute);
        }

        private SavedState(Parcelable parcelable, int i, int i2) {
            super(parcelable);
            this.mHour = i;
            this.mMinute = i2;
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.mHour = parcel.readInt();
            this.mMinute = parcel.readInt();
        }
    }

    public COUITimeLimitPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiTimePickerStyle);
    }

    public COUITimeLimitPicker(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.TimePickerStyle);
    }

    public COUITimeLimitPicker(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mLeftPickerPosition = -1;
        this.mRightPickerPosition = -1;
        this.mIsEnabled = true;
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        setCurrentLocale(Locale.getDefault());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPickersCommonAttrs, i, i2);
        this.mMaxWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIPickersCommonAttrs_couiPickersMaxWidth, 0);
        obtainStyledAttributes.recycle();
        this.mBackgroundDividerHeight = Math.max(getResources().getDimensionPixelOffset(R$dimen.coui_number_picker_background_divider_height), 1);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R$layout.coui_time_limit_picker, (ViewGroup) this, true);
        this.mMinuteText = (TextView) findViewById(R$id.coui_timepicker_minute_text);
        this.mHourText = (TextView) findViewById(R$id.coui_timepicker_hour_text);
        COUINumberPicker cOUINumberPicker = (COUINumberPicker) findViewById(R$id.hour);
        this.mCOUIHourSpinner = cOUINumberPicker;
        cOUINumberPicker.setOnValueChangedListener(new COUINumberPicker.OnValueChangeListener() { // from class: com.coui.appcompat.picker.COUITimeLimitPicker.2
            @Override // com.coui.appcompat.picker.COUINumberPicker.OnValueChangeListener
            public void onValueChange(COUINumberPicker cOUINumberPicker2, int i3, int i4) {
                COUITimeLimitPicker.this.onTimeChanged();
            }
        });
        cOUINumberPicker.setOnScrollingStopListener(new COUINumberPicker.OnScrollingStopListener() { // from class: com.coui.appcompat.picker.COUITimeLimitPicker.3
            @Override // com.coui.appcompat.picker.COUINumberPicker.OnScrollingStopListener
            public void onScrollingStop() {
                COUITimeLimitPicker.this.announceForAccessibility();
            }
        });
        cOUINumberPicker.setUnitText("");
        this.mMinuteText.setTextAlignment(5);
        this.mHourText.setTextAlignment(5);
        this.mPickerLayout = (LinearLayout) findViewById(R$id.time_pickers);
        COUINumberPicker cOUINumberPicker2 = (COUINumberPicker) findViewById(R$id.minute);
        this.mCOUIMinuteSpinner = cOUINumberPicker2;
        cOUINumberPicker2.setTwoDigitFormatter();
        cOUINumberPicker2.setMinValue(0);
        cOUINumberPicker2.setMaxValue(59);
        cOUINumberPicker2.setUnitText("");
        cOUINumberPicker2.setOnLongPressUpdateInterval(100);
        cOUINumberPicker2.setOnValueChangedListener(new COUINumberPicker.OnValueChangeListener() { // from class: com.coui.appcompat.picker.COUITimeLimitPicker.4
            @Override // com.coui.appcompat.picker.COUINumberPicker.OnValueChangeListener
            public void onValueChange(COUINumberPicker cOUINumberPicker3, int i3, int i4) {
                COUITimeLimitPicker.this.onTimeChanged();
            }
        });
        cOUINumberPicker2.setOnScrollingStopListener(new COUINumberPicker.OnScrollingStopListener() { // from class: com.coui.appcompat.picker.COUITimeLimitPicker.5
            @Override // com.coui.appcompat.picker.COUINumberPicker.OnScrollingStopListener
            public void onScrollingStop() {
                COUITimeLimitPicker.this.announceForAccessibility();
            }
        });
        String[] stringArray = getContext().getResources().getStringArray(R$array.coui_time_picker_ampm);
        this.mAmPmStrings = stringArray;
        View findViewById = findViewById(R$id.amPm);
        if (findViewById instanceof Button) {
            this.mCOUIAmPmSpinner = null;
            Button button = (Button) findViewById;
            this.mAmPmButton = button;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.picker.COUITimeLimitPicker.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    view.requestFocus();
                    COUITimeLimitPicker cOUITimeLimitPicker = COUITimeLimitPicker.this;
                    cOUITimeLimitPicker.mIsAm = !cOUITimeLimitPicker.mIsAm;
                    COUITimeLimitPicker.this.updateAmPmControl();
                }
            });
        } else {
            this.mAmPmButton = null;
            COUINumberPicker cOUINumberPicker3 = (COUINumberPicker) findViewById;
            this.mCOUIAmPmSpinner = cOUINumberPicker3;
            cOUINumberPicker3.setMinValue(0);
            cOUINumberPicker3.setMaxValue(1);
            cOUINumberPicker3.setDisplayedValues(stringArray);
            cOUINumberPicker3.setOnValueChangedListener(new COUINumberPicker.OnValueChangeListener() { // from class: com.coui.appcompat.picker.COUITimeLimitPicker.7
                @Override // com.coui.appcompat.picker.COUINumberPicker.OnValueChangeListener
                public void onValueChange(COUINumberPicker cOUINumberPicker4, int i3, int i4) {
                    cOUINumberPicker4.requestFocus();
                    COUITimeLimitPicker cOUITimeLimitPicker = COUITimeLimitPicker.this;
                    cOUITimeLimitPicker.mIsAm = !cOUITimeLimitPicker.mIsAm;
                    COUITimeLimitPicker.this.updateAmPmControl();
                    COUITimeLimitPicker.this.onTimeChanged();
                }
            });
            cOUINumberPicker3.setOnScrollingStopListener(new COUINumberPicker.OnScrollingStopListener() { // from class: com.coui.appcompat.picker.COUITimeLimitPicker.8
                @Override // com.coui.appcompat.picker.COUINumberPicker.OnScrollingStopListener
                public void onScrollingStop() {
                    COUITimeLimitPicker.this.announceForAccessibility();
                }
            });
        }
        updateHourControl();
        updateAmPmControl();
        setOnTimeChangedListener(NO_OP_CHANGE_LISTENER);
        setCurrentHour(Integer.valueOf(this.mTempCalendar.get(11)));
        setCurrentMinute(Integer.valueOf(this.mTempCalendar.get(12)));
        if (!isEnabled()) {
            setEnabled(false);
        }
        reorderSpinners();
        if (cOUINumberPicker.isAccessibilityEnable()) {
            cOUINumberPicker.addTalkbackSuffix(context.getString(R$string.coui_hour_abbreviation));
            cOUINumberPicker2.addTalkbackSuffix(context.getString(R$string.coui_minute_abbreviation));
        }
        this.mBackgroundRadius = context.getResources().getDimensionPixelOffset(R$dimen.coui_selected_background_radius);
        this.mBackgroundLeft = context.getResources().getDimensionPixelOffset(R$dimen.coui_selected_background_horizontal_padding);
        setImportantForAccessibility(1);
        this.mContext = context;
    }
}
