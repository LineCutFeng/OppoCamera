package com.oplus.gallery.foundation.exif.raw;

import android.location.Location;
import android.util.Rational;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.m7i;
import com.oplus.aiunit.vision.ryc;

/* loaded from: classes9.dex */
public interface PhotoMetadata extends ryc {
    public static final m7i<Double> c = new m7i<>("ApertureValue", 0, Double.class, PhotoMetadata.class, null);
    public static final m7i<Rational> d = new m7i<>(ExifInterface.TAG_EXPOSURE_TIME, 0, Rational.class, PhotoMetadata.class, null);
    public static final m7i<FlashData> e = new m7i<>("FlashData", 0, FlashData.class, PhotoMetadata.class, null);
    public static final m7i<Rational> f = new m7i<>(ExifInterface.TAG_FOCAL_LENGTH, 0, Rational.class, PhotoMetadata.class, null);
    public static final m7i<Integer> g = new m7i<>(ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, 0, Integer.class, PhotoMetadata.class, null);
    public static final m7i<Integer> h = new m7i<>(ExifInterface.TAG_RW2_ISO, 0, Integer.class, PhotoMetadata.class, null);
    public static final m7i<Location> i = new m7i<>("Location", 0, Location.class, PhotoMetadata.class, null);
    public static final m7i<String> j = new m7i<>(ExifInterface.TAG_MAKE, 0, String.class, PhotoMetadata.class, null);
    public static final m7i<Object> k = new m7i<>(ExifInterface.TAG_MAKER_NOTE, 0, Object.class, PhotoMetadata.class, null);
    public static final m7i<String> l = new m7i<>(ExifInterface.TAG_MODEL, 0, String.class, PhotoMetadata.class, null);
    public static final m7i<WhiteBalance> m = new m7i<>(ExifInterface.TAG_WHITE_BALANCE, 0, WhiteBalance.class, PhotoMetadata.class, null);
    public static final m7i<Long> n = new m7i<>("GPSDateTimeStamp", 0, Long.class, PhotoMetadata.class, null);
    public static final m7i<String> o = new m7i<>(ExifInterface.TAG_USER_COMMENT, 0, String.class, PhotoMetadata.class, null);

    /* loaded from: classes9.dex */
    public enum WhiteBalance {
        AUTO,
        MANUAL
    }
}
