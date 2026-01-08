package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WidgetDisplayListModel.kt */
@SourceDebugExtension({"SMAP\nWidgetDisplayListModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetDisplayListModel.kt\ncom/oplus/gallery/framework/abilities/data/model/WidgetDisplayListModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
/* loaded from: classes9.dex */
public final class o2o extends dh0 {
    public final Lazy c = LazyKt.lazy(new n2o(this));

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o2o(fue fue, String str) {
        super(fue, str, false);
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(fue, "path");
    }
}
