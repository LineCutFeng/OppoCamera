package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: OriginalDownloadProxy.kt */
/* loaded from: classes7.dex */
public abstract class mrf {

    /* compiled from: OriginalDownloadProxy.kt */
    /* loaded from: classes7.dex */
    public static final class a extends mrf {

        /* renamed from: a  reason: collision with root package name */
        public final String f7301a;
        public final long b;
        public final String c;
        public final boolean d;

        public a(long j, String str, String str2, boolean z) {
            Intrinsics.checkNotNullParameter(str, "itemPath");
            Intrinsics.checkNotNullParameter(str2, "mimeType");
            this.f7301a = str;
            this.b = j;
            this.c = str2;
            this.d = z;
        }

        @Override // com.oplus.aiunit.vision.mrf
        public final String a() {
            return this.f7301a;
        }

        @Override // com.oplus.aiunit.vision.mrf
        public final String b() {
            return this.c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f7301a, aVar.f7301a) && this.b == aVar.b && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.d) + nl.b(this.c, u8b.a(this.b, this.f7301a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Downloadable(itemPath=");
            sb.append(this.f7301a);
            sb.append(", originalFileSize=");
            sb.append(this.b);
            sb.append(", mimeType=");
            sb.append(this.c);
            sb.append(", downloadFail=");
            return lg2.c(sb, this.d, ')');
        }
    }

    /* compiled from: OriginalDownloadProxy.kt */
    /* loaded from: classes7.dex */
    public static final class b extends mrf {

        /* renamed from: a  reason: collision with root package name */
        public final String f7302a;
        public final long b;
        public final String c;

        public b(String str, long j, String str2) {
            Intrinsics.checkNotNullParameter(str, "itemPath");
            Intrinsics.checkNotNullParameter(str2, "mimeType");
            this.f7302a = str;
            this.b = j;
            this.c = str2;
        }

        @Override // com.oplus.aiunit.vision.mrf
        public final String a() {
            return this.f7302a;
        }

        @Override // com.oplus.aiunit.vision.mrf
        public final String b() {
            return this.c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f7302a, bVar.f7302a) && this.b == bVar.b && Intrinsics.areEqual(this.c, bVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + u8b.a(this.b, this.f7302a.hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Downloaded(itemPath=");
            sb.append(this.f7302a);
            sb.append(", originalFileSize=");
            sb.append(this.b);
            sb.append(", mimeType=");
            return q15.a(sb, this.c, ')');
        }
    }

    /* compiled from: OriginalDownloadProxy.kt */
    /* loaded from: classes7.dex */
    public static final class c extends mrf {

        /* renamed from: a  reason: collision with root package name */
        public final String f7303a;
        public final long b;
        public final String c;
        public final int d;
        public final boolean e;
        public final int f;

        public c(String str, String str2, int i, int i2, long j, boolean z) {
            Intrinsics.checkNotNullParameter(str, "itemPath");
            Intrinsics.checkNotNullParameter(str2, "mimeType");
            this.f7303a = str;
            this.b = j;
            this.c = str2;
            this.d = i;
            this.e = z;
            this.f = i2;
        }

        @Override // com.oplus.aiunit.vision.mrf
        public final String a() {
            return this.f7303a;
        }

        @Override // com.oplus.aiunit.vision.mrf
        public final String b() {
            return this.c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f7303a, cVar.f7303a) && this.b == cVar.b && Intrinsics.areEqual(this.c, cVar.c) && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f) + rd5.a(this.e, l65.a(this.d, nl.b(this.c, u8b.a(this.b, this.f7303a.hashCode() * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Downloading(itemPath=");
            sb.append(this.f7303a);
            sb.append(", originalFileSize=");
            sb.append(this.b);
            sb.append(", mimeType=");
            sb.append(this.c);
            sb.append(", progress=");
            sb.append(this.d);
            sb.append(", isAutoDownload=");
            sb.append(this.e);
            sb.append(", localFileStatus=");
            return kj1.a(sb, this.f, ')');
        }
    }

    public abstract String a();

    public abstract String b();
}
