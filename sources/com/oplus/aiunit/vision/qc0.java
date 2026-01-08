package com.oplus.aiunit.vision;

import android.util.SparseArray;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumCacheOperationTask.kt */
/* loaded from: classes9.dex */
public final class qc0 extends Lambda implements Function0<String> {
    final /* synthetic */ SparseArray<cge> $existedPlaceHolderAlbumMap;
    final /* synthetic */ oc0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qc0(oc0 oc0, SparseArray<cge> sparseArray) {
        super(0);
        this.this$0 = oc0;
        this.$existedPlaceHolderAlbumMap = sparseArray;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("fillBucketInPlaceAlbumMap：");
        oc0 oc0 = this.this$0;
        SparseArray<cge> sparseArray = this.$existedPlaceHolderAlbumMap;
        oc0.getClass();
        StringBuilder sb2 = new StringBuilder(sparseArray.size());
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int keyAt = sparseArray.keyAt(i);
            sb2.append(keyAt + "->" + sparseArray.valueAt(i));
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        sb.append(sb3);
        return sb.toString();
    }
}
