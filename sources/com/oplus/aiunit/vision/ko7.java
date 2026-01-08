package com.oplus.aiunit.vision;

import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const;

/* compiled from: FaceProcessKey.java */
/* loaded from: classes11.dex */
public final class ko7 {

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Integer> f6402a = new RequestKey<>("algo_process_type", Integer.class, 2);
    public static final RequestKey<int[]> b = new RequestKey<>("custom_beauty_param", int[].class, (Object) null);
    public static final RequestKey<Integer> c = new RequestKey<>(Const.INIT_DATA_INPUT_TEXTURE_ID, Integer.class, 0);
    public static final RequestKey<Integer> d = new RequestKey<>(Const.INIT_DATA_OUTPUT_TEXTURE_ID, Integer.class, 0);
    public static final RequestKey<Integer> e = new RequestKey<>("input_texture_type", Integer.class, 0);
    public static final RequestKey<Integer> f = new RequestKey<>("input_image_width", Integer.class, 0);
    public static final RequestKey<Integer> g = new RequestKey<>("input_image_height", Integer.class, 0);
    public static final RequestKey<Integer> h = new RequestKey<>("face_beauty_type", Integer.class, 0);
    public static final RequestKey<Integer> i = new RequestKey<>("input_function_type", Integer.class, 0);
}
