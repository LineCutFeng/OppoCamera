package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.a;
import com.oplus.gallery.foundation.database.album.entry.b;
import com.oplus.gallery.foundation.database.trigger.operator.entry.UseType;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumSetSyncManager.kt */
/* loaded from: classes9.dex */
public final class vk0 extends Lambda implements Function1<a, Boolean> {
    final /* synthetic */ Map<Integer, cge> $localBottomAlbumMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vk0(Map<Integer, cge> map) {
        super(1);
        this.$localBottomAlbumMap = map;
    }

    public final Boolean invoke(a aVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, "cacheAlbum");
        cge cge = this.$localBottomAlbumMap.get(Integer.valueOf(aVar.f13970a));
        if (cge != null) {
            fk0.f4173a.getClass();
            fk0.E(cge, aVar);
            cge.i(UseType.UPDATE);
            Iterator it = cge.g.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                dge dge = bVar instanceof dge ? (dge) bVar : null;
                if (dge != null) {
                    UseType useType = UseType.UPDATE;
                    Intrinsics.checkNotNullParameter(useType, "<set-?>");
                    dge.o = useType;
                }
            }
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
