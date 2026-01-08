package com.oplus.ocs.camera.hdrtransform;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.bs9;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.fp9;
import com.oplus.aiunit.vision.ht9;
import com.oplus.aiunit.vision.kt9;
import com.oplus.aiunit.vision.nq1;
import com.oplus.aiunit.vision.yp1;
import com.oplus.camera.hdrtransform.HdrTransformPlatform;
import com.oplus.channel.client.data.Action;
import com.oplus.ocs.camera.hdrtransform.HdrTransform;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;

/* loaded from: classes11.dex */
public class HdrTransform extends yp1 {
    public static final boolean e;

    static {
        try {
            System.loadLibrary("HdrTransform-common-jni");
            yp1.c = true;
        } catch (Exception unused) {
            yp1.c = false;
            bs9.a("Failed to load HdrTransform-common-jni, other exception");
        } catch (UnsatisfiedLinkError unused2) {
            yp1.c = false;
            bs9.a("Failed to load HdrTransform-common-jni");
        }
        try {
            boolean exists = new File("/odm/lib64/libOPAlgoCamHDRTransformCamera.so").exists();
            e = exists;
            bs9.d("/odm/lib64/libOPAlgoCamHDRTransformCamera.so exists: " + exists);
        } catch (SecurityException unused3) {
            e = false;
            bs9.a("Failed to get /odm/lib64/libOPAlgoCamHDRTransformCamera.so got exception");
        }
        yp1.d = i();
        bs9.d("HdrTransform, sSelectJniVersion: " + yp1.d);
    }

    public HdrTransform() {
        this(false);
    }

    public static int e(int i, int i2, HashMap<String, Object> hashMap, HashMap<String, Object> hashMap2) {
        if (i2 != 0) {
            if (i2 != 1) {
                return -1;
            }
            return HdrTransformPlatform.transactNative(i, hashMap, hashMap2);
        } else if (yp1.c) {
            return transact(i, hashMap, hashMap2);
        } else {
            return -1;
        }
    }

    public static boolean g() {
        if (!HdrTransformPlatform.isLibraryLoaded() || !e) {
            return false;
        }
        return true;
    }

    public static int i() {
        int i;
        int i2;
        try {
            Class.forName("com.oplus.camera.hdrtransform.HdrTransformPlatform");
            if (!HdrTransformPlatform.isLibraryLoaded() && !yp1.c) {
                bs9.d("selectJniVersion, local and platform library are unload");
                return -1;
            } else if (g() && !yp1.c) {
                bs9.d("selectJniVersion, only platform library load");
                return 1;
            } else if (g() || !yp1.c) {
                HashMap hashMap = new HashMap();
                e(1, 0, null, hashMap);
                Object obj = hashMap.get("result_version");
                if (obj != null) {
                    i = ((Integer) obj).intValue();
                } else {
                    i = 0;
                }
                HashMap hashMap2 = new HashMap();
                e(1, 1, null, hashMap2);
                Object obj2 = hashMap2.get("result_version");
                if (obj2 != null) {
                    i2 = ((Integer) obj2).intValue();
                } else {
                    i2 = 0;
                }
                bs9.d("selectJniVersion, localJniVersion: " + i + ", platformJniVersion: " + i2);
                if (i2 >= i) {
                    return 1;
                }
                return 0;
            } else {
                bs9.d("selectJniVersion, only local library load");
                return 0;
            }
        } catch (ClassNotFoundException unused) {
            bs9.d("selectJniVersion, HdrTransformPlatform class not found");
            if (yp1.c) {
                return 0;
            }
            return -1;
        }
    }

    private static native int transact(int i, Map<String, Object> map, Map<String, Object> map2);

    @Override // com.oplus.aiunit.vision.yp1
    public final void a(int i, nq1 nq1, HashMap<String, Object> hashMap) {
        Bitmap bitmap;
        if (i != 3) {
            if (i != 4) {
                if (i == 6) {
                    if (nq1 == null) {
                        bs9.a("handleConvertCollectParams, null param");
                        return;
                    }
                    hashMap.put("convert_type", Integer.valueOf(((fp9) nq1).b));
                    hashMap.put("convert_bitmap", null);
                    hashMap.put("convert_hardware_buffer", null);
                }
            } else if (nq1 == null) {
                bs9.a("handleInitCollectParams, null param");
            } else {
                kt9 kt9 = (kt9) nq1;
                int C = kt9.C();
                if (C == 0) {
                    hashMap.put("process_input_texture", Integer.valueOf(kt9.v()));
                    hashMap.put("process_output_texture", Integer.valueOf(kt9.B()));
                    hashMap.put("process_output_sub_texture", Integer.valueOf(kt9.A()));
                    hashMap.put("process_texture_width", Integer.valueOf(kt9.I()));
                    hashMap.put("process_texture_height", Integer.valueOf(kt9.H()));
                    hashMap.put("process_texture_format", Integer.valueOf(kt9.G()));
                    hashMap.put("process_input_hardware_buffer", kt9.u());
                    hashMap.put("process_output_hardware_buffer", kt9.y());
                    hashMap.put("process_output_sub_hardware_buffer", kt9.z());
                } else if (C == 1) {
                    Bitmap t = kt9.t();
                    Bitmap x = kt9.x();
                    if (x.hasGainmap()) {
                        bitmap = x.getGainmap().getGainmapContents();
                    } else {
                        bitmap = null;
                    }
                    hashMap.put("process_input_bitmap", t);
                    hashMap.put("process_output_bitmap", x);
                    Optional.ofNullable(bitmap).ifPresent(new Consumer(hashMap) { // from class: com.oplus.aiunit.vision.et9

                        /* renamed from: a  reason: collision with root package name */
                        public final /* synthetic */ HashMap f3836a;

                        {
                            this.f3836a = r1;
                        }

                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            boolean z = HdrTransform.e;
                            this.f3836a.put("process_output_gainmap", (Bitmap) obj);
                        }
                    });
                    if (t.getConfig() == Bitmap.Config.HARDWARE) {
                        hashMap.put("process_input_hardware_buffer", t.getHardwareBuffer());
                    }
                    if (x.getConfig() == Bitmap.Config.HARDWARE) {
                        hashMap.put("process_output_hardware_buffer", x.getHardwareBuffer());
                    }
                    if (bitmap != null && bitmap.getConfig() == Bitmap.Config.HARDWARE) {
                        hashMap.put("process_output_sub_hardware_buffer", bitmap.getHardwareBuffer());
                    }
                } else if (C == 2) {
                    hashMap.put("process_input_hardware_buffer", kt9.u());
                    hashMap.put("process_output_hardware_buffer", kt9.y());
                    hashMap.put("process_output_sub_hardware_buffer", kt9.z());
                }
                hashMap.put("process_in_sample_size", Integer.valueOf(kt9.s()));
                hashMap.put("process_process_type", Integer.valueOf(kt9.C()));
                hashMap.put("process_camera_mode", Integer.valueOf(kt9.m()));
                hashMap.put("process_lux_index", Integer.valueOf(kt9.w()));
                hashMap.put("process_face_luma_ratio", Float.valueOf(kt9.o()));
                hashMap.put("process_face_num", Integer.valueOf(kt9.p()));
                hashMap.put("process_zoom_factor", Float.valueOf(kt9.J()));
                hashMap.put("process_hlg_gamma", kt9.q());
                hashMap.put("process_srgb_gamma", kt9.F());
                hashMap.put("process_lut", null);
                hashMap.put("process_sharpen_radius", Integer.valueOf(kt9.D()));
                hashMap.put("process_sharpen_sigma", Float.valueOf(kt9.E()));
                hashMap.put("process_ccm_data", kt9.n());
                hashMap.put("process_image_coefficients", kt9.r());
            }
        } else if (nq1 == null) {
            bs9.a("handleInitCollectParams, null param");
        } else {
            ht9 ht9 = (ht9) nq1;
            hashMap.put("init_render_mode", Integer.valueOf(ht9.b));
            hashMap.put("init_tmc_mode", Integer.valueOf(ht9.c));
            hashMap.put("init_camera_mode", Integer.valueOf(ht9.d));
            hashMap.put("init_transform_mode", Integer.valueOf(ht9.e));
            hashMap.put("init_process_flags", Integer.valueOf(ht9.f));
        }
    }

    public final int d() {
        bs9.c(Action.LIFE_CIRCLE_VALUE_DESTROY);
        int b = b(c(5, null, yp1.d));
        this.b = 0;
        return b;
    }

    public final int f(ht9 ht9) {
        bs9.c("init, params: " + ht9);
        long j = 0;
        if (0 == this.b) {
            Object obj = c(2, null, yp1.d).get("result_create");
            if (obj != null) {
                j = ((Long) obj).longValue();
            }
            this.b = j;
            bs9.c("init, createClient mNativeObj: " + this.b);
        }
        return b(c(3, ht9, yp1.d));
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int h(com.oplus.aiunit.vision.kt9 r5) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "process, params: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.bs9.c(r0)
            int r0 = r5.b
            r1 = -1
            if (r0 != r1) goto L_0x0017
            goto L_0x0041
        L_0x0017:
            r2 = 1
            if (r0 != r2) goto L_0x0023
            android.graphics.Bitmap r0 = r5.i
            if (r0 == 0) goto L_0x0041
            android.graphics.Bitmap r0 = r5.j
            if (r0 != 0) goto L_0x0042
            goto L_0x0041
        L_0x0023:
            r3 = 2
            if (r0 != r3) goto L_0x002f
            android.hardware.HardwareBuffer r0 = r5.k
            if (r0 == 0) goto L_0x0041
            android.hardware.HardwareBuffer r0 = r5.l
            if (r0 != 0) goto L_0x0042
            goto L_0x0041
        L_0x002f:
            if (r0 != 0) goto L_0x0042
            int r0 = r5.c
            if (r0 <= 0) goto L_0x0041
            int r0 = r5.d
            if (r0 <= 0) goto L_0x0041
            int r0 = r5.f
            if (r0 <= 0) goto L_0x0041
            int r0 = r5.g
            if (r0 > 0) goto L_0x0042
        L_0x0041:
            r2 = 0
        L_0x0042:
            if (r2 != 0) goto L_0x004a
            java.lang.String r4 = "process, invalid params"
            com.oplus.aiunit.vision.bs9.a(r4)
            return r1
        L_0x004a:
            r0 = 4
            int r1 = com.oplus.aiunit.vision.yp1.d
            java.util.HashMap r5 = r4.c(r0, r5, r1)
            int r4 = r4.b(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.ocs.camera.hdrtransform.HdrTransform.h(com.oplus.aiunit.vision.kt9):int");
    }

    public HdrTransform(boolean z) {
        bs9.f2496a = z;
        StringBuilder a2 = ddo.a("create, enableLog: ", z, ", sSelectJniVersion: ");
        a2.append(yp1.d);
        bs9.d(a2.toString());
    }
}
