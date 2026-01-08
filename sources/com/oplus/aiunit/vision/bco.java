package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.cardwidget.interfaceLayer.DataConvertHelperKt;
import com.oplus.cardwidget.proto.CardActionProto;
import com.oplus.cardwidget.proto.UIDataProto;
import com.oplus.cardwidget.util.Logger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class bco implements ido {
    @Override // com.oplus.aiunit.vision.ido
    public final zao a(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        CardActionProto cardActionProto = DataConvertHelperKt.getCardActionProto(bArr);
        zao cardAction = DataConvertHelperKt.toCardAction(cardActionProto);
        Logger logger = Logger.INSTANCE;
        logger.d("State.ProtoDataTranslator", "[Proto] onDecode data size: " + bArr.length + " action: " + cardAction);
        return DataConvertHelperKt.toCardAction(cardActionProto);
    }

    @Override // com.oplus.aiunit.vision.ido
    public final byte[] a(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        UIDataProto packUiData = DataConvertHelperKt.packUiData(bundle);
        String string = bundle.getString("widget_code");
        if (string != null) {
            Logger.INSTANCE.debug("Update.ProtoDataTranslator", string, Intrinsics.stringPlus("[Proto] onEncode data: ", packUiData));
        }
        byte[] byteArray = packUiData.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "this.toByteArray()");
        return byteArray;
    }
}
