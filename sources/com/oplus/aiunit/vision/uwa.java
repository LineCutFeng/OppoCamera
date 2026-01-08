package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.gallery.photoeditor.constant.AiUnitErrorCode;
import com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageQualityEnhanceVM.kt */
@SourceDebugExtension({"SMAP\nImageQualityEnhanceVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageQualityEnhanceVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/ImageQualityEnhanceVM$handleResult$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1060:1\n1#2:1061\n*E\n"})
/* loaded from: classes10.dex */
public final class uwa extends Lambda implements Function0<Unit> {
    final /* synthetic */ iva $result;
    final /* synthetic */ fwa this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uwa(iva iva, fwa fwa) {
        super(0);
        this.$result = iva;
        this.this$0 = fwa;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ImageQualityEnhanceStatus imageQualityEnhanceStatus;
        iva iva = this.$result;
        if (iva == null) {
            fwa fwa = this.this$0;
            qlc qlc = fwa.y;
            if (qlc != null) {
                dwa.a(qlc, fwa.v, null);
            }
            this.this$0.r(ImageQualityEnhanceStatus.UNKNOWN_ERROR);
            return;
        }
        fwa fwa2 = this.this$0;
        int i = iva.b;
        int i2 = iva.c;
        if (i == 0 && i2 == 0) {
            fwa2.r(ImageQualityEnhanceStatus.ENHANCE_SUCCESS);
            return;
        }
        fwa2.getClass();
        int i3 = -1;
        int intValue = (bi8.f2380a ? ((Number) ci8.C0.getValue()).intValue() : -1) > 0 ? bi8.f2380a ? ((Number) ci8.C0.getValue()).intValue() : -1 : i;
        if ((bi8.f2380a ? ((Number) ci8.D0.getValue()).intValue() : -1) <= 0) {
            i3 = i2;
        } else if (bi8.f2380a) {
            i3 = ((Number) ci8.D0.getValue()).intValue();
        }
        if (intValue == ErrorCode.kErrorTimeOut.value()) {
            imageQualityEnhanceStatus = ImageQualityEnhanceStatus.TIMEOUT;
        } else if (intValue == ErrorCode.KErrorNetworkUnavailable.value()) {
            imageQualityEnhanceStatus = ImageQualityEnhanceStatus.NETWORK_ERROR;
        } else if (intValue == ErrorCode.kErrorNoInternet.value()) {
            imageQualityEnhanceStatus = ImageQualityEnhanceStatus.NETWORK_DISCONNECTION;
        } else if (intValue == ErrorCode.kErrorCancelledByUser.value()) {
            imageQualityEnhanceStatus = ImageQualityEnhanceStatus.ENHANCE_CANCEL_END;
        } else if (intValue != ErrorCode.kErrorProcessFail.value()) {
            imageQualityEnhanceStatus = ImageQualityEnhanceStatus.UNKNOWN_ERROR;
        } else if (i3 == AiUnitErrorCode.ERROR_REACH_DAY_LIMIT.getCode()) {
            imageQualityEnhanceStatus = ImageQualityEnhanceStatus.REACH_DAY_LIMIT;
        } else if (i3 == AiUnitErrorCode.CONTENT_DOUBTFUL.getCode()) {
            imageQualityEnhanceStatus = ImageQualityEnhanceStatus.CONTENT_DOUBTFUL;
        } else if (i3 == AiUnitErrorCode.CONTENT_REFUSE.getCode()) {
            imageQualityEnhanceStatus = ImageQualityEnhanceStatus.CONTENT_REFUSE;
        } else {
            imageQualityEnhanceStatus = ImageQualityEnhanceStatus.ENHANCE_FAIL;
        }
        StringBuilder a2 = bl2.a("dealErrorState. code: ", i, ", specificCode: ", i2, ", -> ");
        a2.append(imageQualityEnhanceStatus);
        kg8.e("ImageQualityEnhanceVM", a2.toString(), null);
        fwa2.r(imageQualityEnhanceStatus);
        qlc qlc2 = fwa2.y;
        if (qlc2 != null) {
            dwa.a(qlc2, fwa2.v, iva);
        }
    }
}
