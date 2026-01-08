package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumViewState.kt */
/* loaded from: classes10.dex */
public abstract class zhk {

    /* renamed from: a  reason: collision with root package name */
    public String f13008a = "";
    public String b = "";
    public String c = "";
    public String d = "";

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class a extends zhk {
    }

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class b extends zhk {
    }

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class c extends zhk {
        public final int e = 100;
        public final int f;

        public c(int i) {
            this.f = i;
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.e == (cVar = (c) obj).e && this.f == cVar.f) {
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

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class d extends zhk {
    }

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class e extends zhk {
    }

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class f extends zhk {
    }

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class g extends zhk {
    }

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class h extends zhk {
    }

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class i extends zhk {
    }

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class j extends zhk {
    }

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class k extends zhk {
    }

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class l extends zhk {
    }

    /* compiled from: SharedAlbumViewState.kt */
    /* loaded from: classes10.dex */
    public static final class m extends zhk {
    }

    public final void a(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final void c(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f13008a = str;
    }
}
