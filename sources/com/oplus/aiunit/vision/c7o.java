package com.oplus.aiunit.vision;

import com.airbnb.lottie.parser.moshi.JsonReader;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: XmpImageUtils.kt */
@SourceDebugExtension({"SMAP\nXmpImageUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XmpImageUtils.kt\ncom/oplus/gallery/foundation/xmp/XmpImageUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
/* loaded from: classes9.dex */
public final class c7o implements oan, v9a {

    /* renamed from: a  reason: collision with root package name */
    public static final c7o f2676a = new c7o();

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00e2, code lost:
        r10 = r1.f2252a;
        r7 = r10.length - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00e6, code lost:
        if (r7 <= 0) goto L_0x00fb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00ec, code lost:
        if (r10[r7] != 62) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00f4, code lost:
        if (r10[r7 - 1] == 63) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00f6, code lost:
        r7 = r7 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00f8, code lost:
        r7 = r7 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00fb, code lost:
        r7 = r10.length;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00fc, code lost:
        r7 = r7 - 29;
        r10 = new byte[r7];
        java.lang.System.arraycopy(r1.f2252a, 29, r10, 0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0104, code lost:
        r10 = com.oplus.aiunit.vision.k6o.a(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0109, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x010a, code lost:
        com.oplus.aiunit.vision.kg8.o("XmpReader", "extractXmpSegment - Fail to extract XMP segment", r10);
     */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x00e2 A[EDGE_INSN: B:87:0x00e2->B:50:0x00e2 ?: BREAK  , SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.erk b(java.io.InputStream r10) {
        /*
        // Method dump skipped, instructions count: 294
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.c7o.b(java.io.InputStream):com.oplus.aiunit.vision.erk");
    }

    @Override // com.oplus.aiunit.vision.oan
    public Object a(JsonReader jsonReader, float f) {
        return Integer.valueOf(Math.round(beb.d(jsonReader) * f));
    }

    @Override // com.oplus.aiunit.vision.v9a
    public boolean filter(Thread thread, Throwable th) {
        return true;
    }

    @Override // com.oplus.aiunit.vision.v9a
    public String getModuleVersion() {
        a6f.o.getClass();
        return String.valueOf(a6f.i);
    }

    @Override // com.oplus.aiunit.vision.v9a
    public void getKvProperties() {
    }
}
