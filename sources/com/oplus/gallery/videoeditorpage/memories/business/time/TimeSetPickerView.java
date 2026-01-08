package com.oplus.gallery.videoeditorpage.memories.business.time;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.timepicker.TimeModel;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.gok;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.hok;
import com.oplus.aiunit.vision.jok;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kok;
import com.oplus.aiunit.vision.mu8;
import com.oplus.aiunit.vision.x63;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.ui.BottomActionBar;
import com.oplus.gallery.videoeditorpage.memories.ui.LocalNumberPicker;

/* loaded from: classes11.dex */
public class TimeSetPickerView extends ConstraintLayout {
    public static final /* synthetic */ int k = 0;

    /* renamed from: a  reason: collision with root package name */
    public final String[] f15661a;
    public final String[] b;
    public b c;
    public LocalNumberPicker d;
    public LocalNumberPicker e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final a j;

    /* loaded from: classes11.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Boolean bool;
            Boolean bool2;
            if (message.what == 100) {
                TimeSetPickerView timeSetPickerView = TimeSetPickerView.this;
                LocalNumberPicker localNumberPicker = timeSetPickerView.d;
                BottomActionBar bottomActionBar = null;
                if (localNumberPicker == null || !localNumberPicker.f15685a) {
                    StringBuilder sb = new StringBuilder("updateTime mMinutePicker.isTouchEnd = ");
                    LocalNumberPicker localNumberPicker2 = timeSetPickerView.d;
                    if (localNumberPicker2 != null) {
                        bool = Boolean.valueOf(localNumberPicker2.f15685a);
                    } else {
                        bool = null;
                    }
                    sb.append(bool);
                    kg8.e("TimeSetPickerView", sb.toString(), null);
                    return;
                }
                LocalNumberPicker localNumberPicker3 = timeSetPickerView.e;
                if (localNumberPicker3 == null || !localNumberPicker3.f15685a) {
                    StringBuilder sb2 = new StringBuilder("updateTime mSecondPicker.isTouchEnd = ");
                    LocalNumberPicker localNumberPicker4 = timeSetPickerView.e;
                    if (localNumberPicker4 != null) {
                        bool2 = Boolean.valueOf(localNumberPicker4.f15685a);
                    } else {
                        bool2 = null;
                    }
                    sb2.append(bool2);
                    kg8.e("TimeSetPickerView", sb2.toString(), null);
                    return;
                }
                StringBuilder sb3 = new StringBuilder("updateTime minute = ");
                sb3.append(timeSetPickerView.i);
                sb3.append(", second = ");
                sb3.append(timeSetPickerView.h);
                sb3.append(", mMaxTotalTime = ");
                d3c.a(sb3, timeSetPickerView.g, "TimeSetPickerView", null);
                int i = (timeSetPickerView.i * 60) + timeSetPickerView.h;
                int i2 = timeSetPickerView.g;
                if (i > i2) {
                    timeSetPickerView.b(i2);
                } else {
                    int i3 = timeSetPickerView.f;
                    if (i < i3) {
                        timeSetPickerView.b(i3);
                    }
                }
                b bVar = timeSetPickerView.c;
                if (bVar != null) {
                    long j = (long) (((timeSetPickerView.i * 60) + timeSetPickerView.h) * 1000);
                    a aVar = a.this;
                    long Y0 = ((mu8) aVar.g.c).Y0();
                    x63.b(gq.a("TimeSetPickerView.onTimeDataChange milliTime = ", j, ", oldTime = "), Y0, "EditorTimeSetUIController", null);
                    if (j != Y0 && aVar.b0) {
                        aVar.Z.setTag(Long.valueOf(j));
                        aVar.g.e(aVar.Z);
                        BottomActionBar bottomActionBar2 = aVar.q;
                        if (bottomActionBar2 != null) {
                            bottomActionBar = bottomActionBar2;
                        }
                        if (bottomActionBar != null) {
                            bottomActionBar.setActionImageDoneEnable(true);
                        }
                    }
                    timeSetPickerView.setContentDescription(timeSetPickerView.getResources().getString(R$string.videoeditor_talkback_timeset_duration, Integer.valueOf(timeSetPickerView.i), Integer.valueOf(timeSetPickerView.h)));
                }
            }
        }
    }

    /* loaded from: classes11.dex */
    public interface b {
    }

    public TimeSetPickerView(Context context) {
        this(context, null);
    }

    public final void a() {
        a aVar = this.j;
        aVar.removeMessages(100);
        aVar.sendEmptyMessageDelayed(100, 500);
    }

    public final void b(int i) {
        LocalNumberPicker localNumberPicker = this.d;
        if (localNumberPicker != null) {
            int i2 = i / 60;
            this.i = i2;
            localNumberPicker.setValue(i2);
        }
        LocalNumberPicker localNumberPicker2 = this.e;
        if (localNumberPicker2 != null) {
            int i3 = i % 60;
            this.h = i3;
            localNumberPicker2.setValue(i3);
        }
        kg8.d("TimeSetPickerView", "updateValue minute = " + this.i + ", second = " + this.h);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.d = (LocalNumberPicker) findViewById(R$id.num_minute);
        this.e = (LocalNumberPicker) findViewById(R$id.num_second);
        this.d.setDisplayedValues(this.f15661a);
        this.d.setMaxValue(1);
        this.d.setMinValue(0);
        this.d.setPickerRowNumber(3);
        this.d.setUnitText(getContext().getString(R$string.videoeditor_timeset_minute));
        this.d.setOnTouchEndListener(new gok(this));
        this.d.setOnValueChangedListener(new hok(this, 6));
        this.e.setDisplayedValues(this.b);
        this.e.setMaxValue(59);
        this.e.setMinValue(0);
        this.e.setPickerRowNumber(3);
        this.e.setUnitText(getContext().getString(R$string.videoeditor_timeset_second));
        this.e.setOnTouchEndListener(new jok(this));
        this.e.setOnValueChangedListener(new kok(this, 5));
        this.d.setWrapSelectorWheel(true);
        this.e.setWrapSelectorWheel(true);
        kg8.d("TimeSetPickerView", "onFinishInflate minute = " + this.i + ", second = " + this.h);
    }

    public void setOnDataChangeListener(b bVar) {
        this.c = bVar;
    }

    public TimeSetPickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TimeSetPickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15661a = new String[6];
        this.b = new String[60];
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = new a(Looper.myLooper());
        for (int i2 = 0; i2 < 6; i2++) {
            this.f15661a[i2] = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i2));
        }
        for (int i3 = 0; i3 < 60; i3++) {
            this.b[i3] = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i3));
        }
        context.getResources().getDimensionPixelSize(R$dimen.memories_editor_timeset_menu_time_text_size);
        context.getResources().getDimensionPixelSize(R$dimen.memories_editor_timeset_menu_number_width);
    }
}
