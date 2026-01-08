package com.oplus.deepthinker.sdk.app.awareness.capability;

import android.content.Intent;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IntentCapabilityEvent.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/awareness/capability/IntentCapabilityEvent;", "Lcom/oplus/deepthinker/sdk/app/awareness/capability/CapabilityEvent;", "Landroid/content/Intent;", NotificationCompat.CATEGORY_EVENT, "eventId", "", "(Landroid/content/Intent;I)V", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class IntentCapabilityEvent extends CapabilityEvent<Intent> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public IntentCapabilityEvent(Intent intent, int i) {
        super(Intent.class, intent, i);
        Intrinsics.checkNotNullParameter(intent, NotificationCompat.CATEGORY_EVENT);
    }
}
