package com.heytap.nearx.cloudconfig.proxy;

import androidx.exifinterface.media.ExifInterface;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import com.heytap.nearx.cloudconfig.bean.MethodParams;
import com.heytap.nearx.cloudconfig.util.UtilsKt;
import com.oplus.backup.sdk.common.utils.Constants;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ServiceMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\b&\u0018\u0000 \u000b*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0003J*\u0010\u0004\u001a\u0004\u0018\u00018\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\bH¡\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/heytap/nearx/cloudconfig/proxy/ServiceMethod;", ExifInterface.GPS_DIRECTION_TRUE, "", "()V", "invoke", "configId", "", Constants.MessagerConstants.ARGS_KEY, "", "invoke$com_heytap_nearx_cloudconfig", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", "Companion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public abstract class ServiceMethod<T> {
    public static final Companion Companion = new Companion(null);

    /* compiled from: ServiceMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0001\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/heytap/nearx/cloudconfig/proxy/ServiceMethod$Companion;", "", "()V", "parseAnnotations", "Lcom/heytap/nearx/cloudconfig/proxy/ServiceMethod;", ExifInterface.GPS_DIRECTION_TRUE, "cloudConfigCtrl", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "method", "Ljava/lang/reflect/Method;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public final <T> ServiceMethod<T> parseAnnotations(CloudConfigCtrl cloudConfigCtrl, Method method) {
            Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
            Intrinsics.checkParameterIsNotNull(method, "method");
            Type genericReturnType = method.getGenericReturnType();
            if (UtilsKt.hasUnresolvableType(genericReturnType)) {
                throw new IllegalArgumentException("Method " + method + " return type must not include a type variable or wildcard: " + genericReturnType);
            } else if (genericReturnType != Void.TYPE) {
                return ServiceMethodInvoker.Companion.parseAnnotations(cloudConfigCtrl, method, MethodParams.Companion.parseAnnotations(cloudConfigCtrl, method));
            } else {
                throw new IllegalArgumentException(method + " : Service methods cannot return void.");
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public abstract T invoke$com_heytap_nearx_cloudconfig(String str, Object[] objArr);
}
