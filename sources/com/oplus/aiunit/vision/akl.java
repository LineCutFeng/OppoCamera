package com.oplus.aiunit.vision;

import com.google.auto.common.SuperficialValidation;
import java.util.function.Predicate;
import javax.lang.model.element.Element;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class akl implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return SuperficialValidation.validateElement((Element) obj);
    }
}
