package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.aiask.AIAskManager;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoMenuHeifToJpegActionRule.kt */
/* loaded from: classes8.dex */
public final class abg extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ dbg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public abg(dbg dbg, Function0<Unit> function0) {
        super(2);
        this.this$0 = dbg;
        this.$onDone = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
        if (Intrinsics.areEqual(str, "result_success")) {
            Object obj = null;
            Object obj2 = map != null ? map.get("uri") : null;
            Object obj3 = map != null ? map.get("itemPath") : null;
            if (map != null) {
                obj = map.get("albumPath");
            }
            Map<String, ? extends Object> mapOf = MapsKt.mapOf(TuplesKt.to("media-uri", obj2), TuplesKt.to("media-item-path", obj3), TuplesKt.to("media-set-path", obj));
            dbg dbg = this.this$0;
            dbg.o(dbg.k, mapOf, this.$onDone);
            return;
        }
        this.$onDone.invoke();
    }
}
