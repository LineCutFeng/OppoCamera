package com.oplus.gallery.photoeditor.editingvvm.beauty.ipu;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaceBeautyBean.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"getViewId", "", "Lcom/oplus/gallery/photoeditor/editingvvm/beauty/ipu/FaceBeautyBean;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FaceBeautyBeanKt {
    public static final int getViewId(FaceBeautyBean faceBeautyBean) {
        Intrinsics.checkNotNullParameter(faceBeautyBean, "<this>");
        return faceBeautyBean.getType().hashCode();
    }
}
