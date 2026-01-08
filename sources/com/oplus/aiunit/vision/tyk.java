package com.oplus.aiunit.vision;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import androidx.annotation.NonNull;
import java.lang.reflect.Array;
import java.util.LinkedList;
import java.util.Locale;

/* compiled from: SlowMotionVideoUtils.java */
/* loaded from: classes10.dex */
public final class tyk {

    /* compiled from: SlowMotionVideoUtils.java */
    /* loaded from: classes10.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f10582a;
        public final long[][] b;
        public final int c;
        public final float d;

        /* compiled from: SlowMotionVideoUtils.java */
        /* renamed from: com.oplus.aiunit.vision.tyk$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static class C0477a {

            /* renamed from: a  reason: collision with root package name */
            public final LinkedList f10583a = new LinkedList();
            public int b = 0;
            public int c = 0;
            public String d = "";

            public final void a(long j, long j2) {
                this.f10583a.add(new long[]{j, j2});
            }

            public final a b() {
                LinkedList linkedList = this.f10583a;
                int size = linkedList.size();
                a aVar = new a(this.d, this.c, this.b, size);
                for (int i = 0; i < size; i++) {
                    aVar.b[i] = (long[]) linkedList.get(i);
                }
                linkedList.clear();
                return aVar;
            }
        }

        public a(String str, int i, int i2, int i3) {
            this.f10582a = null;
            this.b = null;
            this.c = 0;
            this.d = 25.0f;
            this.f10582a = str;
            this.c = i;
            this.d = (float) i2;
            this.b = (long[][]) Array.newInstance(Long.TYPE, i3, 2);
        }

        @NonNull
        public final String toString() {
            String str;
            int i = this.c;
            if (i == 0) {
                return "[INVALID_SLOW_MOTION]";
            }
            StringBuilder a2 = wdo.a("[");
            if (i == 0) {
                str = "NORMAL";
            } else if (i == 1) {
                str = "SLOW_MOTION_HSR";
            } else if (i != 2) {
                str = "UNKNOWN";
            } else {
                str = "SLOW_MOTION_HFR";
            }
            a2.append(str);
            a2.append("@");
            a2.append(this.d);
            a2.append("fps:");
            long[][] jArr = this.b;
            int length = jArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                a2.append("(");
                a2.append(jArr[i2][0]);
                a2.append(", ");
                a2.append(jArr[i2][1]);
                a2.append(")-");
            }
            if (length > 0) {
                a2.deleteCharAt(a2.length() - 1);
            }
            return a2.toString();
        }
    }

    public static long a(long j, float[] fArr, long j2, int i) {
        if (fArr == null || j == 0 || fArr.length != 2) {
            return j;
        }
        float f = (float) j;
        float f2 = fArr[1];
        float f3 = (float) j2;
        if (f > f2 * f3) {
            float f4 = fArr[0];
            return ((long) (kw5.a(f4, f2, f3, f) / ((float) i))) + ((long) ((f2 - f4) * f3));
        }
        float f5 = fArr[0];
        if (f5 < 0.0f || f <= f5 * f3) {
            return j / ((long) i);
        }
        return (j - ((long) (f5 * f3))) + ((long) ((f5 * f3) / ((float) i)));
    }

    public static long b(long j, float[] fArr, long j2, int i) {
        long j3;
        long j4;
        long j5;
        if (fArr == null || j == 0) {
            return j;
        }
        if (fArr.length > 2) {
            float f = fArr[3];
            if (f > 0.0f) {
                float f2 = (float) j2;
                if (((float) j) > f * f2) {
                    float f3 = (float) (i - 1);
                    j5 = j + ((long) ((fArr[1] - fArr[0]) * f2 * f3));
                    j4 = (long) ((f - fArr[2]) * f2 * f3);
                    return j5 + j4;
                }
            }
        }
        if (fArr.length > 2) {
            float f4 = fArr[2];
            if (f4 > 0.0f) {
                float f5 = (float) j;
                float f6 = (float) j2;
                if (f5 > f4 * f6) {
                    j4 = (((long) ((fArr[1] - fArr[0]) * f6)) * ((long) (i - 1))) + ((long) (f4 * f6));
                    j5 = ((long) (f5 - (f4 * f6))) * ((long) i);
                    return j5 + j4;
                }
            }
        }
        float f7 = fArr[1];
        if (f7 > 0.0f) {
            float f8 = (float) j2;
            if (((float) j) > f7 * f8) {
                j3 = (long) ((f7 - fArr[0]) * f8);
                i--;
                return j + (j3 * ((long) i));
            }
        }
        float f9 = fArr[0];
        if (f9 < 0.0f) {
            return j;
        }
        float f10 = (float) j;
        float f11 = (float) j2;
        if (f10 <= f9 * f11) {
            return j;
        }
        j = (long) (f9 * f11);
        j3 = (long) (f10 - (f9 * f11));
        return j + (j3 * ((long) i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    public static boolean c(Context context, int i, int i2, int i3) {
        StreamConfigurationMap streamConfigurationMap;
        boolean z = false;
        if (i <= 0 || i2 <= 0) {
            return false;
        }
        if (context.getApplicationContext() == null) {
            kg8.G(3, "SlowMotionVideoUtils", "context is null");
            return false;
        }
        try {
            CameraManager cameraManager = (CameraManager) context.getApplicationContext().getSystemService("camera");
            String[] cameraIdList = cameraManager.getCameraIdList();
            int length = cameraIdList.length;
            int i4 = 0;
            while (i4 < length) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(cameraIdList[i4]);
                if (!(cameraCharacteristics == null || (streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) == null)) {
                    Size[] highSpeedVideoSizes = streamConfigurationMap.getHighSpeedVideoSizes();
                    int length2 = highSpeedVideoSizes.length;
                    int i5 = z;
                    while (i5 < length2) {
                        Size size = highSpeedVideoSizes[i5 == true ? 1 : 0];
                        Range<Integer>[] highSpeedVideoFpsRangesFor = streamConfigurationMap.getHighSpeedVideoFpsRangesFor(size);
                        int length3 = highSpeedVideoFpsRangesFor.length;
                        int i6 = z;
                        while (i6 < length3) {
                            Range<Integer> range = highSpeedVideoFpsRangesFor[i6 == true ? 1 : 0];
                            if (range != null && i3 == range.getUpper().intValue()) {
                                try {
                                    if (i * i2 <= size.getHeight() * size.getWidth()) {
                                        return true;
                                    }
                                } catch (Exception unused) {
                                    kg8.n("SlowMotionVideoUtils", String.format(Locale.ENGLISH, "[isCameraSupportHFR] High speed video FPS ranges for %dfps and size(%d, %d) cannot be found", Integer.valueOf(i3), Integer.valueOf(i), Integer.valueOf(i2)));
                                    return false;
                                }
                            }
                            i6 = (i6 == true ? 1 : 0) + 1;
                        }
                        z = false;
                        i5 = (i5 == true ? 1 : 0) + 1;
                    }
                }
                i4++;
                z = false;
            }
            return z;
        } catch (Exception unused2) {
        }
    }
}
