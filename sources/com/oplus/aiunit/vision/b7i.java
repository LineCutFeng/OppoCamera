package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.provider.MediaStore;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.exifinterface.media.ExifInterface;
import com.meicam.sdk.NvsFxDescription;
import com.oplus.backup.sdk.common.utils.ModuleType;
import com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearConfig;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.TimeZone;
import java.util.regex.Pattern;
import org.apache.commons.io.IOUtils;

/* compiled from: ProgressiveModeExifInterface.java */
/* loaded from: classes9.dex */
public final class b7i {
    public static final Charset E;
    public static final byte[] F;
    public static final e[][] y;
    public final String b;
    public final FileDescriptor c;
    public int e;
    public int f;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public static final byte[] n = {-1, -40, -1};
    public static final byte[] o = {102, 116, 121, 112};
    public static final byte[] p = {109, 105, 102, 49};
    public static final byte[] q = {104, 101, 105, 99};
    public static final byte[] r = {79, 76, 89, 77, 80, 0};
    public static final byte[] s = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final String[] t = {"", "BYTE", NvsFxDescription.ParamInfoObject.PARAM_TYPE_STRING, "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE"};
    public static final int[] u = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] v = {65, 83, 67, 73, 73, 0, 0, 0};
    public static final int[] w = {8, 8, 8};
    public static final int[] x = {8};
    public static final e[] z = {new e("SubIFDPointer", 330), new e("ExifIFDPointer", 34665), new e("GPSInfoIFDPointer", 34853), new e("InteroperabilityIFDPointer", 40965), new e("CameraSettingsIFDPointer", 8224), new e("ImageProcessingIFDPointer", 8256)};
    public static final HashMap[] A = new HashMap[10];
    public static final HashMap[] B = new HashMap[10];
    public static final HashSet<String> C = new HashSet<>(Arrays.asList(ExifInterface.TAG_F_NUMBER, ExifInterface.TAG_DIGITAL_ZOOM_RATIO, ExifInterface.TAG_EXPOSURE_TIME, ExifInterface.TAG_SUBJECT_DISTANCE, ExifInterface.TAG_GPS_TIMESTAMP));
    public static final HashMap D = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap[] f2242a = new HashMap[10];
    public boolean d = false;
    public ByteOrder g = ByteOrder.BIG_ENDIAN;
    public FileInputStream m = null;

    /* compiled from: ProgressiveModeExifInterface.java */
    /* loaded from: classes9.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final int f2246a;
        public final int b;
        public final byte[] c;

        public d(int i, int i2, byte[] bArr) {
            this.f2246a = i;
            this.b = i2;
            this.c = bArr;
        }

        public static d a(String str) {
            byte[] bytes = str.concat("\u0000").getBytes(b7i.E);
            return new d(2, bytes.length, bytes);
        }

        public static d b(long j, ByteOrder byteOrder) {
            long[] jArr = {j};
            ByteBuffer wrap = ByteBuffer.wrap(new byte[b7i.u[4] * 1]);
            wrap.order(byteOrder);
            wrap.putInt((int) jArr[0]);
            return new d(4, 1, wrap.array());
        }

        public static d c(f fVar, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[b7i.u[5] * 1]);
            wrap.order(byteOrder);
            f fVar2 = new f[]{fVar}[0];
            wrap.putInt((int) fVar2.f2248a);
            wrap.putInt((int) fVar2.b);
            return new d(5, 1, wrap.array());
        }

        public static d d(int i, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[b7i.u[3] * 1]);
            wrap.order(byteOrder);
            wrap.putShort((short) new int[]{i}[0]);
            return new d(3, 1, wrap.array());
        }

        public final double e(ByteOrder byteOrder) {
            Serializable h = h(byteOrder);
            if (h == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            } else if (h instanceof String) {
                return Double.parseDouble((String) h);
            } else {
                if (h instanceof long[]) {
                    long[] jArr = (long[]) h;
                    if (jArr.length == 1) {
                        return (double) jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (h instanceof int[]) {
                    int[] iArr = (int[]) h;
                    if (iArr.length == 1) {
                        return (double) iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (h instanceof double[]) {
                    double[] dArr = (double[]) h;
                    if (dArr.length == 1) {
                        return dArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (h instanceof f[]) {
                    f[] fVarArr = (f[]) h;
                    if (fVarArr.length == 1) {
                        f fVar = fVarArr[0];
                        return ((double) fVar.f2248a) / ((double) fVar.b);
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a double value");
                }
            }
        }

        public final int f(ByteOrder byteOrder) {
            Serializable h = h(byteOrder);
            if (h == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            } else if (h instanceof String) {
                return Integer.parseInt((String) h);
            } else {
                if (h instanceof long[]) {
                    long[] jArr = (long[]) h;
                    if (jArr.length == 1) {
                        return (int) jArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else if (h instanceof int[]) {
                    int[] iArr = (int[]) h;
                    if (iArr.length == 1) {
                        return iArr[0];
                    }
                    throw new NumberFormatException("There are more than one component");
                } else {
                    throw new NumberFormatException("Couldn't find a integer value");
                }
            }
        }

        public final String g(ByteOrder byteOrder) {
            Serializable h = h(byteOrder);
            if (h == null) {
                return null;
            }
            if (h instanceof String) {
                return (String) h;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (h instanceof long[]) {
                long[] jArr = (long[]) h;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (h instanceof int[]) {
                int[] iArr = (int[]) h;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (h instanceof double[]) {
                double[] dArr = (double[]) h;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            } else if (!(h instanceof f[])) {
                return null;
            } else {
                f[] fVarArr = (f[]) h;
                while (i < fVarArr.length) {
                    sb.append(fVarArr[i].f2248a);
                    sb.append(IOUtils.DIR_SEPARATOR_UNIX);
                    sb.append(fVarArr[i].b);
                    i++;
                    if (i != fVarArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
        }

        /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
            jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 2, insn: 0x0125: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:94:0x0125
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
            */
        public final java.io.Serializable h(
/*
[342] Method generation error in method: com.oplus.aiunit.vision.b7i.d.h(java.nio.ByteOrder):java.io.Serializable, file: classes9.dex
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r12v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:195)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:344)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        
*/

        public final String toString() {
            StringBuilder sb = new StringBuilder("(");
            sb.append(b7i.t[this.f2246a]);
            sb.append(", data length:");
            return cic.a(sb, this.c.length, ")");
        }
    }

    /* compiled from: ProgressiveModeExifInterface.java */
    /* loaded from: classes9.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public final long f2248a;
        public final long b;

        public f(long j, long j2) {
            if (j2 == 0) {
                this.f2248a = 0;
                this.b = 1;
                return;
            }
            this.f2248a = j;
            this.b = j2;
        }

        public final String toString() {
            return this.f2248a + "/" + this.b;
        }
    }

    static {
        e[] eVarArr = {new e(ExifInterface.TAG_NEW_SUBFILE_TYPE, 254), new e(ExifInterface.TAG_SUBFILE_TYPE, 255), new e(ExifInterface.TAG_IMAGE_WIDTH, 256, 0), new e(ExifInterface.TAG_IMAGE_LENGTH, 257, 0), new e(ExifInterface.TAG_BITS_PER_SAMPLE, 258), new e(ExifInterface.TAG_COMPRESSION, 259), new e(ExifInterface.TAG_PHOTOMETRIC_INTERPRETATION, 262), new e(ExifInterface.TAG_IMAGE_DESCRIPTION, 270), new e(ExifInterface.TAG_MAKE, 271), new e(ExifInterface.TAG_MODEL, ModuleType.TYPE_CALLRECORD), new e(ExifInterface.TAG_STRIP_OFFSETS, 273, 0), new e(ExifInterface.TAG_ORIENTATION, 274), new e(ExifInterface.TAG_SAMPLES_PER_PIXEL, 277), new e(ExifInterface.TAG_ROWS_PER_STRIP, 278, 0), new e(ExifInterface.TAG_STRIP_BYTE_COUNTS, 279, 0), new e(ExifInterface.TAG_X_RESOLUTION, 282), new e(ExifInterface.TAG_Y_RESOLUTION, 283), new e(ExifInterface.TAG_PLANAR_CONFIGURATION, 284), new e(ExifInterface.TAG_RESOLUTION_UNIT, CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM), new e(ExifInterface.TAG_TRANSFER_FUNCTION, 301), new e(ExifInterface.TAG_SOFTWARE, 305), new e(ExifInterface.TAG_DATETIME, 306), new e(ExifInterface.TAG_ARTIST, 315), new e(ExifInterface.TAG_WHITE_POINT, 318), new e(ExifInterface.TAG_PRIMARY_CHROMATICITIES, 319), new e("SubIFDPointer", 330), new e(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT, 513), new e(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, 514), new e(ExifInterface.TAG_Y_CB_CR_COEFFICIENTS, 529), new e(ExifInterface.TAG_Y_CB_CR_SUB_SAMPLING, 530), new e(ExifInterface.TAG_Y_CB_CR_POSITIONING, 531), new e(ExifInterface.TAG_REFERENCE_BLACK_WHITE, 532), new e(ExifInterface.TAG_COPYRIGHT, 33432), new e("ExifIFDPointer", 34665), new e("GPSInfoIFDPointer", 34853), new e(ExifInterface.TAG_RW2_SENSOR_TOP_BORDER, 4), new e(ExifInterface.TAG_RW2_SENSOR_LEFT_BORDER, 5), new e(ExifInterface.TAG_RW2_SENSOR_BOTTOM_BORDER, 6), new e(ExifInterface.TAG_RW2_SENSOR_RIGHT_BORDER, 7), new e(ExifInterface.TAG_RW2_ISO, 23), new e(ExifInterface.TAG_RW2_JPG_FROM_RAW, 46)};
        y = new e[][]{eVarArr, new e[]{new e(ExifInterface.TAG_EXPOSURE_TIME, 33434), new e(ExifInterface.TAG_F_NUMBER, 33437), new e(ExifInterface.TAG_EXPOSURE_PROGRAM, 34850), new e(ExifInterface.TAG_SPECTRAL_SENSITIVITY, 34852), new e(ExifInterface.TAG_ISO_SPEED_RATINGS, 34855), new e(ExifInterface.TAG_OECF, 34856), new e(ExifInterface.TAG_EXIF_VERSION, 36864), new e(ExifInterface.TAG_DATETIME_ORIGINAL, 36867), new e(ExifInterface.TAG_DATETIME_DIGITIZED, 36868), new e(ExifInterface.TAG_COMPONENTS_CONFIGURATION, 37121), new e(ExifInterface.TAG_COMPRESSED_BITS_PER_PIXEL, 37122), new e(ExifInterface.TAG_SHUTTER_SPEED_VALUE, 37377), new e("ApertureValue", 37378), new e(ExifInterface.TAG_BRIGHTNESS_VALUE, 37379), new e(ExifInterface.TAG_EXPOSURE_BIAS_VALUE, 37380), new e(ExifInterface.TAG_MAX_APERTURE_VALUE, 37381), new e(ExifInterface.TAG_SUBJECT_DISTANCE, 37382), new e(ExifInterface.TAG_METERING_MODE, 37383), new e(ExifInterface.TAG_LIGHT_SOURCE, 37384), new e(ExifInterface.TAG_FLASH, 37385), new e(ExifInterface.TAG_FOCAL_LENGTH, 37386), new e(ExifInterface.TAG_SUBJECT_AREA, 37396), new e(ExifInterface.TAG_MAKER_NOTE, 37500), new e(ExifInterface.TAG_USER_COMMENT, 37510), new e(ExifInterface.TAG_SUBSEC_TIME, 37520), new e(ExifInterface.TAG_SUBSEC_TIME_ORIGINAL, 37521), new e(ExifInterface.TAG_SUBSEC_TIME_DIGITIZED, 37522), new e(ExifInterface.TAG_FLASHPIX_VERSION, 40960), new e(ExifInterface.TAG_COLOR_SPACE, 40961), new e(ExifInterface.TAG_PIXEL_X_DIMENSION, 40962, 0), new e(ExifInterface.TAG_PIXEL_Y_DIMENSION, 40963, 0), new e(ExifInterface.TAG_RELATED_SOUND_FILE, 40964), new e("InteroperabilityIFDPointer", 40965), new e(ExifInterface.TAG_FLASH_ENERGY, 41483), new e(ExifInterface.TAG_SPATIAL_FREQUENCY_RESPONSE, 41484), new e(ExifInterface.TAG_FOCAL_PLANE_X_RESOLUTION, 41486), new e(ExifInterface.TAG_FOCAL_PLANE_Y_RESOLUTION, 41487), new e(ExifInterface.TAG_FOCAL_PLANE_RESOLUTION_UNIT, 41488), new e(ExifInterface.TAG_SUBJECT_LOCATION, 41492), new e(ExifInterface.TAG_EXPOSURE_INDEX, 41493), new e(ExifInterface.TAG_SENSING_METHOD, 41495), new e(ExifInterface.TAG_FILE_SOURCE, 41728), new e(ExifInterface.TAG_SCENE_TYPE, 41729), new e(ExifInterface.TAG_CFA_PATTERN, 41730), new e(ExifInterface.TAG_CUSTOM_RENDERED, 41985), new e(ExifInterface.TAG_EXPOSURE_MODE, 41986), new e(ExifInterface.TAG_WHITE_BALANCE, 41987), new e(ExifInterface.TAG_DIGITAL_ZOOM_RATIO, 41988), new e(ExifInterface.TAG_FOCAL_LENGTH_IN_35MM_FILM, 41989), new e(ExifInterface.TAG_SCENE_CAPTURE_TYPE, 41990), new e(ExifInterface.TAG_GAIN_CONTROL, 41991), new e("Contrast", 41992), new e("Saturation", 41993), new e(ExifInterface.TAG_SHARPNESS, 41994), new e(ExifInterface.TAG_DEVICE_SETTING_DESCRIPTION, 41995), new e(ExifInterface.TAG_SUBJECT_DISTANCE_RANGE, 41996), new e(ExifInterface.TAG_IMAGE_UNIQUE_ID, 42016), new e(ExifInterface.TAG_DNG_VERSION, 50706), new e(ExifInterface.TAG_DEFAULT_CROP_SIZE, 50720, 0)}, new e[]{new e(ExifInterface.TAG_GPS_VERSION_ID, 0), new e(ExifInterface.TAG_GPS_LATITUDE_REF, 1), new e(ExifInterface.TAG_GPS_LATITUDE, 2), new e(ExifInterface.TAG_GPS_LONGITUDE_REF, 3), new e(ExifInterface.TAG_GPS_LONGITUDE, 4), new e(ExifInterface.TAG_GPS_ALTITUDE_REF, 5), new e(ExifInterface.TAG_GPS_ALTITUDE, 6), new e(ExifInterface.TAG_GPS_TIMESTAMP, 7), new e(ExifInterface.TAG_GPS_SATELLITES, 8), new e(ExifInterface.TAG_GPS_STATUS, 9), new e(ExifInterface.TAG_GPS_MEASURE_MODE, 10), new e(ExifInterface.TAG_GPS_DOP, 11), new e(ExifInterface.TAG_GPS_SPEED_REF, 12), new e(ExifInterface.TAG_GPS_SPEED, 13), new e(ExifInterface.TAG_GPS_TRACK_REF, 14), new e(ExifInterface.TAG_GPS_TRACK, 15), new e(ExifInterface.TAG_GPS_IMG_DIRECTION_REF, 16), new e(ExifInterface.TAG_GPS_IMG_DIRECTION, 17), new e(ExifInterface.TAG_GPS_MAP_DATUM, 18), new e(ExifInterface.TAG_GPS_DEST_LATITUDE_REF, 19), new e(ExifInterface.TAG_GPS_DEST_LATITUDE, 20), new e(ExifInterface.TAG_GPS_DEST_LONGITUDE_REF, 21), new e(ExifInterface.TAG_GPS_DEST_LONGITUDE, 22), new e(ExifInterface.TAG_GPS_DEST_BEARING_REF, 23), new e(ExifInterface.TAG_GPS_DEST_BEARING, 24), new e(ExifInterface.TAG_GPS_DEST_DISTANCE_REF, 25), new e(ExifInterface.TAG_GPS_DEST_DISTANCE, 26), new e(ExifInterface.TAG_GPS_PROCESSING_METHOD, 27), new e(ExifInterface.TAG_GPS_AREA_INFORMATION, 28), new e(ExifInterface.TAG_GPS_DATESTAMP, 29), new e(ExifInterface.TAG_GPS_DIFFERENTIAL, 30)}, new e[]{new e(ExifInterface.TAG_INTEROPERABILITY_INDEX, 1)}, new e[]{new e(ExifInterface.TAG_NEW_SUBFILE_TYPE, 254), new e(ExifInterface.TAG_SUBFILE_TYPE, 255), new e(ExifInterface.TAG_THUMBNAIL_IMAGE_WIDTH, 256, 0), new e(ExifInterface.TAG_THUMBNAIL_IMAGE_LENGTH, 257, 0), new e(ExifInterface.TAG_BITS_PER_SAMPLE, 258), new e(ExifInterface.TAG_COMPRESSION, 259), new e(ExifInterface.TAG_PHOTOMETRIC_INTERPRETATION, 262), new e(ExifInterface.TAG_IMAGE_DESCRIPTION, 270), new e(ExifInterface.TAG_MAKE, 271), new e(ExifInterface.TAG_MODEL, ModuleType.TYPE_CALLRECORD), new e(ExifInterface.TAG_STRIP_OFFSETS, 273, 0), new e(ExifInterface.TAG_ORIENTATION, 274), new e(ExifInterface.TAG_SAMPLES_PER_PIXEL, 277), new e(ExifInterface.TAG_ROWS_PER_STRIP, 278, 0), new e(ExifInterface.TAG_STRIP_BYTE_COUNTS, 279, 0), new e(ExifInterface.TAG_X_RESOLUTION, 282), new e(ExifInterface.TAG_Y_RESOLUTION, 283), new e(ExifInterface.TAG_PLANAR_CONFIGURATION, 284), new e(ExifInterface.TAG_RESOLUTION_UNIT, CameraRearConfig.MAX_APS_SNAP_FACE_POINT_NUM), new e(ExifInterface.TAG_TRANSFER_FUNCTION, 301), new e(ExifInterface.TAG_SOFTWARE, 305), new e(ExifInterface.TAG_DATETIME, 306), new e(ExifInterface.TAG_ARTIST, 315), new e(ExifInterface.TAG_WHITE_POINT, 318), new e(ExifInterface.TAG_PRIMARY_CHROMATICITIES, 319), new e("SubIFDPointer", 330), new e(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT, 513), new e(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH, 514), new e(ExifInterface.TAG_Y_CB_CR_COEFFICIENTS, 529), new e(ExifInterface.TAG_Y_CB_CR_SUB_SAMPLING, 530), new e(ExifInterface.TAG_Y_CB_CR_POSITIONING, 531), new e(ExifInterface.TAG_REFERENCE_BLACK_WHITE, 532), new e(ExifInterface.TAG_COPYRIGHT, 33432), new e("ExifIFDPointer", 34665), new e("GPSInfoIFDPointer", 34853), new e(ExifInterface.TAG_DNG_VERSION, 50706), new e(ExifInterface.TAG_DEFAULT_CROP_SIZE, 50720, 0)}, eVarArr, new e[]{new e(ExifInterface.TAG_ORF_THUMBNAIL_IMAGE, 256), new e("CameraSettingsIFDPointer", 8224), new e("ImageProcessingIFDPointer", 8256)}, new e[]{new e(ExifInterface.TAG_ORF_PREVIEW_IMAGE_START, 257), new e(ExifInterface.TAG_ORF_PREVIEW_IMAGE_LENGTH, 258)}, new e[]{new e(ExifInterface.TAG_ORF_ASPECT_FRAME, 4371)}, new e[]{new e(ExifInterface.TAG_COLOR_SPACE, 55)}};
        Charset forName = Charset.forName("US-ASCII");
        E = forName;
        F = "Exif\u0000\u0000".getBytes(forName);
        Pattern.compile(".*[1-9].*");
        Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss").setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            e[][] eVarArr2 = y;
            if (i < 10) {
                A[i] = new HashMap();
                B[i] = new HashMap();
                e[] eVarArr3 = eVarArr2[i];
                for (e eVar : eVarArr3) {
                    A[i].put(Integer.valueOf(eVar.f2247a), eVar);
                    B[i].put(eVar.b, eVar);
                }
                i++;
            } else {
                HashMap hashMap = D;
                e[] eVarArr4 = z;
                hashMap.put(Integer.valueOf(eVarArr4[0].f2247a), 5);
                hashMap.put(Integer.valueOf(eVarArr4[1].f2247a), 1);
                hashMap.put(Integer.valueOf(eVarArr4[2].f2247a), 2);
                hashMap.put(Integer.valueOf(eVarArr4[3].f2247a), 3);
                hashMap.put(Integer.valueOf(eVarArr4[4].f2247a), 7);
                hashMap.put(Integer.valueOf(eVarArr4[5].f2247a), 8);
                return;
            }
        }
    }

    public b7i(Context context, String str, String str2) {
        Throwable th;
        FileInputStream fileInputStream = null;
        this.c = null;
        boolean z2 = false;
        this.e = 0;
        if (str != null) {
            this.b = str;
            this.e = 0;
            try {
                FileInputStream fileInputStream2 = (FileInputStream) context.getContentResolver().openInputStream(Uri.withAppendedPath(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, str2));
                if (fileInputStream2 != null) {
                    try {
                        try {
                            Os.lseek(fileInputStream2.getFD(), 0, OsConstants.SEEK_CUR);
                            z2 = true;
                        } catch (ErrnoException unused) {
                        }
                        if (z2) {
                            this.c = fileInputStream2.getFD();
                        }
                        m(fileInputStream2);
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (RuntimeException e2) {
                                throw e2;
                            } catch (Exception unused2) {
                            }
                        }
                        throw th;
                    }
                }
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (RuntimeException e3) {
                        throw e3;
                    } catch (Exception unused3) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            throw new IllegalArgumentException("filename cannot be null");
        }
    }

    public static double b(String str, String str2) {
        if (str == null || str2 == null) {
            kg8.I("ProgressiveModeExifInterface", "convertRationalLatLonToDouble, rationalString or ref is null.");
            return 0.0d;
        }
        try {
            String[] split = str.split(",");
            String[] split2 = split[0].split("/");
            double parseDouble = Double.parseDouble(split2[0].trim()) / Double.parseDouble(split2[1].trim());
            String[] split3 = split[1].split("/");
            double parseDouble2 = Double.parseDouble(split3[0].trim()) / Double.parseDouble(split3[1].trim());
            String[] split4 = split[2].split("/");
            double parseDouble3 = ((Double.parseDouble(split4[0].trim()) / Double.parseDouble(split4[1].trim())) / 3600.0d) + (parseDouble2 / 60.0d) + parseDouble;
            if (!str2.equals(ExifInterface.LATITUDE_SOUTH)) {
                if (!str2.equals(ExifInterface.LONGITUDE_WEST)) {
                    return parseDouble3;
                }
            }
            return -parseDouble3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    public static ByteOrder o(c cVar) {
        short readShort = cVar.readShort();
        if (readShort == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException(p15.a(readShort, new StringBuilder("Invalid byte order: ")));
    }

    public final void a() {
        String c2 = c(ExifInterface.TAG_DATETIME_ORIGINAL);
        HashMap[] hashMapArr = this.f2242a;
        if (c2 != null && c(ExifInterface.TAG_DATETIME) == null) {
            hashMapArr[0].put(ExifInterface.TAG_DATETIME, d.a(c2));
        }
        if (c(ExifInterface.TAG_IMAGE_WIDTH) == null) {
            hashMapArr[0].put(ExifInterface.TAG_IMAGE_WIDTH, d.b(0, this.g));
        }
        if (c(ExifInterface.TAG_IMAGE_LENGTH) == null) {
            hashMapArr[0].put(ExifInterface.TAG_IMAGE_LENGTH, d.b(0, this.g));
        }
        if (c(ExifInterface.TAG_ORIENTATION) == null) {
            hashMapArr[0].put(ExifInterface.TAG_ORIENTATION, d.d(0, this.g));
        }
        if (c(ExifInterface.TAG_LIGHT_SOURCE) == null) {
            hashMapArr[1].put(ExifInterface.TAG_LIGHT_SOURCE, d.b(0, this.g));
        }
    }

    public final String c(String str) {
        d dVar;
        int i = 0;
        while (true) {
            if (i >= 10) {
                dVar = null;
                break;
            }
            Object obj = this.f2242a[i].get(str);
            if (obj != null) {
                dVar = (d) obj;
                break;
            }
            i++;
        }
        if (dVar != null) {
            if (!C.contains(str)) {
                return dVar.g(this.g);
            }
            if (str.equals(ExifInterface.TAG_GPS_TIMESTAMP)) {
                int i2 = dVar.f2246a;
                if (i2 != 5 && i2 != 10) {
                    return null;
                }
                f[] fVarArr = (f[]) dVar.h(this.g);
                if (fVarArr.length != 3) {
                    return null;
                }
                f fVar = fVarArr[0];
                Integer valueOf = Integer.valueOf((int) (((float) fVar.f2248a) / ((float) fVar.b)));
                f fVar2 = fVarArr[1];
                Integer valueOf2 = Integer.valueOf((int) (((float) fVar2.f2248a) / ((float) fVar2.b)));
                f fVar3 = fVarArr[2];
                return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (((float) fVar3.f2248a) / ((float) fVar3.b))));
            }
            try {
                return Double.toString(dVar.e(this.g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final void d(c cVar) {
        FileInputStream fileInputStream;
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            FileDescriptor fileDescriptor = this.c;
            if (fileDescriptor != null) {
                mediaMetadataRetriever.setDataSource(fileDescriptor);
            } else {
                mediaMetadataRetriever.setDataSource(new a(cVar));
            }
            String extractMetadata = mediaMetadataRetriever.extractMetadata(17);
            if (!"yes".equals(extractMetadata)) {
                String str = this.b;
                if (str != null && str.length() > 0) {
                    this.m = new FileInputStream(str);
                    kg8.e("ProgressiveModeExifInterface", "google solution fail, use oplus heif parser", null);
                    mediaMetadataRetriever.setDataSource(new b());
                    extractMetadata = mediaMetadataRetriever.extractMetadata(17);
                }
                if (fileInputStream == null) {
                    return;
                }
                return;
            }
            if ("yes".equals(extractMetadata)) {
                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(18);
                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(19);
                HashMap[] hashMapArr = this.f2242a;
                if (extractMetadata2 != null) {
                    hashMapArr[0].put(ExifInterface.TAG_IMAGE_WIDTH, d.d(Integer.parseInt(extractMetadata2), this.g));
                }
                if (extractMetadata3 != null) {
                    hashMapArr[0].put(ExifInterface.TAG_IMAGE_LENGTH, d.d(Integer.parseInt(extractMetadata3), this.g));
                }
                String extractMetadata4 = mediaMetadataRetriever.extractMetadata(24);
                if (extractMetadata4 != null) {
                    int parseInt = Integer.parseInt(extractMetadata4);
                    if (parseInt == 90) {
                        i = 6;
                    } else if (parseInt == 180) {
                        i = 3;
                    } else if (parseInt != 270) {
                        i = 1;
                    } else {
                        i = 8;
                    }
                    hashMapArr[0].put(ExifInterface.TAG_ORIENTATION, d.d(i, this.g));
                }
            }
            mediaMetadataRetriever.release();
            FileInputStream fileInputStream2 = this.m;
            if (fileInputStream2 != null) {
                fileInputStream2.close();
                this.m = null;
            }
        } finally {
            mediaMetadataRetriever.release();
            fileInputStream = this.m;
            if (fileInputStream != null) {
                fileInputStream.close();
                this.m = null;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0123, code lost:
        r10.d = r9.g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0127, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0056 A[FALL_THROUGH] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0105 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(com.oplus.aiunit.vision.b7i.c r10, int r11, int r12) {
        /*
        // Method dump skipped, instructions count: 392
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b7i.e(com.oplus.aiunit.vision.b7i$c, int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:76:0x00e5 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x00e8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int f(java.io.BufferedInputStream r18) {
        /*
        // Method dump skipped, instructions count: 294
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b7i.f(java.io.BufferedInputStream):int");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:39:0x0012 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.HashMap[]] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.oplus.aiunit.vision.b7i$d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.HashMap] */
    /* JADX WARNING: Unknown variable types count: 3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(com.oplus.aiunit.vision.b7i.c r8) {
        /*
        // Method dump skipped, instructions count: 222
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b7i.g(com.oplus.aiunit.vision.b7i$c):void");
    }

    public final void h(c cVar) {
        cVar.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        cVar.read(bArr);
        cVar.skipBytes(4);
        cVar.read(bArr2);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        e(cVar, i, 5);
        cVar.seek((long) i2);
        cVar.d = ByteOrder.BIG_ENDIAN;
        int readInt = cVar.readInt();
        for (int i3 = 0; i3 < readInt; i3++) {
            int readUnsignedShort = cVar.readUnsignedShort();
            int readUnsignedShort2 = cVar.readUnsignedShort();
            if (readUnsignedShort == 273) {
                short readShort = cVar.readShort();
                short readShort2 = cVar.readShort();
                d d2 = d.d(readShort, this.g);
                d d3 = d.d(readShort2, this.g);
                HashMap[] hashMapArr = this.f2242a;
                hashMapArr[0].put(ExifInterface.TAG_IMAGE_LENGTH, d2);
                hashMapArr[0].put(ExifInterface.TAG_IMAGE_WIDTH, d3);
                return;
            }
            cVar.skipBytes(readUnsignedShort2);
        }
    }

    public final void i(c cVar) {
        Throwable th;
        c cVar2;
        IOException e2;
        n(cVar, cVar.available());
        p(cVar, 0);
        s(cVar, 0);
        s(cVar, 5);
        s(cVar, 4);
        r(0, 5);
        r(0, 4);
        r(5, 4);
        HashMap[] hashMapArr = this.f2242a;
        d dVar = (d) hashMapArr[1].get(ExifInterface.TAG_PIXEL_X_DIMENSION);
        d dVar2 = (d) hashMapArr[1].get(ExifInterface.TAG_PIXEL_Y_DIMENSION);
        if (!(dVar == null || dVar2 == null)) {
            hashMapArr[0].put(ExifInterface.TAG_IMAGE_WIDTH, dVar);
            hashMapArr[0].put(ExifInterface.TAG_IMAGE_LENGTH, dVar2);
        }
        if (hashMapArr[4].isEmpty() && l(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        c cVar3 = null;
        if (!l(hashMapArr[4])) {
            kg8.e("ProgressiveModeExifInterface", "No image meets the size requirements of a thumbnail image.", null);
        }
        if (this.f == 8) {
            d dVar3 = (d) hashMapArr[1].get(ExifInterface.TAG_MAKER_NOTE);
            try {
                if (dVar3 != null) {
                    try {
                        cVar2 = new c(dVar3.c);
                    } catch (IOException e3) {
                        e2 = e3;
                    }
                    try {
                        cVar2.d = this.g;
                        cVar2.seek(6);
                        p(cVar2, 9);
                        d dVar4 = (d) hashMapArr[9].get(ExifInterface.TAG_COLOR_SPACE);
                        if (dVar4 != null) {
                            hashMapArr[1].put(ExifInterface.TAG_COLOR_SPACE, dVar4);
                        }
                        yfa.a(cVar2);
                        return;
                    } catch (IOException e4) {
                        e2 = e4;
                        cVar3 = cVar2;
                        kg8.K("ProgressiveModeExifInterface", "getRawAttributes, IOException occurred during reading a value", e2);
                        yfa.a(cVar3);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    return;
                }
            } catch (Throwable th3) {
                th = th3;
                cVar2 = null;
            }
        } else {
            return;
        }
        th = th3;
        cVar2 = null;
        yfa.a(cVar2);
        throw th;
    }

    public final void j(c cVar) {
        i(cVar);
        HashMap[] hashMapArr = this.f2242a;
        if (((d) hashMapArr[0].get(ExifInterface.TAG_RW2_JPG_FROM_RAW)) != null) {
            e(cVar, this.l, 5);
        }
        d dVar = (d) hashMapArr[0].get(ExifInterface.TAG_RW2_ISO);
        d dVar2 = (d) hashMapArr[1].get(ExifInterface.TAG_ISO_SPEED_RATINGS);
        if (dVar != null && dVar2 == null) {
            hashMapArr[1].put(ExifInterface.TAG_ISO_SPEED_RATINGS, dVar);
        }
    }

    public final void k(c cVar, HashMap hashMap) {
        int i;
        d dVar = (d) hashMap.get(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT);
        d dVar2 = (d) hashMap.get(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT_LENGTH);
        if (dVar != null && dVar2 != null) {
            int f2 = dVar.f(this.g);
            int min = Math.min(dVar2.f(this.g), cVar.available() - f2);
            int i2 = this.f;
            if (i2 == 4 || i2 == 9 || i2 == 10) {
                i = this.h;
            } else {
                if (i2 == 7) {
                    i = this.i;
                }
                if (f2 > 0 && min > 0 && this.b == null && this.c == null) {
                    cVar.seek((long) f2);
                    cVar.readFully(new byte[min]);
                    return;
                }
                return;
            }
            f2 += i;
            if (f2 > 0) {
            }
        }
    }

    public final boolean l(HashMap hashMap) {
        d dVar = (d) hashMap.get(ExifInterface.TAG_IMAGE_LENGTH);
        d dVar2 = (d) hashMap.get(ExifInterface.TAG_IMAGE_WIDTH);
        if (dVar == null || dVar2 == null) {
            return false;
        }
        int f2 = dVar.f(this.g);
        int f3 = dVar2.f(this.g);
        if (f2 > 512 || f3 > 512) {
            return false;
        }
        return true;
    }

    public final void m(FileInputStream fileInputStream) {
        for (int i = 0; i < 10; i++) {
            try {
                this.f2242a[i] = new HashMap();
            } catch (IOException unused) {
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream, 5000);
        this.f = f(bufferedInputStream);
        c cVar = new c(bufferedInputStream);
        switch (this.f) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
                i(cVar);
                break;
            case 4:
                e(cVar, 0, 0);
                break;
            case 7:
                g(cVar);
                break;
            case 9:
                h(cVar);
                break;
            case 10:
                j(cVar);
                break;
            case 12:
                d(cVar);
                break;
        }
        q(cVar);
        a();
    }

    public final void n(c cVar, int i) {
        ByteOrder o2 = o(cVar);
        this.g = o2;
        cVar.d = o2;
        int readUnsignedShort = cVar.readUnsignedShort();
        int i2 = this.f;
        if (i2 == 7 || i2 == 10 || readUnsignedShort == 42) {
            int readInt = cVar.readInt();
            if (readInt < 8 || readInt >= i) {
                throw new IOException(bic.a("Invalid first Ifd offset: ", readInt));
            }
            int i3 = readInt - 8;
            if (i3 <= 0 || cVar.skipBytes(i3) == i3) {
                this.e = 0;
                return;
            }
            throw new IOException(bic.a("Couldn't jump to first Ifd: ", i3));
        }
        throw new IOException(p15.a(readUnsignedShort, new StringBuilder("Invalid start code: ")));
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void p(com.oplus.aiunit.vision.b7i.c r25, int r26) {
        /*
        // Method dump skipped, instructions count: 569
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b7i.p(com.oplus.aiunit.vision.b7i$c, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005e, code lost:
        if (java.util.Arrays.equals(r1, com.oplus.aiunit.vision.b7i.x) != false) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0066, code lost:
        if (java.util.Arrays.equals(r1, r5) != false) goto L_0x006a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(com.oplus.aiunit.vision.b7i.c r13) {
        /*
            r12 = this;
            java.util.HashMap[] r0 = r12.f2242a
            r1 = 4
            r0 = r0[r1]
            java.lang.String r1 = "Compression"
            java.lang.Object r1 = r0.get(r1)
            com.oplus.aiunit.vision.b7i$d r1 = (com.oplus.aiunit.vision.b7i.d) r1
            if (r1 == 0) goto L_0x00cc
            java.nio.ByteOrder r2 = r12.g
            int r1 = r1.f(r2)
            r2 = 1
            r3 = 6
            if (r1 == r2) goto L_0x0025
            if (r1 == r3) goto L_0x0020
            r4 = 7
            if (r1 == r4) goto L_0x0025
            goto L_0x00cf
        L_0x0020:
            r12.k(r13, r0)
            goto L_0x00cf
        L_0x0025:
            java.lang.String r1 = "BitsPerSample"
            java.lang.Object r1 = r0.get(r1)
            com.oplus.aiunit.vision.b7i$d r1 = (com.oplus.aiunit.vision.b7i.d) r1
            r4 = 0
            if (r1 == 0) goto L_0x0069
            java.nio.ByteOrder r5 = r12.g
            java.io.Serializable r1 = r1.h(r5)
            int[] r1 = (int[]) r1
            int[] r5 = com.oplus.aiunit.vision.b7i.w
            boolean r6 = java.util.Arrays.equals(r5, r1)
            if (r6 == 0) goto L_0x0041
            goto L_0x006a
        L_0x0041:
            int r6 = r12.f
            r7 = 3
            if (r6 != r7) goto L_0x0069
            java.lang.String r6 = "PhotometricInterpretation"
            java.lang.Object r6 = r0.get(r6)
            com.oplus.aiunit.vision.b7i$d r6 = (com.oplus.aiunit.vision.b7i.d) r6
            if (r6 == 0) goto L_0x0069
            java.nio.ByteOrder r7 = r12.g
            int r6 = r6.f(r7)
            if (r6 != r2) goto L_0x0060
            int[] r7 = com.oplus.aiunit.vision.b7i.x
            boolean r7 = java.util.Arrays.equals(r1, r7)
            if (r7 != 0) goto L_0x006a
        L_0x0060:
            if (r6 != r3) goto L_0x0069
            boolean r1 = java.util.Arrays.equals(r1, r5)
            if (r1 == 0) goto L_0x0069
            goto L_0x006a
        L_0x0069:
            r2 = r4
        L_0x006a:
            if (r2 == 0) goto L_0x00cf
            java.lang.String r1 = "StripOffsets"
            java.lang.Object r1 = r0.get(r1)
            com.oplus.aiunit.vision.b7i$d r1 = (com.oplus.aiunit.vision.b7i.d) r1
            java.lang.String r2 = "StripByteCounts"
            java.lang.Object r0 = r0.get(r2)
            com.oplus.aiunit.vision.b7i$d r0 = (com.oplus.aiunit.vision.b7i.d) r0
            if (r1 == 0) goto L_0x00cf
            if (r0 == 0) goto L_0x00cf
            java.nio.ByteOrder r2 = r12.g
            java.io.Serializable r1 = r1.h(r2)
            long[] r1 = (long[]) r1
            java.nio.ByteOrder r12 = r12.g
            java.io.Serializable r12 = r0.h(r12)
            long[] r12 = (long[]) r12
            java.util.stream.LongStream r0 = java.util.Arrays.stream(r12)
            long r2 = r0.sum()
            int r0 = (int) r2
            byte[] r0 = new byte[r0]
            r2 = r4
            r3 = r2
            r5 = r3
        L_0x009e:
            int r6 = r1.length
            if (r2 >= r6) goto L_0x00cf
            r6 = r1[r2]
            int r6 = (int) r6
            r7 = r12[r2]
            int r7 = (int) r7
            int r6 = r6 - r3
            r8 = 0
            java.lang.String r9 = "ProgressiveModeExifInterface"
            if (r6 >= 0) goto L_0x00b2
            java.lang.String r10 = "Invalid strip offset value"
            com.oplus.aiunit.vision.kg8.e(r9, r10, r8)
        L_0x00b2:
            long r10 = (long) r6
            r13.seek(r10)
            int r3 = r3 + r6
            byte[] r6 = new byte[r7]
            int r10 = r13.read(r6)
            if (r10 >= 0) goto L_0x00c4
            java.lang.String r10 = "handleThumbnailFromStrips Invalid strip offset value"
            com.oplus.aiunit.vision.kg8.e(r9, r10, r8)
        L_0x00c4:
            int r3 = r3 + r7
            java.lang.System.arraycopy(r6, r4, r0, r5, r7)
            int r5 = r5 + r7
            int r2 = r2 + 1
            goto L_0x009e
        L_0x00cc:
            r12.k(r13, r0)
        L_0x00cf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b7i.q(com.oplus.aiunit.vision.b7i$c):void");
    }

    public final void r(int i, int i2) {
        HashMap[] hashMapArr = this.f2242a;
        if (!hashMapArr[i].isEmpty() && !hashMapArr[i2].isEmpty()) {
            d dVar = (d) hashMapArr[i].get(ExifInterface.TAG_IMAGE_LENGTH);
            d dVar2 = (d) hashMapArr[i].get(ExifInterface.TAG_IMAGE_WIDTH);
            d dVar3 = (d) hashMapArr[i2].get(ExifInterface.TAG_IMAGE_LENGTH);
            d dVar4 = (d) hashMapArr[i2].get(ExifInterface.TAG_IMAGE_WIDTH);
            if (dVar != null && dVar2 != null && dVar3 != null && dVar4 != null) {
                int f2 = dVar.f(this.g);
                int f3 = dVar2.f(this.g);
                int f4 = dVar3.f(this.g);
                int f5 = dVar4.f(this.g);
                if (f2 < f4 && f3 < f5) {
                    HashMap hashMap = hashMapArr[i];
                    hashMapArr[i] = hashMapArr[i2];
                    hashMapArr[i2] = hashMap;
                }
            }
        }
    }

    public final void s(c cVar, int i) {
        d dVar;
        d dVar2;
        d dVar3;
        HashMap[] hashMapArr = this.f2242a;
        d dVar4 = (d) hashMapArr[i].get(ExifInterface.TAG_DEFAULT_CROP_SIZE);
        d dVar5 = (d) hashMapArr[i].get(ExifInterface.TAG_RW2_SENSOR_TOP_BORDER);
        d dVar6 = (d) hashMapArr[i].get(ExifInterface.TAG_RW2_SENSOR_LEFT_BORDER);
        d dVar7 = (d) hashMapArr[i].get(ExifInterface.TAG_RW2_SENSOR_BOTTOM_BORDER);
        d dVar8 = (d) hashMapArr[i].get(ExifInterface.TAG_RW2_SENSOR_RIGHT_BORDER);
        if (dVar4 != null) {
            if (dVar4.f2246a == 5) {
                f[] fVarArr = (f[]) dVar4.h(this.g);
                dVar3 = d.c(fVarArr[0], this.g);
                dVar2 = d.c(fVarArr[1], this.g);
            } else {
                int[] iArr = (int[]) dVar4.h(this.g);
                dVar3 = d.d(iArr[0], this.g);
                dVar2 = d.d(iArr[1], this.g);
            }
            hashMapArr[i].put(ExifInterface.TAG_IMAGE_WIDTH, dVar3);
            hashMapArr[i].put(ExifInterface.TAG_IMAGE_LENGTH, dVar2);
        } else if (dVar5 == null || dVar6 == null || dVar7 == null || dVar8 == null) {
            d dVar9 = (d) hashMapArr[i].get(ExifInterface.TAG_IMAGE_LENGTH);
            d dVar10 = (d) hashMapArr[i].get(ExifInterface.TAG_IMAGE_WIDTH);
            if ((dVar9 == null || dVar10 == null) && (dVar = (d) hashMapArr[i].get(ExifInterface.TAG_JPEG_INTERCHANGE_FORMAT)) != null) {
                e(cVar, dVar.f(this.g), i);
            }
        } else {
            int f2 = dVar5.f(this.g);
            int f3 = dVar7.f(this.g);
            int f4 = dVar8.f(this.g);
            int f5 = dVar6.f(this.g);
            if (f3 > f2 && f4 > f5) {
                d d2 = d.d(f3 - f2, this.g);
                d d3 = d.d(f4 - f5, this.g);
                hashMapArr[i].put(ExifInterface.TAG_IMAGE_LENGTH, d2);
                hashMapArr[i].put(ExifInterface.TAG_IMAGE_WIDTH, d3);
            }
        }
    }

    /* compiled from: ProgressiveModeExifInterface.java */
    /* loaded from: classes9.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public final int f2247a;
        public final String b;

        public e(String str, int i) {
            this.b = str;
            this.f2247a = i;
        }

        public e(String str, int i, int i2) {
            this.b = str;
            this.f2247a = i;
        }
    }

    /* compiled from: ProgressiveModeExifInterface.java */
    /* loaded from: classes9.dex */
    public static class c extends InputStream implements DataInput {
        public static final ByteOrder f = ByteOrder.LITTLE_ENDIAN;
        public static final ByteOrder g = ByteOrder.BIG_ENDIAN;

        /* renamed from: a  reason: collision with root package name */
        public final int f2245a;
        public final DataInputStream b;
        public final InputStream c;
        public ByteOrder d;
        public int e;

        public c(InputStream inputStream) {
            this.d = ByteOrder.BIG_ENDIAN;
            this.c = inputStream;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.b = dataInputStream;
            int available = dataInputStream.available();
            this.f2245a = available;
            this.e = 0;
            dataInputStream.mark(available);
        }

        @Override // java.io.InputStream
        public final int available() {
            return this.b.available();
        }

        @Override // java.io.InputStream
        public final int read() {
            this.e++;
            return this.b.read();
        }

        @Override // java.io.DataInput
        public final boolean readBoolean() {
            this.e++;
            return this.b.readBoolean();
        }

        @Override // java.io.DataInput
        public final byte readByte() {
            int i = this.e + 1;
            this.e = i;
            if (i <= this.f2245a) {
                int read = this.b.read();
                if (read >= 0) {
                    return (byte) read;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final char readChar() {
            this.e += 2;
            return this.b.readChar();
        }

        @Override // java.io.DataInput
        public final double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public final float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr, int i, int i2) {
            int i3 = this.e + i2;
            this.e = i3;
            if (i3 > this.f2245a) {
                throw new EOFException();
            } else if (this.b.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public final int readInt() {
            int i = this.e + 4;
            this.e = i;
            if (i <= this.f2245a) {
                DataInputStream dataInputStream = this.b;
                int read = dataInputStream.read();
                int read2 = dataInputStream.read();
                int read3 = dataInputStream.read();
                int read4 = dataInputStream.read();
                if ((read | read2 | read3 | read4) >= 0) {
                    ByteOrder byteOrder = this.d;
                    if (byteOrder == f) {
                        return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
                    }
                    if (byteOrder == g) {
                        return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
                    }
                    throw new IOException("Invalid byte order: " + this.d);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final String readLine() {
            kg8.d("ProgressiveModeExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public final long readLong() {
            int i = this.e + 8;
            this.e = i;
            if (i <= this.f2245a) {
                DataInputStream dataInputStream = this.b;
                int read = dataInputStream.read();
                int read2 = dataInputStream.read();
                int read3 = dataInputStream.read();
                int read4 = dataInputStream.read();
                int read5 = dataInputStream.read();
                int read6 = dataInputStream.read();
                int read7 = dataInputStream.read();
                int read8 = dataInputStream.read();
                if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) >= 0) {
                    ByteOrder byteOrder = this.d;
                    if (byteOrder == f) {
                        return (((long) read8) << 56) + (((long) read7) << 48) + (((long) read6) << 40) + (((long) read5) << 32) + (((long) read4) << 24) + (((long) read3) << 16) + (((long) read2) << 8) + ((long) read);
                    }
                    if (byteOrder == g) {
                        return (((long) read) << 56) + (((long) read2) << 48) + (((long) read3) << 40) + (((long) read4) << 32) + (((long) read5) << 24) + (((long) read6) << 16) + (((long) read7) << 8) + ((long) read8);
                    }
                    throw new IOException("Invalid byte order: " + this.d);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final short readShort() {
            int i;
            int i2 = this.e + 2;
            this.e = i2;
            if (i2 <= this.f2245a) {
                DataInputStream dataInputStream = this.b;
                int read = dataInputStream.read();
                int read2 = dataInputStream.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.d;
                    if (byteOrder == f) {
                        i = (read2 << 8) + read;
                    } else if (byteOrder == g) {
                        i = (read << 8) + read2;
                    } else {
                        throw new IOException("Invalid byte order: " + this.d);
                    }
                    return (short) i;
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public final String readUTF() {
            this.e += 2;
            return this.b.readUTF();
        }

        @Override // java.io.DataInput
        public final int readUnsignedByte() {
            this.e++;
            return this.b.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public final int readUnsignedShort() {
            int i = this.e + 2;
            this.e = i;
            if (i <= this.f2245a) {
                DataInputStream dataInputStream = this.b;
                int read = dataInputStream.read();
                int read2 = dataInputStream.read();
                if ((read | read2) >= 0) {
                    ByteOrder byteOrder = this.d;
                    if (byteOrder == f) {
                        return (read2 << 8) + read;
                    }
                    if (byteOrder == g) {
                        return (read << 8) + read2;
                    }
                    throw new IOException("Invalid byte order: " + this.d);
                }
                throw new EOFException();
            }
            throw new EOFException();
        }

        public final void seek(long j) {
            int i = this.e;
            if (((long) i) > j) {
                this.e = 0;
                DataInputStream dataInputStream = this.b;
                dataInputStream.reset();
                dataInputStream.mark(this.f2245a);
            } else {
                j -= (long) i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        @Override // java.io.DataInput
        public final int skipBytes(int i) {
            int min = Math.min(i, this.f2245a - this.e);
            int i2 = 0;
            while (i2 < min) {
                i2 += this.b.skipBytes(min - i2);
            }
            this.e += i2;
            return i2;
        }

        @Override // java.io.DataInput
        public final void readFully(byte[] bArr) {
            int length = this.e + bArr.length;
            this.e = length;
            if (length > this.f2245a) {
                throw new EOFException();
            } else if (this.b.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        public c(byte[] bArr) {
            this(new ByteArrayInputStream(bArr));
        }
    }

    /* compiled from: ProgressiveModeExifInterface.java */
    /* loaded from: classes9.dex */
    public class a extends MediaDataSource {

        /* renamed from: a  reason: collision with root package name */
        public long f2243a;
        public final /* synthetic */ c b;

        public a(c cVar) {
            this.b = cVar;
        }

        @Override // android.media.MediaDataSource
        public final long getSize() {
            return -1;
        }

        @Override // android.media.MediaDataSource
        public final int readAt(long j, byte[] bArr, int i, int i2) {
            if (i2 == 0) {
                return 0;
            }
            if (j < 0) {
                return -1;
            }
            int i3 = (this.f2243a > j ? 1 : (this.f2243a == j ? 0 : -1));
            c cVar = this.b;
            if (i3 != 0) {
                cVar.seek(j);
                this.f2243a = j;
            }
            int read = cVar.read(bArr, i, i2);
            if (read < 0) {
                this.f2243a = -1;
                return -1;
            }
            this.f2243a += (long) read;
            return read;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    /* compiled from: ProgressiveModeExifInterface.java */
    /* loaded from: classes9.dex */
    public class b extends MediaDataSource {

        /* renamed from: a  reason: collision with root package name */
        public long f2244a;

        public b() {
        }

        @Override // android.media.MediaDataSource
        public final long getSize() {
            return -1;
        }

        @Override // android.media.MediaDataSource
        public final int readAt(long j, byte[] bArr, int i, int i2) {
            if (i2 == 0) {
                return 0;
            }
            if (j < 0) {
                return -1;
            }
            int i3 = (this.f2244a > j ? 1 : (this.f2244a == j ? 0 : -1));
            b7i b7i = b7i.this;
            if (i3 != 0) {
                b7i.m.skip(j);
                this.f2244a = j;
            }
            int read = b7i.m.read(bArr, i, i2);
            if (read < 0) {
                this.f2244a = -1;
                return -1;
            }
            this.f2244a += (long) read;
            return read;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }
}
