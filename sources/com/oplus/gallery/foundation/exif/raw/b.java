package com.oplus.gallery.foundation.exif.raw;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.text.TextUtils;
import android.util.Rational;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.material.timepicker.TimeModel;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.aiunit.vision.ae7;
import com.oplus.aiunit.vision.ahe;
import com.oplus.aiunit.vision.ai8;
import com.oplus.aiunit.vision.ehe;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.jyl;
import com.oplus.aiunit.vision.k85;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.mu4;
import com.oplus.aiunit.vision.she;
import com.oplus.aiunit.vision.t0d;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.w51;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.exif.R$array;
import com.oplus.gallery.foundation.exif.raw.PhotoMetadata;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: ExifUtils.java */
/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final Pattern f13975a = Pattern.compile(".*[1-9].*");
    public static final a b = new a();
    public static final C0765b c = new C0765b();
    public static final String[] d = {ExifInterface.TAG_DATETIME, ExifInterface.TAG_MAKE, ExifInterface.TAG_MODEL, ExifInterface.TAG_FLASH, ExifInterface.TAG_GPS_LATITUDE, ExifInterface.TAG_GPS_LONGITUDE, ExifInterface.TAG_GPS_LATITUDE_REF, ExifInterface.TAG_GPS_LONGITUDE_REF, ExifInterface.TAG_GPS_ALTITUDE, ExifInterface.TAG_GPS_ALTITUDE_REF, ExifInterface.TAG_GPS_TIMESTAMP, ExifInterface.TAG_GPS_DATESTAMP, ExifInterface.TAG_WHITE_BALANCE, ExifInterface.TAG_FOCAL_LENGTH, ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, ExifInterface.TAG_GPS_PROCESSING_METHOD, ExifInterface.TAG_DIGITAL_ZOOM_RATIO};

    /* compiled from: ExifUtils.java */
    /* loaded from: classes9.dex */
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

    /* compiled from: ExifUtils.java */
    /* renamed from: com.oplus.gallery.foundation.exif.raw.b$b  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public class C0765b extends ThreadLocal<SimpleDateFormat> {
        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        @Nullable
        public final SimpleDateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss XXX");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat;
        }
    }

    /* compiled from: ExifUtils.java */
    /* loaded from: classes9.dex */
    public static final class c {
        public String A;
        public String B;
        public String C;
        public String D;
        public String E;
        public String F;
        public String G;
        public String H;
        public byte[] I;

        /* renamed from: a  reason: collision with root package name */
        public String f13976a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public String m;
        public String n;
        public String o;
        public String p;
        public String q;
        public String r;
        public String s;
        public String t;
        public String u;
        public String v;
        public String w;
        public String x;
        public String y;
        public String z;
    }

    public static void A(long j, android.media.ExifInterface exifInterface, double[] dArr) {
        String str;
        String str2;
        Calendar instance = Calendar.getInstance();
        instance.setTimeZone(TimeZone.getDefault());
        instance.setTimeInMillis(j);
        String b2 = b(instance);
        exifInterface.setAttribute(ExifInterface.TAG_DATETIME, b2);
        exifInterface.setAttribute(ExifInterface.TAG_DATETIME_DIGITIZED, b2);
        exifInterface.setAttribute(ExifInterface.TAG_DATETIME_ORIGINAL, b2);
        exifInterface.setAttribute(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, String.valueOf(j % 1000));
        exifInterface.setAttribute(ExifInterface.TAG_OFFSET_TIME_ORIGINAL, uam.l());
        if (!ai8.d(dArr)) {
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LATITUDE, ai8.a(dArr[0]));
            if (dArr[0] < 0.0d) {
                str = ExifInterface.LATITUDE_SOUTH;
            } else {
                str = "N";
            }
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LATITUDE_REF, str);
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LONGITUDE, ai8.a(dArr[1]));
            if (dArr[1] < 0.0d) {
                str2 = ExifInterface.LONGITUDE_WEST;
            } else {
                str2 = ExifInterface.LONGITUDE_EAST;
            }
            exifInterface.setAttribute(ExifInterface.TAG_GPS_LONGITUDE_REF, str2);
        }
        instance.setTimeInMillis(j);
        exifInterface.setAttribute(ExifInterface.TAG_GPS_DATESTAMP, f(instance));
        exifInterface.setAttribute(ExifInterface.TAG_GPS_TIMESTAMP, h(instance));
        try {
            exifInterface.saveAttributes();
        } catch (IOException e) {
            kg8.o("ExifUtils", "setExifForSaveBitmap" + e, null);
        }
    }

    public static void B(ExifInterface exifInterface, c cVar) {
        exifInterface.setAttribute(ExifInterface.TAG_ORIENTATION, cVar.f13976a);
        exifInterface.setAttribute(ExifInterface.TAG_DATETIME, cVar.b);
        exifInterface.setAttribute(ExifInterface.TAG_DATETIME_ORIGINAL, cVar.c);
        exifInterface.setAttribute(ExifInterface.TAG_MAKE, cVar.d);
        exifInterface.setAttribute(ExifInterface.TAG_MODEL, cVar.e);
        exifInterface.setAttribute(ExifInterface.TAG_FLASH, cVar.f);
        exifInterface.setAttribute(ExifInterface.TAG_IMAGE_LENGTH, cVar.g);
        exifInterface.setAttribute(ExifInterface.TAG_IMAGE_WIDTH, cVar.h);
        exifInterface.setAttribute(ExifInterface.TAG_GPS_LATITUDE, cVar.i);
        exifInterface.setAttribute(ExifInterface.TAG_GPS_LONGITUDE, cVar.j);
        exifInterface.setAttribute(ExifInterface.TAG_GPS_LATITUDE_REF, cVar.k);
        exifInterface.setAttribute(ExifInterface.TAG_GPS_LONGITUDE_REF, cVar.l);
        exifInterface.setAttribute(ExifInterface.TAG_EXPOSURE_TIME, cVar.m);
        exifInterface.setAttribute(ExifInterface.TAG_F_NUMBER, cVar.n);
        exifInterface.setAttribute(ExifInterface.TAG_LENS_MODEL, cVar.o);
        exifInterface.setAttribute(ExifInterface.TAG_MAX_APERTURE_VALUE, cVar.q);
        exifInterface.setAttribute(ExifInterface.TAG_EXPOSURE_BIAS_VALUE, cVar.p);
        exifInterface.setAttribute(ExifInterface.TAG_ISO_SPEED_RATINGS, cVar.r);
        exifInterface.setAttribute(ExifInterface.TAG_DATETIME_DIGITIZED, cVar.s);
        exifInterface.setAttribute(ExifInterface.TAG_SUBSEC_TIME, cVar.t);
        exifInterface.setAttribute(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, cVar.u);
        exifInterface.setAttribute(ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, cVar.v);
        exifInterface.setAttribute(ExifInterface.TAG_GPS_ALTITUDE, cVar.w);
        exifInterface.setAttribute(ExifInterface.TAG_GPS_ALTITUDE_REF, cVar.x);
        exifInterface.setAttribute(ExifInterface.TAG_GPS_TIMESTAMP, cVar.y);
        exifInterface.setAttribute(ExifInterface.TAG_GPS_DATESTAMP, cVar.z);
        exifInterface.setAttribute(ExifInterface.TAG_WHITE_BALANCE, cVar.A);
        exifInterface.setAttribute(ExifInterface.TAG_FOCAL_LENGTH, cVar.B);
        exifInterface.setAttribute(ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, cVar.C);
        exifInterface.setAttribute(ExifInterface.TAG_DIGITAL_ZOOM_RATIO, cVar.D);
        exifInterface.setAttribute(ExifInterface.TAG_GPS_PROCESSING_METHOD, cVar.E);
        exifInterface.setAttribute(ExifInterface.TAG_USER_COMMENT, cVar.F);
        exifInterface.setAttribute(ExifInterface.TAG_OFFSET_TIME_ORIGINAL, cVar.G);
        exifInterface.setAttribute(ExifInterface.TAG_OFFSET_TIME, cVar.H);
        exifInterface.saveAttributes();
    }

    public static void C(c cVar, String str) {
        try {
            B(new ExifInterface(str), cVar);
        } catch (IOException e) {
            kg8.o("ExifUtils", "writeExif fd error:", e);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:25:0x001c */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void D(java.io.FileDescriptor r5, com.oplus.gallery.foundation.exif.raw.b.c r6) {
        /*
            java.lang.String r0 = "writeExif lseek fd error:"
            r1 = 0
            java.lang.String r2 = "ExifUtils"
            if (r5 != 0) goto L_0x000f
            java.lang.String r5 = "writeExif fd null"
            com.oplus.aiunit.vision.kg8.o(r2, r5, r1)
            return
        L_0x000f:
            boolean r3 = r5.valid()
            if (r3 != 0) goto L_0x001c
            java.lang.String r5 = "writeExif fd is invalid"
            com.oplus.aiunit.vision.kg8.o(r2, r5, r1)
            return
        L_0x001c:
            r3 = 0
            androidx.exifinterface.media.ExifInterface r1 = new androidx.exifinterface.media.ExifInterface     // Catch: Exception -> 0x0036, all -> 0x0034
            r1.<init>(r5)     // Catch: Exception -> 0x0036, all -> 0x0034
            B(r1, r6)     // Catch: Exception -> 0x0036, all -> 0x0034
            java.lang.String r6 = r6.m     // Catch: Exception -> 0x0036, all -> 0x0034
            E(r5, r6)     // Catch: Exception -> 0x0036, all -> 0x0034
            G(r5)     // Catch: Exception -> 0x0036, all -> 0x0034
            int r6 = android.system.OsConstants.SEEK_SET     // Catch: ErrnoException -> 0x0040
        L_0x0030:
            android.system.Os.lseek(r5, r3, r6)     // Catch: ErrnoException -> 0x0040
            goto L_0x0044
        L_0x0034:
            r6 = move-exception
            goto L_0x0045
        L_0x0036:
            r6 = move-exception
            java.lang.String r1 = "writeExif fd error:"
            com.oplus.aiunit.vision.kg8.o(r2, r1, r6)     // Catch: all -> 0x0034
            int r6 = android.system.OsConstants.SEEK_SET     // Catch: ErrnoException -> 0x0040
            goto L_0x0030
        L_0x0040:
            r5 = move-exception
            com.oplus.aiunit.vision.kg8.o(r2, r0, r5)
        L_0x0044:
            return
        L_0x0045:
            int r1 = android.system.OsConstants.SEEK_SET     // Catch: ErrnoException -> 0x004b
            android.system.Os.lseek(r5, r3, r1)     // Catch: ErrnoException -> 0x004b
            goto L_0x004f
        L_0x004b:
            r5 = move-exception
            com.oplus.aiunit.vision.kg8.o(r2, r0, r5)
        L_0x004f:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.exif.raw.b.D(java.io.FileDescriptor, com.oplus.gallery.foundation.exif.raw.b$c):void");
    }

    public static void E(FileDescriptor fileDescriptor, String str) {
        she she;
        if (fileDescriptor == null || TextUtils.isEmpty(str)) {
            kg8.o("ExifUtils", "writeExifExposureTime,Fd or exposureTime is null when write exif ExposureTime.", null);
            return;
        }
        try {
            double parseDouble = Double.parseDouble(str);
            if (parseDouble == 0.0d) {
                she = new she(0, 1000000);
            } else if (parseDouble >= 1.0d) {
                she = new she((long) (parseDouble * ((double) 1000000)), 1000000);
            } else {
                she = new she(1000000, (long) (((double) 1000000) / parseDouble));
            }
            ahe ahe = new ahe();
            ehe a2 = ahe.a(ahe.I, she);
            if (a2 != null) {
                ahe.f1933a.a(a2);
                if (!ahe.f(fileDescriptor)) {
                    kg8.o("ExifUtils", "writeExifExposureTime, Rewrite fail", null);
                }
            }
        } catch (ErrnoException e) {
            kg8.o("ExifUtils", "writeExifExposureTime, ErrnoException cannot set exif ", e);
        } catch (IOException e2) {
            kg8.o("ExifUtils", "writeExifExposureTime, IOException cannot set exif ", e2);
        } catch (NumberFormatException e3) {
            kg8.o("ExifUtils", "writeExifExposureTime, exposureTime cannot set parseDouble ", e3);
        }
    }

    public static boolean F(@NonNull FileDescriptor fileDescriptor, int i) {
        if (fileDescriptor == null) {
            kg8.o("ExifUtils", "Fd is null when write exif orientation.", null);
            return false;
        }
        ahe ahe = new ahe();
        ehe a2 = ahe.a(ahe.l, Short.valueOf(ahe.h(i)));
        if (a2 == null) {
            return false;
        }
        ahe.f1933a.a(a2);
        try {
            return ahe.f(fileDescriptor);
        } catch (ErrnoException e) {
            kg8.o("ExifUtils", "writeExifOrientation, ErrnoException cannot set exif ", e);
            return false;
        } catch (IOException e2) {
            kg8.o("ExifUtils", "writeExifOrientation, IOException cannot set exif ", e2);
            return false;
        } catch (Exception e3) {
            kg8.o("ExifUtils", "writeExifOrientation, err cannot set exif ", e3);
            return false;
        }
    }

    public static void G(FileDescriptor fileDescriptor) {
        if (fileDescriptor == null) {
            kg8.o("ExifUtils", "<writeExifThumbnailLength>, Fd is null when write exif thumbnail length!", null);
            return;
        }
        try {
            kg8.e("ExifUtils", "<writeExifThumbnailLength> thumbnailLength=0", null);
            ahe ahe = new ahe();
            ehe a2 = ahe.a(ahe.H, 0L);
            if (a2 != null) {
                ahe.f1933a.a(a2);
                if (!ahe.f(fileDescriptor)) {
                    kg8.o("ExifUtils", "<writeExifThumbnailLength>, Rewrite fail", null);
                } else {
                    kg8.o("ExifUtils", "<writeExifThumbnailLength>, Rewrite success!!!", null);
                }
            }
        } catch (ErrnoException e) {
            kg8.o("ExifUtils", "<writeExifThumbnailLength>, ErrnoException cannot set exif ", e);
        } catch (IOException e2) {
            while (true) {
                kg8.o("ExifUtils", "<writeExifThumbnailLength>, IOException cannot set exif ", e2);
                return;
            }
        }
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
            kg8.K("ExifUtils", "[getFocalLength]case:INDEX_ISO", e);
            return str;
        }
    }

    public static String b(Calendar calendar) {
        return String.format(Locale.ENGLISH, "%04d:%02d:%02d %02d:%02d:%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)), Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)));
    }

    public static int c(InputStream inputStream) {
        try {
            return m(new android.media.ExifInterface(inputStream).getAttributeInt(ExifInterface.TAG_ORIENTATION, 0));
        } catch (IOException unused) {
            return 0;
        } catch (Throwable th) {
            kg8.o("ExifUtils", "getExifDegree", th);
            return 0;
        }
    }

    @SuppressLint({"DefaultLocale"})
    public static String d(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            double parseDouble = Double.parseDouble(str);
            if (parseDouble <= 0.25d && parseDouble > 0.0d) {
                StringBuilder sb = new StringBuilder();
                Locale locale = Locale.ENGLISH;
                sb.append(String.format(locale, TimeModel.NUMBER_FORMAT, 1));
                sb.append(String.format(locale, "/%d", Integer.valueOf((int) ((1.0d / parseDouble) + ((double) 0.5f)))));
                str2 = sb.toString();
            } else if (parseDouble % 1.0d == 0.0d) {
                str2 = String.valueOf((int) parseDouble);
            } else {
                NumberFormat numberInstance = NumberFormat.getNumberInstance(Locale.ENGLISH);
                numberInstance.setMaximumFractionDigits(1);
                str2 = numberInstance.format(parseDouble);
            }
            return str2.trim() + "s";
        } catch (Exception e) {
            kg8.o("ExifUtils", "[getExposureTime]case:INDEX_EXPOSURE_TIME", e);
            return "";
        }
    }

    public static String e(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return eq.a(str2, jyl.c(new DecimalFormat("#.##").format((double) Float.parseFloat(str))));
    }

    public static String f(Calendar calendar) {
        return String.format(Locale.ENGLISH, "%04d:%02d:%02d", Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)));
    }

    public static long g(android.media.ExifInterface exifInterface) {
        if (exifInterface == null) {
            return -1;
        }
        String attribute = exifInterface.getAttribute(ExifInterface.TAG_GPS_DATESTAMP);
        String attribute2 = exifInterface.getAttribute(ExifInterface.TAG_GPS_TIMESTAMP);
        if (!(attribute == null || attribute2 == null)) {
            Pattern pattern = f13975a;
            if (pattern.matcher(attribute).matches() || pattern.matcher(attribute2).matches()) {
                try {
                    Date parse = b.get().parse(mu4.b(attribute, ' ', attribute2), new ParsePosition(0));
                    if (parse == null) {
                        return -1;
                    }
                    return parse.getTime();
                } catch (IllegalArgumentException e) {
                    kg8.o("ExifUtils", "getGpsDateTime", e);
                }
            }
        }
        return -1;
    }

    public static String h(Calendar calendar) {
        return String.format(Locale.ENGLISH, "%02d:%02d:%02d", Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)), Integer.valueOf(calendar.get(13)));
    }

    @SuppressLint({"DefaultLocale"})
    public static String i(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            str = String.format(Locale.ENGLISH, TimeModel.NUMBER_FORMAT, Integer.valueOf(str));
        } catch (Exception e) {
            kg8.K("ExifUtils", "[getIsoSpeedRating]case:INDEX_ISO", e);
        }
        if (z) {
            return lda.b(ExifInterface.TAG_RW2_ISO, str);
        }
        return str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0087, code lost:
        r10 = 0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0042 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x0062 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0097 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0098  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int j(java.io.InputStream r13) {
        /*
        // Method dump skipped, instructions count: 262
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.exif.raw.b.j(java.io.InputStream):int");
    }

    public static boolean k(long j, String str) {
        if (!l(str) || ((t0d.l(str) || t0d.m(str)) && j >= 157286400)) {
            return false;
        }
        return true;
    }

    public static boolean l(String str) {
        if (str == null || (!t0d.k(str) && !t0d.i(str) && !t0d.l(str) && !t0d.m(str))) {
            return false;
        }
        return true;
    }

    public static int m(int i) {
        switch (i) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public static int n(byte[] bArr, int i, int i2, boolean z) {
        int i3;
        if (z) {
            i += i2 - 1;
            i3 = -1;
        } else {
            i3 = 1;
        }
        int i4 = 0;
        while (true) {
            int i5 = i2 - 1;
            if (i2 <= 0) {
                return i4;
            }
            i4 = (bArr[i] & 255) | (i4 << 8);
            i += i3;
            i2 = i5;
        }
    }

    public static long o(String str, String str2, String str3) {
        long j;
        if (str != null && f13975a.matcher(str).matches()) {
            try {
                Date parse = b.get().parse(str, new ParsePosition(0));
                if (str3 != null) {
                    parse = c.get().parse(str + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str3, new ParsePosition(0));
                }
                if (parse == null) {
                    return -1;
                }
                long time = parse.getTime();
                if (str2 == null) {
                    return time;
                }
                try {
                    int min = Math.min(str2.length(), 3);
                    j = Long.parseLong(str2.substring(0, min));
                    while (min < 3) {
                        j *= 10;
                        min++;
                    }
                } catch (NumberFormatException e) {
                    kg8.o("ExifUtils", "parseSubSeconds", e);
                    j = 0;
                }
                return time + j;
            } catch (IllegalArgumentException e2) {
                kg8.o("ExifUtils", "parseDateTime", e2);
            }
        }
        return -1;
    }

    public static c p(c cVar, Uri uri) {
        if (uri == null) {
            kg8.K("ExifUtils", "parseRawExif, sourceUri is null.", null);
            return cVar;
        }
        try {
            InputStream openInputStream = zt4.f13129a.getContentResolver().openInputStream(uri);
            c r = r(cVar, w51.g(openInputStream));
            if (openInputStream != null) {
                openInputStream.close();
            }
            return r;
        } catch (Exception e) {
            kg8.K("ExifUtils", "parseRawExif, Exception: ", e);
            return cVar;
        }
    }

    public static c q(c cVar, String str) {
        if (!TextUtils.isEmpty(str)) {
            return r(cVar, w51.h(str));
        }
        kg8.K("ExifUtils", "parseRawExif, filePath is null.", null);
        return cVar;
    }

    public static c r(c cVar, a aVar) {
        c cVar2;
        Integer num;
        Rational rational;
        Rational rational2;
        PhotoMetadata.WhiteBalance whiteBalance;
        int i;
        Integer num2;
        Double d2;
        try {
            if (aVar == null) {
                kg8.K("ExifUtils", "parseRawExif, readPhotoMetadata error metadata is null.", null);
                return cVar;
            }
            if (cVar == null) {
                cVar2 = new c();
            } else {
                cVar2 = cVar;
            }
            if (cVar2.n == null && (d2 = (Double) aVar.b(PhotoMetadata.c)) != null) {
                cVar2.n = String.valueOf(d2);
            }
            if (cVar2.r == null && (num2 = (Integer) aVar.b(PhotoMetadata.h)) != null) {
                cVar2.r = String.valueOf(num2);
            }
            if (cVar2.A == null && (whiteBalance = (PhotoMetadata.WhiteBalance) aVar.b(PhotoMetadata.m)) != null) {
                if (whiteBalance == PhotoMetadata.WhiteBalance.MANUAL) {
                    i = 1;
                } else {
                    i = 0;
                }
                cVar2.A = String.valueOf(i);
            }
            if (cVar2.m == null && (rational2 = (Rational) aVar.b(PhotoMetadata.d)) != null) {
                cVar2.m = String.valueOf(rational2.floatValue());
            }
            if (cVar2.B == null && (rational = (Rational) aVar.b(PhotoMetadata.f)) != null) {
                cVar2.B = String.valueOf(rational);
            }
            if (cVar2.C == null && (num = (Integer) aVar.b(PhotoMetadata.g)) != null) {
                cVar2.C = String.valueOf(num);
            }
            return cVar2;
        } catch (Exception e) {
            kg8.K("ExifUtils", "parseRawExifFromMetadata, Exception: ", e);
            return cVar;
        }
    }

    @VisibleForTesting
    public static c s(ExifInterface exifInterface) {
        c cVar = new c();
        cVar.f13976a = exifInterface.getAttribute(ExifInterface.TAG_ORIENTATION);
        cVar.b = exifInterface.getAttribute(ExifInterface.TAG_DATETIME);
        cVar.c = exifInterface.getAttribute(ExifInterface.TAG_DATETIME_ORIGINAL);
        cVar.d = exifInterface.getAttribute(ExifInterface.TAG_MAKE);
        cVar.e = exifInterface.getAttribute(ExifInterface.TAG_MODEL);
        cVar.f = exifInterface.getAttribute(ExifInterface.TAG_FLASH);
        cVar.g = exifInterface.getAttribute(ExifInterface.TAG_IMAGE_LENGTH);
        cVar.h = exifInterface.getAttribute(ExifInterface.TAG_IMAGE_WIDTH);
        cVar.i = exifInterface.getAttribute(ExifInterface.TAG_GPS_LATITUDE);
        cVar.j = exifInterface.getAttribute(ExifInterface.TAG_GPS_LONGITUDE);
        cVar.k = exifInterface.getAttribute(ExifInterface.TAG_GPS_LATITUDE_REF);
        cVar.l = exifInterface.getAttribute(ExifInterface.TAG_GPS_LONGITUDE_REF);
        cVar.m = exifInterface.getAttribute(ExifInterface.TAG_EXPOSURE_TIME);
        cVar.n = exifInterface.getAttribute(ExifInterface.TAG_F_NUMBER);
        cVar.o = exifInterface.getAttribute(ExifInterface.TAG_LENS_MODEL);
        cVar.q = exifInterface.getAttribute(ExifInterface.TAG_MAX_APERTURE_VALUE);
        cVar.p = exifInterface.getAttribute(ExifInterface.TAG_EXPOSURE_BIAS_VALUE);
        cVar.r = exifInterface.getAttribute(ExifInterface.TAG_ISO_SPEED_RATINGS);
        cVar.s = exifInterface.getAttribute(ExifInterface.TAG_DATETIME_DIGITIZED);
        cVar.t = exifInterface.getAttribute(ExifInterface.TAG_SUBSEC_TIME);
        cVar.u = exifInterface.getAttribute(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL);
        cVar.v = exifInterface.getAttribute(ExifInterface.TAG_SUBSEC_TIME_DIGITIZED);
        cVar.w = exifInterface.getAttribute(ExifInterface.TAG_GPS_ALTITUDE);
        cVar.x = exifInterface.getAttribute(ExifInterface.TAG_GPS_ALTITUDE_REF);
        cVar.y = exifInterface.getAttribute(ExifInterface.TAG_GPS_TIMESTAMP);
        cVar.z = exifInterface.getAttribute(ExifInterface.TAG_GPS_DATESTAMP);
        cVar.A = exifInterface.getAttribute(ExifInterface.TAG_WHITE_BALANCE);
        cVar.B = exifInterface.getAttribute(ExifInterface.TAG_FOCAL_LENGTH);
        cVar.C = exifInterface.getAttribute(ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM);
        cVar.D = exifInterface.getAttribute(ExifInterface.TAG_DIGITAL_ZOOM_RATIO);
        cVar.E = exifInterface.getAttribute(ExifInterface.TAG_GPS_PROCESSING_METHOD);
        cVar.F = exifInterface.getAttribute(ExifInterface.TAG_USER_COMMENT);
        cVar.I = exifInterface.getAttributeBytes(ExifInterface.TAG_USER_COMMENT);
        cVar.G = exifInterface.getAttribute(ExifInterface.TAG_OFFSET_TIME_ORIGINAL);
        cVar.H = exifInterface.getAttribute(ExifInterface.TAG_OFFSET_TIME);
        return cVar;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x001c */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.gallery.foundation.exif.raw.b.c t(@androidx.annotation.Nullable java.io.FileDescriptor r7) {
        /*
            java.lang.String r0 = "readExif lseek fd error:"
            r1 = 0
            java.lang.String r2 = "ExifUtils"
            if (r7 != 0) goto L_0x000f
            java.lang.String r7 = "readExif fd null"
            com.oplus.aiunit.vision.kg8.n(r2, r7)
            return r1
        L_0x000f:
            boolean r3 = r7.valid()
            if (r3 != 0) goto L_0x001c
            java.lang.String r7 = "readExif fd is invalid"
            com.oplus.aiunit.vision.kg8.n(r2, r7)
            return r1
        L_0x001c:
            r3 = 0
            androidx.exifinterface.media.ExifInterface r5 = new androidx.exifinterface.media.ExifInterface     // Catch: Exception -> 0x0034, all -> 0x0032
            r5.<init>(r7)     // Catch: Exception -> 0x0034, all -> 0x0032
            com.oplus.gallery.foundation.exif.raw.b$c r1 = s(r5)     // Catch: Exception -> 0x0034, all -> 0x0032
            int r5 = android.system.OsConstants.SEEK_SET     // Catch: ErrnoException -> 0x002d
            android.system.Os.lseek(r7, r3, r5)     // Catch: ErrnoException -> 0x002d
            goto L_0x0031
        L_0x002d:
            r7 = move-exception
            com.oplus.aiunit.vision.kg8.o(r2, r0, r7)
        L_0x0031:
            return r1
        L_0x0032:
            r1 = move-exception
            goto L_0x0046
        L_0x0034:
            r5 = move-exception
            java.lang.String r6 = "readExif fd error:"
            com.oplus.aiunit.vision.kg8.o(r2, r6, r5)     // Catch: all -> 0x0032
            int r5 = android.system.OsConstants.SEEK_SET     // Catch: ErrnoException -> 0x0041
            android.system.Os.lseek(r7, r3, r5)     // Catch: ErrnoException -> 0x0041
            goto L_0x0045
        L_0x0041:
            r7 = move-exception
            com.oplus.aiunit.vision.kg8.o(r2, r0, r7)
        L_0x0045:
            return r1
        L_0x0046:
            int r5 = android.system.OsConstants.SEEK_SET     // Catch: ErrnoException -> 0x004c
            android.system.Os.lseek(r7, r3, r5)     // Catch: ErrnoException -> 0x004c
            goto L_0x0050
        L_0x004c:
            r7 = move-exception
            com.oplus.aiunit.vision.kg8.o(r2, r0, r7)
        L_0x0050:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.exif.raw.b.t(java.io.FileDescriptor):com.oplus.gallery.foundation.exif.raw.b$c");
    }

    public static c u(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            kg8.n("ExifUtils", "readExif filePath is empty or null");
            return null;
        }
        try {
            return s(new ExifInterface(str));
        } catch (IOException e) {
            kg8.o("ExifUtils", "readExif filePath error:", e);
            return null;
        }
    }

    public static String v(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            kg8.o("ExifUtils", "readExif filePath is empty or null", null);
            return null;
        }
        try {
            return new ExifInterface(str).getAttribute(str2);
        } catch (IOException e) {
            kg8.o("ExifUtils", "readExif filePath error:", e);
            return null;
        }
    }

    @WorkerThread
    public static String w(String str) {
        JSONObject jSONObject;
        if (str == null || str.isEmpty()) {
            kg8.b("ExifUtils", 3, "<replaceTagFlagInComment> userComment:Oplus_8388608 replaceTag:8388608 isTrue:true");
            return "Oplus_8388608";
        }
        String[] stringArray = zt4.f13129a.getResources().getStringArray(R$array.base_tagflags_prefixes);
        String a2 = ae7.a(str, stringArray);
        long c2 = ae7.c(str, stringArray);
        long j = NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS | c2;
        StringBuilder sb = new StringBuilder("<replaceTagFlagInComment> userComment:");
        sb.append(str);
        sb.append(" replaceTag:8388608 isTrue:true tagFlag:");
        sb.append(c2);
        kg8.b("ExifUtils", 3, lp6.b(sb, " newTagFlag:", j));
        if (a2 != null) {
            return str.substring(0, a2.length()) + j;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            kg8.l("ExifUtils", 3, "<replaceTagFlagInComment> failed error! " + e.getMessage(), null);
        }
        if (jSONObject.has("oplustag")) {
            jSONObject.put("oplustag", j);
            return jSONObject.toString();
        }
        kg8.G(3, "ExifUtils", "<replaceTagFlagInComment> not container key=oplustag error!");
        return str;
    }

    @VisibleForTesting
    public static boolean x(int i, String str) {
        tt7 tt7;
        int i2;
        if (TextUtils.isEmpty(str)) {
            kg8.K("ExifUtils", "saveRotateByAndroidExif, path is null", null);
            return false;
        }
        try {
            tt7 = new tt7(str);
        } catch (FileNotFoundException e) {
            kg8.o("ExifUtils", "saveRotateByAndroidExif, cannot find file to set exif ", e);
        } catch (IOException e2) {
            kg8.o("ExifUtils", "saveRotateByAndroidExif, Android-IOException cannot set exif ", e2);
        } catch (Exception e3) {
            kg8.o("ExifUtils", "saveRotateByAndroidExif, err cannot set exif ", e3);
        }
        if (!tt7.e()) {
            kg8.K("ExifUtils", "saveRotateByAndroidExif, file not exist!!!", null);
            return false;
        } else if (tt7.t() <= 1048576) {
            android.media.ExifInterface exifInterface = new android.media.ExifInterface(str);
            int i3 = i % 360;
            if (i3 < 0) {
                i3 += 360;
            }
            if (i3 < 90) {
                i2 = 1;
            } else if (i3 < 180) {
                i2 = 6;
            } else if (i3 < 270) {
                i2 = 3;
            } else {
                i2 = 8;
            }
            exifInterface.setAttribute(ExifInterface.TAG_ORIENTATION, String.valueOf(i2));
            exifInterface.saveAttributes();
            return true;
        } else {
            kg8.K("ExifUtils", "saveRotateByAndroidExif, Android-File is too large to write Exif!", null);
            return false;
        }
    }

    public static void y(Context context, Uri uri, long j) {
        if (uri == null || context == null) {
            kg8.I("ExifUtils", "setDateTakenToExifInterface fileUri or context is null");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw");
            if (openFileDescriptor == null) {
                kg8.I("ExifUtils", "setDateTakenToExifInterface descriptor is null");
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                    return;
                }
                return;
            }
            z(new ExifInterface(openFileDescriptor.getFileDescriptor()), j);
            kg8.d("ExifUtils", "setDateTakenToExifInterface cost time =  " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
            openFileDescriptor.close();
        } catch (Exception e) {
            k85.b("setDateTakenToExifInterface ", e, "ExifUtils");
        }
    }

    public static void z(ExifInterface exifInterface, long j) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        String b2 = b(instance);
        exifInterface.setAttribute(ExifInterface.TAG_DATETIME, b2);
        exifInterface.setAttribute(ExifInterface.TAG_DATETIME_DIGITIZED, b2);
        exifInterface.setAttribute(ExifInterface.TAG_DATETIME_ORIGINAL, b2);
        exifInterface.setAttribute(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, String.valueOf(j % 1000));
        exifInterface.setAttribute(ExifInterface.TAG_OFFSET_TIME_ORIGINAL, uam.l());
        instance.setTimeZone(TimeZone.getTimeZone("UTC"));
        instance.setTimeInMillis(j);
        exifInterface.setAttribute(ExifInterface.TAG_GPS_DATESTAMP, f(instance));
        exifInterface.setAttribute(ExifInterface.TAG_GPS_TIMESTAMP, h(instance));
        exifInterface.saveAttributes();
    }
}
