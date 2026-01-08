package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchResultRecommendGroupEntry.kt */
/* loaded from: classes10.dex */
public final class xlj {

    /* renamed from: a  reason: collision with root package name */
    public final int f12177a;
    public final String b;
    public boolean c = false;
    public final List<ylj> d;
    public final int e;

    public xlj(int i, String str, List list, int i2) {
        Intrinsics.checkNotNullParameter(str, "groupName");
        Intrinsics.checkNotNullParameter(list, "itemList");
        this.f12177a = i;
        this.b = str;
        this.d = list;
        this.e = i2;
    }
}
