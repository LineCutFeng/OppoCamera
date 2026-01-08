package com.oplus.gallery.framework.abilities.hardware.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nf2;
import com.oplus.aiunit.vision.qi8;
import com.oplus.gallery.framework.abilities.hardware.audio.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: HardwareAudioVolumeImpl.kt */
/* loaded from: classes9.dex */
public final class c extends Lambda implements Function0<Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ b.a $listener;
    final /* synthetic */ b this$0;

    /* compiled from: HardwareAudioVolumeImpl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ b.a $listener;
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(b bVar, b.a aVar, Context context) {
            super(0);
            this.this$0 = bVar;
            this.$listener = aVar;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            b bVar = this.this$0;
            b.a aVar = this.$listener;
            Context context = this.$context;
            synchronized (bVar) {
                bVar.i.remove(aVar);
                int size = bVar.i.size();
                if (size > 0) {
                    kg8.e("HardwareAudioVolumeImpl", "unregisterReceiverIfNecessary listenerSize=" + size + " no need to unregister", null);
                    return;
                }
                BroadcastReceiver broadcastReceiver = bVar.h;
                if (broadcastReceiver != null) {
                    nf2 nf2 = nf2.f7573a;
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    nf2.getClass();
                    nf2.i(applicationContext, broadcastReceiver);
                }
                bVar.h = null;
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, b.a aVar, Context context) {
        super(0);
        this.this$0 = bVar;
        this.$listener = aVar;
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        qi8.b("HardwareAudioVolumeImpl - unregisterReceiver", new a(this.this$0, this.$listener, this.$context));
    }
}
