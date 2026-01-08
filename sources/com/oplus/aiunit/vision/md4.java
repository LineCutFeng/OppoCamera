package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.baidu.mapapi.SDKInitializer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageError.kt */
/* loaded from: classes8.dex */
public abstract class md4 implements m84 {

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class a extends md4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f7128a = "busy";

        public a() {
            Intrinsics.checkNotNullParameter("busy", NotificationCompat.CATEGORY_MESSAGE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f7128a, ((a) obj).f7128a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f7128a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("PopoutBusyError(msg="), this.f7128a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class b extends md4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f7129a = "daily request limit";

        public b() {
            Intrinsics.checkNotNullParameter("daily request limit", NotificationCompat.CATEGORY_MESSAGE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && Intrinsics.areEqual(this.f7129a, ((b) obj).f7129a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f7129a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("PopoutDailyRequestLimitError(msg="), this.f7129a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class c extends md4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f7130a = "label not support";

        public c() {
            Intrinsics.checkNotNullParameter("label not support", NotificationCompat.CATEGORY_MESSAGE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && Intrinsics.areEqual(this.f7130a, ((c) obj).f7130a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f7130a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("PopoutLabelNotSupportError(msg="), this.f7130a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class d extends md4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f7131a = "network disconnect";

        public d() {
            Intrinsics.checkNotNullParameter("network disconnect", NotificationCompat.CATEGORY_MESSAGE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && Intrinsics.areEqual(this.f7131a, ((d) obj).f7131a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f7131a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("PopoutNetworkDisconnected(msg="), this.f7131a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class e extends md4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f7132a = SDKInitializer.SDK_BROADCAST_ACTION_STRING_NETWORK_ERROR;

        public e() {
            Intrinsics.checkNotNullParameter(SDKInitializer.SDK_BROADCAST_ACTION_STRING_NETWORK_ERROR, NotificationCompat.CATEGORY_MESSAGE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && Intrinsics.areEqual(this.f7132a, ((e) obj).f7132a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f7132a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("PopoutNetworkError(msg="), this.f7132a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class f extends md4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f7133a = "sensitive content";

        public f() {
            Intrinsics.checkNotNullParameter("sensitive content", NotificationCompat.CATEGORY_MESSAGE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof f) && Intrinsics.areEqual(this.f7133a, ((f) obj).f7133a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f7133a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("PopoutSensitiveContentError(msg="), this.f7133a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class g extends md4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f7134a = "service request timeout";

        public g() {
            Intrinsics.checkNotNullParameter("service request timeout", NotificationCompat.CATEGORY_MESSAGE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof g) && Intrinsics.areEqual(this.f7134a, ((g) obj).f7134a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f7134a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("PopoutServiceRequestTimeoutError(msg="), this.f7134a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class h extends md4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f7135a = "popout timeout";

        public h() {
            Intrinsics.checkNotNullParameter("popout timeout", NotificationCompat.CATEGORY_MESSAGE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof h) && Intrinsics.areEqual(this.f7135a, ((h) obj).f7135a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f7135a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("PopoutTimeoutError(msg="), this.f7135a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class i extends md4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f7136a = "unknown error";

        public i() {
            Intrinsics.checkNotNullParameter("unknown error", NotificationCompat.CATEGORY_MESSAGE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof i) && Intrinsics.areEqual(this.f7136a, ((i) obj).f7136a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f7136a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("PopoutUnKnownError(msg="), this.f7136a, ')');
        }
    }
}
