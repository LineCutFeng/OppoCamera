package com.oplus.aiunit.vision;

import com.oplus.backup.sdk.common.utils.Constants;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class txn implements kui {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ vxn f10570a;

    public /* synthetic */ txn(vxn vxn) {
        this.f10570a = vxn;
    }

    @Override // com.oplus.aiunit.vision.kui
    public final Object a(Object[] objArr) {
        String str;
        Map.Entry<Integer, Pair<String, String>> next;
        String first;
        vxn vxn = this.f10570a;
        Intrinsics.checkNotNullParameter(vxn, "this$0");
        Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
        Iterator<Map.Entry<Integer, Pair<String, String>>> it = vxn.B.entrySet().iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                return null;
            }
            next = it.next();
            first = next.getValue().getFirst();
            Object orNull = ArraysKt.getOrNull(objArr, 0);
            if (orNull instanceof String) {
                str = (String) orNull;
            }
        } while (!Intrinsics.areEqual(first, str));
        return next;
    }
}
