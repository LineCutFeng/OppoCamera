package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumCacheSyncChecker.kt */
@SourceDebugExtension({"SMAP\nAlbumCacheSyncChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumCacheSyncChecker.kt\ncom/oplus/gallery/foundation/database/trigger/operator/task/AlbumCacheSyncChecker$updateVirtualAlbumsCoverIfNeed$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1148:1\n1#2:1149\n*E\n"})
/* loaded from: classes9.dex */
public final class td0 extends Lambda implements Function2<Integer, String, Unit> {
    final /* synthetic */ y6j $newRowItem;
    final /* synthetic */ y6j $oldRowItem;
    final /* synthetic */ OperationType $operationType;
    final /* synthetic */ Map<Integer, cge> $virtualAlbumMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public td0(Map<Integer, cge> map, OperationType operationType, y6j y6j, y6j y6j2) {
        super(2);
        this.$virtualAlbumMap = map;
        this.$operationType = operationType;
        this.$newRowItem = y6j;
        this.$oldRowItem = y6j2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
        cge cge = this.$virtualAlbumMap.get(Integer.valueOf(i));
        if (cge != null) {
            OperationType operationType = this.$operationType;
            y6j y6j = this.$newRowItem;
            y6j y6j2 = this.$oldRowItem;
            cd0.f2729a.getClass();
            cd0.i(operationType, cge, y6j, y6j2);
        }
    }
}
