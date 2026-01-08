package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.trigger.operator.entry.UseType;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheSyncChecker.kt */
/* loaded from: classes9.dex */
public final class ld0 extends Lambda implements Function4<Boolean, Boolean, Integer, String, Unit> {
    final /* synthetic */ y6j $newRowItem;
    final /* synthetic */ y6j $oldRowItem;
    final /* synthetic */ Map<Integer, cge> $virtualAlbumMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ld0(Map<Integer, cge> map, y6j y6j, y6j y6j2) {
        super(4);
        this.$virtualAlbumMap = map;
        this.$newRowItem = y6j;
        this.$oldRowItem = y6j2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, Integer num, String str) {
        invoke(bool.booleanValue(), bool2.booleanValue(), num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, boolean z2, int i, String str) {
        Intrinsics.checkNotNullParameter(str, "albumPath");
        cd0 cd0 = cd0.f2729a;
        Pair pair = new Pair(Boolean.valueOf(z), Boolean.valueOf(z2));
        Map<Integer, cge> map = this.$virtualAlbumMap;
        Pair pair2 = new Pair(Integer.valueOf(i), str);
        y6j y6j = this.$newRowItem;
        y6j y6j2 = this.$oldRowItem;
        cd0.getClass();
        boolean booleanValue = ((Boolean) pair.getFirst()).booleanValue();
        boolean booleanValue2 = ((Boolean) pair.getSecond()).booleanValue();
        int intValue = ((Number) pair2.getFirst()).intValue();
        String str2 = (String) pair2.getSecond();
        if (booleanValue && booleanValue2) {
            Triple e = cd0.e(str2, intValue, map);
            if (e.getThird() == UseType.INSERT) {
                cd0.a((cge) e.getFirst(), (dge) e.getSecond(), y6j, true);
            } else {
                cd0.d((dge) e.getSecond(), y6j, y6j2);
            }
        } else if (!booleanValue && !booleanValue2) {
            kg8.c("AlbumCacheSyncChecker", 5, ed0.INSTANCE);
        } else if (booleanValue) {
            Triple e2 = cd0.e(str2, intValue, map);
            cd0.a((cge) e2.getFirst(), (dge) e2.getSecond(), y6j, true);
        } else {
            Triple e3 = cd0.e(str2, intValue, map);
            cd0.a((cge) e3.getFirst(), (dge) e3.getSecond(), y6j2, false);
        }
    }
}
