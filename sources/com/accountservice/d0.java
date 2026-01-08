package com.accountservice;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.IBinder;
import com.accountservice.d0;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.edo;
import com.oplus.channel.client.utils.Constants;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.AcInnerCallbackWrapper;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.IAmsBinder;
import com.platform.usercenter.account.ams.ipc.RequestConstant;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.common.util.AcLogUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AcBinderProvider.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0007J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/platform/usercenter/common/util/AcBinderProvider;", "", "()V", "TAG", "", "callbacks", "Ljava/util/ArrayList;", "Lcom/platform/usercenter/account/ams/apis/AcInnerCallbackWrapper;", "Lkotlin/collections/ArrayList;", "death", "Landroid/os/IBinder$DeathRecipient;", "innerBinder", "Lcom/platform/usercenter/account/ams/ipc/IAmsBinder;", "isProviderExist", "", "Ljava/lang/Boolean;", "remotePkg", "get", "context", "Landroid/content/Context;", "traceId", "getDeathRecipient", "getProviderClient", "Landroid/content/ContentProviderClient;", "getRemotePackage", "register", "", Constants.METHOD_CALLBACK, "requireBinder", "reset", "unregister", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAcBinderProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AcBinderProvider.kt\ncom/platform/usercenter/common/util/AcBinderProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,203:1\n1855#2,2:204\n*S KotlinDebug\n*F\n+ 1 AcBinderProvider.kt\ncom/platform/usercenter/common/util/AcBinderProvider\n*L\n53#1:204,2\n*E\n"})
/* loaded from: classes.dex */
public final class d0 {
    public static IAmsBinder b;
    public static Boolean d;
    public static String e;
    public static IBinder.DeathRecipient f;

    /* renamed from: a  reason: collision with root package name */
    public static final d0 f424a = new d0();
    public static final ArrayList<AcInnerCallbackWrapper> c = new ArrayList<>();

    public static final void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "$context");
        StringBuilder sb = new StringBuilder("Binder is dead! callback size: ");
        ArrayList<AcInnerCallbackWrapper> arrayList = c;
        sb.append(arrayList.size());
        AcLogUtil.e("BinderProvider", sb.toString());
        b = null;
        d = null;
        e = null;
        long currentTimeMillis = System.currentTimeMillis();
        for (AcInnerCallbackWrapper acInnerCallbackWrapper : arrayList) {
            AcChainManager.addChainNode$default(acInnerCallbackWrapper.getTraceId(), context, new LinkedHashMap(), currentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_BINDER_DEPTH, null, null, null, null, 512, null);
            AcCallback<Object> callback = acInnerCallbackWrapper.getCallback();
            ResponseEnum responseEnum = ResponseEnum.REMOTE_SERVICE_DEAD;
            callback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
        }
        c.clear();
    }

    public final IBinder.DeathRecipient a(Context context) {
        if (f == null) {
            f = new IBinder.DeathRecipient(context) { // from class: com.oplus.aiunit.vision.cdo

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Context f2752a;

                {
                    this.f2752a = r1;
                }

                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    d0.b(this.f2752a);
                }
            };
        }
        IBinder.DeathRecipient deathRecipient = f;
        Intrinsics.checkNotNull(deathRecipient, "null cannot be cast to non-null type android.os.IBinder.DeathRecipient");
        return deathRecipient;
    }

    public final boolean c(Context context) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = d;
        if (bool != null) {
            return bool.booleanValue();
        }
        long currentTimeMillis = System.currentTimeMillis();
        ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider(RequestConstant.BINDER_PROVIDER_AUTHORITY, PackageManager.ComponentInfoFlags.of(0));
        if (resolveContentProvider != null) {
            str = resolveContentProvider.packageName;
        } else {
            str = null;
        }
        e = str;
        if (resolveContentProvider != null) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder a2 = ddo.a("isProviderExist ", z, ", cost: ");
        edo.a(currentTimeMillis, a2, ", pkg: ");
        a2.append(e);
        AcLogUtil.i("BinderProvider", a2.toString());
        d = Boolean.valueOf(z);
        return z;
    }

    public final void a(AcInnerCallbackWrapper acInnerCallbackWrapper) {
        Intrinsics.checkNotNullParameter(acInnerCallbackWrapper, Constants.METHOD_CALLBACK);
        AcLogUtil.i("BinderProvider", "unregister callback : " + acInnerCallbackWrapper);
        c.remove(acInnerCallbackWrapper);
    }

    public final void a() {
        b = null;
        d = null;
        e = null;
    }
}
