package com.oplus.cardwidget.interfaceLayer;

import android.os.Bundle;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import com.google.protobuf.AbstractMessage;
import com.oplus.aiunit.vision.vp1;
import com.oplus.aiunit.vision.zao;
import com.oplus.cardwidget.domain.pack.BaseDataPack;
import com.oplus.cardwidget.proto.CardActionProto;
import com.oplus.cardwidget.proto.UIDataProto;
import com.oplus.cardwidget.util.CardDataTranslaterKt;
import com.oplus.cardwidget.util.Logger;
import com.oplus.channel.client.ClientProxy;
import com.oplus.channel.client.data.DataConverterUtilKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u001e\u0010\u0004\u001a\u00020\u0003\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0006*\u0002H\u0005H\b¢\u0006\u0002\u0010\u0007\u001a\u000e\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u0003H\u0000\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\tH\u0000\u001a\f\u0010\f\u001a\u00020\u0003*\u00020\tH\u0000\u001a\f\u0010\r\u001a\u00020\t*\u00020\u0003H\u0000\u001a\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0003H\u0000\u001a\f\u0010\u0010\u001a\u00020\u000b*\u00020\tH\u0000\u001a\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\u0000\u001a\f\u0010\u0014\u001a\u00020\u0015*\u00020\u000fH\u0000¨\u0006\u0016"}, d2 = {"genRequestActionIdentify", "Lcom/oplus/channel/client/ClientProxy$ActionIdentify;", "param", "", "changeToPBData", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/google/protobuf/AbstractMessage;", "(Lcom/google/protobuf/AbstractMessage;)[B", "checkIsEffectJsonData", "", "checkIsJsonString", "", "convertToByteArray", "convertToString", "getCardActionProto", "Lcom/oplus/cardwidget/proto/CardActionProto;", "isEffectLayoutName", "packUiData", "Lcom/oplus/cardwidget/proto/UIDataProto;", "Landroid/os/Bundle;", "toCardAction", "Lcom/oplus/cardwidget/dataLayer/entity/CardAction;", "com.oplus.card.widget.cardwidget"}, k = 2, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class DataConvertHelperKt {
    public static final /* synthetic */ <T extends AbstractMessage> byte[] changeToPBData(T t) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        byte[] byteArray = t.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "this.toByteArray()");
        return byteArray;
    }

    public static final String checkIsEffectJsonData(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        String str = new String(bArr, Charsets.UTF_8);
        if (checkIsJsonString(str)) {
            return str;
        }
        return null;
    }

    public static final boolean checkIsJsonString(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            new JSONObject(str);
            return true;
        } catch (Throwable th) {
            Throwable c = vp1.c(th);
            if (c == null) {
                return false;
            }
            Logger.INSTANCE.e("DataConvertHelper", Intrinsics.stringPlus("checkIsEffectJsonData has error e:", c.getMessage()));
            return false;
        }
    }

    public static final byte[] convertToByteArray(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        byte[] decode = Base64.decode(bytes, 0);
        Intrinsics.checkNotNullExpressionValue(decode, "decode(this.toByteArray(), Base64.DEFAULT)");
        return decode;
    }

    public static final String convertToString(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        byte[] encode = Base64.encode(bArr, 0);
        Intrinsics.checkNotNullExpressionValue(encode, "encode(this, Base64.DEFAULT)");
        return new String(encode, Charsets.UTF_8);
    }

    public static final ClientProxy.ActionIdentify genRequestActionIdentify(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "param");
        CardActionProto parseFrom = CardActionProto.parseFrom(bArr);
        String valueOf = String.valueOf(parseFrom.getCardType());
        String valueOf2 = String.valueOf(parseFrom.getCardId());
        String valueOf3 = String.valueOf(parseFrom.getHostId());
        Intrinsics.checkNotNullExpressionValue(parseFrom, "cardActionProto");
        return new ClientProxy.ActionIdentify(valueOf, valueOf2, valueOf3, DataConverterUtilKt.getLifeCircleAction(parseFrom));
    }

    public static final CardActionProto getCardActionProto(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        CardActionProto parseFrom = CardActionProto.parseFrom(bArr);
        Intrinsics.checkNotNullExpressionValue(parseFrom, "parseFrom(this)");
        return parseFrom;
    }

    public static final boolean isEffectLayoutName(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        return StringsKt__StringsJVMKt.endsWith$default(str, ".json", false, 2, null) & z;
    }

    public static final UIDataProto packUiData(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        UIDataProto.Builder newBuilder = UIDataProto.newBuilder();
        String string = bundle.getString("widget_code");
        if (string != null) {
            newBuilder.setCardId(CardDataTranslaterKt.getIdByWidgetCode(string));
        }
        String string2 = bundle.getString("data");
        if (string2 != null) {
            newBuilder.setData(string2);
        }
        String string3 = bundle.getString("name");
        if (string3 != null) {
            newBuilder.setName(string3);
        }
        newBuilder.setVersion(bundle.getLong("version"));
        newBuilder.setCompress(UIDataProto.DataCompress.forNumber(bundle.getInt(BaseDataPack.KEY_DATA_COMPRESS)));
        newBuilder.setForceChangeCardUI(bundle.getBoolean(BaseDataPack.KEY_FORCE_CHANGE_UI));
        String string4 = bundle.getString(BaseDataPack.KEY_LAYOUT_NAME);
        if (string4 != null) {
            newBuilder.setLayoutName(string4);
        }
        String string5 = bundle.getString(BaseDataPack.KEY_EXTRA_MSG);
        if (string5 != null) {
            newBuilder.setExtraMsg(string5);
        }
        UIDataProto build = newBuilder.build();
        Intrinsics.checkNotNullExpressionValue(build, "builder.build()");
        return build;
    }

    public static final zao toCardAction(CardActionProto cardActionProto) {
        Intrinsics.checkNotNullParameter(cardActionProto, "<this>");
        return new zao(CardDataTranslaterKt.getWidgetId(cardActionProto.getCardType(), cardActionProto.getCardId(), cardActionProto.getHostId()), cardActionProto.getAction(), cardActionProto.getParamMap());
    }
}
