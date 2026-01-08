package com.oplus.gallery.standard_lib.file.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.unitconversionutil.COUIUnitConversionUtils;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.fq;
import com.oplus.aiunit.vision.k85;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.que;
import com.oplus.aiunit.vision.tad;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.z7j;
import com.oplus.cardwidget.BuildConfig;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: FilePathUtils.java */
/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f15554a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final Pattern f = Pattern.compile("(?i)^/storage/(?:emulated/[0-9]+/|[^/]+/)(Android/sandbox/([^/]+)/)?");
    public static final Pattern g = Pattern.compile("(?i)^/storage/([^/]+)");
    public static final Pattern h = Pattern.compile("(?i)^/storage/[^/]+/[0-9]+/([^/]+)(/.*)?");
    public static final Pattern i = Pattern.compile("(?i)^/storage/[^/]+/[0-9]+/([^/]+/[^/]+)(/.*)?");
    public static final Pattern j = Pattern.compile("(?i)^/storage/[^/]+/(?:[0-9]+/)?Android/(?:data|media|obb|sandbox)/([^/]+)(/?.*)?");
    public static final Pattern k = Pattern.compile("(?i)^\\.(pending|trashed)-(\\d+)-([^/]+)$");
    public static final List<String> l;
    public static final List<String> m;
    public static final List<String> n;

    static {
        String str = Environment.DIRECTORY_DCIM;
        f15554a = str;
        String str2 = Environment.DIRECTORY_PICTURES;
        b = str2;
        String str3 = Environment.DIRECTORY_MOVIES;
        c = str3;
        String str4 = Environment.DIRECTORY_DOCUMENTS;
        d = str4;
        String str5 = Environment.DIRECTORY_DOWNLOADS;
        e = str5;
        l = Arrays.asList(str, str2, str4, str5);
        m = Arrays.asList(str, str3, str4, str5);
        n = Arrays.asList(str, str2, str3, str4, str5);
    }

    public static String A(long j2, Context context) {
        if (context != null) {
            try {
                return new COUIUnitConversionUtils(context).getUnitValue(j2);
            } catch (Exception e2) {
                k85.b("getUnitValue, e: ", e2, "FilePathUtils");
            }
        }
        return SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
    }

    public static String B(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = g.matcher(str);
        if (!matcher.find()) {
            return BuildConfig.FLAVOR;
        }
        String group = matcher.group(1);
        if ("emulated".equals(group)) {
            return "external_primary";
        }
        if (group != null) {
            return group.toLowerCase(Locale.US);
        }
        return null;
    }

    public static boolean C(String str) {
        boolean z;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            z = false;
        } else {
            if (!TextUtils.isEmpty(str)) {
                Matcher matcher = h.matcher(str);
                if (matcher.matches()) {
                    str2 = matcher.group(1);
                    z = n.contains(str2);
                }
            }
            str2 = "";
            z = n.contains(str2);
        }
        if (z || D(str)) {
            return false;
        }
        return true;
    }

    public static boolean D(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.startsWith("/data")) {
            return true;
        }
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            Matcher matcher = i.matcher(str);
            if (matcher.matches()) {
                try {
                    String group = matcher.group(1);
                    if (group != null) {
                        str2 = group;
                    }
                } catch (Exception e2) {
                    k85.b("e = ", e2, "FilePathUtils");
                }
            }
        }
        return "Android/data".equals(str2);
    }

    public static boolean E(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("Android/data");
    }

    public static boolean F(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return n.contains(v(str));
    }

    public static boolean G(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        if (str.equalsIgnoreCase("DCIM/Screenshots/") || str.equalsIgnoreCase("Pictures/Screenshots/")) {
            return true;
        }
        return false;
    }

    @Nullable
    public static String H(@NonNull String str) {
        String m2 = m(str);
        if (TextUtils.isEmpty(m2)) {
            return null;
        }
        Matcher matcher = k.matcher(m2);
        if (matcher.matches()) {
            String group = matcher.group(3);
            if (!TextUtils.isEmpty(group)) {
                return str.substring(0, str.lastIndexOf(47) + 1).concat(group);
            }
        }
        return null;
    }

    public static String I(String str, String str2, String str3) {
        int indexOf;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || (indexOf = str.toLowerCase().indexOf(str2.toLowerCase())) < 0) {
            return str;
        }
        return str.substring(0, indexOf) + str3 + str.substring(str2.length() + indexOf);
    }

    public static tt7 J(tt7 tt7, @NonNull Boolean bool) {
        return new tt7(K(bool, tt7.f()));
    }

    public static String K(@NonNull Boolean bool, String str) {
        boolean z;
        String str2;
        String replaceFirst;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str != null) {
            if (StringsKt.K(str, "/storage/emulated/999")) {
                str2 = str;
            } else {
                str2 = null;
            }
            if (!(str2 == null || (replaceFirst = new Regex("/storage/emulated/999").replaceFirst(str2, "/storage/emulated/0")) == null)) {
                str = replaceFirst;
            }
        }
        if (z7j.c()) {
            return str;
        }
        String t = t(str, true);
        if (E(t)) {
            return str;
        }
        boolean z2 = false;
        if (bool.booleanValue()) {
            if (!TextUtils.isEmpty(t)) {
                z2 = l.contains(v(t));
            }
            if (z2) {
                return str;
            }
            if (TextUtils.isEmpty(t)) {
                return s(str, true);
            }
            return r(str, true);
        }
        if (TextUtils.isEmpty(t)) {
            z = false;
        } else {
            z = m.contains(v(t));
        }
        if (z) {
            return str;
        }
        if (TextUtils.isEmpty(t)) {
            return s(str, false);
        }
        return r(str, false);
    }

    public static tt7 a(tt7 tt7) {
        String str;
        String str2;
        String y = y(tt7);
        if (tt7.p()) {
            str = null;
        } else {
            str = b(tt7.j());
        }
        tt7 n2 = tt7.n();
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = lda.b(".", str);
        }
        int i2 = 1;
        while (true) {
            tt7 tt72 = new tt7(n2, y + "_" + i2 + str2);
            if (!tt72.e()) {
                return tt72;
            }
            i2++;
        }
    }

    public static String b(String str) {
        int lastIndexOf;
        if (str == null || !str.contains(".") || (lastIndexOf = str.lastIndexOf(46)) == -1) {
            return null;
        }
        return str.substring(lastIndexOf + 1);
    }

    @Nullable
    public static Integer c(tt7 tt7) {
        String l2;
        if (tt7 == null || (l2 = tt7.l()) == null) {
            return null;
        }
        return Integer.valueOf(l2.toLowerCase(Locale.ROOT).hashCode());
    }

    @Nullable
    public static Integer d(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        tt7 tt7 = new tt7(str);
        if (tt7.l() == null) {
            return null;
        }
        return Integer.valueOf(e(tt7.l()));
    }

    public static int e(String str) {
        if (str != null) {
            return str.toLowerCase(Locale.ROOT).hashCode();
        }
        kg8.d("FilePathUtils", "getBucketIdWithParentPath: param is null");
        return -1;
    }

    public static ArrayList f(String str) {
        String[] a2 = OplusEnvironment.a();
        ArrayList arrayList = new ArrayList();
        for (String str2 : a2) {
            int e2 = e(str2 + str);
            if (e2 != -1) {
                arrayList.add(Integer.valueOf(e2));
            }
        }
        return arrayList;
    }

    public static String g(tt7 tt7) {
        tt7 n2 = tt7.n();
        if (n2 != null) {
            return n2.j();
        }
        return "";
    }

    public static String h(String str) {
        return g(new tt7(str));
    }

    public static String i(String str) {
        int lastIndexOf;
        if (!TextUtils.isEmpty(str) && (lastIndexOf = str.lastIndexOf(tt7.c)) >= 0) {
            return str.substring(lastIndexOf + 1);
        }
        return "";
    }

    public static String j(String str) {
        if (str == null) {
            kg8.d("FilePathUtils", "getBucketPathFromData: data is null");
            return "";
        }
        String t = t(str, false);
        if (TextUtils.isEmpty(t)) {
            return "";
        }
        return lda.b("/", t);
    }

    public static String k(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return OplusEnvironment.c() + str;
    }

    public static String l(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String c2 = OplusEnvironment.c();
        if (!TextUtils.isEmpty(c2) && str.startsWith(OplusEnvironment.c())) {
            return str.substring(c2.length());
        }
        return "";
    }

    public static String m(String str) {
        if (str == null) {
            return null;
        }
        if (str.indexOf(47) == -1) {
            return str;
        }
        if (str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        return str.substring(str.lastIndexOf(47) + 1);
    }

    public static String n(String str) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = new StringBuilder("getFileDir, file is null? ");
            if (str == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            kg8.I("FilePathUtils", sb.toString());
            return "";
        }
        tt7 tt7 = new tt7(str);
        if (tt7.p()) {
            return str;
        }
        String l2 = tt7.l();
        if (l2 != null) {
            return l2;
        }
        kg8.I("FilePathUtils", "getFileDir, invalid file " + que.b.a(str));
        return "";
    }

    public static String o(String str) {
        int lastIndexOf;
        if (TextUtils.isEmpty(str) || (lastIndexOf = str.lastIndexOf(tt7.c)) <= 0) {
            return "";
        }
        return str.substring(lastIndexOf + 1);
    }

    public static String p(String str) {
        String[] split = str.split("\\.");
        return split[split.length - 1];
    }

    public static String q(String str) {
        String str2;
        if (TextUtils.isEmpty(str) || !str.startsWith("/storage/emulated/999")) {
            str2 = null;
        } else {
            str2 = "external_multi";
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        return w(str);
    }

    public static String r(String str, boolean z) {
        if (str == null) {
            return "";
        }
        String a2 = eq.a(t(str, true), m(str));
        String substring = str.substring(0, str.length() - a2.length());
        if (z) {
            return o58.a(wdo.a(substring), b, "/", a2);
        }
        return o58.a(wdo.a(substring), c, "/", a2);
    }

    public static String s(String str, boolean z) {
        if (str == null) {
            return "";
        }
        String m2 = m(str);
        String substring = str.substring(0, str.length() - m2.length());
        if (z) {
            return o58.a(wdo.a(substring), b, "/", m2);
        }
        return o58.a(wdo.a(substring), c, "/", m2);
    }

    @Nullable
    public static String t(String str, boolean z) {
        String str2;
        boolean p = new tt7(str).p();
        String str3 = "/";
        Pattern pattern = f;
        if (p) {
            if (str != null) {
                Matcher matcher = pattern.matcher(str);
                if (matcher.find()) {
                    if (matcher.end() == str.length() - 1) {
                        return "";
                    }
                    if (z) {
                        str2 = str.substring(matcher.end()) + str3;
                    } else {
                        str2 = str.substring(matcher.end());
                    }
                    return str2;
                }
            }
            return null;
        } else if (str == null) {
            return null;
        } else {
            Matcher matcher2 = pattern.matcher(str);
            if (!matcher2.find()) {
                return null;
            }
            int lastIndexOf = str.lastIndexOf(47);
            if (lastIndexOf == -1 || lastIndexOf < matcher2.end()) {
                if (!z) {
                    str3 = "";
                }
                return str3;
            }
            int end = matcher2.end();
            if (z) {
                lastIndexOf++;
            }
            return str.substring(end, lastIndexOf);
        }
    }

    public static HashMap u(Map map) {
        List list;
        HashMap hashMap = new HashMap();
        if (map.isEmpty()) {
            kg8.G(3, "FilePathUtils", "getRelativePathFromBucketPaths, bucketPaths is empty");
            return hashMap;
        }
        for (Integer num : map.keySet()) {
            String str = (String) map.get(num);
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str) && (list = (List) ydb.d(str, new TypeToken<ArrayList<String>>() { // from class: com.oplus.gallery.standard_lib.file.utils.FilePathUtils$1
            }.getType())) != null && !list.isEmpty()) {
                list.forEach(new Consumer(arrayList) { // from class: com.oplus.aiunit.vision.uv7

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ List f10991a;

                    {
                        this.f10991a = r1;
                    }

                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        String str2 = (String) obj;
                        StringBuilder sb = new StringBuilder();
                        if (str2.startsWith("/")) {
                            sb.append(str2.substring(1));
                        }
                        if (!str2.endsWith("/")) {
                            sb.append("/");
                        }
                        this.f10991a.add(sb.toString());
                    }
                });
            }
            hashMap.put(num, arrayList);
        }
        return hashMap;
    }

    public static String v(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int indexOf = str.indexOf("/");
        if (indexOf == -1) {
            return str;
        }
        return str.substring(0, indexOf);
    }

    public static String w(String str) {
        String b2 = tad.b(str);
        if (b2 == null) {
            return null;
        }
        Matcher matcher = g.matcher(b2);
        if (!matcher.find()) {
            return BuildConfig.FLAVOR;
        }
        String group = matcher.group(1);
        if ("emulated".equals(group)) {
            return "external_primary";
        }
        if (group != null) {
            return group.toLowerCase(Locale.US);
        }
        return null;
    }

    public static String x(String str, String str2) {
        String str3;
        IndexOutOfBoundsException e2;
        String str4 = "";
        try {
        } catch (IndexOutOfBoundsException e3) {
            e2 = e3;
            str3 = str4;
        }
        if (TextUtils.isEmpty(str)) {
            kg8.I("FilePathUtils", "getTargetPathForRename, originFilePath is null.");
            return null;
        } else if (TextUtils.isEmpty(str2)) {
            kg8.I("FilePathUtils", "getTargetPathForRename, targetTitle is null.");
            return null;
        } else {
            int lastIndexOf = str.lastIndexOf("/");
            if (lastIndexOf > 0) {
                str3 = str.substring(0, lastIndexOf + 1);
            } else {
                str3 = str4;
            }
            try {
                int lastIndexOf2 = str.lastIndexOf(".");
                if (lastIndexOf2 > 0) {
                    str4 = str.substring(lastIndexOf2);
                }
            } catch (IndexOutOfBoundsException e4) {
                e2 = e4;
                kg8.K("FilePathUtils", "getTargetPathForRename fail.", e2);
                return fq.a(str3, str2, str4);
            }
            return fq.a(str3, str2, str4);
        }
    }

    @Nullable
    public static String y(@Nullable tt7 tt7) {
        if (tt7 == null || tt7.p()) {
            return null;
        }
        return z(tt7.j());
    }

    public static String z(String str) {
        String m2;
        if (str == null || (m2 = m(str)) == null) {
            return null;
        }
        int lastIndexOf = m2.lastIndexOf(46);
        if (lastIndexOf == -1) {
            return m2;
        }
        return m2.substring(0, lastIndexOf);
    }
}
