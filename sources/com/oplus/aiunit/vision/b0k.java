package com.oplus.aiunit.vision;

import androidx.collection.ArrayMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SessionProxy.kt */
@SourceDebugExtension({"SMAP\nSessionProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addDisposableEffect$1$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1211:1\n215#2,2:1212\n*S KotlinDebug\n*F\n+ 1 SessionProxy.kt\ncom/oplus/gallery/photoeditor/editingvvm/SessionProxy$addDisposableEffect$1$1\n*L\n344#1:1212,2\n*E\n"})
/* loaded from: classes10.dex */
public final class b0k extends Lambda implements Function1<e4a, Unit> {
    final /* synthetic */ ArrayMap<String, Object> $params;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b0k(ArrayMap<String, Object> arrayMap) {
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
