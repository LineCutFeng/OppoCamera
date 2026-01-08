package com.oplus.gallery.business_lib.viewmodel.base;

import com.oplus.aiunit.vision.b6n;
import kotlin.Metadata;

/* compiled from: BaseDataDiffer.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/viewmodel/base/DefaultDiffUpdateEventCallback;", "Lcom/oplus/gallery/business_lib/viewmodel/base/BaseDiffUpdateEventCallback;", "<init>", "()V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class DefaultDiffUpdateEventCallback extends BaseDiffUpdateEventCallback {
    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback
    public final b6n b(int i, int i2) {
        return new b6n(Operation.CHANGE, i, i, i2);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback
    public final b6n c(int i, int i2) {
        return new b6n(Operation.INSERT, -1, i, i2);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback
    public final b6n d(int i, int i2) {
        return new b6n(Operation.MOVE, i, i2, -1);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseDiffUpdateEventCallback
    public final b6n e(int i, int i2) {
        return new b6n(Operation.REMOVE, i, -1, i2);
    }
}
