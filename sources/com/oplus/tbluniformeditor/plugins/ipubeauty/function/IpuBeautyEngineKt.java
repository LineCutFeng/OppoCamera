package com.oplus.tbluniformeditor.plugins.ipubeauty.function;

import com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager;
import com.oplus.tbluniformeditor.plugins.ipubeauty.client.IpuBeautyClientKt;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.FaceBeautyBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IpuBeautyEngine.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u0003"}, d2 = {"toFaceBeautyBean", "Lcom/oplus/tbluniformeditor/plugins/ipubeauty/data/FaceBeautyBean;", "Lcom/oplus/ocs/camera/ipuapi/process/face/FaceBeautyItemsManager$FaceBeautyItem;", "libipubeautyplugin_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IpuBeautyEngineKt {
    /* access modifiers changed from: private */
    public static final FaceBeautyBean toFaceBeautyBean(FaceBeautyItemsManager.FaceBeautyItem faceBeautyItem) {
        String str;
        String str2 = faceBeautyItem.c;
        String str3 = faceBeautyItem.b;
        FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType faceBeautyType = faceBeautyItem.f15987a;
        if (faceBeautyType == null || (str = faceBeautyType.name()) == null) {
            str = "";
        }
        String hintIdKey = IpuBeautyClientKt.getHintIdKey(faceBeautyType);
        String str4 = faceBeautyItem.d;
        int[] iArr = faceBeautyItem.e;
        if (iArr == null) {
            iArr = FaceBeautyBean.Companion.getINVALID_ITEM_VALUES();
        }
        Intrinsics.checkNotNullExpressionValue(str2, "imageName");
        Intrinsics.checkNotNullExpressionValue(str3, "textName");
        Intrinsics.checkNotNullExpressionValue(str4, "defaultValueName");
        return new FaceBeautyBean(str, str2, str3, hintIdKey, str4, iArr, false, 64, null);
    }
}
