package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CreateAlbumOperation.kt */
/* loaded from: classes8.dex */
public final class ix4 extends Lambda implements Function0<String> {
    final /* synthetic */ List<gw9> $createAlbumItems;
    final /* synthetic */ ArrayList<Integer> $galleryIds;
    final /* synthetic */ ArrayList<gw9> $newList;
    final /* synthetic */ int $this_apply;
    final /* synthetic */ ArrayList<String> $updateList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ix4(ArrayList<Integer> arrayList, List<gw9> list, ArrayList<String> arrayList2, ArrayList<gw9> arrayList3, int i) {
        super(0);
        this.$galleryIds = arrayList;
        this.$createAlbumItems = list;
        this.$updateList = arrayList2;
        this.$newList = arrayList3;
        this.$this_apply = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[handleCardCaseTypeIfNeedWithMove], select final count:");
        u4c.b(this.$galleryIds, sb, ", total: ");
        nd5.a(this.$createAlbumItems, sb, ", updateList size: ");
        u4c.b(this.$updateList, sb, ", newList size: ");
        u4c.b(this.$newList, sb, ", cardCaseType: ");
        sb.append(this.$this_apply);
        return sb.toString();
    }
}
