package com.oplus.cardwidgethelper;

import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.b73;
import com.oplus.cardwidget.serviceLayer.AppCardWidgetProvider;
import com.oplus.channel.client.ClientChannel;
import com.oplus.channel.client.ClientProxy;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/oplus/cardwidgethelper/CardWidgetHelper;", "", "()V", "refreshCommands", "", "clazz", "Ljava/lang/Class;", "Lcom/oplus/cardwidget/serviceLayer/AppCardWidgetProvider;", "delayTime", "", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class CardWidgetHelper {
    public static final CardWidgetHelper INSTANCE = new CardWidgetHelper();

    private CardWidgetHelper() {
    }

    public static /* synthetic */ void refreshCommands$default(CardWidgetHelper cardWidgetHelper, Class cls, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 5000;
        }
        cardWidgetHelper.refreshCommands(cls, j);
    }

    /* renamed from: refreshCommands$lambda-1 */
    public static final void m68refreshCommands$lambda1(Class cls) {
        Object obj;
        Intrinsics.checkNotNullParameter(cls, "$clazz");
        Iterator<T> it = ClientChannel.INSTANCE.getClientList().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((ClientProxy) obj).getClientName(), cls.getCanonicalName())) {
                break;
            }
        }
        ClientProxy clientProxy = (ClientProxy) obj;
        if (clientProxy != null) {
            clientProxy.pullAndRunCommand();
        }
    }

    public final void refreshCommands(Class<? extends AppCardWidgetProvider> cls, long j) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        b73 b73 = new b73(cls, 0);
        if (j > 0) {
            new Handler(Looper.getMainLooper()).postDelayed(b73, j);
        } else {
            b73.run();
        }
    }
}
