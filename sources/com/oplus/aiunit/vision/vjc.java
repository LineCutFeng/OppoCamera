package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.yce;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;
import kotlin.text.Typography;

/* compiled from: MediaDetails.java */
/* loaded from: classes8.dex */
public final class vjc implements Iterable<Map.Entry<Integer, Object>> {
    public static final String c = Character.toString(Typography.times);
    public static final Pattern d = Pattern.compile("_([0-9]+):");

    /* renamed from: a  reason: collision with root package name */
    public final TreeMap<Integer, Object> f11296a = new TreeMap<>();
    public final HashMap<Integer, Integer> b = new HashMap<>();

    /* compiled from: MediaDetails.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f11297a;

        public a(int i) {
            this.f11297a = i;
        }
    }

    public static void c(vjc vjc, String str, Uri uri) {
        Throwable th;
        ParcelFileDescriptor parcelFileDescriptor;
        Exception e;
        if (!TextUtils.isEmpty(str)) {
            ParcelFileDescriptor parcelFileDescriptor2 = null;
            ExifInterface exifInterface = null;
            try {
                parcelFileDescriptor = ut7.j().e(zt4.f13129a, uri);
                if (parcelFileDescriptor != null) {
                    try {
                        try {
                            exifInterface = new ExifInterface(parcelFileDescriptor.getFileDescriptor());
                        } catch (Exception e2) {
                            e = e2;
                            kg8.K("MediaDetails", "extractExifInfo, IOException: ", e);
                            f(vjc, str, uri, -1);
                            yfa.a(parcelFileDescriptor);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        parcelFileDescriptor2 = parcelFileDescriptor;
                        f(vjc, str, uri, -1);
                        yfa.a(parcelFileDescriptor2);
                        throw th;
                    }
                }
                if (exifInterface != null) {
                    e(vjc, exifInterface, ExifInterface.TAG_FLASH, 105);
                    e(vjc, exifInterface, ExifInterface.TAG_MODEL, 101);
                    e(vjc, exifInterface, ExifInterface.TAG_F_NUMBER, 103);
                    e(vjc, exifInterface, ExifInterface.TAG_ISO_SPEED_RATINGS, 104);
                    e(vjc, exifInterface, ExifInterface.TAG_WHITE_BALANCE, 106);
                    e(vjc, exifInterface, ExifInterface.TAG_EXPOSURE_TIME, 108);
                    e(vjc, exifInterface, ExifInterface.TAG_EXPOSURE_BIAS_VALUE, 109);
                    e(vjc, exifInterface, ExifInterface.TAG_LENS_MODEL, 110);
                    e(vjc, exifInterface, ExifInterface.TAG_FOCAL_LENGTH, 102);
                    e(vjc, exifInterface, ExifInterface.TAG_MAX_APERTURE_VALUE, 111);
                    e(vjc, exifInterface, ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, 112);
                    e(vjc, exifInterface, ExifInterface.TAG_DIGITAL_ZOOM_RATIO, 113);
                    e(vjc, exifInterface, ExifInterface.TAG_MAKE, 114);
                }
            } catch (Exception e3) {
                parcelFileDescriptor = null;
                e = e3;
            } catch (Throwable th3) {
                th = th3;
                f(vjc, str, uri, -1);
                yfa.a(parcelFileDescriptor2);
                throw th;
            }
            f(vjc, str, uri, -1);
            yfa.a(parcelFileDescriptor);
        }
    }

    public static void e(vjc vjc, ExifInterface exifInterface, String str, int i) {
        String attribute = exifInterface.getAttribute(str);
        if (attribute != null) {
            try {
                if (i == 105) {
                    if (attribute.contains(",")) {
                        attribute = attribute.substring(0, attribute.lastIndexOf(","));
                    } else if (attribute.contains(".")) {
                        attribute = attribute.substring(0, attribute.lastIndexOf("."));
                    }
                    vjc.b(i, new a(Integer.parseInt(attribute)));
                    return;
                }
                vjc.b(i, attribute);
            } catch (NumberFormatException e) {
                kg8.o("MediaDetails", "setExifData", e);
            }
        }
    }

    public static void f(vjc vjc, String str, Uri uri, int i) {
        InputStream inputStream;
        int i2;
        try {
            inputStream = null;
            try {
                yce.a aVar = new yce.a();
                aVar.a(str);
                aVar.d = uri;
                inputStream = ut7.j().a(zt4.f13129a, new yce(aVar));
                BitmapFactory.Options i3 = w85.i(inputStream);
                int i4 = i3.outWidth;
                int i5 = i3.outHeight;
                if (i != -1) {
                    if (i % 180 == 0) {
                        i2 = i4;
                    } else {
                        i2 = i5;
                    }
                    if (i % 180 == 0) {
                        i4 = i5;
                    }
                    i5 = i4;
                    i4 = i2;
                }
                vjc.b(10, String.format("%d %s %d", Integer.valueOf(i4), c, Integer.valueOf(i5)));
            } catch (Exception e) {
                kg8.o("MediaDetails", "setWidthAndHeight", e);
            }
            yfa.a(inputStream);
        } catch (Throwable th) {
            yfa.a(inputStream);
            throw th;
        }
    }

    public final void b(int i, Object obj) {
        this.f11296a.put(Integer.valueOf(i), obj);
    }

    public final Object d(int i) {
        return this.f11296a.get(Integer.valueOf(i));
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<Integer, Object>> iterator() {
        return this.f11296a.entrySet().iterator();
    }
}
