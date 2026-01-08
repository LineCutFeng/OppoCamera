package com.oplus.tbluniformeditor.plugins.ipubeauty.client;

import com.oplus.aiunit.vision.mo7;
import com.oplus.ocs.camera.ipuapi.process.face.FaceBeautyItemsManager;
import com.oplus.ocs.camera.ipuapi.process.face.a;
import com.oplus.tbluniformeditor.plugins.ipubeauty.data.Const;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IpuBeautyClient.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\f\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002\u001a\u001e\u0010\u0006\u001a\u00020\u0000*\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0002\u001a\u000e\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u0003H\u0002\u001a\f\u0010\n\u001a\u00020\t*\u0004\u0018\u00010\b¨\u0006\u000b"}, d2 = {"", "", "isSuccess", "Lcom/oplus/aiunit/vision/mo7;", "type", "defaultCode", "getCode", "haveFace", "Lcom/oplus/ocs/camera/ipuapi/process/face/FaceBeautyItemsManager$FaceBeautyItem$FaceBeautyType;", "", "getHintIdKey", "libipubeautyplugin_release"}, k = 2, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class IpuBeautyClientKt {
    /* access modifiers changed from: private */
    public static final int getCode(mo7 mo7, int i, int i2) {
        if (mo7 == null) {
            if (i2 == 0) {
                return Const.CODE_IPU_BEAUTY_PROCESS_RETURN_NULL;
            }
            return i2;
        } else if (mo7.getResultCode() != 1) {
            return 0;
        } else {
            if (i == 0) {
                return Const.CODE_IPU_BEAUTY_FACE_DETECT_ERROR;
            }
            if (i == 1) {
                return Const.CODE_IPU_BEAUTY_PREPROCESS_ERROR;
            }
            if (i != 2) {
                return 801;
            }
            return Const.CODE_IPU_BEAUTY_ADD_EFFECT_ERROR;
        }
    }

    public static final String getHintIdKey(FaceBeautyItemsManager.FaceBeautyItem.FaceBeautyType faceBeautyType) {
        String str = "";
        if (faceBeautyType == null) {
            return str;
        }
        int i = a.C1055a.f15988a[faceBeautyType.ordinal()];
        if (i == 1) {
            str = "hint_facebeauty_native_toast";
        } else if (i == 2) {
            str = "hint_facebeauty_classical_toast";
        }
        Intrinsics.checkNotNullExpressionValue(str, "getFaceBeautyHintId(this)");
        return str;
    }

    /* access modifiers changed from: private */
    public static final boolean haveFace(mo7 mo7) {
        boolean z;
        if (mo7 == null || mo7.getResultCode() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z || mo7.f7260a <= 0) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final boolean isSuccess(int i) {
        if (i == 0) {
            return true;
        }
        return false;
    }
}
