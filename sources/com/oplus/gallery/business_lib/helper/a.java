package com.oplus.gallery.business_lib.helper;

import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lda;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function2<List<fue>, String, Unit> $onHandleResult;
    final /* synthetic */ List<fue> $paths;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function2<? super java.util.List<com.oplus.aiunit.vision.fue>, ? super java.lang.String, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(Function2<? super List<fue>, ? super String, Unit> function2, List<fue> list) {
        super(2);
        this.$onHandleResult = function2;
        this.$paths = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "result");
        if (!Intrinsics.areEqual(str, "result_success")) {
            kg8.b.k("business_lib", "BottomMenuHelper", 3, lda.b("doMoveToAction:onCompleted,result:", str), null);
        }
        Function2<List<fue>, String, Unit> function2 = this.$onHandleResult;
        if (function2 != null) {
            function2.invoke(this.$paths, str);
        }
    }
}
