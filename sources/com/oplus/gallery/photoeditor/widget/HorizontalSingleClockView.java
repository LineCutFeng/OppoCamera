package com.oplus.gallery.photoeditor.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.icu.text.DateFormat;
import android.icu.util.Calendar;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.aiunit.vision.dr4;
import com.oplus.aiunit.vision.i6a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.xxb;
import com.oplus.gallery.photoeditor.R$id;

/* loaded from: classes10.dex */
public class HorizontalSingleClockView extends LinearLayout implements i6a {

    /* renamed from: a  reason: collision with root package name */
    public Calendar f15155a;
    public boolean b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public String g;
    public int h;
    public final Context i;

    public HorizontalSingleClockView(Context context) {
        this(context, null);
    }

    private String getDateStr() {
        String format = DateFormat.getInstanceForSkeleton("MMMEd").format(this.f15155a.getTime());
        if (xxb.f(this.i.getApplicationContext())) {
            return uam.u(this.f15155a);
        }
        if (TextUtils.isEmpty(format)) {
            return "";
        }
        return format.trim();
    }

    private Typeface getSansMediumFont() {
        try {
            return Typeface.create(COUIChangeTextUtil.MEDIUM_FONT, 0);
        } catch (Exception unused) {
            return Typeface.DEFAULT;
        }
    }

    @Override // com.oplus.aiunit.vision.i6a
    public final void a() {
        String str;
        this.b = android.text.format.DateFormat.is24HourFormat(this.i);
        this.f15155a.setTimeInMillis(System.currentTimeMillis());
        String format = DateFormat.getInstanceForSkeleton("m").format(this.f15155a.getTime());
        if (this.b) {
            str = DateFormat.getInstanceForSkeleton("H").format(this.f15155a.getTime());
            try {
                str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(Integer.parseInt(str)));
            } catch (Exception unused) {
                kg8.d("HorizontalSingleClockView", "fail to parse hour string to int, mHour = " + str);
            }
        } else {
            str = DateFormat.getInstanceForSkeleton("h").format(this.f15155a.getTime());
        }
        this.c.setText(str);
        this.e.setText(format);
        String dateStr = getDateStr();
        if (!TextUtils.isEmpty(dateStr)) {
            this.f.setText(dateStr);
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f15155a = Calendar.getInstance();
        a();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        boolean z;
        super.onConfigurationChanged(configuration);
        try {
            int a2 = dr4.a(configuration);
            String languageTags = configuration.getLocales().toLanguageTags();
            boolean z2 = true;
            if (a2 != this.h) {
                this.h = a2;
                this.f.setTypeface(getSansMediumFont());
                z = true;
            } else {
                z = false;
            }
            if (!languageTags.equals(this.g)) {
                this.g = languageTags;
            } else {
                z2 = z;
            }
            if (z2) {
                a();
            }
        } catch (Exception e) {
            kg8.o("HorizontalSingleClockView", "onConfigurationChanged: ", e);
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.c = (TextView) findViewById(R$id.tv_horizontal_clock_hour);
        this.d = (TextView) findViewById(R$id.tv_horizontal_clock_point);
        this.e = (TextView) findViewById(R$id.tv_horizontal_clock_minute);
        this.f15155a = Calendar.getInstance();
        this.f = (TextView) findViewById(R$id.tv_date);
    }

    @Override // com.oplus.aiunit.vision.i6a
    public void setClockColor(int i) {
        setTextColor(i);
    }

    public void setTextColor(int i) {
        this.c.setTextColor(i);
        this.d.setTextColor(i);
        this.e.setTextColor(i);
        this.f.setTextColor(i);
    }

    public HorizontalSingleClockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        try {
            this.i = context;
            LocaleList locales = context.getApplicationContext().getResources().getConfiguration().getLocales();
            Configuration configuration = context.getResources().getConfiguration();
            configuration.setLocales(locales);
            Context createConfigurationContext = context.createConfigurationContext(configuration);
            this.i = createConfigurationContext;
            this.g = createConfigurationContext.getApplicationContext().getResources().getConfiguration().getLocales().toLanguageTags();
            this.h = dr4.a(getResources().getConfiguration());
        } catch (Exception e) {
            kg8.o("HorizontalSingleClockView", "HorizontalSingleClockView: ", e);
        }
    }
}
