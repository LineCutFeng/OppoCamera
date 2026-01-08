package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;

/* compiled from: WatermarkProcessKey.java */
/* loaded from: classes11.dex */
public final class hyn {
    public static final RequestKey<Boolean> D;
    public static final RequestKey<Boolean> E;

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Integer> f5281a = new RequestKey<>("display_metrics_width", Integer.class, (Object) null);
    public static final RequestKey<Integer> b = new RequestKey<>("display_metrics_height", Integer.class, (Object) null);
    public static final RequestKey<Integer> c = new RequestKey<>("watermark_border_x", Integer.class, (Object) null);
    public static final RequestKey<int[]> d = new RequestKey<>("watermark_border_x_array", int[].class, (Object) null);
    public static final RequestKey<Integer> e = new RequestKey<>("watermark_border_y", Integer.class, (Object) null);
    public static final RequestKey<int[]> f = new RequestKey<>("watermark_border_Y_array", int[].class, (Object) null);
    public static final RequestKey<Integer> g = new RequestKey<>("watermark_width", Integer.class, (Object) null);
    public static final RequestKey<int[]> h = new RequestKey<>("watermark_width_array", int[].class, (Object) null);
    public static final RequestKey<Integer> i = new RequestKey<>("watermark_height", Integer.class, (Object) null);
    public static final RequestKey<int[]> j = new RequestKey<>("watermark_height_array", int[].class, (Object) null);
    public static final RequestKey<Boolean> k = new RequestKey<>("ai_master_watermark_enable", Boolean.class, (Object) null);
    public static final RequestKey<Integer> l = new RequestKey<>("watermark_background_type", Integer.class, (Object) null);
    public static final RequestKey<String> m = new RequestKey<>("watermark_background_color", String.class, (Object) null);
    public static final RequestKey<String> n = new RequestKey<>("watermark_background_path", String.class, (Object) null);
    public static final RequestKey<Integer> o = new RequestKey<>("watermark_refwidth", Integer.class, (Object) null);
    public static final RequestKey<int[]> p = new RequestKey<>("watermark_refwidth_array", int[].class, (Object) null);
    public static final RequestKey<Integer> q = new RequestKey<>("orientation", Integer.class, (Object) null);
    public static final RequestKey<Integer> r = new RequestKey<>("watermark_makeup_enable", Integer.class, (Object) null);
    public static final RequestKey<Integer> s = new RequestKey<>("watermark_makeup_width", Integer.class, (Object) null);
    public static final RequestKey<Integer> t = new RequestKey<>("watermark_makeup_height", Integer.class, (Object) null);
    public static final RequestKey<Integer> u = new RequestKey<>("watermark_makeup_x", Integer.class, (Object) null);
    public static final RequestKey<Integer> v = new RequestKey<>("watermark_makeup_y", Integer.class, (Object) null);
    public static final RequestKey<Bitmap> w = new RequestKey<>("slogan_buff_image_data", Bitmap.class, (Object) null);
    public static final RequestKey<Bitmap> x = new RequestKey<>("slogan_buff_image_data_top", Bitmap.class, (Object) null);
    public static final RequestKey<Bitmap> y = new RequestKey<>("slogan_buff_image_data_right", Bitmap.class, (Object) null);
    public static final RequestKey<Bitmap> z = new RequestKey<>("slogan_buff_image_data_bottom", Bitmap.class, (Object) null);
    public static final RequestKey<Bitmap> A = new RequestKey<>("slogan_buff_image_data_overlay", Bitmap.class, (Object) null);
    public static final RequestKey<Bitmap> B = new RequestKey<>("slogan_buff_image_data_background", Bitmap.class, (Object) null);
    public static final RequestKey<Integer> C = new RequestKey<>("slogan_buff_format", Integer.class, 0);
    public static final RequestKey<Integer> F = new RequestKey<>("watermark_color_x", Integer.class, (Object) null);
    public static final RequestKey<Integer> G = new RequestKey<>("watermark_color_y", Integer.class, (Object) null);
    public static final RequestKey<Integer> H = new RequestKey<>("watermark_color_type", Integer.class, (Object) null);
    public static final RequestKey<Integer> I = new RequestKey<>("watermark_color_distance", Integer.class, (Object) null);
    public static final RequestKey<Integer> J = new RequestKey<>("watermark_color_count", Integer.class, (Object) null);
    public static final RequestKey<Integer> K = new RequestKey<>("watermark_color_radius", Integer.class, (Object) null);
    public static final RequestKey<Integer> L = new RequestKey<>("watermark_color_blur_scope", Integer.class, (Object) null);

    static {
        Boolean bool = Boolean.FALSE;
        D = new RequestKey<>("watermark_color_use_black_background", Boolean.class, bool);
        E = new RequestKey<>("watermark_color_enable", Boolean.class, bool);
    }
}
