package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.database.trigger.operator.OperationType;
import java.util.ArrayList;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataDiffRecord.kt */
/* loaded from: classes9.dex */
public final class v35 {

    /* renamed from: a  reason: collision with root package name */
    public ArrayList f11080a = new ArrayList();
    public final Object b = new Object();
    public long c;

    public final void a(OperationType operationType, String str) {
        Long l;
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(str, "contentPair");
        synchronized (this.b) {
            if (this.c == 0) {
                this.c = System.currentTimeMillis();
            }
            if (operationType == OperationType.DELETE_LOCAL) {
                l = Long.valueOf(System.currentTimeMillis());
            } else {
                l = null;
            }
            this.f11080a.add(new Triple(operationType, str, l));
        }
    }
}
