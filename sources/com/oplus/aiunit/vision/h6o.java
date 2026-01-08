package com.oplus.aiunit.vision;

import com.coui.appcompat.stepper.ObservableStep;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* compiled from: XMPDateTimeImpl.java */
/* loaded from: classes.dex */
public final class h6o implements f6o {

    /* renamed from: a  reason: collision with root package name */
    public int f4939a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public TimeZone g;
    public int h;
    public boolean i;
    public boolean j;
    public boolean k;

    public h6o() {
        this.f4939a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = null;
        this.i = false;
        this.j = false;
        this.k = false;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final int G0() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final GregorianCalendar L1() {
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        if (this.k) {
            gregorianCalendar.setTimeZone(this.g);
        }
        gregorianCalendar.set(1, this.f4939a);
        gregorianCalendar.set(2, this.b - 1);
        gregorianCalendar.set(5, this.c);
        gregorianCalendar.set(11, this.d);
        gregorianCalendar.set(12, this.e);
        gregorianCalendar.set(13, this.f);
        gregorianCalendar.set(14, this.h / 1000000);
        return gregorianCalendar;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final int M3() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final TimeZone U0() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final int X() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final int Y0() {
        return this.d;
    }

    public final void a(int i) {
        if (i < 1) {
            this.c = 1;
        } else if (i > 31) {
            this.c = 31;
        } else {
            this.c = i;
        }
        this.i = true;
    }

    public final void b(int i) {
        this.d = Math.min(Math.abs(i), 23);
        this.j = true;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        float f;
        f6o f6o = (f6o) obj;
        long timeInMillis = L1().getTimeInMillis() - f6o.L1().getTimeInMillis();
        if (timeInMillis != 0) {
            f = Math.signum((float) timeInMillis);
        } else {
            f = Math.signum((float) ((long) (this.h - f6o.X())));
        }
        return (int) f;
    }

    public final void d(int i) {
        this.e = Math.min(Math.abs(i), 59);
        this.j = true;
    }

    public final void e(int i) {
        if (i < 1) {
            this.b = 1;
        } else if (i > 12) {
            this.b = 12;
        } else {
            this.b = i;
        }
        this.i = true;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final int e3() {
        return this.f;
    }

    public final void f(int i) {
        this.h = i;
        this.j = true;
    }

    public final void g(int i) {
        this.f = Math.min(Math.abs(i), 59);
        this.j = true;
    }

    public final void h(SimpleTimeZone simpleTimeZone) {
        this.g = simpleTimeZone;
        this.j = true;
        this.k = true;
    }

    public final void i(int i) {
        this.f4939a = Math.min(Math.abs(i), (int) ObservableStep.MAX_VALUE);
        this.i = true;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final boolean k() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final boolean n0() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final int q3() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final boolean s() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.f6o
    public final int t0() {
        return this.f4939a;
    }

    @Override // java.lang.Object
    public final String toString() {
        return fo7.l(this);
    }

    public h6o(Calendar calendar) {
        this.f4939a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = null;
        this.i = false;
        this.j = false;
        this.k = false;
        Date time = calendar.getTime();
        TimeZone timeZone = calendar.getTimeZone();
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        gregorianCalendar.setTimeZone(timeZone);
        gregorianCalendar.setTime(time);
        this.f4939a = gregorianCalendar.get(1);
        this.b = gregorianCalendar.get(2) + 1;
        this.c = gregorianCalendar.get(5);
        this.d = gregorianCalendar.get(11);
        this.e = gregorianCalendar.get(12);
        this.f = gregorianCalendar.get(13);
        this.h = gregorianCalendar.get(14) * 1000000;
        this.g = gregorianCalendar.getTimeZone();
        this.k = true;
        this.j = true;
        this.i = true;
    }
}
