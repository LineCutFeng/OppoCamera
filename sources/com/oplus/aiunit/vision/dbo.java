package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.oplus.cardwidget.domain.state.ICardState;
import com.oplus.cardwidget.util.Logger;
import com.oplus.channel.client.data.Action;
import com.oplus.channel.client.utils.ClientDI;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class dbo implements xbo<ybo> {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f3187a = new ArrayList();

    public dbo() {
        new bbo();
        bbo.b(this);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.yd1] */
    @Override // com.oplus.aiunit.vision.xbo
    public final void a(ybo ybo) {
        Lazy<?> lazy;
        ArrayList<String> stringArrayList;
        ybo ybo2 = ybo;
        Intrinsics.checkNotNullParameter(ybo2, NotificationCompat.CATEGORY_EVENT);
        ClientDI clientDI = ClientDI.INSTANCE;
        if (clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class)) == null) {
            clientDI.onError("the class of [" + ((Object) Reflection.getOrCreateKotlinClass(Context.class).getSimpleName()) + "] are not injected");
            lazy = new rao();
        } else {
            Lazy<?> lazy2 = clientDI.getSingleInstanceMap().get(Reflection.getOrCreateKotlinClass(Context.class));
            if (lazy2 != null) {
                lazy = lazy2;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Lazy<T of com.oplus.channel.client.utils.ClientDI.injectSingle>");
            }
        }
        Context context = (Context) lazy.getValue();
        Logger logger = Logger.INSTANCE;
        String str = ybo2.f12489a;
        logger.debug("State.CardStateProcessor", str, "handlerStateEvent event: " + ybo2 + ", context: " + context);
        if (context != null) {
            String str2 = ybo2.b;
            int hashCode = str2.hashCode();
            ArrayList arrayList = this.f3187a;
            String str3 = ybo2.f12489a;
            switch (hashCode) {
                case -1651322596:
                    if (str2.equals("observe")) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ICardState iCardState = (ICardState) it.next();
                            Bundle bundle = ybo2.c;
                            if (!(bundle == null || (stringArrayList = bundle.getStringArrayList("observe_card_list")) == null)) {
                                iCardState.onCardsObserve(context, stringArrayList);
                            }
                        }
                        return;
                    }
                    return;
                case -1627988953:
                    if (str2.equals("render_fail")) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            ((ICardState) it2.next()).onRenderFail(context, str3);
                        }
                        return;
                    }
                    return;
                case -1352294148:
                    if (str2.equals(Action.LIFE_CIRCLE_VALUE_CREATE)) {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            ((ICardState) it3.next()).onCardCreate(context, str3);
                        }
                        return;
                    }
                    return;
                case -1219769254:
                    if (str2.equals("subscribed")) {
                        Iterator it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            ((ICardState) it4.next()).subscribed(context, str3);
                        }
                        return;
                    }
                    return;
                case -934426579:
                    if (str2.equals(Action.LIFE_CIRCLE_VALUE_RESUME)) {
                        Iterator it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            ((ICardState) it5.next()).onResume(context, str3);
                        }
                        return;
                    }
                    return;
                case 106440182:
                    if (str2.equals(Action.LIFE_CIRCLE_VALUE_PAUSE)) {
                        Iterator it6 = arrayList.iterator();
                        while (it6.hasNext()) {
                            ((ICardState) it6.next()).onPause(context, str3);
                        }
                        return;
                    }
                    return;
                case 901853107:
                    if (str2.equals("unsubscribed")) {
                        Iterator it7 = arrayList.iterator();
                        while (it7.hasNext()) {
                            ((ICardState) it7.next()).unSubscribed(context, str3);
                        }
                        return;
                    }
                    return;
                case 1557372922:
                    if (str2.equals(Action.LIFE_CIRCLE_VALUE_DESTROY)) {
                        Iterator it8 = arrayList.iterator();
                        while (it8.hasNext()) {
                            ((ICardState) it8.next()).onDestroy(context, str3);
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }
}
