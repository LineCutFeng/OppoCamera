package com.oplus.gallery.foundation.exif.raw;

import android.annotation.SuppressLint;
import android.location.Location;
import android.util.Rational;
import androidx.exifinterface.media.ExifInterface;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.era;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ls1;
import com.oplus.aiunit.vision.m7i;
import com.oplus.aiunit.vision.ryc;
import com.oplus.aiunit.vision.xy1;
import com.oplus.gallery.foundation.exif.raw.PhotoMetadata;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* compiled from: ExifMetadata.java */
/* loaded from: classes9.dex */
public final class a extends xy1 implements PhotoMetadata {
    public Location s;

    /* compiled from: ExifMetadata.java */
    /* renamed from: com.oplus.gallery.foundation.exif.raw.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static /* synthetic */ class C0764a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13974a;

        static {
            int[] iArr = new int[Ifd.values().length];
            f13974a = iArr;
            try {
                iArr[Ifd.IFD_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13974a[Ifd.EXIF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13974a[Ifd.GPS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @SuppressLint({HttpHeaders.RANGE})
    public a(InputStream inputStream) {
        int[] c;
        Location location = new Location(this.p);
        this.s = location;
        location.setLatitude(Double.NaN);
        this.s.setLongitude(Double.NaN);
        try {
            era era = new era(inputStream);
            while (era.n()) {
                int i = C0764a.f13974a[era.d.ordinal()];
                if (i == 1) {
                    int i2 = era.b;
                    if (i2 == 271) {
                        h(PhotoMetadata.j, era.m());
                    } else if (i2 == 272) {
                        h(PhotoMetadata.l, era.m());
                    } else if (i2 == 41989 && (c = era.c()) != null && c.length > 0) {
                        h(PhotoMetadata.g, Integer.valueOf(c[0]));
                    }
                    f(era);
                } else if (i == 2) {
                    f(era);
                } else if (i == 3) {
                    g(era);
                }
            }
            era.close();
        } catch (Throwable th) {
            kg8.o(this.p, "ExifMetadata() - Error when IFD enumerator", th);
        }
        double latitude = this.s.getLatitude();
        double longitude = this.s.getLongitude();
        if (Double.isNaN(latitude) || Double.isNaN(longitude)) {
            this.s = null;
        }
    }

    public static double d(Rational[] rationalArr) {
        if (rationalArr == null || rationalArr.length < 3) {
            return Double.NaN;
        }
        double doubleValue = rationalArr[0].doubleValue();
        double doubleValue2 = rationalArr[1].doubleValue();
        return ((rationalArr[2].doubleValue() * 1.0d) / 3600.0d) + ((doubleValue2 * 1.0d) / 60.0d) + doubleValue;
    }

    public static double e(Rational[] rationalArr) {
        if (rationalArr == null || rationalArr.length < 3) {
            return Double.NaN;
        }
        double numerator = ((double) (((long) rationalArr[0].getNumerator()) & 4294967295L)) / ((double) (((long) rationalArr[0].getDenominator()) & 4294967295L));
        double numerator2 = ((double) (((long) rationalArr[1].getNumerator()) & 4294967295L)) / ((double) (((long) rationalArr[1].getDenominator()) & 4294967295L));
        return (((((double) (((long) rationalArr[2].getNumerator()) & 4294967295L)) / ((double) (4294967295L & ((long) rationalArr[2].getDenominator())))) * 1.0d) / 3600.0d) + ((numerator2 * 1.0d) / 60.0d) + numerator;
    }

    @Override // com.oplus.aiunit.vision.xy1
    public final <TValue> TValue b(m7i<TValue> m7i) {
        if (m7i == PhotoMetadata.i) {
            return (TValue) this.s;
        }
        if (m7i == ls1.f6894a) {
            return (TValue) Boolean.FALSE;
        }
        xy1.a aVar = this.r.get(m7i.c);
        while (aVar != null && aVar.b != m7i) {
            aVar = this.r.get(m7i.c);
        }
        if (aVar == null || !aVar.f12318a) {
            return m7i.f7073a;
        }
        return (TValue) aVar.d;
    }

    public final void f(era era) {
        PhotoMetadata.WhiteBalance whiteBalance;
        switch (era.b) {
            case 33434:
                Rational[] k = era.k();
                if (k != null && k.length > 0) {
                    h(PhotoMetadata.d, k[0]);
                    return;
                }
                return;
            case 33437:
                Rational[] k2 = era.k();
                if (k2 != null && k2.length > 0) {
                    h(PhotoMetadata.c, Double.valueOf(k2[0].doubleValue()));
                    return;
                }
                return;
            case 34855:
                int[] c = era.c();
                if (c != null && c.length > 0) {
                    h(PhotoMetadata.h, Integer.valueOf(c[0]));
                    return;
                }
                return;
            case 36867:
                String m = era.m();
                if (m != null && !m.isEmpty()) {
                    try {
                        h(ryc.b, Long.valueOf(new SimpleDateFormat("yyyy:MM:dd HH:mm:ss").parse(m).getTime()));
                        return;
                    } catch (Throwable th) {
                        kg8.o(this.p, "processExif() - Error when parse date time original", th);
                        return;
                    }
                } else {
                    return;
                }
            case 37385:
                int[] c2 = era.c();
                if (c2 != null && c2.length > 0) {
                    h(PhotoMetadata.e, new FlashData(c2[0]));
                    return;
                }
                return;
            case 37386:
                Rational[] k3 = era.k();
                if (k3 != null && k3.length > 0) {
                    h(PhotoMetadata.f, k3[0]);
                    return;
                }
                return;
            case 37500:
                h(PhotoMetadata.k, era.a());
                return;
            case 41987:
                int[] c3 = era.c();
                if (c3 != null && c3.length > 0) {
                    if (c3[0] == 0) {
                        whiteBalance = PhotoMetadata.WhiteBalance.AUTO;
                    } else {
                        whiteBalance = PhotoMetadata.WhiteBalance.MANUAL;
                    }
                    h(PhotoMetadata.m, whiteBalance);
                    return;
                }
                return;
            case 41989:
                int[] c4 = era.c();
                if (c4 != null && c4.length > 0) {
                    h(PhotoMetadata.g, Integer.valueOf(c4[0]));
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:101:0x019e */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.oplus.gallery.foundation.exif.raw.a] */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.oplus.aiunit.vision.az1] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.String] */
    public final void g(era era) {
        double d;
        double d2;
        double d3;
        long j;
        int i = era.b;
        m7i<Long> m7i = PhotoMetadata.n;
        if (i != 29) {
            int i2 = 1;
            double d4 = 1.0d;
            switch (i) {
                case 1:
                    String m = era.m();
                    if (m != null && m.length() > 0) {
                        double latitude = this.s.getLatitude();
                        if (!Double.isNaN(latitude)) {
                            d4 = latitude;
                        }
                        if (m.equals(ExifInterface.LATITUDE_SOUTH)) {
                            i2 = -1;
                        }
                        this.s.setLatitude(((double) i2) * d4);
                        return;
                    }
                    return;
                case 2:
                    Rational[] k = era.k();
                    if (era.c == 5) {
                        d = e(k);
                    } else {
                        d = d(k);
                    }
                    if (!Double.isNaN(d)) {
                        double latitude2 = this.s.getLatitude();
                        if (!Double.isNaN(latitude2)) {
                            d4 = latitude2;
                        }
                        this.s.setLatitude(d4 * d);
                        return;
                    }
                    return;
                case 3:
                    String m2 = era.m();
                    if (m2 != null && m2.length() > 0) {
                        double longitude = this.s.getLongitude();
                        if (!Double.isNaN(longitude)) {
                            d4 = longitude;
                        }
                        if (m2.equals(ExifInterface.LONGITUDE_WEST)) {
                            i2 = -1;
                        }
                        this.s.setLongitude(((double) i2) * d4);
                        return;
                    }
                    return;
                case 4:
                    Rational[] k2 = era.k();
                    if (era.c == 5) {
                        d2 = e(k2);
                    } else {
                        d2 = d(k2);
                    }
                    if (!Double.isNaN(d2)) {
                        double longitude2 = this.s.getLongitude();
                        if (!Double.isNaN(longitude2)) {
                            d4 = longitude2;
                        }
                        this.s.setLongitude(d4 * d2);
                        return;
                    }
                    return;
                case 5:
                    int[] c = era.c();
                    if (c != null && c.length > 0) {
                        if (c[0] == 1) {
                            d3 = -1.0d;
                        } else {
                            d3 = 1.0d;
                        }
                        if (this.s.hasAltitude()) {
                            d4 = this.s.getAltitude();
                        }
                        this.s.setAltitude(d3 * d4);
                        return;
                    }
                    return;
                case 6:
                    Rational[] k3 = era.k();
                    if (k3 != null && k3.length > 0) {
                        double doubleValue = k3[0].doubleValue();
                        if (this.s.hasAltitude()) {
                            d4 = this.s.getAltitude();
                        }
                        this.s.setAltitude(d4 * doubleValue);
                        return;
                    }
                    return;
                case 7:
                    Rational[] k4 = era.k();
                    if (k4 != null && k4.length > 0) {
                        long j2 = 0;
                        for (int i3 = 0; i3 < k4.length; i3++) {
                            if (i3 == 0) {
                                j = Math.round(k4[i3].doubleValue() * 3600000.0d);
                            } else if (i3 == 1) {
                                j = Math.round(k4[i3].doubleValue() * 60000.0d);
                            } else if (i3 == 2) {
                                j = Math.round(k4[i3].doubleValue() * 1000.0d);
                            }
                            j2 = j + j2;
                        }
                        if (b(m7i) != null) {
                            h(m7i, Long.valueOf(((Long) b(m7i)).longValue() + j2));
                            return;
                        } else {
                            h(m7i, Long.valueOf(j2));
                            return;
                        }
                    } else {
                        return;
                    }
                default:
                    return;
            }
        } else {
            String m3 = era.m();
            if (m3 != null && !m3.isEmpty()) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd");
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                try {
                    long time = simpleDateFormat.parse(m3).getTime();
                    if (b(m7i) != null) {
                        h(m7i, Long.valueOf(time + ((Long) b(m7i)).longValue()));
                    } else {
                        h(m7i, Long.valueOf(time));
                    }
                } catch (Throwable th) {
                    while (true) {
                        this = this.p;
                        kg8.o(this, "processExif() - Error when parse GPS date stamp", th);
                        return;
                    }
                }
            }
        }
    }

    public final <TValue> boolean h(m7i<TValue> m7i, TValue tvalue) {
        boolean z;
        Object obj;
        m7i<Location> m7i2 = PhotoMetadata.i;
        boolean z2 = false;
        if (m7i == m7i2) {
            Location location = (Location) tvalue;
            a();
            Object obj2 = this.s;
            this.s = location;
            a();
            xy1.a aVar = this.r.get(m7i2.c);
            if (aVar != null) {
                return c(aVar, obj2, location);
            }
            if (obj2 != null) {
                return !obj2.equals(location);
            }
            if (location != null) {
                z2 = true;
            }
            return z2;
        }
        if ((m7i.b & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (!m7i.e.isAssignableFrom(a.class)) {
                if ((m7i.b & 4) != 0) {
                    z2 = true;
                }
                if (!z2) {
                    throw new IllegalArgumentException("Property " + m7i + " is not owned by type " + a.class + ".");
                }
            }
            a();
            xy1.a aVar2 = this.r.get(m7i.c);
            if (aVar2 == null) {
                aVar2 = new xy1.a(m7i);
                this.r.put(m7i.c, aVar2);
                obj = m7i.f7073a;
            } else if (aVar2.f12318a) {
                obj = aVar2.d;
            } else {
                obj = aVar2.b.f7073a;
            }
            aVar2.f12318a = true;
            aVar2.d = tvalue;
            return c(aVar2, obj, tvalue);
        }
        throw new RuntimeException("Property " + m7i + " is read-only.");
    }
}
