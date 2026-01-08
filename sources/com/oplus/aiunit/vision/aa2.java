package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class aa2 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ int $albumSetType;
    final /* synthetic */ long $groupId;
    final /* synthetic */ fue $itemPath;
    final /* synthetic */ Function2<String, Map<String, ? extends Object>, Unit> $onCompleted;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ BottomMenuHelper this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.String, ? super java.util.Map<java.lang.String, ? extends java.lang.Object>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aa2(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2, BottomMenuHelper bottomMenuHelper, fue fue, long j, TrackCallerEntry trackCallerEntry, int i) {
        super(1);
        this.$onCompleted = function2;
        this.this$0 = bottomMenuHelper;
        this.$itemPath = fue;
        this.$groupId = j;
        this.$trackCallerEntry = trackCallerEntry;
        this.$albumSetType = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        if (i != -3) {
            this.$onCompleted.invoke("result_cancel", null);
            return;
        }
        BottomMenuHelper bottomMenuHelper = this.this$0;
        List<fue> listOf = CollectionsKt.listOf(this.$itemPath);
        long j = this.$groupId;
        TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
        int i2 = this.$albumSetType;
        Function2<String, Map<String, ? extends Object>, Unit> function2 = this.$onCompleted;
        Lazy<Integer> lazy = BottomMenuHelper.o;
        bottomMenuHelper.G(listOf, j, trackCallerEntry, i2, function2);
    }
}
