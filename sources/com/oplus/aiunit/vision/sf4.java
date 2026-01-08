package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageError.kt */
/* loaded from: classes8.dex */
public abstract class sf4 implements m84 {

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class a extends sf4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f9887a;

        public a(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f9887a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f9887a, ((a) obj).f9887a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f9887a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("DownsampleImageForPopout(msg="), this.f9887a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class b extends sf4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f9888a;

        public b(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f9888a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && Intrinsics.areEqual(this.f9888a, ((b) obj).f9888a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f9888a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ExtractImageError(msg="), this.f9888a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class c extends sf4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f9889a;

        public c(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f9889a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && Intrinsics.areEqual(this.f9889a, ((c) obj).f9889a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f9889a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("ExtractVideoError(msg="), this.f9889a, ')');
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class d extends sf4 {

        /* renamed from: a  reason: collision with root package name */
        public static final d f9890a = new d();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return true;
        }

        public final int hashCode() {
            return 876871314;
        }

        public final String toString() {
            return "TranscodeChannelInitError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class e extends sf4 {

        /* renamed from: a  reason: collision with root package name */
        public static final e f9891a = new e();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return true;
        }

        public final int hashCode() {
            return 525588628;
        }

        public final String toString() {
            return "TranscodeDecodeOrEncodeInitError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class f extends sf4 {

        /* renamed from: a  reason: collision with root package name */
        public static final f f9892a = new f();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return true;
        }

        public final int hashCode() {
            return -2019627390;
        }

        public final String toString() {
            return "TranscodeLivePhotoVideoGetFailureError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class g extends sf4 {

        /* renamed from: a  reason: collision with root package name */
        public static final g f9893a = new g();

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
            return -958507142;
        }

        public final String toString() {
            return "TranscodeMediaItemGetFailureError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class h extends sf4 {

        /* renamed from: a  reason: collision with root package name */
        public static final h f9894a = new h();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return true;
        }

        public final int hashCode() {
            return 1484907271;
        }

        public final String toString() {
            return "TranscodeStorageInsufficientError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class i extends sf4 {

        /* renamed from: a  reason: collision with root package name */
        public static final i f9895a = new i();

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
            return 16772671;
        }

        public final String toString() {
            return "TranscodeTempFileCreateError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class j extends sf4 {

        /* renamed from: a  reason: collision with root package name */
        public static final j f9896a = new j();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return true;
        }

        public final int hashCode() {
            return -1907631141;
        }

        public final String toString() {
            return "TranscodeUnknownError";
        }
    }

    /* compiled from: CollageError.kt */
    /* loaded from: classes8.dex */
    public static final class k extends sf4 {

        /* renamed from: a  reason: collision with root package name */
        public final String f9897a;

        public k(String str) {
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.f9897a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof k) && Intrinsics.areEqual(this.f9897a, ((k) obj).f9897a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f9897a.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("TranscodeVideoForPopout(msg="), this.f9897a, ')');
        }
    }
}
