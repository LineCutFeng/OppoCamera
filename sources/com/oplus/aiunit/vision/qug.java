package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoSharedMediaViewState.kt */
/* loaded from: classes8.dex */
public abstract class qug {

    /* renamed from: a  reason: collision with root package name */
    public String f9175a = "";
    public String b = "";
    public String c = "";
    public String d = "";

    /* compiled from: PhotoSharedMediaViewState.kt */
    /* loaded from: classes8.dex */
    public static final class a extends qug {
    }

    /* compiled from: PhotoSharedMediaViewState.kt */
    /* loaded from: classes8.dex */
    public static final class b extends qug {
        public final int e = 100;
        public final int f;

        public b(int i) {
            this.f = i;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.e == (bVar = (b) obj).e && this.f == bVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f) + (Integer.hashCode(this.e) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DownloadLoadingState(max=");
            sb.append(this.e);
            sb.append(", progress=");
            return kj1.a(sb, this.f, ')');
        }
    }

    /* compiled from: PhotoSharedMediaViewState.kt */
    /* loaded from: classes8.dex */
    public static final class c extends qug {
    }

    /* compiled from: PhotoSharedMediaViewState.kt */
    /* loaded from: classes8.dex */
    public static final class d extends qug {
    }

    /* compiled from: PhotoSharedMediaViewState.kt */
    /* loaded from: classes8.dex */
    public static final class e extends qug {
    }

    /* compiled from: PhotoSharedMediaViewState.kt */
    /* loaded from: classes8.dex */
    public static final class f extends qug {
    }

    /* compiled from: PhotoSharedMediaViewState.kt */
    /* loaded from: classes8.dex */
    public static final class g extends qug {
    }

    /* compiled from: PhotoSharedMediaViewState.kt */
    /* loaded from: classes8.dex */
    public static final class h extends qug {
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f9175a = str;
    }
}
