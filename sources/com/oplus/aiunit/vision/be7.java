package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* compiled from: ExifUtil.java */
/* loaded from: classes12.dex */
public final class be7 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f2328a = e93.b("ExifUtil");

    /* compiled from: ExifUtil.java */
    /* loaded from: classes12.dex */
    public class a extends ThreadLocal<SimpleDateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        @Nullable
        public final SimpleDateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    }

    /* compiled from: ExifUtil.java */
    /* loaded from: classes12.dex */
    public class b extends ThreadLocal<SimpleDateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        @Nullable
        public final SimpleDateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss XXX");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    }

    static {
        Pattern.compile(".*[1-9].*");
        new a();
        new b();
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            if (!str.contains("/")) {
                return str;
            }
            String[] split = str.split("/");
            if (split.length < 2) {
                return str;
            }
            float parseFloat = Float.parseFloat(split[0]) / Float.parseFloat(split[1]);
            NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.ENGLISH);
            numberInstance.setMaximumFractionDigits(2);
            return numberInstance.format((double) parseFloat);
        } catch (Exception e) {
            cj0.m(f2328a, "[convertFocalLength]: INDEX_ISO: " + e.getMessage(), null);
            return str;
        }
    }
}
