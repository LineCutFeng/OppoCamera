package com.oplus.gallery.business_lib.viewmodel.base.all;

import com.oplus.aiunit.vision.obb;
import com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseReloadAllTask.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00030\u0002¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/base/all/ReloadAllDiffCallback;", "Data", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseDiffCallback;", "Lcom/oplus/aiunit/vision/obb;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class ReloadAllDiffCallback<Data> extends BaseDiffCallback<obb<Data>> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ReloadAllDiffCallback(ArrayList arrayList, ArrayList arrayList2) {
        super(arrayList, arrayList2);
        Intrinsics.checkNotNullParameter(arrayList, "oldList");
        Intrinsics.checkNotNullParameter(arrayList2, "newList");
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffCallback, androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return Intrinsics.areEqual(((obb) this.f13730a.get(i)).b, ((obb) this.b.get(i2)).b);
    }
}
