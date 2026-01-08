package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IAIUnitDownloadAbility.kt */
/* loaded from: classes9.dex */
public final class jg5 implements ai {

    /* renamed from: a  reason: collision with root package name */
    public final List<String> f5884a;
    public final List<String> b;
    public final String c;

    /* compiled from: IAIUnitDownloadAbility.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static jg5 a(String... strArr) {
            Intrinsics.checkNotNullParameter(strArr, "detectNames");
            return new jg5(ArraysKt.toList(strArr));
        }
    }

    public jg5(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "detectNames");
        this.f5884a = list;
        this.b = list;
        String b = b();
        this.c = b == null ? "" : b;
    }

    @Override // com.oplus.aiunit.vision.ai
    public final String a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.ai
    public final String b() {
        List<String> list = this.f5884a;
        if (!list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.ai
    public final String c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.ai
    public final List<String> d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jg5) && Intrinsics.areEqual(this.f5884a, ((jg5) obj).f5884a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5884a.hashCode();
    }

    public final String toString() {
        return irl.a(new StringBuilder("DetectNamePluginID(detectNames="), this.f5884a, ')');
    }
}
