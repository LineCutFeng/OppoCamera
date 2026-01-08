package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.provider.FontsContractCompat;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import java.util.HashMap;
import java.util.List;

/* compiled from: FilterProcessResultKey.java */
/* loaded from: classes11.dex */
public final class wz7 {

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Integer> f11913a = new RequestKey<>(FontsContractCompat.Columns.RESULT_CODE, Integer.class, 0);
    public static final RequestKey<Bitmap> b = new RequestKey<>("result_bitmap", Bitmap.class, (Object) null);
    public static final RequestKey<Boolean> c = new RequestKey<>("result_is_init", Boolean.class, Boolean.FALSE);
    public static final RequestKey<List> d = new RequestKey<>("result_bitmaps", List.class, (Object) null);
    public static final RequestKey<List> e = new RequestKey<>("result_filter_items", List.class, (Object) null);
    public static final RequestKey<HashMap> f = new RequestKey<>("result_mode_filter_items", HashMap.class, (Object) null);
    public static final RequestKey<Bitmap> g = new RequestKey<>("filter_input_bitmap", Bitmap.class, (Object) null);
    public static final RequestKey<Bitmap.Config> h = new RequestKey<>("filter_input_bitmap_config", Bitmap.Config.class, (Object) null);
    public static final RequestKey<List> i = new RequestKey<>("drawing_item", List.class, (Object) null);
}
