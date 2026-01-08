package com.oplus.gallery.framework.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.g9i;
import com.oplus.aiunit.vision.p7b;
import com.oplus.gallery.business_lib.api.IPushDM;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PushNotificationDeleteReceiver.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/push/PushNotificationDeleteReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "pushability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PushNotificationDeleteReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context != null && intent != null && Intrinsics.areEqual("com.oplus.gallery.action.PUSH_NOTIFICATION_DELETE", intent.getAction())) {
            String g = p7b.g(intent, "message_id");
            g9i g9i = g9i.f4482a;
            IPushDM.PushEvent pushEvent = IPushDM.PushEvent.PUSH_DELETE;
            g9i.getClass();
            g9i.c(context, pushEvent, g);
            Intrinsics.checkNotNull(g);
            Intrinsics.checkNotNullParameter(g, "messageId");
            g9i.c.remove(g);
        }
    }
}
