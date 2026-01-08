package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CacheManager.kt */
/* loaded from: classes10.dex */
public final class ou2 extends Lambda implements Function2<EditCacheType, xl7<h16, ?>, h16> {
    final /* synthetic */ Map<EditCacheType, h16> $it;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.Map<com.oplus.gallery.pictureeditorpage.frame.data.EditCacheType, ? extends com.oplus.aiunit.vision.h16> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ou2(Map<EditCacheType, ? extends h16> map) {
        super(2);
        this.$it = map;
    }

    public final h16 invoke(EditCacheType editCacheType, xl7<h16, ?> xl7) {
        Intrinsics.checkNotNullParameter(editCacheType, "key");
        Intrinsics.checkNotNullParameter(xl7, "stack");
        return (h16) xl7.push(this.$it.get(editCacheType));
    }
}
