package com.oplus.gallery.cobox.assets;

import com.oplus.gallery.cobox.codec.frameprovider.ContentType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CoboxAssetError.kt */
/* loaded from: classes8.dex */
public abstract class b {

    /* compiled from: CoboxAssetError.kt */
    /* loaded from: classes8.dex */
    public static final class a extends b {
        public a(ContentType contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
        }
    }

    /* compiled from: CoboxAssetError.kt */
    /* renamed from: com.oplus.gallery.cobox.assets.b$b  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0707b extends b {

        /* renamed from: a  reason: collision with root package name */
        public static final C0707b f13758a = new C0707b();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0707b)) {
                return false;
            }
            C0707b bVar = (C0707b) obj;
            return true;
        }

        public final int hashCode() {
            return -55697282;
        }

        public final String toString() {
            return "Canceled";
        }
    }

    /* compiled from: CoboxAssetError.kt */
    /* loaded from: classes8.dex */
    public static final class c extends b {

        /* renamed from: a  reason: collision with root package name */
        public final ContentType f13759a;

        public c(ContentType contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            this.f13759a = contentType;
        }
    }

    /* compiled from: CoboxAssetError.kt */
    /* loaded from: classes8.dex */
    public static final class d extends b {

        /* renamed from: a  reason: collision with root package name */
        public final ContentType f13760a;

        public d(ContentType contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            this.f13760a = contentType;
        }
    }

    /* compiled from: CoboxAssetError.kt */
    /* loaded from: classes8.dex */
    public static final class e extends b {
    }

    /* compiled from: CoboxAssetError.kt */
    /* loaded from: classes8.dex */
    public static final class f extends b {
    }

    /* compiled from: CoboxAssetError.kt */
    /* loaded from: classes8.dex */
    public static final class g extends b {

        /* renamed from: a  reason: collision with root package name */
        public static final g f13761a = new g();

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
            return 860161437;
        }

        public final String toString() {
            return "None";
        }
    }

    /* compiled from: CoboxAssetError.kt */
    /* loaded from: classes8.dex */
    public static final class h extends b {
    }
}
