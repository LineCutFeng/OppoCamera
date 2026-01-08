package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UnpackZipProcessor.kt */
@SourceDebugExtension({"SMAP\nUnpackZipProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnpackZipProcessor.kt\ncom/oplus/gallery/framework/abilities/download/processor/UnpackZipProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
/* loaded from: classes9.dex */
public final class o5n extends u5i {
    public final a c;
    public final p5n d;
    public final boolean e;
    public final String f;
    public final String g;

    /* compiled from: UnpackZipProcessor.kt */
    /* loaded from: classes9.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final tt7 f7897a;
        public final tt7 b;
        public final tt7 c;
        public final tt7 d;
        public final tt7 e;

        public /* synthetic */ a(tt7 tt7) {
            this(tt7, null, null, null, null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f7897a, aVar.f7897a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2;
            int i3;
            int hashCode = this.f7897a.hashCode() * 31;
            int i4 = 0;
            tt7 tt7 = this.b;
            if (tt7 == null) {
                i = 0;
            } else {
                i = tt7.hashCode();
            }
            int i5 = (hashCode + i) * 31;
            tt7 tt72 = this.c;
            if (tt72 == null) {
                i2 = 0;
            } else {
                i2 = tt72.hashCode();
            }
            int i6 = (i5 + i2) * 31;
            tt7 tt73 = this.d;
            if (tt73 == null) {
                i3 = 0;
            } else {
                i3 = tt73.hashCode();
            }
            int i7 = (i6 + i3) * 31;
            tt7 tt74 = this.e;
            if (tt74 != null) {
                i4 = tt74.hashCode();
            }
            return i7 + i4;
        }

        public final String toString() {
            return "UnpackEntity(downloadZipFile=" + this.f7897a + ", modelDownloadUnzipFile=" + this.b + ", modelDownloadDecryptFile=" + this.c + ", modelComponentDir=" + this.d + ", modelDownloadDir=" + this.e + ')';
        }

        public a(tt7 tt7, tt7 tt72, tt7 tt73, tt7 tt74, tt7 tt75) {
            Intrinsics.checkNotNullParameter(tt7, "downloadZipFile");
            this.f7897a = tt7;
            this.b = tt72;
            this.c = tt73;
            this.d = tt74;
            this.e = tt75;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public o5n(com.oplus.aiunit.vision.o5n.a r3, java.lang.String r4, com.oplus.aiunit.vision.p5n r5, java.lang.String r6, int r7) {
        /*
            r2 = this;
            r0 = r7 & 4
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r5 = r1
        L_0x0006:
            r0 = r7 & 8
            if (r0 == 0) goto L_0x000c
            r0 = 1
            goto L_0x000d
        L_0x000c:
            r0 = 0
        L_0x000d:
            r7 = r7 & 16
            if (r7 == 0) goto L_0x0012
            r6 = r1
        L_0x0012:
            java.lang.String r7 = "unpackEntity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r7)
            java.lang.String r7 = "businessName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r7)
            r2.<init>(r4, r5)
            r2.c = r3
            r2.d = r5
            r2.e = r0
            r2.f = r6
            java.lang.String r3 = "UnpackZipProcessor"
            r2.g = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o5n.<init>(com.oplus.aiunit.vision.o5n$a, java.lang.String, com.oplus.aiunit.vision.p5n, java.lang.String, int):void");
    }

    public static ArrayList e(tt7 tt7, String str) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(Boolean.valueOf(arrayList.addAll(pv7.A(tt7.f(), str))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            tt7.d();
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.u5i
    public final String b() {
        return this.g;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x00d1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0166  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01c2  */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.u5i
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.c5i d() {
        /*
        // Method dump skipped, instructions count: 472
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o5n.d():com.oplus.aiunit.vision.c5i");
    }
}
