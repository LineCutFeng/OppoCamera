package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageError.kt */
/* loaded from: classes8.dex */
public abstract class ua4 implements m84 {

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class a extends ua4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f10715a;

        public a(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f10715a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f10715a, ((a) obj).f10715a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f10715a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ImportAssetBrokenError(msg="), this.f10715a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class b extends ua4 {
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class c extends ua4 {

        /* renamed from: a  reason: collision with root package name */
        public static final c f10716a = new c();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return true;
        }

        public final int hashCode() {
            return 976087066;
        }

        public final String toString() {
            return "ImportDecodeOrEncodeInitError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class d extends ua4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f10717a;

        public d(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f10717a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && Intrinsics.areEqual(this.f10717a, ((d) obj).f10717a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f10717a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ImportDecodeRuntimeError(msg="), this.f10717a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class e extends ua4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f10718a;

        public e(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f10718a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && Intrinsics.areEqual(this.f10718a, ((e) obj).f10718a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f10718a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ImportIllegalAssetFormatError(msg="), this.f10718a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class f extends ua4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f10719a;

        public f(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f10719a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof f) && Intrinsics.areEqual(this.f10719a, ((f) obj).f10719a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f10719a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ImportIllegalAssetSpecificationError(msg="), this.f10719a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class g extends ua4 {

        /* renamed from: a  reason: collision with root package name */
        public static final g f10720a = new g();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return true;
        }

        public final int hashCode() {
            return 140526613;
        }

        public final String toString() {
            return "ImportUnknownError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class h extends ua4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f10721a;

        public h(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f10721a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof h) && Intrinsics.areEqual(this.f10721a, ((h) obj).f10721a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f10721a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ImportVideoDecodeOrEncodeInitError(msg="), this.f10721a, ')');
        }
    }
}
