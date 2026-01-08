package com.google.auto.service.processor;

import com.google.auto.service.processor.AutoServiceProcessor;
import java.util.function.Function;
import javax.lang.model.element.AnnotationValue;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AutoServiceProcessor.AnonymousClass1 f1405a;

    public /* synthetic */ a(AutoServiceProcessor.AnonymousClass1 r1) {
        this.f1405a = r1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return AutoServiceProcessor.AnonymousClass1.a(this.f1405a, (AnnotationValue) obj);
    }
}
