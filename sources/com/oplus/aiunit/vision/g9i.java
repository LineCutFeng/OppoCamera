package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.heytap.msp.push.HeytapPushManager;
import com.heytap.msp.push.constant.EventConstant;
import com.heytap.msp.push.mode.DataMessage;
import com.oplus.gallery.business_lib.api.IPushDM;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PushManager.kt */
/* loaded from: classes9.dex */
public final class g9i {

    /* renamed from: a  reason: collision with root package name */
    public static final g9i f4482a = new g9i();
    public static final LinkedHashSet b = new LinkedHashSet();
    public static final LinkedHashMap c = new LinkedHashMap();
    public static final Map<IPushDM.PushEvent, String> d = MapsKt.mapOf(TuplesKt.to(IPushDM.PushEvent.PUSH_SHOW, EventConstant.EventId.EVENT_ID_PUSH_SHOW), TuplesKt.to(IPushDM.PushEvent.PUSH_CLICK, EventConstant.EventId.EVENT_ID_PUSH_CLICK), TuplesKt.to(IPushDM.PushEvent.PUSH_DELETE, EventConstant.EventId.EVENT_ID_PUSH_DELETE));
    public static boolean e;

    /* compiled from: PushManager.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Context $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            HeytapPushManager.init(this.$context, false);
        }
    }

    public static void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!e) {
            if (!vid.d()) {
                kg8.e("PushManager", "init: network not allowed, skip", null);
                return;
            }
            qi8.b("initPushManager", new a(context));
            e = true;
        }
    }

    public static void b(Context context, DataMessage dataMessage, IPushDM.b bVar) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataMessage, "dataMessage");
        Intrinsics.checkNotNullParameter(bVar, "pushMessage");
        kg8.e("PushManager", "processMessage: dataMessage = " + dataMessage, null);
        c.put(bVar.f13549a, dataMessage);
        Iterator it = b.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((IPushDM.a) obj).a(context, bVar)) {
                break;
            }
        }
        IPushDM.a aVar = (IPushDM.a) obj;
        if (aVar != null) {
            kg8.e("PushManager", "processMessage: processed by: " + aVar, null);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.K("PushManager", "processMessage: no processor match", null);
        }
    }

    public static void c(Context context, IPushDM.PushEvent pushEvent, String str) {
        DataMessage dataMessage;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushEvent, NotificationCompat.CATEGORY_EVENT);
        String str2 = d.get(pushEvent);
        if (str2 != null && (dataMessage = (DataMessage) c.get(str)) != null) {
            HeytapPushManager.statisticEvent(context, str2, dataMessage);
        }
    }
}
