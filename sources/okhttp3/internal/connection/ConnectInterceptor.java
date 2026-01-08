package okhttp3.internal.connection;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.qm4;
import com.oplus.aiunit.vision.uw2;
import com.oplus.aiunit.vision.vw4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;

/* compiled from: ConnectInterceptor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/connection/ConnectInterceptor;", "Lokhttp3/Interceptor;", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "okhttp4_extension_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class ConnectInterceptor implements Interceptor {
    public static final ConnectInterceptor INSTANCE = new ConnectInterceptor();

    private ConnectInterceptor() {
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        qm4 qm4;
        qm4 qm42;
        List<String> list;
        Intrinsics.checkNotNullParameter(chain, "chain");
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Exchange initExchange$okhttp4_extension_release = realInterceptorChain.getCall$okhttp4_extension_release().initExchange$okhttp4_extension_release(realInterceptorChain);
        Call call = realInterceptorChain.call();
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        Intrinsics.checkNotNullParameter("HTTP", "protocol");
        uw2 c = vw4.c(call);
        if (!(c == null || (qm42 = c.c) == null || (list = qm42.j) == null)) {
            list.add("HTTP");
        }
        uw2 c2 = vw4.c(call);
        if (!(c2 == null || (qm4 = c2.c) == null)) {
            Intrinsics.checkNotNullParameter("HTTP", "<set-?>");
            qm4.i = "HTTP";
        }
        return RealInterceptorChain.copy$okhttp4_extension_release$default(realInterceptorChain, 0, initExchange$okhttp4_extension_release, null, 0, 0, 0, 61, null).proceed(realInterceptorChain.getRequest$okhttp4_extension_release());
    }
}
