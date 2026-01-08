package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CompletableDeferred;

/* compiled from: AiLightingVM.kt */
/* loaded from: classes10.dex */
public final class f80 extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ CompletableDeferred<Unit> $onModeChangedDeferred;
    final /* synthetic */ d80 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f80(d80 d80, CompletableDeferred<Unit> completableDeferred) {
        super(1);
        this.this$0 = d80;
        this.$onModeChangedDeferred = completableDeferred;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        HashMap<String, Object> hashMap = this.this$0.l;
        LightType lightType = (LightType) CollectionsKt.getOrNull(LightType.getEntries(), i);
        if (lightType == null) {
            lightType = LightType.BASIC;
        }
        hashMap.put("ResultProcessingLightType", lightType);
        this.$onModeChangedDeferred.complete(Unit.INSTANCE);
    }
}
