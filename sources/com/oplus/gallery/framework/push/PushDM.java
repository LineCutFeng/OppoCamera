package com.oplus.gallery.framework.push;

import android.content.Context;
import android.os.ConditionVariable;
import androidx.core.app.NotificationCompat;
import com.heytap.msp.push.HeytapPushManager;
import com.oplus.aiunit.vision.e9i;
import com.oplus.aiunit.vision.g9i;
import com.oplus.aiunit.vision.h9i;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.business_lib.api.IPushDM;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: PushDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/framework/push/PushDM;", "Lcom/oplus/gallery/business_lib/api/IPushDM;", "<init>", "()V", "pushability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PushDM implements IPushDM {
    @Override // com.oplus.gallery.business_lib.api.IPushDM
    public final String a() {
        String g;
        synchronized (g9i.f4482a) {
            Context context = zt4.f13129a;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            g = r8j.g(context, "pref_component", "register_id", null);
            if (g == null) {
                Context context3 = zt4.f13129a;
                if (context3 != null) {
                    context2 = context3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                g9i.a(context2);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                String str = e9i.f3591a;
                String str2 = e9i.b;
                ConditionVariable conditionVariable = new ConditionVariable();
                HeytapPushManager.register(context2, str, str2, new h9i(context2, objectRef, conditionVariable));
                conditionVariable.block(SDKConfig.CWR_TIME);
                g = (String) objectRef.element;
            }
        }
        return g;
    }

    @Override // com.oplus.gallery.business_lib.api.IPushDM
    public final void b(Context context, IPushDM.PushEvent pushEvent, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pushEvent, NotificationCompat.CATEGORY_EVENT);
        g9i.f4482a.getClass();
        g9i.c(context, pushEvent, str);
    }

    @Override // com.oplus.gallery.business_lib.api.IPushDM
    public final void c(IPushDM.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "processor");
        g9i.f4482a.getClass();
        Intrinsics.checkNotNullParameter(aVar, "processor");
        g9i.b.add(aVar);
    }

    @Override // com.oplus.gallery.business_lib.api.IPushDM
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        g9i.f4482a.getClass();
        g9i.a(context);
    }
}
