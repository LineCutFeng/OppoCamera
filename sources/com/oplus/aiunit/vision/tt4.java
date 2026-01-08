package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentRendererFactory.kt */
/* loaded from: classes8.dex */
public abstract class tt4 {

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final a f10501a = new a();

        public final String toString() {
            return "AnimatedImage";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class b extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final b f10502a = new b();

        public final String toString() {
            return "DolbyVideo";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class c extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final c f10503a = new c();

        public final String toString() {
            return "HdrImage";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class d extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final d f10504a = new d();

        public final String toString() {
            return "HdrTenBitImage";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class e extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final e f10505a = new e();

        public final String toString() {
            return "HdrTiledImage";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class f extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final f f10506a = new f();

        public final String toString() {
            return "HdrVideo";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class g extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final g f10507a = new g();

        public final String toString() {
            return "Image";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class i extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final i f10509a = new i();

        public final String toString() {
            return "Preview";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class j extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final j f10510a = new j();

        public final String toString() {
            return "ShareVideo";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class k extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final k f10511a = new k();

        public final String toString() {
            return "TenBitImage";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class l extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final l f10512a = new l();

        public final String toString() {
            return "TiledImage";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class m extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public static final m f10513a = new m();

        public final String toString() {
            return "Video";
        }
    }

    /* compiled from: ContentRendererFactory.kt */
    /* loaded from: classes8.dex */
    public static final class h extends tt4 {

        /* renamed from: a  reason: collision with root package name */
        public final tt4 f10508a;
        public final tt4 b;

        public h(tt4 tt4, tt4 tt42) {
            this.f10508a = tt4;
            this.b = tt42;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (Intrinsics.areEqual(this.f10508a, hVar.f10508a) && Intrinsics.areEqual(this.b, hVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = 0;
            tt4 tt4 = this.f10508a;
            if (tt4 == null) {
                i = 0;
            } else {
                i = tt4.hashCode();
            }
            int i3 = i * 31;
            tt4 tt42 = this.b;
            if (tt42 != null) {
                i2 = tt42.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "[imageType = " + this.f10508a + ", videoType = " + this.b + ']';
        }

        public h() {
            this(l.f10512a, m.f10513a);
        }
    }
}
