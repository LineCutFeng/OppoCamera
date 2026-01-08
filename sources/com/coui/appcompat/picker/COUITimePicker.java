package com.coui.appcompat.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.picker.COUINumberPicker;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.wdo;
import com.support.picker.R$array;
import com.support.picker.R$attr;
import com.support.picker.R$dimen;
import com.support.picker.R$id;
import com.support.picker.R$layout;
import com.support.picker.R$string;
import com.support.picker.R$style;
import com.support.picker.R$styleable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes5.dex */
public class COUITimePicker extends FrameLayout {
    private static final int HOURS_OF_A_DAY = 23;
    private static final int HOURS_OF_HALF_DAY = 12;
    private static final int LEAPYEAR_STEP_FOUR = 4;
    private static final int LEAPYEAR_STEP_FOUR_HUN = 400;
    private static final int LEAPYEAR_STEP_HUN = 100;
    private static final long MILLISECOND_A_DAY = 86400000;
    private static final int MINUTES_OF_A_HOUR = 59;
    private static final int MINUTES_STEP = 5;
    private static final int MIN_BACKGROUND_DIVIDER_HEIGHT = 1;
    private static final int START_YEAR = 1900;
    private static final String TAG = "COUITimePicker";
    private static final int TOTAL_YEAR = 100;
    private static final int YEAR_AMOUNT_LEAP = 366;
    private static final int YEAR_AMOUNT_NOT_LEAP = 365;
    private Format f;
    private int mAmPm;
    private int mBackgroundDividerHeight;
    private int mBackgroundLeft;
    private int mBackgroundRadius;
    private Calendar mCalendar;
    private Context mContext;
    private String[] mDateNamesTemp;
    private Calendar mDefaultCalendar;
    private Date mEndDate;
    private boolean mIsMinuteFiveStep;
    int mLeftPickerPosition;
    private int mMaxWidth;
    private OnTimeChangeListener mOnTimeChangeListener;
    private SimpleDateFormat mOutformatter;
    private COUINumberPicker mPickerAmPm;
    private COUINumberPicker mPickerDate;
    private COUINumberPicker mPickerHour;
    private LinearLayout mPickerLayout;
    private COUINumberPicker mPickerMinute;
    int mRightPickerPosition;
    private long mStartTime;
    private String[] mTextAMPM;
    private String[] mTextDates;
    private String mTextDay;
    private String mTextToday;
    private Calendar mTodayCalendar;
    private int mTodayDate;
    private int mTodayIndex;
    private int mTodayMonth;
    private int mTodayYear;

    /* loaded from: classes5.dex */
    public class Format implements COUINumberPicker.Formatter {
        public Format() {
        }

        @Override // com.coui.appcompat.picker.COUINumberPicker.Formatter
        public String format(int i) {
            int i2 = i - 1;
            COUITimePicker.this.mDateNamesTemp[i2] = COUITimePicker.this.getDateYMDW(i);
            if (i == COUITimePicker.this.mTodayIndex) {
                COUITimePicker.this.mTextDates[i2] = COUITimePicker.this.mTextToday;
                return COUITimePicker.this.mTextDates[i2];
            } else if (!Locale.getDefault().getLanguage().equals("zh")) {
                return DateUtils.formatDateTime(COUITimePicker.this.getContext(), COUITimePicker.this.mEndDate.getTime(), 524314);
            } else {
                return new SimpleDateFormat("MMMdd" + COUITimePicker.this.mTextDay + " E", Locale.getDefault()).format(Long.valueOf(COUITimePicker.this.mEndDate.getTime()));
            }
        }
    }

    /* loaded from: classes5.dex */
    public interface OnTimeChangeListener {
        void onTimeChange(View view, Calendar calendar);
    }

    public COUITimePicker(Context context) {
        this(context, null);
    }

    private String deduplicate(String str) {
        String valueOf = String.valueOf(str.charAt(0));
        for (int i = 1; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt != str.charAt(i - 1)) {
                valueOf = valueOf + charAt;
            }
        }
        return valueOf;
    }

    /* access modifiers changed from: private */
    public Date getDateFromValue(int i) {
        try {
            return this.mOutformatter.parse(this.mDateNamesTemp[i - 1]);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    public String getDateYMDW(int i) {
        this.mEndDate.setTime((((long) i) * 86400000) + this.mStartTime);
        Calendar instance = Calendar.getInstance();
        instance.setTime(this.mEndDate);
        if (isToday(instance.get(1), instance.get(2), instance.get(5))) {
            this.mTodayIndex = i;
        } else {
            this.mTodayIndex = -1;
        }
        return this.mOutformatter.format(Long.valueOf(this.mEndDate.getTime()));
    }

    private int getDaysAmountOfYear(int i) {
        if (isLeapYear(i)) {
            return YEAR_AMOUNT_LEAP;
        }
        return YEAR_AMOUNT_NOT_LEAP;
    }

    /* access modifiers changed from: private */
    public boolean is24Hours() {
        String string = Settings.System.getString(this.mContext.getContentResolver(), "time_12_24");
        if (string == null || !string.equals("24")) {
            return false;
        }
        return true;
    }

    private boolean isLeapYear(int i) {
        if ((i % 4 != 0 || i % 100 == 0) && i % 400 != 0) {
            return false;
        }
        return true;
    }

    private boolean isToday(int i, int i2, int i3) {
        if (i == this.mTodayYear && i2 == this.mTodayMonth && i3 == this.mTodayDate) {
            return true;
        }
        return false;
    }

    private void measureChildConstrained(View view, int i, int i2, float f) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (f < 1.0f) {
            marginLayoutParams.width = (int) (((float) marginLayoutParams.width) * f);
        }
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i2, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0064, code lost:
        if (r6 != 'y') goto L_0x0095;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00af  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void reorderSpinners() {
        /*
            r10 = this;
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = "yyyyMMMddhm"
            java.lang.String r0 = android.text.format.DateFormat.getBestDateTimePattern(r0, r1)
            java.lang.String r0 = r10.deduplicate(r0)
            com.coui.appcompat.picker.COUINumberPicker r1 = r10.mPickerDate
            android.view.ViewParent r1 = r1.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r1.removeAllViews()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            r4 = r3
            r5 = r4
        L_0x0022:
            int r6 = r0.length()
            if (r3 >= r6) goto L_0x00d1
            char r6 = r0.charAt(r3)
            r7 = 39
            r8 = 1
            if (r6 != r7) goto L_0x0046
            int r6 = r3 + 1
            int r9 = r0.length()
            if (r6 >= r9) goto L_0x0042
            char r9 = r0.charAt(r6)
            if (r9 != r7) goto L_0x0042
            r3 = r6
            goto L_0x00ce
        L_0x0042:
            r4 = r4 ^ 1
            goto L_0x00ce
        L_0x0046:
            if (r4 == 0) goto L_0x004a
            goto L_0x00ce
        L_0x004a:
            r7 = 75
            if (r6 == r7) goto L_0x008b
            r7 = 77
            if (r6 == r7) goto L_0x007d
            r7 = 97
            if (r6 == r7) goto L_0x0072
            r7 = 100
            if (r6 == r7) goto L_0x007d
            r7 = 104(0x68, float:1.46E-43)
            if (r6 == r7) goto L_0x008b
            r7 = 109(0x6d, float:1.53E-43)
            if (r6 == r7) goto L_0x0067
            r7 = 121(0x79, float:1.7E-43)
            if (r6 == r7) goto L_0x007d
            goto L_0x0095
        L_0x0067:
            com.coui.appcompat.picker.COUINumberPicker r6 = r10.mPickerMinute
            r1.addView(r6)
            java.lang.String r6 = "m"
            r2.add(r6)
            goto L_0x0095
        L_0x0072:
            com.coui.appcompat.picker.COUINumberPicker r6 = r10.mPickerAmPm
            r1.addView(r6)
            java.lang.String r6 = "a"
            r2.add(r6)
            goto L_0x0095
        L_0x007d:
            if (r5 != 0) goto L_0x0095
            com.coui.appcompat.picker.COUINumberPicker r5 = r10.mPickerDate
            r1.addView(r5)
            java.lang.String r5 = "D"
            r2.add(r5)
            r5 = r8
            goto L_0x0095
        L_0x008b:
            com.coui.appcompat.picker.COUINumberPicker r6 = r10.mPickerHour
            r1.addView(r6)
            java.lang.String r6 = "h"
            r2.add(r6)
        L_0x0095:
            boolean r6 = r10.is24Hours()
            r7 = -1
            if (r6 != 0) goto L_0x00af
            int r6 = r10.mLeftPickerPosition
            if (r6 != r7) goto L_0x00a7
            int r6 = r1.getChildCount()
            int r6 = r6 - r8
            r10.mLeftPickerPosition = r6
        L_0x00a7:
            int r6 = r1.getChildCount()
            int r6 = r6 - r8
            r10.mRightPickerPosition = r6
            goto L_0x00ce
        L_0x00af:
            int r6 = r1.getChildCount()
            int r6 = r6 - r8
            android.view.View r6 = r1.getChildAt(r6)
            com.coui.appcompat.picker.COUINumberPicker r9 = r10.mPickerAmPm
            if (r6 == r9) goto L_0x00ce
            int r6 = r10.mLeftPickerPosition
            if (r6 != r7) goto L_0x00c7
            int r6 = r1.getChildCount()
            int r6 = r6 - r8
            r10.mLeftPickerPosition = r6
        L_0x00c7:
            int r6 = r1.getChildCount()
            int r6 = r6 - r8
            r10.mRightPickerPosition = r6
        L_0x00ce:
            int r3 = r3 + r8
            goto L_0x0022
        L_0x00d1:
            boolean r0 = r10.isLayoutRtl()
            if (r0 == 0) goto L_0x00df
            int r0 = r10.mLeftPickerPosition
            int r1 = r10.mRightPickerPosition
            r10.mLeftPickerPosition = r1
            r10.mRightPickerPosition = r0
        L_0x00df:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.picker.COUITimePicker.reorderSpinners():void");
    }

    /* access modifiers changed from: private */
    public String reorderUtterance() {
        String str;
        String deduplicate = deduplicate(DateFormat.getBestDateTimePattern(Locale.getDefault(), "yyyyMMMddhm"));
        String str2 = "";
        boolean z = false;
        for (int i = 0; i < deduplicate.length(); i++) {
            char charAt = deduplicate.charAt(i);
            if (charAt != 'K') {
                if (charAt != 'M') {
                    if (charAt != 'a') {
                        if (charAt != 'd') {
                            if (charAt != 'h') {
                                if (charAt == 'm') {
                                    StringBuilder a2 = wdo.a(str2);
                                    a2.append(this.mPickerMinute.getCurrentText());
                                    a2.append(this.mContext.getString(R$string.coui_minute_abbreviation));
                                    str2 = a2.toString();
                                } else if (charAt != 'y') {
                                }
                            }
                        }
                    } else if (!is24Hours()) {
                        if (is24Hours()) {
                            str = this.mTextAMPM[0];
                        } else {
                            str = this.mTextAMPM[1];
                        }
                        str2 = eq.a(str2, str);
                    }
                }
                if (!z) {
                    str2 = vdo.a(wdo.a(str2), this.f.format(this.mPickerDate.getValue()), ",");
                    z = true;
                }
            }
            StringBuilder a3 = wdo.a(str2);
            a3.append(this.mPickerHour.getCurrentText());
            a3.append(this.mContext.getString(R$string.coui_hour_abbreviation));
            str2 = a3.toString();
        }
        return str2;
    }

    @Override // android.view.View, android.view.ViewGroup
    public void dispatchDraw(Canvas canvas) {
        if (!is24Hours()) {
            this.mBackgroundLeft = 0;
        }
        Paint paint = new Paint();
        paint.setColor(this.mPickerDate.getBackgroundColor());
        int height = (int) ((((float) getHeight()) / 2.0f) - ((float) this.mBackgroundRadius));
        canvas.drawRect((float) this.mBackgroundLeft, (float) height, (float) (getWidth() - this.mBackgroundLeft), (float) (height + this.mBackgroundDividerHeight), paint);
        int height2 = (int) ((((float) getHeight()) / 2.0f) + ((float) this.mBackgroundRadius));
        canvas.drawRect((float) this.mBackgroundLeft, (float) height2, (float) (getWidth() - this.mBackgroundLeft), (float) (height2 + this.mBackgroundDividerHeight), paint);
        super.dispatchDraw(canvas);
    }

    public COUINumberPicker getPickerAmPm() {
        return this.mPickerAmPm;
    }

    public COUINumberPicker getPickerDate() {
        return this.mPickerDate;
    }

    public COUINumberPicker getPickerHour() {
        return this.mPickerHour;
    }

    public COUINumberPicker getPickerMinute() {
        return this.mPickerMinute;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v20, resolved type: com.coui.appcompat.picker.COUINumberPicker */
    /* JADX DEBUG: Multi-variable search result rejected for r1v27, resolved type: com.coui.appcompat.picker.COUINumberPicker */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v20, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View getTimePicker() {
        /*
        // Method dump skipped, instructions count: 575
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.picker.COUITimePicker.getTimePicker():android.view.View");
    }

    public boolean isLayoutRtl() {
        if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.mMaxWidth;
        if (i4 > 0 && size > i4) {
            size = i4;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, mode);
        this.mPickerMinute.clearNumberPickerPadding();
        this.mPickerHour.clearNumberPickerPadding();
        this.mPickerDate.clearNumberPickerPadding();
        this.mPickerAmPm.clearNumberPickerPadding();
        float f = ((float) size) / ((float) (((this.mPickerMinute.getLayoutParams().width + this.mPickerHour.getLayoutParams().width) + this.mPickerDate.getLayoutParams().width) + this.mPickerAmPm.getLayoutParams().width));
        measureChildConstrained(this.mPickerMinute, i, i2, f);
        measureChildConstrained(this.mPickerHour, i, i2, f);
        measureChildConstrained(this.mPickerDate, i, i2, f);
        measureChildConstrained(this.mPickerAmPm, i, i2, f);
        int measuredWidth = ((size - this.mPickerMinute.getMeasuredWidth()) - this.mPickerHour.getMeasuredWidth()) - this.mPickerDate.getMeasuredWidth();
        if (is24Hours()) {
            i3 = 0;
        } else {
            i3 = this.mPickerAmPm.getMeasuredWidth();
        }
        int i5 = (measuredWidth - i3) / 2;
        if (this.mPickerLayout.getChildAt(this.mLeftPickerPosition) instanceof COUINumberPicker) {
            ((COUINumberPicker) this.mPickerLayout.getChildAt(this.mLeftPickerPosition)).setNumberPickerPaddingLeft(i5);
        }
        if (this.mPickerLayout.getChildAt(this.mRightPickerPosition) instanceof COUINumberPicker) {
            ((COUINumberPicker) this.mPickerLayout.getChildAt(this.mRightPickerPosition)).setNumberPickerPaddingRight(i5);
        }
        super.onMeasure(makeMeasureSpec, i2);
    }

    public void refresh() {
        COUINumberPicker cOUINumberPicker = this.mPickerDate;
        if (cOUINumberPicker != null) {
            cOUINumberPicker.refresh();
        }
        COUINumberPicker cOUINumberPicker2 = this.mPickerHour;
        if (cOUINumberPicker2 != null) {
            cOUINumberPicker2.refresh();
        }
        COUINumberPicker cOUINumberPicker3 = this.mPickerMinute;
        if (cOUINumberPicker3 != null) {
            cOUINumberPicker3.refresh();
        }
        COUINumberPicker cOUINumberPicker4 = this.mPickerAmPm;
        if (cOUINumberPicker4 != null) {
            cOUINumberPicker4.refresh();
        }
    }

    public void scrollForceFinished() {
        COUINumberPicker cOUINumberPicker = this.mPickerDate;
        if (cOUINumberPicker != null) {
            cOUINumberPicker.scrollForceFinished();
        }
        COUINumberPicker cOUINumberPicker2 = this.mPickerHour;
        if (cOUINumberPicker2 != null) {
            cOUINumberPicker2.scrollForceFinished();
        }
        COUINumberPicker cOUINumberPicker3 = this.mPickerMinute;
        if (cOUINumberPicker3 != null) {
            cOUINumberPicker3.scrollForceFinished();
        }
        if (this.mPickerAmPm != null && !is24Hours()) {
            this.mPickerAmPm.scrollForceFinished();
        }
    }

    public void setMinuteStepToFive() {
        this.mIsMinuteFiveStep = true;
    }

    public void setNormalTextColor(int i) {
        COUINumberPicker cOUINumberPicker = this.mPickerDate;
        if (cOUINumberPicker != null) {
            cOUINumberPicker.setNormalTextColor(i);
        }
        COUINumberPicker cOUINumberPicker2 = this.mPickerHour;
        if (cOUINumberPicker2 != null) {
            cOUINumberPicker2.setNormalTextColor(i);
        }
        COUINumberPicker cOUINumberPicker3 = this.mPickerMinute;
        if (cOUINumberPicker3 != null) {
            cOUINumberPicker3.setNormalTextColor(i);
        }
        COUINumberPicker cOUINumberPicker4 = this.mPickerAmPm;
        if (cOUINumberPicker4 != null) {
            cOUINumberPicker4.setNormalTextColor(i);
        }
    }

    public void setOnTimeChangeListener(OnTimeChangeListener onTimeChangeListener) {
        this.mOnTimeChangeListener = onTimeChangeListener;
    }

    @Deprecated
    public void setTimePicker(int i, Calendar calendar) {
        this.mDefaultCalendar = calendar;
        getTimePicker();
    }

    public void setUnitVisible(boolean z) {
        if (z) {
            this.mPickerHour.setUnitText(getContext().getString(R$string.coui_hour_abbreviation));
            this.mPickerMinute.setUnitText(getContext().getString(R$string.coui_minute_abbreviation));
            return;
        }
        this.mPickerHour.setUnitText("");
        this.mPickerMinute.setUnitText("");
    }

    public void setVibrateIntensity(float f) {
        this.mPickerDate.setVibrateIntensity(f);
        this.mPickerHour.setVibrateIntensity(f);
        this.mPickerMinute.setVibrateIntensity(f);
        this.mPickerAmPm.setVibrateIntensity(f);
    }

    public void setVibrateLevel(int i) {
        this.mPickerDate.setVibrateLevel(i);
        this.mPickerHour.setVibrateLevel(i);
        this.mPickerMinute.setVibrateLevel(i);
        this.mPickerAmPm.setVibrateLevel(i);
    }

    public COUITimePicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiTimePickerStyle);
    }

    public COUITimePicker(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.TimePickerStyle);
    }

    public void setTimePicker(Calendar calendar) {
        this.mDefaultCalendar = calendar;
        getTimePicker();
    }

    public COUITimePicker(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mTodayIndex = -1;
        this.mAmPm = -1;
        this.mLeftPickerPosition = -1;
        this.mRightPickerPosition = -1;
        COUIDarkModeUtil.setForceDarkAllow(this, false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIPickersCommonAttrs, i, i2);
        this.mMaxWidth = obtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIPickersCommonAttrs_couiPickersMaxWidth, 0);
        obtainStyledAttributes.recycle();
        this.mContext = context;
        this.mTextAMPM = context.getResources().getStringArray(R$array.coui_time_picker_ampm);
        this.mTextToday = this.mContext.getResources().getString(R$string.coui_time_picker_today);
        this.mTextDay = this.mContext.getResources().getString(R$string.coui_time_picker_day);
        this.mCalendar = Calendar.getInstance();
        Calendar instance = Calendar.getInstance();
        this.mTodayCalendar = instance;
        this.mTodayYear = instance.get(1);
        this.mTodayMonth = this.mTodayCalendar.get(2);
        this.mTodayDate = this.mTodayCalendar.get(5);
        this.mOutformatter = new SimpleDateFormat(vdo.a(new StringBuilder("yyyy MMM dd"), this.mTextDay, " E"), Locale.getDefault());
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(this.mContext).inflate(R$layout.coui_time_picker, (ViewGroup) this, true);
        this.mPickerDate = (COUINumberPicker) viewGroup.findViewById(R$id.coui_time_picker_date);
        this.mPickerHour = (COUINumberPicker) viewGroup.findViewById(R$id.coui_time_picker_hour);
        this.mPickerMinute = (COUINumberPicker) viewGroup.findViewById(R$id.coui_time_picker_minute);
        this.mPickerAmPm = (COUINumberPicker) viewGroup.findViewById(R$id.coui_time_picker_ampm);
        this.mPickerLayout = (LinearLayout) viewGroup.findViewById(R$id.pickers);
        this.mBackgroundRadius = context.getResources().getDimensionPixelOffset(R$dimen.coui_selected_background_radius);
        this.mBackgroundLeft = context.getResources().getDimensionPixelOffset(R$dimen.coui_selected_background_horizontal_padding);
        this.mBackgroundDividerHeight = Math.max(getResources().getDimensionPixelOffset(R$dimen.coui_number_picker_background_divider_height), 1);
        if (!Locale.getDefault().getLanguage().equals("zh") && !Locale.getDefault().getLanguage().equals("en")) {
            this.mPickerDate.getLayoutParams().width = getResources().getDimensionPixelOffset(R$dimen.coui_number_picker_width_biggest);
        }
        reorderSpinners();
        COUINumberPicker cOUINumberPicker = this.mPickerHour;
        if (cOUINumberPicker != null && cOUINumberPicker.isAccessibilityEnable()) {
            this.mPickerHour.addTalkbackSuffix(context.getResources().getString(R$string.coui_hour_abbreviation));
            COUINumberPicker cOUINumberPicker2 = this.mPickerMinute;
            if (cOUINumberPicker2 != null) {
                cOUINumberPicker2.addTalkbackSuffix(context.getResources().getString(R$string.coui_minute_abbreviation));
            }
            COUINumberPicker cOUINumberPicker3 = this.mPickerAmPm;
            if (cOUINumberPicker3 != null) {
                cOUINumberPicker3.addTalkbackSuffix(context.getResources().getString(R$string.coui_minute_abbreviation));
            }
        }
        setImportantForAccessibility(1);
    }
}
