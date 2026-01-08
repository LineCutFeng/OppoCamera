package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: LoadConfig.kt */
/* loaded from: classes9.dex */
public abstract class psb {

    /* compiled from: LoadConfig.kt */
    /* loaded from: classes9.dex */
    public static final class a extends psb {

        /* renamed from: a  reason: collision with root package name */
        public final IntRange f8677a;

        public a(IntRange intRange) {
            Intrinsics.checkNotNullParameter(intRange, "range");
            this.f8677a = intRange;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f8677a, ((a) obj).f8677a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f8677a.hashCode();
        }

        public final String toString() {
            return "RangeLoadConfig(range=" + this.f8677a + ')';
        }
    }
}
