package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* compiled from: LocationInfoUpdateManager.kt */
/* loaded from: classes8.dex */
public final class myb extends Lambda implements Function0<Unit> {
    public static final myb INSTANCE = new myb();

    /* compiled from: LocationInfoUpdateManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "cancelGeoJobAsyncIfNeed yes";
        }
    }

    public myb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (hw8.e.e()) {
            kg8.i("LocationInfoUpdateManager", a.INSTANCE, 2);
            Iterator it = lyb.b.entrySet().iterator();
            while (it.hasNext()) {
                Job job = ((ex8) ((Map.Entry) it.next()).getValue()).c;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                it.remove();
            }
        }
    }
}
