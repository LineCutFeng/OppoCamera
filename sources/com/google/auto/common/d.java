package com.google.auto.common;

import com.google.auto.common.BasicAnnotationProcessor;
import com.google.common.collect.ImmutableSetMultimap;
import java.util.Collection;
import java.util.function.BiConsumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class d implements BiConsumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BasicAnnotationProcessor.ProcessingStepAsStep f1403a;
    public final /* synthetic */ ImmutableSetMultimap.Builder b;

    public /* synthetic */ d(BasicAnnotationProcessor.ProcessingStepAsStep processingStepAsStep, ImmutableSetMultimap.Builder builder) {
        this.f1403a = processingStepAsStep;
        this.b = builder;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        this.f1403a.lambda$toClassKeyedMultimap$2(this.b, (String) obj, (Collection) obj2);
    }
}
