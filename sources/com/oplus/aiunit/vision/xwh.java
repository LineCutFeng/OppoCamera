package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivacyDisplayNameMask.kt */
/* loaded from: classes9.dex */
public final class xwh extends tni {

    /* renamed from: a  reason: collision with root package name */
    public static final xwh f12304a = new xwh();

    @Override // com.oplus.aiunit.vision.tni
    public final List<Pair<Integer, Integer>> b(String str) {
        Intrinsics.checkNotNullParameter(str, "value");
        int i = 1;
        int length = str.length() - 1;
        int length2 = str.length();
        if (length2 == 1) {
            i = 0;
            length = 1;
        } else if (length2 == 2) {
            length = 2;
        }
        return CollectionsKt.listOf(new Pair(Integer.valueOf(i), Integer.valueOf(length)));
    }
}
