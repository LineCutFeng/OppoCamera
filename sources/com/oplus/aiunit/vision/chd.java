package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.timepicker.TimeModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* compiled from: NerEntity.java */
/* loaded from: classes7.dex */
public final class chd {

    /* renamed from: a  reason: collision with root package name */
    public int f2796a;
    public String b;
    public String c;
    public int d;
    public List<a> e;
    public List<Long> f;
    public int i;
    public int j;
    public List<Integer> g = new ArrayList();
    public List<String> h = new ArrayList();
    public boolean k = false;

    /* compiled from: NerEntity.java */
    /* loaded from: classes7.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f2797a;
        public final int b;
        public final int c;
        public final int d;

        public a(int i, int i2, int i3, int i4) {
            this.f2797a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public final boolean equals(@Nullable Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (aVar.f2797a == this.f2797a && aVar.b == this.b && aVar.c == this.c && aVar.d == this.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.f2797a), Integer.valueOf(this.b), Integer.valueOf(this.c));
        }

        @NonNull
        public final String toString() {
            String str = "";
            int i = this.f2797a;
            if (i > 0) {
                str = str + String.format(Locale.getDefault(), "%04d", Integer.valueOf(i));
            }
            int i2 = this.b;
            if (i2 > 0) {
                StringBuilder a2 = wdo.a(str);
                a2.append(String.format(Locale.getDefault(), TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i2)));
                str = a2.toString();
            }
            int i3 = this.c;
            if (i3 > 0) {
                StringBuilder a3 = wdo.a(str);
                a3.append(String.format(Locale.getDefault(), TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i3)));
                str = a3.toString();
            }
            int i4 = this.d;
            if (i4 <= 0) {
                return str;
            }
            StringBuilder a4 = wdo.a(str);
            a4.append(String.format(Locale.getDefault(), TimeModel.ZERO_LEADING_NUMBER_FORMAT, Integer.valueOf(i4)));
            return a4.toString();
        }
    }

    public chd() {
    }

    @NonNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("NerEntity{entityType=");
        sb.append(this.f2796a);
        sb.append(", entityValue='");
        sb.append(this.b);
        sb.append("', entityStr='");
        sb.append(this.c);
        sb.append("', nerTag=");
        sb.append(this.d);
        sb.append(", dateEntries=");
        sb.append(this.e);
        sb.append(", gpsKeys=");
        sb.append(this.f);
        sb.append(", namesakeEntityTypes=");
        sb.append(this.g);
        sb.append(", namesakeEntityValues=");
        sb.append(this.h);
        sb.append(", termOffset=");
        sb.append(this.i);
        sb.append(", termCount=");
        return kj1.a(sb, this.j, '}');
    }

    public chd(String str, int i, String str2, int i2, int i3) {
        this.c = str;
        this.b = str2;
        this.f2796a = i;
        this.i = i2;
        this.j = i3;
    }
}
