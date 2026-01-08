package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.core.provider.FontsContractCompat;
import com.oplus.ocs.camera.ipusdk.processunit.BaseProcessResultKey;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;

/* compiled from: AiDehazeProcessResultKey.java */
/* loaded from: classes11.dex */
public final class z00 extends BaseProcessResultKey {

    /* renamed from: a  reason: collision with root package name */
    public static final RequestKey<Integer> f12780a = new RequestKey<>(FontsContractCompat.Columns.RESULT_CODE, Integer.class, 0);
    public static final RequestKey<Bitmap> b = new RequestKey<>("result_bitmap", Bitmap.class, (Object) null);
}
