package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.cobox.codec.metadata.MediaType;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoBoxMetadataExtractor.kt */
@SourceDebugExtension({"SMAP\nCoBoxMetadataExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBoxMetadataExtractor.kt\ncom/oplus/gallery/cobox/codec/metadata/impl/CoBoxMetadataExtractor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n1#2:223\n*E\n"})
/* loaded from: classes8.dex */
public final class u24 implements kzc {
    public static final String[] e = {"image/jpeg", "image/heic"};

    /* renamed from: a  reason: collision with root package name */
    public final Context f10625a;
    public final m24 b;
    public final s44 c;
    public final t24 d;

    /* compiled from: CoBoxMetadataExtractor.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10626a;

        static {
            int[] iArr = new int[MediaType.values().length];
            try {
                iArr[MediaType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaType.LIVE_PHOTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaType.AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MediaType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f10626a = iArr;
        }
    }

    public u24(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10625a = context;
        this.b = new m24(context);
        this.c = new s44(context);
        this.d = new t24(context);
    }

    @Override // com.oplus.aiunit.vision.kzc
    public final void P6(qyc qyc) {
        MediaType mediaType;
        Intrinsics.checkNotNullParameter(qyc, TtmlNode.TAG_METADATA);
        Object a2 = qyc.a("media-type");
        kzc kzc = null;
        if (a2 instanceof MediaType) {
            mediaType = (MediaType) a2;
        } else {
            mediaType = null;
        }
        if (mediaType == null) {
            mediaType = MediaType.UNKNOWN;
        }
        int i = a.f10626a[mediaType.ordinal()];
        if (i == 1) {
            kzc = this.b;
        } else if (i == 2) {
            kzc = this.c;
        } else if (i == 3) {
            kzc = this.d;
        } else if (!(i == 4 || i == 5)) {
            throw new NoWhenBranchMatchedException();
        }
        if (kzc != null) {
            kzc.P6(qyc);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.getClass();
        this.c.getClass();
        this.d.getClass();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0054, code lost:
        if (r0 == null) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005f, code lost:
        if (r0 == null) goto L_0x0061;
     */
    @Override // com.oplus.aiunit.vision.kzc
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.qyc g5(android.net.Uri r5, com.oplus.gallery.cobox.systemdependencies.asset.a r6) {
        /*
            r4 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "options"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r5.getPath()
            if (r0 == 0) goto L_0x001f
            r1 = 47
            java.lang.String r0 = kotlin.text.StringsKt.R(r0, r1)
            if (r0 == 0) goto L_0x001f
            java.lang.String r0 = kotlin.text.StringsKt.P(r0)
            goto L_0x0020
        L_0x001f:
            r0 = 0
        L_0x0020:
            if (r0 == 0) goto L_0x002b
            int r1 = r0.length()
            if (r1 != 0) goto L_0x0029
            goto L_0x002b
        L_0x0029:
            r1 = 0
            goto L_0x002c
        L_0x002b:
            r1 = 1
        L_0x002c:
            android.content.Context r2 = r4.f10625a
            if (r1 != 0) goto L_0x0057
            if (r0 == 0) goto L_0x0061
            java.util.Map<java.lang.String, java.lang.String> r1 = com.oplus.aiunit.vision.s0d.f9713a
            java.lang.String r1 = "extension"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r3 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.util.Map<java.lang.String, java.lang.String> r1 = com.oplus.aiunit.vision.s0d.f9713a
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0063
            goto L_0x0061
        L_0x0057:
            android.content.ContentResolver r0 = r2.getContentResolver()
            java.lang.String r0 = r0.getType(r5)
            if (r0 != 0) goto L_0x0063
        L_0x0061:
        */
        //  java.lang.String r0 = "*/*"
        /*
        L_0x0063:
            java.util.Map<java.lang.String, java.lang.String> r1 = com.oplus.aiunit.vision.s0d.f9713a
            java.lang.String r1 = "mimeType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r3 = "video/"
            boolean r3 = kotlin.text.StringsKt.K(r0, r3)
            if (r3 == 0) goto L_0x0076
            com.oplus.aiunit.vision.s44 r4 = r4.c
            goto L_0x009a
        L_0x0076:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.String r1 = "image/"
            boolean r1 = kotlin.text.StringsKt.K(r0, r1)
            if (r1 == 0) goto L_0x009f
            boolean r1 = r6.b()
            if (r1 != 0) goto L_0x0098
            java.lang.String[] r1 = com.oplus.aiunit.vision.u24.e
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 == 0) goto L_0x0098
            boolean r0 = com.oplus.aiunit.vision.xxd.a(r2, r5)
            if (r0 == 0) goto L_0x0098
            com.oplus.aiunit.vision.t24 r4 = r4.d
            goto L_0x009a
        L_0x0098:
            com.oplus.aiunit.vision.m24 r4 = r4.b
        L_0x009a:
            com.oplus.aiunit.vision.qyc r4 = r4.g5(r5, r6)
            return r4
        L_0x009f:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown mime type: "
            r6.<init>(r1)
            r6.append(r0)
            java.lang.String r0 = " for uri:"
            r6.append(r0)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u24.g5(android.net.Uri, com.oplus.gallery.cobox.systemdependencies.asset.a):com.oplus.aiunit.vision.qyc");
    }
}
