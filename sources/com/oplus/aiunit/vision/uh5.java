package com.oplus.aiunit.vision;

import android.content.Intent;
import androidx.annotation.VisibleForTesting;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* compiled from: DeviceListActivityResultAction.kt */
/* loaded from: classes9.dex */
public final class uh5 implements r5a {

    /* compiled from: DeviceListActivityResultAction.kt */
    @VisibleForTesting(otherwise = 3)
    /* loaded from: classes9.dex */
    public static final class a {
        public static final /* synthetic */ KProperty<Object>[] c = {it1.a(a.class, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE, "getResultCode()I", 0)};

        /* renamed from: a  reason: collision with root package name */
        public final ReadWriteProperty f10811a = Delegates.INSTANCE.notNull();
        public Intent b;

        public final String toString() {
            StringBuilder sb = new StringBuilder("DeviceListActivityResultAction(");
            sb.append(super.toString());
            sb.append(", requestId=0, resultCode=");
            x63.a((Number) this.f10811a.getValue(this, c[0]), sb, ", data=");
            sb.append(this.b);
            sb.append(')');
            return sb.toString();
        }
    }

    public uh5(a aVar) {
        ((Number) aVar.f10811a.getValue(aVar, a.c[0])).intValue();
        Intent intent = aVar.b;
    }
}
