package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.api.CloudSyncChannelType;
import com.oplus.gallery.business_lib.api.ICloudSyncDM;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudSyncSupplier.kt */
/* loaded from: classes9.dex */
public final class fu3 {

    /* renamed from: a  reason: collision with root package name */
    public final CloudSyncChannelType f4283a;
    public final String b;
    public final Lazy c = LazyKt.lazy(new b(this));

    /* compiled from: CloudSyncSupplier.kt */
    /* loaded from: classes9.dex */
    public static final class a implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            Intrinsics.checkNotNullParameter(method, "method");
            kg8.K("CloudSyncSupplier.DefaultIH", "invoke: call method <" + method + "> in DefaultIH. It does not work!!!", null);
            Class<?> returnType = method.getReturnType();
            if (!Integer.TYPE.isAssignableFrom(returnType)) {
                if (Float.TYPE.isAssignableFrom(returnType)) {
                    return Float.valueOf(0.0f);
                }
                if (!Byte.TYPE.isAssignableFrom(returnType)) {
                    if (Double.TYPE.isAssignableFrom(returnType)) {
                        return Float.valueOf(0.0f);
                    }
                    if (Long.TYPE.isAssignableFrom(returnType)) {
                        return 0L;
                    }
                    if (Boolean.TYPE.isAssignableFrom(returnType)) {
                        return Boolean.FALSE;
                    }
                    if (String.class.isAssignableFrom(returnType)) {
                        return "";
                    }
                    return null;
                }
            }
            return 0;
        }
    }

    /* compiled from: CloudSyncSupplier.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<ICloudSyncDM> {
        final /* synthetic */ fu3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(fu3 fu3) {
            super(0);
            this.this$0 = fu3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ICloudSyncDM invoke() {
            Object obj;
            ICloudSyncDM iCloudSyncDM;
            fu3 fu3 = this.this$0;
            fu3.getClass();
            qi8.d("CloudSyncSupplier.createInstanceFromType");
            CloudSyncChannelType cloudSyncChannelType = CloudSyncChannelType.NONE_CHANNEL;
            CloudSyncChannelType cloudSyncChannelType2 = fu3.f4283a;
            if (cloudSyncChannelType2 == cloudSyncChannelType) {
                iCloudSyncDM = fu3.a();
            } else {
                try {
                    Result.Companion companion = Result.Companion;
                    Object newInstance = Class.forName(cloudSyncChannelType2.getClassPath()).newInstance();
                    Intrinsics.checkNotNull(newInstance, "null cannot be cast to non-null type com.oplus.gallery.business_lib.api.ICloudSyncDM");
                    obj = Result.m99constructorimpl((ICloudSyncDM) newInstance);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r1 = Result.m102exceptionOrNullimpl(obj);
                if (r1 != null) {
                    kg8.u("CloudSyncSupplier", null, new gu3(fu3, r1), 2);
                }
                if (Result.m105isFailureimpl(obj)) {
                    obj = null;
                }
                iCloudSyncDM = (ICloudSyncDM) obj;
                if (iCloudSyncDM == null) {
                    iCloudSyncDM = fu3.a();
                }
            }
            qi8.g();
            return iCloudSyncDM;
        }
    }

    public fu3(CloudSyncChannelType cloudSyncChannelType) {
        Intrinsics.checkNotNullParameter(cloudSyncChannelType, "channelType");
        this.f4283a = cloudSyncChannelType;
        this.b = "CloudSyncSupplier$" + cloudSyncChannelType;
    }

    public static ICloudSyncDM a() {
        Object newProxyInstance = Proxy.newProxyInstance(ICloudSyncDM.class.getClassLoader(), new Class[]{ICloudSyncDM.class}, new a());
        Intrinsics.checkNotNull(newProxyInstance, "null cannot be cast to non-null type com.oplus.gallery.business_lib.api.ICloudSyncDM");
        return (ICloudSyncDM) newProxyInstance;
    }
}
