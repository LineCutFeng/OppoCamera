package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIBestTakeSessionProxy.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeSessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeSessionProxy$addObservableEffect$2$effect$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,166:1\n215#2,2:167\n*S KotlinDebug\n*F\n+ 1 AIBestTakeSessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeSessionProxy$addObservableEffect$2$effect$1\n*L\n95#1:167,2\n*E\n"})
/* loaded from: classes10.dex */
public final class g6 extends Lambda implements Function1<e4a, Unit> {
    final /* synthetic */ ArrayMap<String, Object> $params;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g6(ArrayMap<String, Object> arrayMap) {
        super(1);
        this.$params = arrayMap;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(e4a e4a) {
        invoke(e4a);
        return Unit.INSTANCE;
    }

    public final void invoke(e4a e4a) {
        Intrinsics.checkNotNullParameter(e4a, "$this$addEffect");
        for (Map.Entry<String, Object> entry : this.$params.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNull(key);
            e4a.a(value, key);
        }
    }
}
