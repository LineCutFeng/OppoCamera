package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.ocs.camera.ipusdk.processunit.BaseInitKey;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.tbluniformeditor.plugins.aigraffiti.Constant;

/* compiled from: FrontBlurInitKey.java */
/* loaded from: classes11.dex */
public final class ec8 extends BaseInitKey {
    public static final RequestKey<Float> E;
    public static final RequestKey<Float> I;
    public static final RequestKey<Float> M;
    public static final RequestKey<Float> S;
    public static final RequestKey<Float> a0;
    public static final RequestKey<Float> m;
    public static final RequestKey<Float> n;
    public static final RequestKey<Float> u;

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Integer> f3634a = new RequestKey<>("origin_image_format", Integer.class, 0);
    public static final RequestKey<Integer> b = new RequestKey<>("origin_image_width", Integer.class, 0);
    public static final RequestKey<Integer> c = new RequestKey<>("origin_image_height", Integer.class, 0);
    public static final RequestKey<Integer> d = new RequestKey<>("depth_image_width", Integer.class, 0);
    public static final RequestKey<Integer> e = new RequestKey<>("depth_image_height", Integer.class, 0);
    public static final RequestKey<byte[]> f = new RequestKey<>("depth_image_data", byte[].class, (Object) null);
    public static final RequestKey<Integer> g = new RequestKey<>("depth_image_length", Integer.class, 0);
    public static final RequestKey<Integer> h = new RequestKey<>("width_padding", Integer.class, 0);
    public static final RequestKey<Integer> i = new RequestKey<>("height_padding", Integer.class, 0);
    public static final RequestKey<Integer> j = new RequestKey<>("rotation", Integer.class, 0);
    public static final RequestKey<Integer> k = new RequestKey<>("face_count", Integer.class, 0);
    public static final RequestKey<int[][]> l = new RequestKey<>("face_rects", int[][].class, (Object) null);
    public static final RequestKey<Integer> o = new RequestKey<>("iso", Integer.class, 0);
    public static final RequestKey<Integer> p = new RequestKey<>("lux", Integer.class, 0);
    public static final RequestKey<Integer> q = new RequestKey<>("refocus_mode_aps", Integer.class, 0);
    public static final RequestKey<Boolean> r = new RequestKey<>("negevimg_enable", Boolean.class, Boolean.FALSE);
    public static final RequestKey<Integer> s = new RequestKey<>("negevimg_image_width", Integer.class, 0);
    public static final RequestKey<Integer> t = new RequestKey<>("negevimg_image_height", Integer.class, 0);
    public static final RequestKey<Integer> v = new RequestKey<>("negevimg_offset", Integer.class, 0);
    public static final RequestKey<Integer> w = new RequestKey<>("negevimg_length", Integer.class, 0);
    public static final RequestKey<byte[]> x = new RequestKey<>("negevimg_image_data", byte[].class, (Object) null);
    public static final RequestKey<Integer> y = new RequestKey<>("matte_image_start_x_src", Integer.class, 0);
    public static final RequestKey<Integer> z = new RequestKey<>("matte_image_start_y_src", Integer.class, 0);
    public static final RequestKey<Integer> A = new RequestKey<>("matte_image_width_src", Integer.class, 0);
    public static final RequestKey<Integer> B = new RequestKey<>("matte_image_height_src", Integer.class, 0);
    public static final RequestKey<Integer> C = new RequestKey<>("matte_image_width", Integer.class, 0);
    public static final RequestKey<Integer> D = new RequestKey<>("matte_image_height", Integer.class, 0);
    public static final RequestKey<Integer> F = new RequestKey<>("matte_image_offset", Integer.class, 0);
    public static final RequestKey<Integer> G = new RequestKey<>("matte_image_length", Integer.class, 0);
    public static final RequestKey<byte[]> H = new RequestKey<>("matte_image_data", byte[].class, (Object) null);
    public static final RequestKey<Integer> J = new RequestKey<>("depth_image_offset", Integer.class, 0);
    public static final RequestKey<Integer> K = new RequestKey<>("segment_image_width", Integer.class, 0);
    public static final RequestKey<Integer> L = new RequestKey<>("segment_image_height", Integer.class, 0);
    public static final RequestKey<Integer> N = new RequestKey<>("segment_image_offset", Integer.class, 0);
    public static final RequestKey<Integer> O = new RequestKey<>("segment_image_length", Integer.class, 0);
    public static final RequestKey<byte[]> P = new RequestKey<>("segment_image_data", byte[].class, (Object) null);
    public static final RequestKey<Integer> Q = new RequestKey<>("hairmask_image_width", Integer.class, 0);
    public static final RequestKey<Integer> R = new RequestKey<>("hairmask_image_height", Integer.class, 0);
    public static final RequestKey<Integer> T = new RequestKey<>("hairmask_image_offset", Integer.class, 0);
    public static final RequestKey<Integer> U = new RequestKey<>("hairmask_image_length", Integer.class, 0);
    public static final RequestKey<byte[]> V = new RequestKey<>("hairmask_image_data", byte[].class, (Object) null);
    public static final RequestKey<float[]> W = new RequestKey<>("blur_apertures", float[].class, (Object) null);
    public static final RequestKey<float[]> X = new RequestKey<>("blur_value", float[].class, (Object) null);
    public static final RequestKey<Integer> Y = new RequestKey<>("mirror_enable", Integer.class, 0);
    public static final RequestKey<Integer> Z = new RequestKey<>("camera_roll", Integer.class, 0);
    public static final RequestKey<Bitmap> b0 = new RequestKey<>(Constant.ORIGIN_BITMAP, Bitmap.class, (Object) null);
    public static final RequestKey<Bitmap> c0 = new RequestKey<>("linear_mask_image_data", Bitmap.class, (Object) null);

    static {
        Float valueOf = Float.valueOf(0.0f);
        m = new RequestKey<>("blur_strength", Float.class, valueOf);
        n = new RequestKey<>("light_strength", Float.class, valueOf);
        u = new RequestKey<>("negevimg_version", Float.class, valueOf);
        E = new RequestKey<>("matte_image_version", Float.class, valueOf);
        I = new RequestKey<>("depth_image_version", Float.class, valueOf);
        M = new RequestKey<>("segment_image_version", Float.class, valueOf);
        S = new RequestKey<>("hairmask_image_version", Float.class, valueOf);
        a0 = new RequestKey<>("f_number", Float.class, valueOf);
    }
}
