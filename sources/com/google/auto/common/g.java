package com.google.auto.common;

import com.google.auto.common.SuperficialValidation;
import java.util.function.Predicate;
import javax.lang.model.element.AnnotationValue;
import javax.lang.model.type.TypeMirror;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class g implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SuperficialValidation.AnonymousClass3 f1404a;
    public final /* synthetic */ TypeMirror b;

    public /* synthetic */ g(SuperficialValidation.AnonymousClass3 r1, TypeMirror typeMirror) {
        this.f1404a = r1;
        this.b = typeMirror;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f1404a.lambda$visitArray$0(this.b, (AnnotationValue) obj);
    }
}
