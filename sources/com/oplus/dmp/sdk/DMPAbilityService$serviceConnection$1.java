package com.oplus.dmp.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import com.oplus.dmp.sdk.IDMPService;
import com.oplus.dmp.sdk.common.log.Logger;
import kotlin.Metadata;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: DMPAbilityService.kt */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001c\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u000b"}, d2 = {"com/oplus/dmp/sdk/DMPAbilityService$serviceConnection$1", "Landroid/content/ServiceConnection;", "onBindingDied", "", "name", "Landroid/content/ComponentName;", "onNullBinding", "onServiceConnected", NotificationCompat.CATEGORY_SERVICE, "Landroid/os/IBinder;", "onServiceDisconnected", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DMPAbilityService$serviceConnection$1 implements ServiceConnection {
    final /* synthetic */ DMPAbilityService this$0;

    public DMPAbilityService$serviceConnection$1(DMPAbilityService dMPAbilityService) {
        this.this$0 = dMPAbilityService;
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        Logger.d("DMPAbilityService", "onBindingDied", new Object[0]);
        this.this$0.onServiceUnbound();
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName componentName) {
        Logger.d("DMPAbilityService", "onNullBinding", new Object[0]);
        this.this$0.onServiceUnbound();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Logger.d("DMPAbilityService", "onServiceConnected", new Object[0]);
        Object obj = this.this$0.lock;
        DMPAbilityService dMPAbilityService = this.this$0;
        synchronized (obj) {
            dMPAbilityService.remoteService = IDMPService.Stub.asInterface(iBinder);
            Job unused = BuildersKt__Builders_commonKt.launch$default(dMPAbilityService.serviceScope, null, null, new DMPAbilityService$serviceConnection$1$onServiceConnected$1$1(dMPAbilityService, null), 3, null);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Logger.d("DMPAbilityService", "onServiceDisconnected", new Object[0]);
        this.this$0.onServiceUnbound();
    }
}
