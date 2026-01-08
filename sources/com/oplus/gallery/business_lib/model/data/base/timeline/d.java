package com.oplus.gallery.business_lib.model.data.base.timeline;

import android.text.format.DateUtils;
import com.oplus.aiunit.vision.gam;
import com.oplus.aiunit.vision.uam;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PickedDayAlbum.kt */
@SourceDebugExtension({"SMAP\nPickedDayAlbum.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PickedDayAlbum.kt\ncom/oplus/gallery/business_lib/model/data/base/timeline/PickedDayAlbum$mergeNodesFirstTime$resultList$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1098:1\n1#2:1099\n*E\n"})
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function2<List<? extends gam>, gam, Boolean> {
    final /* synthetic */ Ref.IntRef $sumCount;
    final /* synthetic */ PickedDayAlbum this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(Ref.IntRef intRef, PickedDayAlbum pickedDayAlbum) {
        super(2);
        this.$sumCount = intRef;
        this.this$0 = pickedDayAlbum;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(List<? extends gam> list, gam gam) {
        return invoke((List<gam>) list, gam);
    }

    public final Boolean invoke(List<gam> list, gam gam) {
        Intrinsics.checkNotNullParameter(list, "mergeNodes");
        Intrinsics.checkNotNullParameter(gam, "nextNode");
        this.$sumCount.element += ((gam) CollectionsKt.last((List<? extends Object>) list)).j;
        gam gam2 = (gam) CollectionsKt.last((List<? extends Object>) list);
        int i = PickedDayAlbum.Y;
        String substring = gam.f4497a.substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String substring2 = gam2.f4497a.substring(0, 6);
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        if (!Intrinsics.areEqual(substring, substring2)) {
            return Boolean.FALSE;
        }
        uam.k kVar = uam.f10726a;
        if (DateUtils.isToday(gam2.c) || DateUtils.isToday(gam.c)) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        for (gam gam3 : list) {
            i2 += gam3.j;
        }
        int i3 = gam.j;
        if (i2 + i3 > this.this$0.T) {
            return Boolean.FALSE;
        }
        if (gam2.j <= 2 && i3 <= 2) {
            return Boolean.TRUE;
        }
        if (i2 != 2 || i3 <= 2) {
            return Boolean.FALSE;
        }
        Ref.IntRef intRef = this.$sumCount;
        if (intRef.element < 50) {
            return Boolean.TRUE;
        }
        intRef.element = 0;
        return Boolean.FALSE;
    }
}
