package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: DisplayNameMask.kt */
/* loaded from: classes9.dex */
public final class gm5 extends tni {

    /* renamed from: a  reason: collision with root package name */
    public static final gm5 f4648a = new gm5();

    @Override // com.oplus.aiunit.vision.tni
    public final List<Pair<Integer, Integer>> b(String str) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(str, "value");
        int i3 = StringsKt__StringsKt.lastIndexOf$default(str, ".", 0, false, 6, (Object) null);
        if (i3 == 0) {
            i = 1;
        } else {
            i = 0;
        }
        if (i3 > 0) {
            i2 = i3;
        } else {
            i2 = str.length();
            if (i3 == 0) {
                i2--;
            }
        }
        int i4 = i2 / 2;
        int min = Math.min(Math.max(i4, 1), 6);
        int i5 = min / 2;
        int max = Math.max(i4 - i5, 0) + i;
        int i6 = (min - i5) + i4;
        if (i3 < max) {
            i3 = str.length();
        }
        return CollectionsKt.listOf(new Pair(Integer.valueOf(max), Integer.valueOf(Math.min(i6, i3) + i)));
    }
}
