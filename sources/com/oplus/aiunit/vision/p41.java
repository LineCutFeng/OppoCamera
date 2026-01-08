package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import com.coloros.gallery3d.app.globalbroadcast.SDCardReceiver;
import com.coloros.gallery3d.app.manager.AppModule;
import com.oplus.dmp.sdk.BusinessConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: AppModule.kt */
/* loaded from: classes5.dex */
public final class p41 extends Lambda implements Function0<Unit> {
    final /* synthetic */ AppModule this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p41(AppModule appModule) {
        super(0);
        this.this$0 = appModule;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Application application = this.this$0.f15340a;
        SDCardReceiver sDCardReceiver = new SDCardReceiver();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.MEDIA_EJECT");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
        intentFilter.addDataScheme(BusinessConstants.AI_RECALL_RESOURCE_FILE);
        BuildersKt.launch(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new Function2(application, sDCardReceiver, intentFilter) { // from class: com.oplus.aiunit.vision.l8j

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f6661a;
            public final /* synthetic */ SDCardReceiver b;
            public final /* synthetic */ IntentFilter c;

            {
                this.f6661a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                CoroutineScope coroutineScope = (CoroutineScope) obj;
                Continuation continuation = (Continuation) obj2;
                int i = SDCardReceiver.f1284a;
                nf2.f7573a.getClass();
                nf2.h(this.f6661a, this.b, this.c);
                kg8.e("SDCardReceiver", "register SDCardReceiver", null);
                return null;
            }
        });
    }
}
