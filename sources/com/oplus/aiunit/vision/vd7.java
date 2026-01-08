package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import androidx.exifinterface.media.ExifInterface;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.gallery.cobox.codec.metadata.HDRScheme;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: ExifInterfaceExt.kt */
@SourceDebugExtension({"SMAP\nExifInterfaceExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExifInterfaceExt.kt\ncom/oplus/gallery/cobox/codec/metadata/impl/ExifInterfaceExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,506:1\n288#2,2:507\n*S KotlinDebug\n*F\n+ 1 ExifInterfaceExt.kt\ncom/oplus/gallery/cobox/codec/metadata/impl/ExifInterfaceExtKt\n*L\n260#1:507,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vd7 {
    @SuppressLint({"RestrictedApi"})

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f11199a = CollectionsKt.listOf((Object[]) new String[]{ExifInterface.TAG_IMAGE_WIDTH, ExifInterface.TAG_IMAGE_LENGTH, ExifInterface.TAG_BITS_PER_SAMPLE, ExifInterface.TAG_COMPRESSION, ExifInterface.TAG_PHOTOMETRIC_INTERPRETATION, ExifInterface.TAG_ORIENTATION, ExifInterface.TAG_SAMPLES_PER_PIXEL, ExifInterface.TAG_PLANAR_CONFIGURATION, ExifInterface.TAG_Y_CB_CR_SUB_SAMPLING, ExifInterface.TAG_Y_CB_CR_POSITIONING, ExifInterface.TAG_X_RESOLUTION, ExifInterface.TAG_Y_RESOLUTION, ExifInterface.TAG_RESOLUTION_UNIT, ExifInterface.TAG_STRIP_OFFSETS, ExifInterface.TAG_ROWS_PER_STRIP, ExifInterface.TAG_STRIP_BYTE_COUNTS, ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT, ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, ExifInterface.TAG_TRANSFER_FUNCTION, ExifInterface.TAG_WHITE_POINT, ExifInterface.TAG_PRIMARY_CHROMATICITIES, ExifInterface.TAG_Y_CB_CR_COEFFICIENTS, ExifInterface.TAG_REFERENCE_BLACK_WHITE, ExifInterface.TAG_DATETIME, ExifInterface.TAG_IMAGE_DESCRIPTION, ExifInterface.TAG_MAKE, ExifInterface.TAG_MODEL, ExifInterface.TAG_SOFTWARE, ExifInterface.TAG_ARTIST, ExifInterface.TAG_COPYRIGHT, ExifInterface.TAG_EXIF_VERSION, ExifInterface.TAG_FLASHPIX_VERSION, ExifInterface.TAG_COLOR_SPACE, ExifInterface.TAG_GAMMA, ExifInterface.TAG_PIXEL_X_DIMENSION, ExifInterface.TAG_PIXEL_Y_DIMENSION, ExifInterface.TAG_COMPONENTS_CONFIGURATION, ExifInterface.TAG_COMPRESSED_BITS_PER_PIXEL, ExifInterface.TAG_MAKER_NOTE, ExifInterface.TAG_USER_COMMENT, ExifInterface.TAG_RELATED_SOUND_FILE, ExifInterface.TAG_DATETIME_ORIGINAL, ExifInterface.TAG_DATETIME_DIGITIZED, ExifInterface.TAG_OFFSET_TIME, ExifInterface.TAG_OFFSET_TIME_ORIGINAL, ExifInterface.TAG_OFFSET_TIME_DIGITIZED, ExifInterface.TAG_SUBSEC_TIME, ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, ExifInterface.TAG_EXPOSURE_TIME, ExifInterface.TAG_F_NUMBER, ExifInterface.TAG_EXPOSURE_PROGRAM, ExifInterface.TAG_SPECTRAL_SENSITIVITY, ExifInterface.TAG_PHOTOGRAPHIC_SENSITIVITY, ExifInterface.TAG_OECF, ExifInterface.TAG_SENSITIVITY_TYPE, ExifInterface.TAG_STANDARD_OUTPUT_SENSITIVITY, ExifInterface.TAG_RECOMMENDED_EXPOSURE_INDEX, ExifInterface.TAG_ISO_SPEED, ExifInterface.TAG_ISO_SPEED_LATITUDE_YYY, ExifInterface.TAG_ISO_SPEED_LATITUDE_ZZZ, ExifInterface.TAG_SHUTTER_SPEED_VALUE, "ApertureValue", ExifInterface.TAG_BRIGHTNESS_VALUE, ExifInterface.TAG_EXPOSURE_BIAS_VALUE, ExifInterface.TAG_MAX_APERTURE_VALUE, ExifInterface.TAG_SUBJECT_DISTANCE, ExifInterface.TAG_METERING_MODE, ExifInterface.TAG_LIGHT_SOURCE, ExifInterface.TAG_FLASH, ExifInterface.TAG_SUBJECT_AREA, ExifInterface.TAG_FOCAL_LENGTH, ExifInterface.TAG_FLASH_ENERGY, ExifInterface.TAG_SPATIAL_FREQUENCY_RESPONSE, ExifInterface.TAG_FOCAL_PLANE_X_RESOLUTION, ExifInterface.TAG_FOCAL_PLANE_Y_RESOLUTION, ExifInterface.TAG_FOCAL_PLANE_RESOLUTION_UNIT, ExifInterface.TAG_SUBJECT_LOCATION, ExifInterface.TAG_EXPOSURE_INDEX, ExifInterface.TAG_SENSING_METHOD, ExifInterface.TAG_FILE_SOURCE, ExifInterface.TAG_SCENE_TYPE, ExifInterface.TAG_CFA_PATTERN, ExifInterface.TAG_CUSTOM_RENDERED, ExifInterface.TAG_EXPOSURE_MODE, ExifInterface.TAG_WHITE_BALANCE, ExifInterface.TAG_DIGITAL_ZOOM_RATIO, ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, ExifInterface.TAG_SCENE_CAPTURE_TYPE, ExifInterface.TAG_GAIN_CONTROL, "Contrast", "Saturation", ExifInterface.TAG_SHARPNESS, ExifInterface.TAG_DEVICE_SETTING_DESCRIPTION, ExifInterface.TAG_SUBJECT_DISTANCE_RANGE, ExifInterface.TAG_IMAGE_UNIQUE_ID, "CameraOwnerName", "CameraOwnerName", ExifInterface.TAG_BODY_SERIAL_NUMBER, ExifInterface.TAG_LENS_SPECIFICATION, ExifInterface.TAG_LENS_MAKE, ExifInterface.TAG_LENS_MODEL, ExifInterface.TAG_LENS_SERIAL_NUMBER, ExifInterface.TAG_GPS_VERSION_ID, ExifInterface.TAG_GPS_LATITUDE_REF, ExifInterface.TAG_GPS_LATITUDE, ExifInterface.TAG_GPS_LONGITUDE_REF, ExifInterface.TAG_GPS_LONGITUDE, ExifInterface.TAG_GPS_ALTITUDE_REF, ExifInterface.TAG_GPS_ALTITUDE, ExifInterface.TAG_GPS_TIMESTAMP, ExifInterface.TAG_GPS_SATELLITES, ExifInterface.TAG_GPS_STATUS, ExifInterface.TAG_GPS_MEASURE_MODE, ExifInterface.TAG_GPS_DOP, ExifInterface.TAG_GPS_SPEED_REF, ExifInterface.TAG_GPS_SPEED, ExifInterface.TAG_GPS_TRACK_REF, ExifInterface.TAG_GPS_TRACK, ExifInterface.TAG_GPS_IMG_DIRECTION_REF, ExifInterface.TAG_GPS_IMG_DIRECTION, ExifInterface.TAG_GPS_MAP_DATUM, ExifInterface.TAG_GPS_DEST_LATITUDE_REF, ExifInterface.TAG_GPS_DEST_LATITUDE, ExifInterface.TAG_GPS_DEST_LONGITUDE_REF, ExifInterface.TAG_GPS_DEST_LONGITUDE, ExifInterface.TAG_GPS_DEST_BEARING_REF, ExifInterface.TAG_GPS_DEST_BEARING, ExifInterface.TAG_GPS_DEST_DISTANCE_REF, ExifInterface.TAG_GPS_DEST_DISTANCE, ExifInterface.TAG_GPS_PROCESSING_METHOD, ExifInterface.TAG_GPS_AREA_INFORMATION, ExifInterface.TAG_GPS_DATESTAMP, ExifInterface.TAG_GPS_DIFFERENTIAL, ExifInterface.TAG_GPS_H_POSITIONING_ERROR, ExifInterface.TAG_INTEROPERABILITY_INDEX, ExifInterface.TAG_THUMBNAIL_IMAGE_LENGTH, ExifInterface.TAG_THUMBNAIL_IMAGE_WIDTH, ExifInterface.TAG_THUMBNAIL_ORIENTATION, ExifInterface.TAG_DNG_VERSION, ExifInterface.TAG_DEFAULT_CROP_SIZE, ExifInterface.TAG_ORF_THUMBNAIL_IMAGE, ExifInterface.TAG_ORF_PREVIEW_IMAGE_START, ExifInterface.TAG_ORF_PREVIEW_IMAGE_LENGTH, ExifInterface.TAG_ORF_ASPECT_FRAME, ExifInterface.TAG_RW2_SENSOR_BOTTOM_BORDER, ExifInterface.TAG_RW2_SENSOR_LEFT_BORDER, ExifInterface.TAG_RW2_SENSOR_RIGHT_BORDER, ExifInterface.TAG_RW2_SENSOR_TOP_BORDER, ExifInterface.TAG_RW2_ISO, ExifInterface.TAG_RW2_JPG_FROM_RAW, ExifInterface.TAG_XMP, ExifInterface.TAG_NEW_SUBFILE_TYPE, ExifInterface.TAG_SUBFILE_TYPE});

    /* compiled from: ExifInterfaceExt.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $except;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$except = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hbd.a("[writeExif] failed, metadata type is MediaMetadata, caused by: ", this.$except);
        }
    }

    public static final boolean a(long j, long j2) {
        if (j == -1 || (j & j2) != j2) {
            return false;
        }
        return true;
    }

    public static long b(ExifInterface exifInterface) {
        Object obj;
        List listOf = CollectionsKt.listOf((Object[]) new String[]{"Oplus_", "Oppo_"});
        String attribute = exifInterface.getAttribute(ExifInterface.TAG_USER_COMMENT);
        if (attribute == null) {
            cj.a("ExifInterfaceExt", sd7.INSTANCE);
        } else {
            Iterator it = listOf.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (StringsKt.startsWith(attribute, (String) obj, true)) {
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                String substring = attribute.substring(str.length());
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                Long longOrNull = StringsKt.toLongOrNull(substring);
                if (longOrNull != null) {
                    return longOrNull.longValue();
                }
            }
            cj.g("ExifInterfaceExt", null, new rd7(attribute));
        }
        return -1;
    }

    public static final LinkedHashMap c(ExifInterface exifInterface) {
        HDRScheme hDRScheme;
        Intrinsics.checkNotNullParameter(exifInterface, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : f11199a) {
            String attribute = exifInterface.getAttribute(str);
            if (attribute != null) {
                int hashCode = str.hashCode();
                if (hashCode != -1978566668) {
                    if (hashCode != -666122239) {
                        if (hashCode == 542970187 && str.equals(ExifInterface.TAG_IMAGE_WIDTH)) {
                        }
                        linkedHashMap.put(str, attribute);
                    } else if (!str.equals(ExifInterface.TAG_IMAGE_LENGTH)) {
                        linkedHashMap.put(str, attribute);
                    }
                } else if (!str.equals(ExifInterface.TAG_USER_COMMENT)) {
                    linkedHashMap.put(str, attribute);
                } else {
                    long b = b(exifInterface);
                    if (b == -1) {
                        hDRScheme = HDRScheme.HDR_NONE;
                    } else if (a(b, 262144)) {
                        hDRScheme = HDRScheme.LOCAL_HDR;
                    } else if (a(b, 2097152)) {
                        hDRScheme = HDRScheme.ULTRA_HDR;
                    } else if (a(b, 536870912)) {
                        hDRScheme = HDRScheme.OPLUS_UHDR;
                    } else {
                        cj.a("ExifInterfaceExt", new qd7(b));
                        hDRScheme = null;
                    }
                    if (hDRScheme != null) {
                        linkedHashMap.put("hdr-scheme", hDRScheme);
                        linkedHashMap.put(str, attribute);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static long d(ExifInterface exifInterface) {
        Intrinsics.checkNotNullParameter(exifInterface, "<this>");
        String attribute = exifInterface.getAttribute(ExifInterface.TAG_USER_COMMENT);
        if (attribute == null) {
            cj.a("ExifInterfaceExt", ud7.INSTANCE);
            return -1;
        }
        long b = b(exifInterface);
        Ref.LongRef longRef = new Ref.LongRef();
        if (b != -1) {
            longRef.element = -1 & (NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS | b);
            cj.a("ExifInterfaceExt", new td7(b, longRef));
            exifInterface.setAttribute(ExifInterface.TAG_USER_COMMENT, StringsKt__StringsJVMKt.replace$default(attribute, "_" + b, "_" + longRef.element, false, 4, (Object) null));
            exifInterface.saveAttributes();
        }
        return longRef.element;
    }

    public static final void e(ExifInterface exifInterface, qyc qyc) {
        Object obj;
        String obj2;
        Intrinsics.checkNotNullParameter(exifInterface, "<this>");
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
        try {
            Result.Companion companion = Result.Companion;
            for (String str : f11199a) {
                Object a2 = qyc.a(str);
                if (!(a2 == null || (obj2 = a2.toString()) == null)) {
                    exifInterface.setAttribute(str, obj2);
                }
            }
            exifInterface.saveAttributes();
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            cj.d("ExifInterfaceExt", null, new a(r3), 2);
            throw r3;
        }
    }
}
