package com.oplus.aiunit.vision;

import android.os.Bundle;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CallCameraImpl.kt */
/* loaded from: classes9.dex */
public final class dw2 extends Lambda implements Function1<Bundle, Unit> {
    final /* synthetic */ ArrayList<Integer> $adjacentMediaIdList;
    final /* synthetic */ long $focusGroupId;
    final /* synthetic */ int $focusMediaId;
    final /* synthetic */ boolean $isBrowsing;
    final /* synthetic */ boolean $isBrowsingFinal;
    final /* synthetic */ long $timeStamp;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dw2(int i, long j, boolean z, ArrayList<Integer> arrayList, boolean z2, long j2) {
        super(1);
        this.$focusMediaId = i;
        this.$focusGroupId = j;
        this.$isBrowsingFinal = z;
        this.$adjacentMediaIdList = arrayList;
        this.$isBrowsing = z2;
        this.$timeStamp = j2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke(bundle);
        return Unit.INSTANCE;
    }

    public final void invoke(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "$this$callCameraInfoProvider");
        bundle.putString("source", "Gallery");
        bundle.putInt("mediaId", this.$focusMediaId);
        bundle.putLong("groupId", this.$focusGroupId);
        bundle.putBoolean("isBrowsingFinal", this.$isBrowsingFinal);
        bundle.putIntegerArrayList("adjacentMediaIdList", this.$adjacentMediaIdList);
        bundle.putBoolean("isBrowsing", this.$isBrowsing);
        bundle.putLong("galleryTimestamp", this.$timeStamp);
    }
}
