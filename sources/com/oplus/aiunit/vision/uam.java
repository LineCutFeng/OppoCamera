package com.oplus.aiunit.vision;

import android.content.Context;
import android.icu.text.DateFormat;
import android.icu.text.SimpleDateFormat;
import android.icu.util.Calendar;
import android.icu.util.TimeZone;
import android.text.TextUtils;
import android.text.format.DateUtils;
import androidx.annotation.NonNull;
import com.baidu.platform.comapi.map.NodeType;
import com.oplus.gallery.foundation.util.R$plurals;
import com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

/* compiled from: TimeUtils.java */
/* loaded from: classes10.dex */
public final class uam {
    public static final Random y = new Random();

    /* renamed from: a  reason: collision with root package name */
    public static final k f10726a = new k();
    public static final p b = new p();
    public static final q c = new q();
    public static final r d = new r();
    public static final s e = new s();
    public static final t f = new t();
    public static final u g = new u();
    public static final ThreadLocal<DateFormat> h = ThreadLocal.withInitial(new sam(0));
    public static final v i = new v();
    public static final w j = new w();
    public static final a l = new a();
    public static final b k = new b();
    public static final c m = new c();
    public static final d n = new d();
    public static final ThreadLocal<DateFormat> o = ThreadLocal.withInitial(new tam(0));
    public static final f p = new f();
    public static final g q = new g();
    public static final h r = new h();
    public static final i s = new i();
    public static final j t = new j();
    public static final l v = new l();
    public static final m u = new m();
    public static final n w = new n();
    public static final o x = new o();

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class a extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyyMM", Locale.ENGLISH);
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class b extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM", Locale.ENGLISH);
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class c extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyy", Locale.ENGLISH);
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class d extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("MM", Locale.ENGLISH);
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class e extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("dd", Locale.ENGLISH);
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class f extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class g extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyyMMdd_HHmmss");
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class h extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyy.MM.dd HH:mm");
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class i extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class j extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class k extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class l extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyy/MM/dd HH:mm");
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class m extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("XXX");
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class n extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class o extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyyMMddHHmmssSSS");
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class p extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class q extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM", Locale.getDefault());
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class r extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyyMM", Locale.getDefault());
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class s extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyy", Locale.getDefault());
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class t extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("MM", Locale.getDefault());
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class u extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("dd", Locale.getDefault());
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class v extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        }
    }

    /* compiled from: TimeUtils.java */
    /* loaded from: classes10.dex */
    public class w extends ThreadLocal<DateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final DateFormat initialValue() {
            return new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
        }
    }

    static {
        new e();
    }

    public static int[] A(long j2) {
        long j3 = j2 / 60;
        int i2 = (int) (j3 % 60);
        return new int[]{(int) (j3 / 60), i2, (int) (j2 % 60)};
    }

    public static String B(long j2, Context context) {
        StringBuilder sb = new StringBuilder();
        int[] A = A(j2);
        int i2 = A[0];
        int i3 = A[1];
        int i4 = A[2];
        if (i2 > 0) {
            sb.append(context.getResources().getQuantityString(R$plurals.common_hour_count, i2, Integer.valueOf(i2)));
        }
        if (i3 > 0 || i2 > 0) {
            sb.append(context.getResources().getQuantityString(R$plurals.common_minute_count, i3, Integer.valueOf(i3)));
        }
        sb.append(context.getResources().getQuantityString(R$plurals.common_second_count, i4, Integer.valueOf(i4)));
        return sb.toString();
    }

    public static long C(String str) {
        try {
            return d("yyyy-MM-dd", Locale.getDefault()).parse(str).getTime();
        } catch (ParseException unused) {
            return -1;
        }
    }

    public static boolean D(long j2) {
        if (j2 <= 0 || j2 >= 2522880000000L) {
            return false;
        }
        return true;
    }

    public static String a(long j2) {
        return b(j2, "yyyy/MM/dd HH:mm");
    }

    public static String b(long j2, String str) {
        return c(j2, str, Locale.getDefault());
    }

    public static String c(long j2, String str, Locale locale) {
        return d(str, locale).format(new Date(j2));
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    public static final DateFormat d(String str, Locale locale) {
        char c2;
        char c3;
        Locale locale2 = Locale.getDefault();
        ThreadLocal<DateFormat> threadLocal = h;
        if (locale == locale2) {
            switch (str.hashCode()) {
                case -715370528:
                    if (str.equals("yyyyMM")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -701680563:
                    if (str.equals("yyyy-MM")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -276306848:
                    if (str.equals("yyyyMMdd")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -233833222:
                    if (str.equals("yyyy/MM/dd HH:mm")) {
                        c3 = 3;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -159776256:
                    if (str.equals("yyyy-MM-dd")) {
                        c3 = 4;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2304:
                    if (str.equals("HH")) {
                        c3 = 5;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2464:
                    if (str.equals("MM")) {
                        c3 = 6;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3200:
                    if (str.equals("dd")) {
                        c3 = 7;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3724864:
                    if (str.equals("yyyy")) {
                        c3 = '\b';
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2071407039:
                    if (str.equals("yyyyMMdd_HHmmss")) {
                        c3 = '\t';
                        break;
                    }
                    c3 = 65535;
                    break;
                default:
                    c3 = 65535;
                    break;
            }
            k kVar = f10726a;
            switch (c3) {
                case 0:
                    return d.get();
                case 1:
                    return c.get();
                case 2:
                    return b.get();
                case 3:
                    return v.get();
                case 4:
                    return kVar.get();
                case 5:
                    return threadLocal.get();
                case 6:
                    return f.get();
                case 7:
                    return g.get();
                case '\b':
                    return e.get();
                case '\t':
                    return q.get();
                default:
                    return kVar.get();
            }
        } else {
            switch (str.hashCode()) {
                case -2126457984:
                    if (str.equals("HH:mm:ss")) {
                        c2 = 0;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -842503021:
                    if (str.equals("yyyyMMddHHmmssSSS")) {
                        c2 = 1;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -715370528:
                    if (str.equals("yyyyMM")) {
                        c2 = 2;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -701680563:
                    if (str.equals("yyyy-MM")) {
                        c2 = 3;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -276306848:
                    if (str.equals("yyyyMMdd")) {
                        c2 = 4;
                        break;
                    }
                    c2 = 65535;
                    break;
                case -159776256:
                    if (str.equals("yyyy-MM-dd")) {
                        c2 = 5;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 2304:
                    if (str.equals("HH")) {
                        c2 = 6;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 2464:
                    if (str.equals("MM")) {
                        c2 = 7;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3200:
                    if (str.equals("dd")) {
                        c2 = '\b';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 3724864:
                    if (str.equals("yyyy")) {
                        c2 = '\t';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 212415200:
                    if (str.equals("yyyy:MM:dd")) {
                        c2 = '\n';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 961003712:
                    if (str.equals("yyyy-MM-dd HH-mm-ss")) {
                        c2 = 11;
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1134607552:
                    if (str.equals("yyyy:MM:dd HH:mm:ss")) {
                        c2 = '\f';
                        break;
                    }
                    c2 = 65535;
                    break;
                case 1444538522:
                    if (str.equals("yyyy.MM.dd HH:mm")) {
                        c2 = '\r';
                        break;
                    }
                    c2 = 65535;
                    break;
                default:
                    c2 = 65535;
                    break;
            }
            v vVar = i;
            switch (c2) {
                case 0:
                    return t.get();
                case 1:
                    return x.get();
                case 2:
                    return l.get();
                case 3:
                    return k.get();
                case 4:
                    return j.get();
                case 5:
                    return vVar.get();
                case 6:
                    return threadLocal.get();
                case 7:
                    return n.get();
                case '\b':
                    return o.get();
                case '\t':
                    return m.get();
                case '\n':
                    return s.get();
                case 11:
                    return w.get();
                case '\f':
                    return p.get();
                case '\r':
                    return r.get();
                default:
                    return vVar.get();
            }
        }
    }

    public static String e(long j2) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j2);
        return String.format(Locale.ENGLISH, "%04d-%02d-%02d-%02d", Integer.valueOf(instance.get(1)), Integer.valueOf(instance.get(2) + 1), Integer.valueOf(instance.get(5)), Integer.valueOf(instance.get(11)));
    }

    public static long f(long j2) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j2);
        instance.set(11, 23);
        instance.set(12, 59);
        instance.set(13, 59);
        instance.set(14, 999);
        return instance.getTime().getTime();
    }

    public static long g(long j2) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j2);
        instance.set(11, instance.getActualMinimum(11));
        instance.set(12, instance.getActualMinimum(12));
        instance.set(13, instance.getActualMinimum(13));
        instance.set(14, instance.getActualMinimum(14));
        return instance.getTimeInMillis();
    }

    public static String h(long j2) {
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss").format(new Date(j2));
    }

    @Deprecated
    public static String i() {
        return j(System.currentTimeMillis());
    }

    @Deprecated
    public static String j(long j2) {
        return new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date(j2));
    }

    public static String k(Context context, long j2) {
        return DateUtils.formatDateTime(context, j2, 52);
    }

    public static String l() {
        return u.get().format(Calendar.getInstance().getTime());
    }

    public static long m(long j2) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j2);
        instance.set(5, instance.getActualMinimum(5));
        instance.set(11, instance.getActualMinimum(11));
        instance.set(12, instance.getActualMinimum(12));
        instance.set(13, instance.getActualMinimum(13));
        instance.set(14, instance.getActualMinimum(14));
        return instance.getTimeInMillis();
    }

    public static String n(long j2, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        str.getClass();
        char c2 = 65535;
        switch (str.hashCode()) {
            case Const.CODE_INVALID_OUTPUT_MAP_INDEX /* 1219 */:
                if (str.equals("%H")) {
                    c2 = 0;
                    break;
                }
                break;
            case NodeType.E_STREET_INTER_POI:
                if (str.equals("%Y")) {
                    c2 = 1;
                    break;
                }
                break;
            case 1256:
                if (str.equals("%m")) {
                    c2 = 2;
                    break;
                }
                break;
            case 36866177:
                if (str.equals("%Y-%m")) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return c(j2, "HH", Locale.ENGLISH);
            case 1:
                return c(j2, "yyyy", Locale.ENGLISH);
            case 2:
                return c(j2, "MM", Locale.ENGLISH);
            case 3:
                return c(j2, "yyyy-MM", Locale.ENGLISH);
            default:
                return b(j2, "MM");
        }
    }

    public static String o(long j2, Locale locale) {
        if (TextUtils.isEmpty("yyyy/MM/dd HH:mm:ss") || locale == null) {
            return "";
        }
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j2);
        return new SimpleDateFormat("yyyy/MM/dd HH:mm:ss", locale).format(instance.getTime());
    }

    public static String p(int i2) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(System.currentTimeMillis());
        instance.add(6, -i2);
        return new SimpleDateFormat("yyyyMMdd").format(instance.getTime());
    }

    public static String q(int i2) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(System.currentTimeMillis());
        instance.add(6, -1);
        instance.add(2, -i2);
        return new SimpleDateFormat("yyyyMMdd").format(instance.getTime());
    }

    public static String r() {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(System.currentTimeMillis());
        instance.add(6, -1);
        instance.add(1, -1);
        return new SimpleDateFormat("yyyyMMdd").format(instance.getTime());
    }

    public static String s(long j2, long j3) {
        Date date = new Date(j2);
        Date date2 = new Date(j3);
        String v2 = v(date);
        String v3 = v(date2);
        if (v2.equals(v3)) {
            return v2;
        }
        if (!w(date).equals(w(date2))) {
            return fq.a(v2, "-", v3);
        }
        StringBuilder b2 = zm7.b(v2, "-");
        b2.append(DateFormat.getInstanceForSkeleton("MMMd").format(date2));
        return b2.toString();
    }

    public static String t(long j2, Context context) {
        if (csd.b(33)) {
            return DateUtils.formatDateTime(context, j2, 21);
        }
        try {
            return d("yyyy.MM.dd HH:mm", null).format(Long.valueOf(j2));
        } catch (IllegalArgumentException e2) {
            kg8.K("TimeUtils", "getWatermarkTime: ", e2);
            return null;
        }
    }

    public static String u(@NonNull Calendar calendar) {
        return fq.a(DateFormat.getInstanceForSkeleton("MMMd").format(calendar.getTime()), "  ", DateFormat.getInstanceForSkeleton("EEEE").format(calendar.getTime()));
    }

    public static String v(Date date) {
        return DateFormat.getDateInstance(1).format(date);
    }

    public static String w(Date date) {
        return DateFormat.getInstanceForSkeleton("y").format(date);
    }

    public static long x(long j2) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j2);
        instance.set(1, instance.get(1));
        instance.set(2, instance.getActualMinimum(2));
        instance.set(5, instance.getActualMinimum(5));
        instance.set(11, instance.getActualMinimum(11));
        instance.set(12, instance.getActualMinimum(12));
        instance.set(13, instance.getActualMinimum(13));
        instance.set(14, instance.getActualMinimum(14));
        return instance.getTimeInMillis();
    }

    public static boolean y(Long l2, Long l3) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(l2.longValue());
        int i2 = instance.get(1);
        int i3 = instance.get(6);
        instance.setTimeInMillis(l3.longValue());
        int i4 = instance.get(1);
        if (i3 == instance.get(6) && i2 == i4) {
            return true;
        }
        return false;
    }

    public static boolean z(long j2) {
        Date date = new Date(j2);
        long currentTimeMillis = System.currentTimeMillis();
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(currentTimeMillis - TextUtil.ONE_DAY);
        int i2 = instance.get(6);
        instance.setTime(date);
        int i3 = instance.get(6);
        long abs = Math.abs(currentTimeMillis - j2);
        if (i2 != i3 || abs > 172800000) {
            return false;
        }
        return true;
    }
}
