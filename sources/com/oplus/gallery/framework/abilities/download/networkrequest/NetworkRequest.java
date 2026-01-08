package com.oplus.gallery.framework.abilities.download.networkrequest;

import android.content.Context;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.bx2;
import com.oplus.aiunit.vision.dea;
import com.oplus.aiunit.vision.du2;
import com.oplus.aiunit.vision.lom;
import com.oplus.aiunit.vision.pyi;
import com.oplus.aiunit.vision.tu1;
import com.oplus.aiunit.vision.vvd;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NetworkRequest.kt */
/* loaded from: classes9.dex */
public abstract class NetworkRequest<Param, T> {
    private final dea allowRequestRule;
    private final du2 cacheConfig = new du2(0);
    private final Context context;
    private final lom trafficStrategy;
    private final TypeToken<pyi<T>> typeToken;

    /* compiled from: NetworkRequest.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/download/networkrequest/NetworkRequest$HttpMethod;", "", "(Ljava/lang/String;I)V", "GET", "POST", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class HttpMethod extends Enum<HttpMethod> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ HttpMethod[] $VALUES;
        public static final HttpMethod GET = new HttpMethod("GET", 0);
        public static final HttpMethod POST = new HttpMethod("POST", 1);

        private static final /* synthetic */ HttpMethod[] $values() {
            return new HttpMethod[]{GET, POST};
        }

        static {
            HttpMethod[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private HttpMethod(String str, int i) {
        }

        public static EnumEntries<HttpMethod> getEntries() {
            return $ENTRIES;
        }

        public static HttpMethod valueOf(String str) {
            return (HttpMethod) Enum.valueOf(HttpMethod.class, str);
        }

        public static HttpMethod[] values() {
            return (HttpMethod[]) $VALUES.clone();
        }
    }

    public NetworkRequest(Context context, dea dea) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.allowRequestRule = dea;
    }

    public final dea getAllowRequestRule() {
        return this.allowRequestRule;
    }

    public du2 getCacheConfig() {
        return this.cacheConfig;
    }

    public abstract bx2<T> getCallbackConvert();

    public final Context getContext() {
        return this.context;
    }

    public abstract Map<String, String> getHeader();

    public abstract String getLogTag();

    public abstract tu1<Param> getRequestParam();

    public abstract HttpMethod getRequestType();

    public abstract vvd<T> getResponseConvert();

    public lom getTrafficStrategy() {
        return this.trafficStrategy;
    }

    public TypeToken<pyi<T>> getTypeToken() {
        return this.typeToken;
    }

    public abstract String getUrl();

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("Request[hasTrafficStrategy=");
        if (getTrafficStrategy() != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" tag=");
        sb.append(getLogTag());
        sb.append(']');
        return sb.toString();
    }
}
