package com.oplus.aiunit.vision;

import com.oplus.ocs.camera.ipusdk.processunit.BaseProcessKey;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;

/* compiled from: BackBlurProcessKey.java */
/* loaded from: classes11.dex */
public final class fj1 extends BaseProcessKey {

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Integer> f4160a = new RequestKey<>("refocus_x", Integer.class, 0);
    public static final RequestKey<Integer> b = new RequestKey<>("refocus_y", Integer.class, 0);
    public static final RequestKey<Integer> c = new RequestKey<>("blur_strength", Integer.class, 0);
    public static final RequestKey<Integer> d = new RequestKey<>("output_buffer_width", Integer.class, 0);
    public static final RequestKey<Integer> e = new RequestKey<>("output_buffer_height", Integer.class, 0);
    public static final RequestKey<int[]> f = new RequestKey<>("focus_rect", int[].class, (Object) null);
    public static final RequestKey<int[][]> g = new RequestKey<>("face_rects", int[][].class, (Object) null);
    public static final RequestKey<Integer> h = new RequestKey<>("focus_rect_valid", Integer.class, 0);
    public static final RequestKey<Float> i = new RequestKey<>("f_aperture", Float.class, Float.valueOf(0.0f));
    public static final RequestKey<Boolean> j = new RequestKey<>("need_linear_mask_process", Boolean.class, Boolean.FALSE);
}
