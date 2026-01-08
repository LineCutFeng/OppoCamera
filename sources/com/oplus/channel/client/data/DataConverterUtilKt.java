package com.oplus.channel.client.data;

import com.oplus.cardwidget.proto.CardActionProto;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002¨\u0006\u0005"}, d2 = {"getLifeCircleAction", "", "Lcom/oplus/cardwidget/proto/CardActionProto;", "toAction", "Lcom/oplus/channel/client/data/Action;", "com.oplus.card.widget.cardwidget"}, k = 2, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class DataConverterUtilKt {
    public static final String getLifeCircleAction(CardActionProto cardActionProto) {
        String str;
        Intrinsics.checkNotNullParameter(cardActionProto, "<this>");
        Action action = toAction(cardActionProto);
        if (action.getAction() != 2 || (str = action.getExtraParams().get(Action.LIFE_CIRCLE_KEY)) == null) {
            return "";
        }
        return str;
    }

    public static final Action toAction(CardActionProto cardActionProto) {
        Intrinsics.checkNotNullParameter(cardActionProto, "<this>");
        int action = cardActionProto.getAction();
        Map<String, String> paramMap = cardActionProto.getParamMap();
        Intrinsics.checkNotNullExpressionValue(paramMap, "this.paramMap");
        return new Action(false, action, paramMap, 1, null);
    }
}
