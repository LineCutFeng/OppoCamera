package com.oplus.aiunit.vision;

import androidx.media.MediaBrowserServiceCompat;
import java.util.HashMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RotateActionBuilder.kt */
@SourceDebugExtension({"SMAP\nRotateActionBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RotateActionBuilder.kt\ncom/oplus/gallery/business_lib/menuoperation/builder/RotateActionBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
/* loaded from: classes8.dex */
public final class j5j extends os {
    public qlc d;
    public int e;

    @Override // com.oplus.aiunit.vision.os
    public final HashMap<String, Object> b() {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(MediaBrowserServiceCompat.KEY_MEDIA_ITEM, this.d);
        hashMap.put("degress", Integer.valueOf(this.e));
        return hashMap;
    }
}
