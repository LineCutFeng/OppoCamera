package com.oplus.gallery.business_lib.videoedit;

import android.content.Context;
import android.util.Size;
import androidx.collection.LruCache;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.rpc;
import com.oplus.aiunit.vision.ym4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MeicamVideoEditSpecEngine.kt */
@SourceDebugExtension({"SMAP\nMeicamVideoEditSpecEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeicamVideoEditSpecEngine.kt\ncom/oplus/gallery/business_lib/videoedit/MeicamVideoEditSpecEngine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1#2:269\n*E\n"})
/* loaded from: classes8.dex */
public final class b implements a {

    /* renamed from: a  reason: collision with root package name */
    public final LruCache<String, Boolean> f13722a = new LruCache<>(3);
    public final LruCache<String, a> b = new LruCache<>(3);
    public final LruCache<String, Integer> c = new LruCache<>(3);

    /* compiled from: MeicamVideoEditSpecEngine.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Size f13723a;
        public final float b;
        public final String c;
        public final long d;

        public a(Size size, float f, String str, long j) {
            Intrinsics.checkNotNullParameter(size, "size");
            Intrinsics.checkNotNullParameter(str, "codecMimeType");
            this.f13723a = size;
            this.b = f;
            this.c = str;
            this.d = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13723a, aVar.f13723a) && Float.compare(this.b, aVar.b) == 0 && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.d) + nl.b(this.c, ym4.a(this.b, this.f13723a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("NvsFileInfo(size=");
            sb.append(this.f13723a);
            sb.append(", fps=");
            sb.append(this.b);
            sb.append(", codecMimeType=");
            sb.append(this.c);
            sb.append(", duration=");
            return mu7.a(sb, this.d, ')');
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x007d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.gallery.business_lib.videoedit.b.a d(com.oplus.gallery.business_lib.videoedit.b r19, com.meicam.sdk.NvsStreamingContext r20, java.lang.String r21) {
        /*
            r0 = r19
            r1 = r21
            androidx.collection.LruCache<java.lang.String, com.oplus.gallery.business_lib.videoedit.b$a> r0 = r0.b
            java.lang.Object r2 = r0.get(r1)
            com.oplus.gallery.business_lib.videoedit.b$a r2 = (com.oplus.gallery.business_lib.videoedit.b.a) r2
            if (r2 != 0) goto L_0x0089
            long r2 = android.os.SystemClock.elapsedRealtime()
            r4 = 1
            r5 = r20
            com.meicam.sdk.NvsAVFileInfo r5 = r5.getAVFileInfo(r1, r4)
            r6 = 4
            r7 = 0
            java.lang.String r8 = "MeicamVideoEditSpecEngine"
            r9 = 3
            if (r5 != 0) goto L_0x0026
            com.oplus.gallery.business_lib.videoedit.h r4 = com.oplus.gallery.business_lib.videoedit.h.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r8, r9, r7, r4, r6)
            goto L_0x0034
        L_0x0026:
            int r10 = r5.getVideoStreamCount()
            if (r10 > 0) goto L_0x0036
            com.oplus.gallery.business_lib.videoedit.i r4 = new com.oplus.gallery.business_lib.videoedit.i
            r4.<init>(r5)
            com.oplus.aiunit.vision.kg8.s(r8, r9, r7, r4, r6)
        L_0x0034:
            r4 = r7
            goto L_0x0075
        L_0x0036:
            r10 = 0
            com.meicam.sdk.NvsSize r11 = r5.getVideoStreamDimension(r10)
            int r12 = r5.getVideoStreamRotation(r10)
            if (r12 == r4) goto L_0x004d
            if (r12 == r9) goto L_0x004d
            android.util.Size r4 = new android.util.Size
            int r12 = r11.width
            int r11 = r11.height
            r4.<init>(r12, r11)
            goto L_0x0056
        L_0x004d:
            android.util.Size r4 = new android.util.Size
            int r12 = r11.height
            int r11 = r11.width
            r4.<init>(r12, r11)
        L_0x0056:
            r14 = r4
            com.meicam.sdk.NvsRational r4 = r5.getVideoStreamFrameRate(r10)
            int r11 = r4.num
            float r11 = (float) r11
            int r4 = r4.den
            float r4 = (float) r4
            float r15 = r11 / r4
            int r4 = r5.getVideoStreamCodecType(r10)
            java.lang.String r16 = com.oplus.aiunit.vision.qxi.d(r4)
            com.oplus.gallery.business_lib.videoedit.b$a r4 = new com.oplus.gallery.business_lib.videoedit.b$a
            long r17 = r5.getDuration()
            r13 = r4
            r13.<init>(r14, r15, r16, r17)
        L_0x0075:
            if (r4 != 0) goto L_0x007d
            com.oplus.gallery.business_lib.videoedit.e r0 = com.oplus.gallery.business_lib.videoedit.e.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r8, r9, r7, r0, r6)
            goto L_0x0088
        L_0x007d:
            com.oplus.gallery.business_lib.videoedit.f r5 = new com.oplus.gallery.business_lib.videoedit.f
            r5.<init>(r4, r2)
            com.oplus.aiunit.vision.kg8.c(r8, r9, r5)
            r0.put(r1, r4)
        L_0x0088:
            r2 = r4
        L_0x0089:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.videoedit.b.d(com.oplus.gallery.business_lib.videoedit.b, com.meicam.sdk.NvsStreamingContext, java.lang.String):com.oplus.gallery.business_lib.videoedit.b$a");
    }

    @Override // com.oplus.gallery.business_lib.videoedit.a
    public final boolean a(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = (Boolean) rpc.f9565a.c(context, new d(this, str, context));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.videoedit.a
    public final boolean b(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = (Boolean) rpc.f9565a.c(context, new c(this, str));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.oplus.gallery.business_lib.videoedit.a
    public final a c(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        return (a) rpc.f9565a.c(context, new g(this, str));
    }
}
