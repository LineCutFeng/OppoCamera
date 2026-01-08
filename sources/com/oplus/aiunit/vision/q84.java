package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageError.kt */
/* loaded from: classes8.dex */
public abstract class q84 implements m84 {

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class a extends q84 {

        /* renamed from: a  reason: collision with root package name */
        public final String f8848a;

        public a(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f8848a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f8848a, ((a) obj).f8848a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f8848a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ExportConfigError(msg="), this.f8848a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class b extends q84 {
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class c extends q84 {

        /* renamed from: a  reason: collision with root package name */
        public static final c f8849a = new c();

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
            return -1982057858;
        }

        public final String toString() {
            return "ExportEncoderOrDecoderInitError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class d extends q84 {

        /* renamed from: a  reason: collision with root package name */
        public final String f8850a;

        public d(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f8850a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && Intrinsics.areEqual(this.f8850a, ((d) obj).f8850a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f8850a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ExportFormatUnsupportedError(msg="), this.f8850a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class e extends q84 {

        /* renamed from: a  reason: collision with root package name */
        public final String f8851a;

        public e(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f8851a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && Intrinsics.areEqual(this.f8851a, ((e) obj).f8851a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f8851a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ExportIOError(msg="), this.f8851a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class f extends q84 {

        /* renamed from: a  reason: collision with root package name */
        public final String f8852a;

        public f(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f8852a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof f) && Intrinsics.areEqual(this.f8852a, ((f) obj).f8852a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f8852a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ExportImageError(msg="), this.f8852a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class g extends q84 {

        /* renamed from: a  reason: collision with root package name */
        public final String f8853a;

        public g(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f8853a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof g) && Intrinsics.areEqual(this.f8853a, ((g) obj).f8853a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f8853a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ExportLivePhotoError(msg="), this.f8853a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class h extends q84 {

        /* renamed from: a  reason: collision with root package name */
        public final String f8854a;

        public h(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f8854a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof h) && Intrinsics.areEqual(this.f8854a, ((h) obj).f8854a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f8854a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ExportRuntimeError(msg="), this.f8854a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class i extends q84 {

        /* renamed from: a  reason: collision with root package name */
        public static final i f8855a = new i();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return true;
        }

        public final int hashCode() {
            return -495249932;
        }

        public final String toString() {
            return "ExportSpaceInsufficientError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class j extends q84 {

        /* renamed from: a  reason: collision with root package name */
        public final String f8856a;

        public j(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f8856a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof j) && Intrinsics.areEqual(this.f8856a, ((j) obj).f8856a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f8856a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ExportSpecificationUnsupportedError(msg="), this.f8856a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class k extends q84 {

        /* renamed from: a  reason: collision with root package name */
        public static final k f8857a = new k();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return true;
        }

        public final int hashCode() {
            return 824273075;
        }

        public final String toString() {
            return "ExportUnknownError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class l extends q84 {

        /* renamed from: a  reason: collision with root package name */
        public final String f8858a;

        public l(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f8858a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof l) && Intrinsics.areEqual(this.f8858a, ((l) obj).f8858a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f8858a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ExportVideoError(msg="), this.f8858a, ')');
        }
    }
}
