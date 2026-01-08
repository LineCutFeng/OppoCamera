package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.support.v4.media.session.PlaybackStateCompat;
import com.meicam.sdk.NvsARFaceContext;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: OperationEntry.kt */
/* loaded from: classes9.dex */
public final class y6j {

    /* renamed from: a  reason: collision with root package name */
    public final String f12431a;
    public final int b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final long g;
    public final boolean h;
    public final String i;
    public final String j;
    public final int k;
    public final long l;
    public final long m;
    public final long n;
    public final int o;
    public final int p;
    public final int q;
    public final String r;
    public final long s;
    public final String t;
    public final Lazy u = LazyKt.lazy(new o(this));
    public final Lazy v = LazyKt.lazy(new c(this));
    public final Lazy w = LazyKt.lazy(new e(this));
    public final Lazy x = LazyKt.lazy(new n(this));
    public final Lazy y = LazyKt.lazy(new i(this));
    public final Lazy z = LazyKt.lazy(new d(this));
    public final Lazy A = LazyKt.lazy(new j(this));
    public final Lazy B = LazyKt.lazy(new f(this));
    public final Lazy C = LazyKt.lazy(new l(this));
    public final Lazy D = LazyKt.lazy(new m(this));
    public final Lazy E = LazyKt.lazy(new b(this));
    public final Lazy F = LazyKt.lazy(new k(this));
    public final Lazy G = LazyKt.lazy(new h(this));
    public final Lazy H = LazyKt.lazy(new g(this));

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static y6j a(ContentValues contentValues) {
            String str;
            int i;
            String str2;
            boolean z;
            boolean z2;
            boolean z3;
            long j;
            int i2;
            String str3;
            String str4;
            int i3;
            long j2;
            long j3;
            long j4;
            int i4;
            int i5;
            int i6;
            String str5;
            Intrinsics.checkNotNullParameter(contentValues, "<this>");
            String asString = contentValues.getAsString("_data");
            if (asString == null) {
                str = "";
            } else {
                str = asString;
            }
            Integer asInteger = contentValues.getAsInteger("bucket_id");
            if (asInteger == null) {
                i = 0;
            } else {
                i = asInteger.intValue();
            }
            String asString2 = contentValues.getAsString("bucket_path");
            if (asString2 == null) {
                str2 = "";
            } else {
                str2 = asString2;
            }
            Integer asInteger2 = contentValues.getAsInteger("is_trashed");
            if (asInteger2 != null && 1 == asInteger2.intValue()) {
                z = true;
            } else {
                z = false;
            }
            Integer asInteger3 = contentValues.getAsInteger("is_favorite");
            if (asInteger3 != null && 1 == asInteger3.intValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            Integer asInteger4 = contentValues.getAsInteger("is_pending");
            if (asInteger4 != null && 1 == asInteger4.intValue()) {
                z3 = true;
            } else {
                z3 = false;
            }
            Long asLong = contentValues.getAsLong("tagflags");
            long j5 = 0;
            if (asLong == null) {
                j = 0;
            } else {
                j = asLong.longValue();
            }
            Integer asInteger5 = contentValues.getAsInteger("invalid");
            if (asInteger5 == null) {
                i2 = 0;
            } else {
                i2 = asInteger5.intValue();
            }
            boolean z4 = !m65.K(i2);
            String asString3 = contentValues.getAsString(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME);
            if (asString3 == null) {
                str3 = "";
            } else {
                str3 = asString3;
            }
            String asString4 = contentValues.getAsString("mime_type");
            if (asString4 == null) {
                str4 = "";
            } else {
                str4 = asString4;
            }
            Integer asInteger6 = contentValues.getAsInteger("media_type");
            if (asInteger6 == null) {
                i3 = 0;
            } else {
                i3 = asInteger6.intValue();
            }
            Long asLong2 = contentValues.getAsLong("cshot_id");
            if (asLong2 == null) {
                j2 = 0;
            } else {
                j2 = asLong2.longValue();
            }
            Long asLong3 = contentValues.getAsLong("datetaken");
            if (asLong3 == null) {
                j3 = 0;
            } else {
                j3 = asLong3.longValue();
            }
            Long asLong4 = contentValues.getAsLong(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
            if (asLong4 == null) {
                j4 = 0;
            } else {
                j4 = asLong4.longValue();
            }
            Integer asInteger7 = contentValues.getAsInteger("orientation");
            if (asInteger7 == null) {
                i4 = 0;
            } else {
                i4 = asInteger7.intValue();
            }
            Integer asInteger8 = contentValues.getAsInteger(GalleryOpenProvider.COLUMN_MEDIA_ID);
            if (asInteger8 == null) {
                i5 = 0;
            } else {
                i5 = asInteger8.intValue();
            }
            Integer asInteger9 = contentValues.getAsInteger("_id");
            if (asInteger9 == null) {
                i6 = 0;
            } else {
                i6 = asInteger9.intValue();
            }
            String asString5 = contentValues.getAsString("codec_type");
            if (asString5 == null) {
                str5 = "";
            } else {
                str5 = asString5;
            }
            Long asLong5 = contentValues.getAsLong("ext_tag_flags");
            if (asLong5 != null) {
                j5 = asLong5.longValue();
            }
            String asString6 = contentValues.getAsString("title");
            if (asString6 == null) {
                asString6 = "";
            }
            return new y6j(str, i, str2, z, z2, z3, j, z4, str3, str4, i3, j2, j3, j4, i4, i5, i6, str5, j5, asString6);
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(m65.I(this.this$0.l));
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(t0d.g(this.this$0.r));
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            y6j y6j = this.this$0;
            boolean z = true;
            if (y6j.k != 1 || !dm0.l(y6j.g, 4096)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(dm0.l(this.this$0.g, 8));
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(t0d.h(this.this$0.j));
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(t0d.i(this.this$0.j));
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(t0d.k(this.this$0.j));
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(StringsKt__StringsKt.contains$default(this.this$0.t, "0master_video_log_", false, 2, (Object) null));
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            y6j y6j = this.this$0;
            boolean z = true;
            if (y6j.k != 1 || !dm0.l(y6j.g, NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(dm0.l(this.this$0.g, 4));
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class l extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(dm0.l(this.this$0.g, PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) && dm0.l(this.this$0.s, 2));
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class m extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z = true;
            if (!(StringsKt__StringsJVMKt.equals("image/x-adobe-dng", this.this$0.j, true)) && !StringsKt.endsWith(this.this$0.f12431a, ".dng", true)) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class n extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(StringsKt__StringsKt.contains$default(this.this$0.t, "0slow_motion_", false, 2, (Object) null));
        }
    }

    /* compiled from: OperationEntry.kt */
    /* loaded from: classes9.dex */
    public static final class o extends Lambda implements Function0<Boolean> {
        final /* synthetic */ y6j this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(y6j y6j) {
            super(0);
            this.this$0 = y6j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.k == 3);
        }
    }

    public y6j(String str, int i2, String str2, boolean z, boolean z2, boolean z3, long j2, boolean z4, String str3, String str4, int i3, long j3, long j4, long j5, int i4, int i5, int i6, String str5, long j6, String str6) {
        Intrinsics.checkNotNullParameter(str, "data");
        Intrinsics.checkNotNullParameter(str2, "bucketPath");
        Intrinsics.checkNotNullParameter(str3, "bucketName");
        Intrinsics.checkNotNullParameter(str4, "mimeType");
        Intrinsics.checkNotNullParameter(str5, "codecType");
        Intrinsics.checkNotNullParameter(str6, "title");
        this.f12431a = str;
        this.b = i2;
        this.c = str2;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = j2;
        this.h = z4;
        this.i = str3;
        this.j = str4;
        this.k = i3;
        this.l = j3;
        this.m = j4;
        this.n = j5;
        this.o = i4;
        this.p = i5;
        this.q = i6;
        this.r = str5;
        this.s = j6;
        this.t = str6;
    }

    public final boolean a() {
        return ((Boolean) this.E.getValue()).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) this.v.getValue()).booleanValue();
    }

    public final boolean c() {
        return ((Boolean) this.z.getValue()).booleanValue();
    }

    public final boolean d() {
        return ((Boolean) this.w.getValue()).booleanValue();
    }

    public final boolean e() {
        return ((Boolean) this.B.getValue()).booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y6j)) {
            return false;
        }
        y6j y6j = (y6j) obj;
        if (Intrinsics.areEqual(this.f12431a, y6j.f12431a) && this.b == y6j.b && Intrinsics.areEqual(this.c, y6j.c) && this.d == y6j.d && this.e == y6j.e && this.f == y6j.f && this.g == y6j.g && this.h == y6j.h && Intrinsics.areEqual(this.i, y6j.i) && Intrinsics.areEqual(this.j, y6j.j) && this.k == y6j.k && this.l == y6j.l && this.m == y6j.m && this.n == y6j.n && this.o == y6j.o && this.p == y6j.p && this.q == y6j.q && Intrinsics.areEqual(this.r, y6j.r) && this.s == y6j.s && Intrinsics.areEqual(this.t, y6j.t)) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return ((Boolean) this.y.getValue()).booleanValue();
    }

    public final boolean g() {
        return ((Boolean) this.A.getValue()).booleanValue();
    }

    public final boolean h() {
        return ((Boolean) this.F.getValue()).booleanValue();
    }

    public final int hashCode() {
        return this.t.hashCode() + u8b.a(this.s, nl.b(this.r, l65.a(this.q, l65.a(this.p, l65.a(this.o, u8b.a(this.n, u8b.a(this.m, u8b.a(this.l, l65.a(this.k, nl.b(this.j, nl.b(this.i, rd5.a(this.h, u8b.a(this.g, rd5.a(this.f, rd5.a(this.e, rd5.a(this.d, nl.b(this.c, l65.a(this.b, this.f12431a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final boolean i() {
        return ((Boolean) this.C.getValue()).booleanValue();
    }

    public final boolean j() {
        return ((Boolean) this.D.getValue()).booleanValue();
    }

    public final boolean k() {
        return ((Boolean) this.x.getValue()).booleanValue();
    }

    public final boolean l() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RowMediaItem(data=");
        sb.append(this.f12431a);
        sb.append(", bucketId=");
        sb.append(this.b);
        sb.append(", bucketPath=");
        sb.append(this.c);
        sb.append(", isTrashed=");
        sb.append(this.d);
        sb.append(", isFavorite=");
        sb.append(this.e);
        sb.append(", isPending=");
        sb.append(this.f);
        sb.append(", tagFlags=");
        sb.append(this.g);
        sb.append(", isInvalid=");
        sb.append(this.h);
        sb.append(", bucketName=");
        sb.append(this.i);
        sb.append(", mimeType=");
        sb.append(this.j);
        sb.append(", mediaType=");
        sb.append(this.k);
        sb.append(", cShotId=");
        sb.append(this.l);
        sb.append(", dateTaken=");
        sb.append(this.m);
        sb.append(", dateModified=");
        sb.append(this.n);
        sb.append(", orientation=");
        sb.append(this.o);
        sb.append(", mediaId=");
        sb.append(this.p);
        sb.append(", localId=");
        sb.append(this.q);
        sb.append(", codecType=");
        sb.append(this.r);
        sb.append(", extTagFlags=");
        sb.append(this.s);
        sb.append(", title=");
        return q15.a(sb, this.t, ')');
    }
}
