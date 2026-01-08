package com.google.auto.common;

import com.google.auto.common.MoreTypes;
import java.util.function.Predicate;
import javax.lang.model.type.TypeMirror;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class e implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return MoreTypes.CastingUncheckedVisitor.uncheckedTypeArgument((TypeMirror) obj);
    }
}
