package com.google.auto.common;

import com.google.auto.common.Overrides;
import java.util.function.Function;
import javax.lang.model.element.TypeParameterElement;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class f implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Overrides.ExplicitOverrides.TypeSubstVisitor.lambda$erasedParameterTypes$0((TypeParameterElement) obj);
    }
}
