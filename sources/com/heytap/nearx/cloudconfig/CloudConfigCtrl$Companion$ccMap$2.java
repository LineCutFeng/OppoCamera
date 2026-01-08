package com.heytap.nearx.cloudconfig;

import com.heytap.nearx.cloudconfig.device.BuildKey;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudConfigCtrl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/heytap/nearx/cloudconfig/device/BuildKey;", "Ljava/lang/ref/WeakReference;", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class CloudConfigCtrl$Companion$ccMap$2 extends Lambda implements Function0<ConcurrentHashMap<BuildKey, WeakReference<CloudConfigCtrl>>> {
    public static final CloudConfigCtrl$Companion$ccMap$2 INSTANCE = new CloudConfigCtrl$Companion$ccMap$2();

    public CloudConfigCtrl$Companion$ccMap$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ConcurrentHashMap<BuildKey, WeakReference<CloudConfigCtrl>> invoke() {
        return new ConcurrentHashMap<>();
    }
}
