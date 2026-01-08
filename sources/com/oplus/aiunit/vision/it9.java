package com.oplus.aiunit.vision;

import com.oplus.ocs.camera.ipusdk.processunit.BaseProcessKey;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;

/* compiled from: HdrTransformProcessKey.java */
/* loaded from: classes11.dex */
public final class it9 extends BaseProcessKey {
    public static final RequestKey<Float> d;
    public static final RequestKey<Float> f;
    public static final RequestKey<Float> j;

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Integer> f5628a = new RequestKey<>("ipu_hdrtransform_tmc_mode", Integer.class, 0);
    public static final RequestKey<Integer> b = new RequestKey<>("ipu_hdrtransform_camera_mode", Integer.class, 0);
    public static final RequestKey<Integer> c = new RequestKey<>("ipu_hdrtransform_luxindex", Integer.class, 0);
    public static final RequestKey<Integer> e = new RequestKey<>("ipu_hdrtransform_face_num", Integer.class, 0);
    public static final RequestKey<Integer> g = new RequestKey<>("ipu_hdrtransform_gamma_enable", Integer.class, 0);
    public static final RequestKey<Integer> h = new RequestKey<>("ipu_hdrtransform_sharpen_enable", Integer.class, 0);
    public static final RequestKey<Integer> i = new RequestKey<>("ipu_hdrtransform_sharpen_radius", Integer.class, 0);
    public static final RequestKey<Integer> k = new RequestKey<>("ipu_hdrtransform_lut_enable", Integer.class, 0);
    public static final RequestKey<int[]> l = new RequestKey<>("ipu_hdrtransform_hlggamma_table", int[].class, new int[0]);
    public static final RequestKey<int[]> m = new RequestKey<>("ipu_hdrtransform_srgbgamma_table", int[].class, new int[0]);
    public static final RequestKey<float[]> n = new RequestKey<>("ipu_hdrtransform_ccm_data", float[].class, new float[0]);
    public static final RequestKey<Integer> o = new RequestKey<>("ipu_hdrtransform_lightup_enable", Integer.class, 0);
    public static final RequestKey<float[]> p = new RequestKey<>("ipu_hdrtransform_image_coeff", float[].class, new float[0]);

    static {
        Float valueOf = Float.valueOf(0.0f);
        d = new RequestKey<>("ipu_hdrtransform_facelumaratio", Float.class, valueOf);
        f = new RequestKey<>("ipu_hdrtransform_zoomfactor", Float.class, valueOf);
        j = new RequestKey<>("ipu_hdrtransform_sharpen_sigma", Float.class, valueOf);
    }
}
