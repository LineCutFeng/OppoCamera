package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PetScanner.kt */
/* loaded from: classes9.dex */
public final class e5f extends Lambda implements Function0<String> {
    final /* synthetic */ List<cq1> $deleteImageList;
    final /* synthetic */ List<cq1> $updateImageInvalidList;
    final /* synthetic */ List<cq1> $updateImageInvalidWithMediaIdList;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e5f(List<cq1> list, List<cq1> list2, List<cq1> list3) {
        super(0);
        this.$deleteImageList = list;
        this.$updateImageInvalidList = list2;
        this.$updateImageInvalidWithMediaIdList = list3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("prepareScanData,  deleteImageList: ");
        nd5.a(this.$deleteImageList, sb, ", updateImageInvalidList: ");
        nd5.a(this.$updateImageInvalidList, sb, ", updateImageInvalidWithMediaIdList: ");
        return dic.a(this.$updateImageInvalidWithMediaIdList, sb);
    }
}
