package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class pm7 extends AIConnector {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pm7(Context context) {
        super(context, new zk9(context), "EmbeddingClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final acb c(int i) {
        acb acb = new acb();
        Map map = (Map) runAction(new d25(this, i, acb));
        acb.c = map;
        if (map == null || map.isEmpty()) {
            acb acb2 = new acb();
            Float f = (Float) runAction(new ki2(this, acb2));
            acb2.c = f;
            if (f != null) {
                ErrorCode errorCode = acb2.f1864a;
                Intrinsics.checkNotNullParameter(errorCode, "<set-?>");
                acb.f1864a = errorCode;
                acb.b = acb2.b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("key_embedding_weight", Float.valueOf(1.0f));
                linkedHashMap.put("key_sparse_weight", Float.valueOf(0.0f));
                Object obj = acb2.c;
                Intrinsics.checkNotNull(obj);
                linkedHashMap.put("key_final_threshold", obj);
                acb.c = linkedHashMap;
            }
        }
        return acb;
    }
}
