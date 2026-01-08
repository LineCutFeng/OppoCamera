package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.io.FileOutputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MediaStoring.kt */
@SourceDebugExtension({"SMAP\nMediaStoring.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoring.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/save/MediaStoring\n+ 2 Cursor.kt\nandroidx/core/database/CursorKt\n*L\n1#1,519:1\n73#2:520\n112#2:521\n86#2:522\n47#2:523\n47#2:524\n112#2:525\n86#2:526\n*S KotlinDebug\n*F\n+ 1 MediaStoring.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/save/MediaStoring\n*L\n160#1:520\n161#1:521\n162#1:522\n164#1:523\n165#1:524\n167#1:525\n168#1:526\n*E\n"})
/* loaded from: classes8.dex */
public final class znc {
    public static final String[] b = {"datetaken", GalleryOpenProvider.COLUMN_MEDIA_ID, "_data", "tagflags", "mime_type", "latitude", "longitude"};

    /* renamed from: a  reason: collision with root package name */
    public final Context f13068a;

    /* compiled from: MediaStoring.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final c f13069a;
        public d b;
        public d c;
        public tt7 d = null;
        public Uri e = null;

        public a(la5 la5) {
            d dVar = new d(null, 63);
            d dVar2 = new d(null, 63);
            Intrinsics.checkNotNullParameter(la5, "adapter");
            Intrinsics.checkNotNullParameter(dVar, "sourceMetaData");
            Intrinsics.checkNotNullParameter(dVar2, "copyingMetaData");
            this.f13069a = la5;
            this.b = dVar;
            this.c = dVar2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13069a, aVar.f13069a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.f13069a.hashCode() * 31)) * 31)) * 31;
            tt7 tt7 = this.d;
            int i2 = 0;
            if (tt7 == null) {
                i = 0;
            } else {
                i = tt7.hashCode();
            }
            int i3 = (hashCode + i) * 31;
            Uri uri = this.e;
            if (uri != null) {
                i2 = uri.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "FlowContext(adapter=" + this.f13069a + ", sourceMetaData=" + this.b + ", copyingMetaData=" + this.c + ", outStoredFile=" + this.d + ", outStoredContentUri=" + this.e + ')';
        }
    }

    /* compiled from: MediaStoring.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final double f13070a;
        public final double b;

        public b(double d, double d2) {
            this.f13070a = d;
            this.b = d2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Double.compare(this.f13070a, bVar.f13070a) == 0 && Double.compare(this.b, bVar.b) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Double.hashCode(this.b) + (Double.hashCode(this.f13070a) * 31);
        }

        public final String toString() {
            return "Gps(latitude=" + this.f13070a + ", longitude=" + this.b + ')';
        }
    }

    /* compiled from: MediaStoring.kt */
    /* loaded from: classes8.dex */
    public interface c {
        int a();

        String b();

        void c(ExifInterface exifInterface);

        void d(ContentValues contentValues);

        boolean e(FileOutputStream fileOutputStream);

        d f(d dVar);

        String g();

        long h();

        String i();

        long j(long j);

        void onError(int i);
    }

    /* compiled from: MediaStoring.kt */
    /* loaded from: classes8.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final Integer f13071a;
        public final String b;
        public final Long c;
        public final b d;
        public final String e;
        public final Long f;

        public d() {
            this(null, 63);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.areEqual(this.f13071a, dVar.f13071a) && Intrinsics.areEqual(this.b, dVar.b) && Intrinsics.areEqual(this.c, dVar.c) && Intrinsics.areEqual(this.d, dVar.d) && Intrinsics.areEqual(this.e, dVar.e) && Intrinsics.areEqual(this.f, dVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6 = 0;
            Integer num = this.f13071a;
            if (num == null) {
                i = 0;
            } else {
                i = num.hashCode();
            }
            int i7 = i * 31;
            String str = this.b;
            if (str == null) {
                i2 = 0;
            } else {
                i2 = str.hashCode();
            }
            int i8 = (i7 + i2) * 31;
            Long l = this.c;
            if (l == null) {
                i3 = 0;
            } else {
                i3 = l.hashCode();
            }
            int i9 = (i8 + i3) * 31;
            b bVar = this.d;
            if (bVar == null) {
                i4 = 0;
            } else {
                i4 = bVar.hashCode();
            }
            int i10 = (i9 + i4) * 31;
            String str2 = this.e;
            if (str2 == null) {
                i5 = 0;
            } else {
                i5 = str2.hashCode();
            }
            int i11 = (i10 + i5) * 31;
            Long l2 = this.f;
            if (l2 != null) {
                i6 = l2.hashCode();
            }
            return i11 + i6;
        }

        public final String toString() {
            return "MetaData(sourceId=" + this.f13071a + ", sourcePath=" + this.b + ", dateTaken=" + this.c + ", gps=" + this.d + ", mimeType=" + this.e + ", tagFlags=" + this.f + ')';
        }

        public d(Integer num, String str, Long l, b bVar, String str2, Long l2) {
            this.f13071a = num;
            this.b = str;
            this.c = l;
            this.d = bVar;
            this.e = str2;
            this.f = l2;
        }

        public /* synthetic */ d(Long l, int i) {
            this(null, null, (i & 4) != 0 ? null : l, null, null, null);
        }
    }

    public znc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13068a = context;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049 A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004b A[ORIG_RETURN, RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(java.lang.String r2) {
        /*
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.lang.String r1 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.String r2 = r2.toLowerCase(r0)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case 105439: goto L_0x0041;
                case 105441: goto L_0x0038;
                case 111145: goto L_0x002e;
                case 3268712: goto L_0x0025;
                case 3645340: goto L_0x001b;
                default: goto L_0x001a;
            }
        L_0x001a:
            goto L_0x004b
        L_0x001b:
            java.lang.String r0 = "webp"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0049
            goto L_0x004b
        L_0x0025:
            java.lang.String r0 = "jpeg"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0049
            goto L_0x004b
        L_0x002e:
            java.lang.String r0 = "png"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0049
            goto L_0x004b
        L_0x0038:
            java.lang.String r0 = "jpg"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0049
            goto L_0x004b
        L_0x0041:
            java.lang.String r0 = "jpe"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x004b
        L_0x0049:
            r2 = 1
            goto L_0x004c
        L_0x004b:
            r2 = 0
        L_0x004c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.znc.a(java.lang.String):boolean");
    }
}
