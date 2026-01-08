package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pjf;
import com.oplus.aiunit.vision.vz5;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoContentLoadingRateLimiter.kt */
/* loaded from: classes7.dex */
public final /* synthetic */ class ojf extends FunctionReferenceImpl implements Function2<pjf.e, vz5.d<pjf.e>, Boolean> {
    public static final ojf INSTANCE = new ojf();

    public ojf() {
        super(2, rjf.class, "isNotConflictsTask", "isNotConflictsTask(Lcom/oplus/gallery/photo_page/viewmodel/contentloading/PhotoContentLoadingRateLimiter$PhotoContentLoadingTaskData;Lcom/oplus/gallery/business/ratelimiter/DynamicPriorityRateLimiter$RateLimiterEnvironments;)Z", 1);
    }

    public final Boolean invoke(pjf.e eVar, vz5.d<pjf.e> dVar) {
        Object obj;
        Intrinsics.checkNotNullParameter(eVar, "p0");
        Intrinsics.checkNotNullParameter(dVar, "p1");
        Intrinsics.checkNotNullParameter(eVar, "waitingTaskData");
        Intrinsics.checkNotNullParameter(dVar, "executingRecords");
        boolean z = true;
        if (!((Boolean) eVar.f.getValue()).booleanValue()) {
            Iterator<T> it = dVar.f11492a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                pjf.e eVar2 = (pjf.e) obj;
                eVar2.getClass();
                Intrinsics.checkNotNullParameter(eVar, "other");
                if (Intrinsics.areEqual(eVar2.b, eVar.b)) {
                    break;
                }
            }
            if (obj != null) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
