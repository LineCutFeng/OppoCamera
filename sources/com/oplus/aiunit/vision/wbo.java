package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.cardwidget.util.Logger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class wbo extends oao {
    public final void a(ybo ybo) {
        Intrinsics.checkNotNullParameter(ybo, NotificationCompat.CATEGORY_EVENT);
        Logger logger = Logger.INSTANCE;
        logger.i("State.CardStateEventAggregate", "CardEvent process event=" + ybo + ",eventStore=null");
        System.currentTimeMillis();
        ybo.getClass();
        ((bbo) this.f7962a.getValue()).getClass();
        bbo.a(ybo);
    }
}
