package com.oplus.gallery.addon.oshare;

import android.os.IBinder;
import com.oplus.aiunit.vision.q8j;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OShareServiceUtil.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/IBinder$DeathRecipient;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OShareServiceUtil$deathRecipient$2 extends Lambda implements Function0<IBinder.DeathRecipient> {
    final /* synthetic */ OShareServiceUtil this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OShareServiceUtil$deathRecipient$2(OShareServiceUtil oShareServiceUtil) {
        super(0);
        this.this$0 = oShareServiceUtil;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(OShareServiceUtil oShareServiceUtil) {
        Intrinsics.checkNotNullParameter(oShareServiceUtil, "this$0");
        q8j.f("OShareServiceUtil", "clientDeathRecipient binderDied", null);
        oShareServiceUtil.release();
    }

    @Override // kotlin.jvm.functions.Function0
    public final IBinder.DeathRecipient invoke() {
        return new IBinder.DeathRecipient() { // from class: com.oplus.gallery.addon.oshare.a
            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                OShareServiceUtil$deathRecipient$2.invoke$lambda$0(OShareServiceUtil.this);
            }
        };
    }
}
