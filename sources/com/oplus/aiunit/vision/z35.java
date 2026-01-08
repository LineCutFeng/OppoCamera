package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.filter.DataFilterType$DataFilterProperty;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: DataFilterStorage.kt */
/* loaded from: classes8.dex */
public final class z35 extends Lambda implements Function0<String> {
    final /* synthetic */ String $path;
    final /* synthetic */ DataFilterType$DataFilterProperty $property;
    final /* synthetic */ Ref.ObjectRef<Set<Integer>> $set;
    final /* synthetic */ int $value;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z35(String str, DataFilterType$DataFilterProperty dataFilterType$DataFilterProperty, int i, Ref.ObjectRef<Set<Integer>> objectRef) {
        super(0);
        this.$path = str;
        this.$property = dataFilterType$DataFilterProperty;
        this.$value = i;
        this.$set = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "addFilter path:" + this.$path + " property:" + this.$property + " value:" + this.$value + " set:" + this.$set.element;
    }
}
