package com.oplus.aiunit.vision;

import androidx.media.MediaBrowserServiceCompat;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: DetailsActionBuilder.kt */
/* loaded from: classes8.dex */
public final class jf5 extends os {
    public qlc d;
    public Function1<? super if5, Unit> e;
    public WeakReference<BaseActivity> f;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(MediaBrowserServiceCompat.KEY_MEDIA_ITEM, this.d);
        hashMap.put("details_operation_register", this.e);
        hashMap.put("activity", this.f);
        return hashMap;
    }
}
