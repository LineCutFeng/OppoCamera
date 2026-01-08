package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.album.entry.b;
import com.oplus.gallery.foundation.database.trigger.operator.entry.UseType;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheSyncChecker.kt */
/* loaded from: classes9.dex */
public final class jd0 extends Lambda implements Function2<Integer, String, Unit> {
    final /* synthetic */ y6j $rowMediaItem;
    final /* synthetic */ Map<Integer, cge> $virtualAlbumMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jd0(Map<Integer, cge> map, y6j y6j) {
        super(2);
        this.$virtualAlbumMap = map;
        this.$rowMediaItem = y6j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String str) {
        Unit unit;
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
        cd0 cd0 = cd0.f2729a;
        Map<Integer, cge> map = this.$virtualAlbumMap;
        y6j y6j = this.$rowMediaItem;
        cd0.getClass();
        cge cge = map.get(Integer.valueOf(i));
        if (cge != null) {
            UseType useType = UseType.UPDATE;
            cge.i(useType);
            ArrayList arrayList = cge.g;
            if (!(!arrayList.isEmpty())) {
                arrayList = null;
            }
            b bVar = arrayList != null ? (b) arrayList.get(0) : null;
            dge dge = bVar instanceof dge ? (dge) bVar : null;
            if (dge != null) {
                Intrinsics.checkNotNullParameter(useType, "<set-?>");
                dge.o = useType;
                cd0.a(cge, dge, y6j, false);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                cd0.a(cge, null, y6j, false);
            }
        }
    }
}
