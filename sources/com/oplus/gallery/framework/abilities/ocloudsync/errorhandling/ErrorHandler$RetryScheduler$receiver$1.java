package com.oplus.gallery.framework.abilities.ocloudsync.errorhandling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.framework.abilities.ocloudsync.errorhandling.ErrorHandler;
import com.oplus.gallery.framework.abilities.ocloudsync.sync.h;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ErrorHandler.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/framework/abilities/ocloudsync/errorhandling/ErrorHandler$RetryScheduler$receiver$1", "Landroid/content/BroadcastReceiver;", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ErrorHandler$RetryScheduler$receiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ErrorHandler.RetryScheduler f14186a;

    /* compiled from: ErrorHandler.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ErrorHandler.RetryScheduler this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ErrorHandler.RetryScheduler retryScheduler) {
            super(0);
            this.this$0 = retryScheduler;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onReceive: retryCount=" + this.this$0.f14185a;
        }
    }

    public ErrorHandler$RetryScheduler$receiver$1(ErrorHandler.RetryScheduler retryScheduler) {
        this.f14186a = retryScheduler;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        kg8.c("ErrorHandler", 3, new a(this.f14186a));
        this.f14186a.f14185a++;
        h.z.getClass();
        h.c.a().l(0);
    }
}
