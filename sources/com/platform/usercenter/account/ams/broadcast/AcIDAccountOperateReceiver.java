package com.platform.usercenter.account.ams.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.oplus.aiunit.vision.v92;
import com.oplus.backup.sdk.common.utils.Constants;
import com.platform.usercenter.account.ams.ILogoutCallback;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.platform.usercenter.tools.algorithm.XORUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcIDAccountOperateReceiver.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\f"}, d2 = {"Lcom/platform/usercenter/account/ams/broadcast/AcIDAccountOperateReceiver;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", "context", "Landroid/content/Intent;", Constants.MessagerConstants.INTENT_KEY, "", "onReceive", "logout", "<init>", "()V", "Companion", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class AcIDAccountOperateReceiver extends BroadcastReceiver {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public static ArrayList<ILogoutCallback> f16310a = new ArrayList<>();

    public static final void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        AcRequestHelper.a(context);
    }

    public final void a(Context context) {
        AcLogUtil.i("AcAccountOperateReceiver", "receive logout and verify clear data");
        AcThreadPoolUtils.Companion.runOnIoThread(new v92(context, 10));
        int size = f16310a.size();
        AcLogUtil.i("AcAccountOperateReceiver", "callback to biz. size: " + size);
        Iterator<ILogoutCallback> it = f16310a.iterator();
        while (it.hasNext()) {
            it.next().onLogout();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNull(intent);
        String action = intent.getAction();
        AcLogUtil.i("AcAccountOperateReceiver", "onReceive action = " + XORUtils.encrypt(action, 8) + ",RECEIVER PKG = " + context.getPackageName());
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if (Intrinsics.areEqual(AcConstants.getProviderUsercenterAccountLogoutXor8(), action) || Intrinsics.areEqual(AcConstants.ACTION_USERCENTER_ACCOUNT_LOGOUT, action)) {
            a(context);
        }
    }
}
