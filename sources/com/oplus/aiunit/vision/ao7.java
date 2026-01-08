package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.tbluniformeditor.plugins.aigraffiti.Constant;

/* compiled from: FaceInitKey.java */
/* loaded from: classes11.dex */
public final class ao7 {
    public static final RequestKey<Float> c;
    public static final RequestKey<Float> e;
    public static final RequestKey<Float> f;

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Integer> f2011a = new RequestKey<>("algo_init_type", Integer.class, 1);
    public static final RequestKey<Boolean> b = new RequestKey<>("is_third_part_picture", Boolean.class, Boolean.FALSE);
    public static final RequestKey<Integer> d = new RequestKey<>("face_info_version", Integer.class, 0);
    public static final RequestKey<Integer> g = new RequestKey<>("input_cap_mode", Integer.class, 0);
    public static final RequestKey<Integer> h = new RequestKey<>("camera_id", Integer.class, 0);
    public static final RequestKey<Integer> i = new RequestKey<>("face_info_iso", Integer.class, 0);
    public static final RequestKey<Integer> j = new RequestKey<>("face_info_color_temperature", Integer.class, 0);
    public static final RequestKey<Integer> k = new RequestKey<>("face_info_face_luma", Integer.class, 0);
    public static final RequestKey<Integer> l = new RequestKey<>("jpeg_real_orientation", Integer.class, 0);
    public static final RequestKey<Integer> m = new RequestKey<>("face_beauty_version", Integer.class, 0);
    public static final RequestKey<Integer> n = new RequestKey<>("face_beauty_logic_camera_id", Integer.class, 0);
    public static final RequestKey<Integer> o = new RequestKey<>("face_beauty_strategy", Integer.class, 0);
    public static final RequestKey<String> p = new RequestKey<>("face_beauty_sensor_name", String.class, (Object) null);
    public static final RequestKey<Bitmap> q = new RequestKey<>(Constant.ORIGIN_BITMAP, Bitmap.class, (Object) null);
    public static final RequestKey<Integer> r = new RequestKey<>("origin_image_width", Integer.class, 0);
    public static final RequestKey<Integer> s = new RequestKey<>("origin_image_height", Integer.class, 0);
    public static final RequestKey<Integer> t = new RequestKey<>("origin_image_format", Integer.class, 0);

    static {
        Float valueOf = Float.valueOf(0.0f);
        c = new RequestKey<>("face_info_struct_version", Float.class, valueOf);
        e = new RequestKey<>("zoom_ratio", Float.class, valueOf);
        f = new RequestKey<>("face_info_face_luma_ratio", Float.class, valueOf);
    }
}
