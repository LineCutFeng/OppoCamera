package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.provider.FontsContractCompat;
import com.oplus.ocs.camera.ipusdk.processunit.BaseProcessResultKey;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;

/* compiled from: BackBlurProcessResultKey.java */
/* loaded from: classes11.dex */
public final class ij1 extends BaseProcessResultKey {

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Integer> f5516a = new RequestKey<>(FontsContractCompat.Columns.RESULT_CODE, Integer.class, 0);
    public static final RequestKey<Bitmap> b = new RequestKey<>("result_bitmap", Bitmap.class, (Object) null);
    public static final RequestKey<Bitmap> c = new RequestKey<>("linear_mask_result", Bitmap.class, (Object) null);
}
