package com.oplus.gallery.foundation.uikit.broadcast.bus;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.pf2;
import com.oplus.aiunit.vision.ske;
import com.oplus.aiunit.vision.xlg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ProxyReceiver.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/foundation/uikit/broadcast/bus/ProxyReceiver;", "Landroid/content/BroadcastReceiver;", "libuikit_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ProxyReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ske f14051a;
    public final Handler b;
    public final Function1<ske, Boolean> c;
    public volatile boolean d;
    public volatile Handler e;

    /* compiled from: ProxyReceiver.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ ProxyReceiver this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ProxyReceiver proxyReceiver, Context context, Intent intent) {
            super(0);
            this.this$0 = proxyReceiver;
            this.$context = context;
            this.$intent = intent;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BroadcastReceiver broadcastReceiver = this.this$0.f14051a.c;
            if (broadcastReceiver != null) {
                broadcastReceiver.onReceive(this.$context, this.$intent);
            }
        }
    }

    public ProxyReceiver(ske ske, nf2.a aVar, pf2 pf2) {
        Intrinsics.checkNotNullParameter(ske, "stubReceiver");
        Intrinsics.checkNotNullParameter(aVar, "coordinatorHandler");
        Intrinsics.checkNotNullParameter(pf2, "checkOriginalReceiverActiveAction");
        this.f14051a = ske;
        this.b = aVar;
        this.c = pf2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.b.post(new xlg(1, this, intent, context));
    }
}
