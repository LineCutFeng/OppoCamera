package com.heytap.nearx.cloudconfig.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.api.IConfigStateListenerKt;
import com.heytap.nearx.cloudconfig.datasource.DirConfig;
import com.heytap.nearx.cloudconfig.device.DeviceInfo;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.j0c;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetStateChangeReceiver.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0002J\u001a\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/heytap/nearx/cloudconfig/receiver/NetStateChangeReceiver;", "Landroid/content/BroadcastReceiver;", "cloudConfigCtrl", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "dirConfig", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;)V", "checkRunnable", "Ljava/lang/Runnable;", "currNetworkType", "", "ignoreFirst", "", "checkNetWorkChangeState", "", "networkType", "onReceive", "context", "Landroid/content/Context;", Constants.MessagerConstants.INTENT_KEY, "Landroid/content/Intent;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class NetStateChangeReceiver extends BroadcastReceiver {
    private final CloudConfigCtrl cloudConfigCtrl;
    private final DirConfig dirConfig;
    private boolean ignoreFirst;
    private String currNetworkType = IConfigStateListenerKt.getNETWORK_UNKNOWN();
    private final Runnable checkRunnable = new Runnable(this) { // from class: com.heytap.nearx.cloudconfig.receiver.NetStateChangeReceiver$checkRunnable$1
        final /* synthetic */ NetStateChangeReceiver this$0;

        {
            this.this$0 = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DeviceInfo.Companion companion = DeviceInfo.Companion;
            Context context = this.this$0.cloudConfigCtrl.getContext();
            if (context == null) {
                Intrinsics.throwNpe();
            }
            String networkType = companion.getNetworkType(context);
            if (Intrinsics.areEqual(this.this$0.currNetworkType, networkType)) {
                j0c.b(this.this$0.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "延时过后判断当前网络状态", null, 12);
                this.this$0.checkNetWorkChangeState(networkType);
            }
        }
    };

    public NetStateChangeReceiver(CloudConfigCtrl cloudConfigCtrl, DirConfig dirConfig) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        Intrinsics.checkParameterIsNotNull(dirConfig, "dirConfig");
        this.cloudConfigCtrl = cloudConfigCtrl;
        this.dirConfig = dirConfig;
    }

    /* access modifiers changed from: private */
    public final void checkNetWorkChangeState(String str) {
        if (this.dirConfig.productVersion$com_heytap_nearx_cloudconfig() == 0) {
            j0c.b(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "本地没有配置,现在开始拉取... ...", null, 12);
            this.cloudConfigCtrl.checkUpdate$com_heytap_nearx_cloudconfig(true);
            return;
        }
        int netWorkChangeState = this.dirConfig.getNetWorkChangeState();
        if (netWorkChangeState != 0) {
            if (netWorkChangeState != 1) {
                j0c logger = this.cloudConfigCtrl.getLogger();
                j0c.b(logger, "NetStateChangeReceiver", "当前网络更新类型：" + this.dirConfig.getNetWorkChangeState(), null, 12);
            } else if (Intrinsics.areEqual(str, EventRuleEntity.ACCEPT_NET_WIFI)) {
                j0c.b(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", if3.a("配置项设置仅WIFI状态下载.....切换[", str, "]...开始更新"), null, 12);
                this.cloudConfigCtrl.checkUpdate$com_heytap_nearx_cloudconfig(true);
            }
        } else if (!Intrinsics.areEqual(str, "UNKNOWN")) {
            j0c.b(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", if3.a("配置项设置全网络状态下载.....切换[", str, "]...开始更新"), null, 12);
            this.cloudConfigCtrl.checkUpdate$com_heytap_nearx_cloudconfig(true);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkParameterIsNotNull(intent, Constants.MessagerConstants.INTENT_KEY);
        if (!this.ignoreFirst) {
            this.ignoreFirst = true;
        } else if (Intrinsics.areEqual("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
            j0c.b(this.cloudConfigCtrl.getLogger(), "NetStateChangeReceiver", "监听到网络变化", null, 12);
            DeviceInfo.Companion companion = DeviceInfo.Companion;
            if (context == null) {
                Intrinsics.throwNpe();
            }
            String networkType = companion.getNetworkType(context);
            this.cloudConfigCtrl.configStateListener().onNetStateChanged(networkType);
            if (!Intrinsics.areEqual(this.currNetworkType, networkType)) {
                this.currNetworkType = networkType;
                if (this.dirConfig.productVersion$com_heytap_nearx_cloudconfig() == 0) {
                    Handler handler = new Handler();
                    handler.removeCallbacks(this.checkRunnable);
                    handler.postDelayed(this.checkRunnable, 1);
                } else if (this.cloudConfigCtrl.getNetworkChangeUpdateSwitch()) {
                    Handler handler2 = new Handler();
                    handler2.removeCallbacks(this.checkRunnable);
                    handler2.postDelayed(this.checkRunnable, SDKConfig.CWR_TIME);
                }
            }
        }
    }
}
