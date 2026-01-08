package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.cardwidget.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class zbo implements xbo<nco> {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f12927a = new ArrayList();

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.yd1] */
    @Override // com.oplus.aiunit.vision.xbo
    public final void a(nco nco) {
        nco nco2 = nco;
        Intrinsics.checkNotNullParameter(nco2, NotificationCompat.CATEGORY_EVENT);
        Logger.INSTANCE.debug("Update.CardUpdateProcessor", nco2.f7545a, "handleEvent event begin...");
        Iterator it = this.f12927a.iterator();
        while (it.hasNext()) {
            ((zco) it.next()).a(nco2.b);
        }
    }
}
