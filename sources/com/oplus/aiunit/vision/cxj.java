package com.oplus.aiunit.vision;

import com.cv.imageapi.model.ImageInfo;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: SeniorPickedEngine.kt */
/* loaded from: classes9.dex */
public final class cxj extends Lambda implements Function0<String> {
    final /* synthetic */ long $consume;
    final /* synthetic */ HashMap<String, ImageInfo> $imgInfoMap;
    final /* synthetic */ Ref.ObjectRef<Map<String, Float>> $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cxj(HashMap<String, ImageInfo> hashMap, Ref.ObjectRef<Map<String, Float>> objectRef, long j) {
        super(0);
        this.$imgInfoMap = hashMap;
        this.$result = objectRef;
        this.$consume = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("contentFilter. inputSize=");
        sb.append(this.$imgInfoMap.size());
        sb.append(", outputSize=");
        q62.b(this.$result.element, sb, ", consume=");
        sb.append(this.$consume);
        return sb.toString();
    }
}
