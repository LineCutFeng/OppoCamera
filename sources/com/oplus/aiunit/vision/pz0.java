package com.oplus.aiunit.vision;

import com.google.auto.common.AnnotationValues;
import java.util.function.Function;
import javax.lang.model.element.AnnotationValue;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class pz0 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Short.valueOf(AnnotationValues.getShort((AnnotationValue) obj));
    }
}
