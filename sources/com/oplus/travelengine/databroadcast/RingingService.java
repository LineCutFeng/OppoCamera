package com.oplus.travelengine.databroadcast;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.oplus.aiunit.vision.d0c;
import com.oplus.travelengine.databroadcast.IDataBroadcastService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RingingService.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/oplus/travelengine/databroadcast/RingingService;", "Landroid/app/Service;", "<init>", "()V", "DataBroadcastBinder", "sdk_standardRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class RingingService extends Service {

    /* renamed from: a  reason: collision with root package name */
    public DataBroadcastBinder f16209a;

    /* compiled from: RingingService.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\f"}, d2 = {"Lcom/oplus/travelengine/databroadcast/RingingService$DataBroadcastBinder;", "Lcom/oplus/travelengine/databroadcast/IDataBroadcastService$Stub;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "setContext", "sendBroadcast", "", "bundle", "Landroid/os/Bundle;", "sdk_standardRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class DataBroadcastBinder extends IDataBroadcastService.Stub {
        private Context context;

        public DataBroadcastBinder(Context context) {
            this.context = context;
        }

        /* access modifiers changed from: private */
        public static final void sendBroadcast$lambda$0(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "$ctx");
            DataBroadcastReceiver dataBroadcastReceiver = DataBroadcastReceiver.f16208a;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullParameter(bundle, "data");
            bundle.putInt("EXTRA_BROADCAST_TYPE", 100);
            Intent intent = new Intent();
            intent.setAction("com.oplus.travelengine.sdk.action.DATA_BROADCAST");
            intent.putExtras(bundle);
            dataBroadcastReceiver.onReceive(applicationContext, intent);
        }

        public final Context getContext() {
            return this.context;
        }

        @Override // com.oplus.travelengine.databroadcast.IDataBroadcastService
        public void sendBroadcast(Bundle bundle) {
            boolean z;
            Context context;
            if (bundle == null) {
                z = true;
            } else {
                z = false;
            }
            d0c.a("RingingService", "aidl sendBroadcast, data is null:" + z);
            if (bundle != null && (context = this.context) != null) {
                new Handler(Looper.getMainLooper()).post(new a(context, bundle));
            }
        }

        public final void setContext(Context context) {
            this.context = context;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        d0c.a("RingingService", "onBind");
        return this.f16209a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f16209a = new DataBroadcastBinder(getApplicationContext());
        d0c.a("RingingService", "onCreate");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f16209a = null;
        d0c.a("RingingService", "onDestroy");
    }
}
