package com.oplus.aiunit.vision;

import java.io.InvalidObjectException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Timestamp.kt */
/* loaded from: classes8.dex */
public interface ehm extends Comparable<ehm> {

    /* compiled from: Timestamp.kt */
    /* loaded from: classes8.dex */
    public static final class a implements ehm {

        /* renamed from: a  reason: collision with root package name */
        public static final a f3694a = new a();

        @Override // com.oplus.aiunit.vision.ehm
        public final int F2() {
            return 1;
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final ehm Q(long j) {
            return f3694a;
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final long c() {
            return Long.MAX_VALUE;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(ehm ehm) {
            q1(ehm);
            return 1;
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            if (obj == f3694a) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final ehm m(ehm ehm) {
            Intrinsics.checkNotNullParameter(ehm, "other");
            a aVar = f3694a;
            if (ehm != aVar) {
                return aVar;
            }
            jhm jhm = hhm.f5082a;
            return new ghm(0);
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final ehm m2(ehm ehm) {
            Intrinsics.checkNotNullParameter(ehm, "other");
            return f3694a;
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final int q1(ehm ehm) {
            Intrinsics.checkNotNullParameter(ehm, "other");
            return 1;
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final long r3() {
            return Long.MAX_VALUE;
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final long u2() {
            return Long.MAX_VALUE;
        }
    }

    /* compiled from: Timestamp.kt */
    /* loaded from: classes8.dex */
    public static final class b implements ehm {

        /* renamed from: a  reason: collision with root package name */
        public static final b f3695a = new b();

        @Override // com.oplus.aiunit.vision.ehm
        public final int F2() {
            throw new InvalidObjectException("This is an invalid Timestamp");
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final ehm Q(long j) {
            throw new InvalidObjectException("This is an invalid Timestamp");
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final long c() {
            throw new InvalidObjectException("This is an invalid Timestamp");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(ehm ehm) {
            q1(ehm);
            throw null;
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            if (obj == f3695a) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final ehm m(ehm ehm) {
            Intrinsics.checkNotNullParameter(ehm, "other");
            throw new InvalidObjectException("This is an invalid Timestamp");
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final ehm m2(ehm ehm) {
            Intrinsics.checkNotNullParameter(ehm, "other");
            throw new InvalidObjectException("This is an invalid Timestamp");
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final int q1(ehm ehm) {
            Intrinsics.checkNotNullParameter(ehm, "other");
            throw new InvalidObjectException("This is an invalid Timestamp");
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final long r3() {
            throw new InvalidObjectException("This is an invalid Timestamp");
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final long u2() {
            throw new InvalidObjectException("This is an invalid Timestamp");
        }
    }

    /* compiled from: Timestamp.kt */
    /* loaded from: classes8.dex */
    public static final class c implements ehm {

        /* renamed from: a  reason: collision with root package name */
        public static final c f3696a = new c();

        @Override // com.oplus.aiunit.vision.ehm
        public final int F2() {
            throw new UnsupportedOperationException("Timestamp.UNSPECIFIED cannot compare with Int");
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final ehm Q(long j) {
            throw new UnsupportedOperationException("Timestamp.UNSPECIFIED + Long is Illegal");
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final long c() {
            return 0;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(ehm ehm) {
            q1(ehm);
            throw null;
        }

        @Override // java.lang.Object
        public final boolean equals(Object obj) {
            if (obj == f3696a) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final ehm m(ehm ehm) {
            Intrinsics.checkNotNullParameter(ehm, "other");
            throw new UnsupportedOperationException("Timestamp.UNSPECIFIED - Timestamp is Illegal");
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final ehm m2(ehm ehm) {
            Intrinsics.checkNotNullParameter(ehm, "other");
            throw new UnsupportedOperationException("Timestamp.UNSPECIFIED + Timestamp is Illegal");
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final int q1(ehm ehm) {
            Intrinsics.checkNotNullParameter(ehm, "other");
            throw new UnsupportedOperationException("Timestamp.UNSPECIFIED cannot compare with Timestamp");
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final long r3() {
            return 0;
        }

        @Override // com.oplus.aiunit.vision.ehm
        public final long u2() {
            return 0;
        }
    }

    int F2();

    ehm Q(long j);

    long c();

    ehm m(ehm ehm);

    ehm m2(ehm ehm);

    int q1(ehm ehm);

    long r3();

    long u2();
}
