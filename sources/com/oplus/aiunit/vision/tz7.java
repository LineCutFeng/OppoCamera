package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.HashMap;

/* compiled from: FilterProcessKey.java */
/* loaded from: classes11.dex */
public final class tz7 {
    public static final RequestKey<Float> A;
    public static final RequestKey<Float> B;
    public static final RequestKey<Float> C;
    public static final RequestKey<Float> D;
    public static final RequestKey<Float> G;
    public static final RequestKey<Boolean> H;
    public static final RequestKey<Boolean> l;
    public static final RequestKey<Float> n;
    public static final RequestKey<Float> o;
    public static final RequestKey<Boolean> p;
    public static final RequestKey<Boolean> q;
    public static final RequestKey<Boolean> r;
    public static final RequestKey<Boolean> s;
    public static final RequestKey<Boolean> t;
    public static final RequestKey<Float> u;
    public static final RequestKey<Float> v;
    public static final RequestKey<Float> w;
    public static final RequestKey<Float> x;
    public static final RequestKey<Float> y;
    public static final RequestKey<Float> z;

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Context> f10589a = new RequestKey<>("context", Context.class, (Object) null);
    public static final RequestKey<Integer> b = new RequestKey<>("process_type", Integer.class, 0);
    public static final RequestKey<Integer> c = new RequestKey<>("check_init_module_type", Integer.class, 0);
    public static final RequestKey<Integer> d = new RequestKey<>("intensity", Integer.class, 0);
    public static final RequestKey<Integer> e = new RequestKey<>("preview_width", Integer.class, 0);
    public static final RequestKey<Integer> f = new RequestKey<>("preview_height", Integer.class, 0);
    public static final RequestKey<Integer> g = new RequestKey<>("input_texture", Integer.class, 0);
    public static final RequestKey<Integer> h = new RequestKey<>("output_texture", Integer.class, 0);
    public static final RequestKey<Integer> i = new RequestKey<>("texture_format", Integer.class, 0);
    public static final RequestKey<Integer> j = new RequestKey<>("texture_data_space", Integer.class, 0);
    public static final RequestKey<String> k = new RequestKey<>("filter_type", String.class, "");
    public static final RequestKey<Integer> m = new RequestKey<>(Const.SOFT_LIGHT_TYPE, Integer.class, -1);
    public static final RequestKey<String> E = new RequestKey<>("capture_mode", String.class, "");
    public static final RequestKey<HashMap> F = new RequestKey<>("filter_800t_custom_params", HashMap.class, (Object) null);
    public static final RequestKey<Integer> I = new RequestKey<>("star_light_filter_type", Integer.class, -1);
    public static final RequestKey<String> J = new RequestKey<>("star_light_file_name", String.class, "0");
    public static final RequestKey<Rect[]> K = new RequestKey<>("detect_face_rects", Rect[].class, (Object) null);
    public static final RequestKey<float[]> L = new RequestKey<>("star_effect_rotangle", float[].class, (Object) null);
    public static final RequestKey<Integer> M = new RequestKey<>("star_effect_orientation", Integer.class, 0);
    public static final RequestKey<Integer> N = new RequestKey<>("vignette_intensity", Integer.class, 0);
    public static final RequestKey<Integer> O = new RequestKey<>("image_adjust_intensity", Integer.class, 0);
    public static final RequestKey<Integer> P = new RequestKey<>("gr_particle_size", Integer.class, 0);
    public static final RequestKey<Integer> Q = new RequestKey<>("gr_particle_amount", Integer.class, 0);

    static {
        Boolean bool = Boolean.FALSE;
        l = new RequestKey<>("support_gain", Boolean.class, bool);
        Float valueOf = Float.valueOf(0.0f);
        n = new RequestKey<>("padding", Float.class, valueOf);
        o = new RequestKey<>("angle", Float.class, valueOf);
        new RequestKey("slogan_buff_image_data", Bitmap.class, (Object) null);
        p = new RequestKey<>("filter_open", Boolean.class, bool);
        q = new RequestKey<>("vignette_open", Boolean.class, bool);
        r = new RequestKey<>("is_camera", Boolean.class, bool);
        s = new RequestKey<>("is_export", Boolean.class, bool);
        t = new RequestKey<>("is_brand_oplus_r", Boolean.class, bool);
        u = new RequestKey<>("vignette_amount", Float.class, valueOf);
        v = new RequestKey<>("vignette_feather", Float.class, valueOf);
        w = new RequestKey<>("vignette_highlights", Float.class, valueOf);
        x = new RequestKey<>("vignette_exposure", Float.class, valueOf);
        y = new RequestKey<>("vignette_roundness", Float.class, valueOf);
        z = new RequestKey<>("vignette_size", Float.class, valueOf);
        A = new RequestKey<>("grain_amount", Float.class, valueOf);
        B = new RequestKey<>("grain_highlight", Float.class, valueOf);
        C = new RequestKey<>("grain_size", Float.class, valueOf);
        D = new RequestKey<>(Const.COLOR_TEMPERATURE, Float.class, valueOf);
        G = new RequestKey<>("grain_roughness", Float.class, valueOf);
        H = new RequestKey<>("is_front_camera", Boolean.class, bool);
    }
}
