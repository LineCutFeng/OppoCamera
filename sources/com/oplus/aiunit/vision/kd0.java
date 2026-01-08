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
public final class kd0 extends Lambda implements Function2<Integer, String, Unit> {
    final /* synthetic */ y6j $rowMediaItem;
    final /* synthetic */ Map<Integer, cge> $virtualAlbumMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kd0(Map<Integer, cge> map, y6j y6j) {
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
        String str2;
        Intrinsics.checkNotNullParameter(str, "albumPath");
        cd0 cd0 = cd0.f2729a;
        Map<Integer, cge> map = this.$virtualAlbumMap;
        y6j y6j = this.$rowMediaItem;
        cd0.getClass();
        cge cge = map.get(Integer.valueOf(i));
        Unit unit = null;
        dge dge = null;
        if (cge != null) {
            UseType useType = cge.q;
            UseType useType2 = UseType.UNKNOWN;
            if (useType == useType2) {
                cge.i(UseType.UPDATE);
            }
            ArrayList arrayList = cge.g;
            if (!(!arrayList.isEmpty())) {
                arrayList = null;
            }
            b bVar = arrayList != null ? (b) arrayList.get(0) : null;
            if (bVar instanceof dge) {
                dge = (dge) bVar;
            }
            if (dge == null) {
                String str3 = cge.b;
                String str4 = cge.c;
                UseType useType3 = UseType.INSERT;
                int i2 = cge.f13970a;
                dge = new dge(i2, str3, str4, useType3);
                cge.b(i2);
                cge.a(dge);
            } else if (dge.o == useType2) {
                UseType useType4 = UseType.UPDATE;
                Intrinsics.checkNotNullParameter(useType4, "<set-?>");
                dge.o = useType4;
            }
            cd0.a(cge, dge, y6j, true);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            if (str.length() <= 2) {
                str2 = str;
            } else {
                String substring = str.substring(2);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                str2 = substring;
            }
            int m = dm0.m(i);
            UseType useType5 = UseType.INSERT;
            cge cge2 = new cge(i, str2, str, m, useType5);
            map.put(Integer.valueOf(i), cge2);
            dge dge2 = new dge(i, cge2.b, str, useType5);
            cge2.b(i);
            cge2.a(dge2);
            cd0.a(cge2, dge2, y6j, true);
        }
    }
}
