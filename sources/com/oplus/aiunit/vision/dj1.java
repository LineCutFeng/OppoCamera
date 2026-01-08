package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.ocs.camera.ipusdk.processunit.BaseInitKey;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.tbluniformeditor.plugins.aigraffiti.Constant;

/* compiled from: BackBlurInitKey.java */
/* loaded from: classes11.dex */
public final class dj1 extends BaseInitKey {
    public static final RequestKey<Float> C;
    public static final RequestKey<Float> S;
    public static final RequestKey<Float> T;
    public static final RequestKey<Float> w;

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Integer> f3297a = new RequestKey<>("origin_image_format", Integer.class, 0);
    public static final RequestKey<Integer> b = new RequestKey<>("origin_image_width", Integer.class, 0);
    public static final RequestKey<Integer> c = new RequestKey<>("origin_image_height", Integer.class, 0);
    public static final RequestKey<Integer> d = new RequestKey<>("origin_image_real_width", Integer.class, 0);
    public static final RequestKey<Integer> e = new RequestKey<>("origin_image_real_height", Integer.class, 0);
    public static final RequestKey<Integer> f = new RequestKey<>("depth_image_width", Integer.class, 0);
    public static final RequestKey<Integer> g = new RequestKey<>("depth_image_height", Integer.class, 0);
    public static final RequestKey<byte[]> h = new RequestKey<>("depth_image_data", byte[].class, (Object) null);
    public static final RequestKey<Integer> i = new RequestKey<>("depth_image_length", Integer.class, 0);
    public static final RequestKey<Integer> j = new RequestKey<>("origin_image_length", Integer.class, 0);
    public static final RequestKey<byte[]> k = new RequestKey<>("origin_image_data", byte[].class, (Object) null);
    public static final RequestKey<Integer> l = new RequestKey<>("depth_image_format", Integer.class, 0);
    public static final RequestKey<Integer> m = new RequestKey<>("spotlight_image_width", Integer.class, 0);
    public static final RequestKey<Integer> n = new RequestKey<>("spotlight_image_height", Integer.class, 0);
    public static final RequestKey<Integer> o = new RequestKey<>("spotlight_image_format", Integer.class, 0);
    public static final RequestKey<Integer> p = new RequestKey<>("spotlight_image_length", Integer.class, 0);
    public static final RequestKey<byte[]> q = new RequestKey<>("spotlight_image_data", byte[].class, (Object) null);
    public static final RequestKey<Integer> r = new RequestKey<>("light_spot_strength", Integer.class, 0);
    public static final RequestKey<Integer> s = new RequestKey<>("trigger_light_spot_bright", Integer.class, 0);
    public static final RequestKey<Integer> t = new RequestKey<>("master_type", Integer.class, 0);
    public static final RequestKey<Integer> u = new RequestKey<>("refocus_mode", Integer.class, 0);
    public static final RequestKey<Integer> v = new RequestKey<>("scene_mode", Integer.class, 0);
    public static final RequestKey<Integer> x = new RequestKey<>("camera_id", Integer.class, 0);
    public static final RequestKey<Integer> y = new RequestKey<>("object_distance", Integer.class, 0);
    public static final RequestKey<Integer> z = new RequestKey<>("ev_ref", Integer.class, 0);
    public static final RequestKey<Integer> A = new RequestKey<>("ev_min", Integer.class, 0);
    public static final RequestKey<Integer> B = new RequestKey<>("device_id", Integer.class, 0);
    public static final RequestKey<Integer> D = new RequestKey<>("foreground_blur_scale", Integer.class, 0);
    public static final RequestKey<Integer> E = new RequestKey<>("shine_thres", Integer.class, 0);
    public static final RequestKey<Integer> F = new RequestKey<>("shine_level", Integer.class, 0);
    public static final RequestKey<Integer> G = new RequestKey<>("spot_sharpen_amount", Integer.class, 0);
    public static final RequestKey<Integer> H = new RequestKey<>("spot_sharpen_radius", Integer.class, 0);
    public static final RequestKey<Integer> I = new RequestKey<>("camera_roll", Integer.class, 0);
    public static final RequestKey<Integer> J = new RequestKey<>("bigface_enable", Integer.class, 0);
    public static final RequestKey<Integer> K = new RequestKey<>("pets_enable", Integer.class, 0);
    public static final RequestKey<Integer> L = new RequestKey<>("multi_semseg_enable", Integer.class, 0);
    public static final RequestKey<Bitmap> M = new RequestKey<>(Constant.ORIGIN_BITMAP, Bitmap.class, (Object) null);
    public static final RequestKey<Bitmap> N = new RequestKey<>("linear_mask_image_data", Bitmap.class, (Object) null);
    public static final RequestKey<Integer> O = new RequestKey<>("obokeh_version", Integer.class, 0);
    public static final RequestKey<Integer> P = new RequestKey<>("iso", Integer.class, 0);
    public static final RequestKey<Integer> Q = new RequestKey<>("zoom_ratio", Integer.class, 0);
    public static final RequestKey<Integer> R = new RequestKey<>("focus_roi_type", Integer.class, 0);
    public static final RequestKey<Integer> U = new RequestKey<>("face_count", Integer.class, 0);
    public static final RequestKey<int[]> V = new RequestKey<>("face_angles", int[].class, (Object) null);
    public static final RequestKey<int[][]> W = new RequestKey<>("key_points_x", int[][].class, (Object) null);
    public static final RequestKey<int[][]> X = new RequestKey<>("key_points_Y", int[][].class, (Object) null);
    public static final RequestKey<int[][]> Y = new RequestKey<>("key_inter", int[][].class, (Object) null);

    static {
        Float valueOf = Float.valueOf(0.0f);
        w = new RequestKey<>("f_aperture", Float.class, valueOf);
        C = new RequestKey<>("curve_val", Float.class, valueOf);
        S = new RequestKey<>("shutter", Float.class, valueOf);
        T = new RequestKey<>("luxIndex", Float.class, valueOf);
    }
}
