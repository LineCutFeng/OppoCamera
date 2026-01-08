package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.ocs.camera.ipusdk.processunit.BaseInitKey;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.tbluniformeditor.plugins.aigraffiti.Constant;

/* compiled from: AiDehazeInitKey.java */
/* loaded from: classes11.dex */
public final class v00 extends BaseInitKey {

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Bitmap> f11048a = new RequestKey<>(Constant.ORIGIN_BITMAP, Bitmap.class, (Object) null);
    public static final RequestKey<Integer> b = new RequestKey<>("origin_image_format", Integer.class, 0);
    public static final RequestKey<Integer> c = new RequestKey<>("origin_image_width", Integer.class, 0);
    public static final RequestKey<Integer> d = new RequestKey<>("origin_image_height", Integer.class, 0);

    static {
        new RequestKey("origin_image_length", Integer.class, 0);
    }
}
