package com.oplus.aiunit.vision;

import com.google.auto.common.SuperficialValidation;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class zjl implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13029a;

    public /* synthetic */ zjl(int i) {
        this.f13029a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f13029a) {
            case 0:
                return SuperficialValidation.lambda$validateAnnotationValues$0((Map.Entry) obj);
            default:
                HashMap hashMap = nb7.f7519a;
                int i = ((chd) obj).f2796a;
                if (i == 589824 || i == 655360 || i == 524288 || i == 393216) {
                    return false;
                }
                return true;
        }
    }
}
