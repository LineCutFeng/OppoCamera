package com.oplus.aiunit.vision;

import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: MpfInfo.kt */
/* loaded from: classes9.dex */
public final class bad {
    public static final Logger d = Logger.getLogger("MpfInfo");

    /* renamed from: a  reason: collision with root package name */
    public c f2277a;
    public d b;
    public e c;

    /* compiled from: MpfInfo.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static bad a(List list) {
            Intrinsics.checkNotNullParameter(list, "imageInfos");
            if (list.isEmpty()) {
                bad.d.warning("MpfInfo, imageInfos list must not empty");
                return null;
            }
            bad bad = new bad();
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            Intrinsics.checkNotNullExpressionValue(byteOrder, "BIG_ENDIAN");
            bad.f2277a = new c(bad, byteOrder, 8);
            d dVar = new d(bad);
            dVar.f2280a = 3;
            dVar.b = "0100";
            dVar.c = list.size();
            dVar.e = null;
            dVar.f = null;
            dVar.d = 50;
            bad.b = dVar;
            e eVar = new e(bad);
            eVar.f2281a = new ArrayList();
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                cad cad = (cad) obj;
                b bVar = new b(bad);
                if (i == 0) {
                    bVar.f2278a = dad.i;
                } else {
                    bVar.f2278a = cad.f2696a;
                }
                bVar.b = cad.c;
                bVar.c = cad.b;
                List<b> list2 = eVar.f2281a;
                if (list2 != null) {
                    list2.add(bVar);
                }
                i = i2;
            }
            bad.c = eVar;
            return bad;
        }
    }

    /* compiled from: MpfInfo.kt */
    /* loaded from: classes9.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        public byte[] f2278a;
        public int b;
        public int c;
        public short d;
        public short e;
        public final /* synthetic */ bad f;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b(bad bad) {
            Intrinsics.checkNotNullParameter(bad, "this$0");
            this.f = bad;
        }

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder("\n                    MPEntry(\n                    typeCode=");
            byte[] bArr = this.f2278a;
            if (bArr == null) {
                str = null;
            } else {
                str = Arrays.toString(bArr);
                Intrinsics.checkNotNullExpressionValue(str, "toString(this)");
            }
            sb.append((Object) str);
            sb.append(", \n                    imageSize=");
            sb.append(this.b);
            sb.append(", \n                    imageDataOffset=");
            sb.append(this.c);
            sb.append(",\n                    entryNo1=");
            sb.append((int) this.d);
            sb.append(", \n                    entryNo2=");
            return cic.a(sb, this.e, "\n                    )");
        }
    }

    /* compiled from: MpfInfo.kt */
    /* loaded from: classes9.dex */
    public final class c {

        /* renamed from: a  reason: collision with root package name */
        public final ByteOrder f2279a;
        public final int b;

        public c(bad bad, ByteOrder byteOrder, int i) {
            Intrinsics.checkNotNullParameter(bad, "this$0");
            Intrinsics.checkNotNullParameter(byteOrder, "mpEndian");
            this.f2279a = byteOrder;
            this.b = i;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MPFHeader(\n                mpEndian=");
            sb.append(this.f2279a);
            sb.append(", \n                offsetOfFirstIFD=");
            return cic.a(sb, this.b, "\n                )");
        }
    }

    /* compiled from: MpfInfo.kt */
    /* loaded from: classes9.dex */
    public final class d {

        /* renamed from: a  reason: collision with root package name */
        public short f2280a;
        public String b;
        public int c = -1;
        public int d;
        public byte[] e;
        public byte[] f;
        public int g;
        public final /* synthetic */ bad h;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public d(bad bad) {
            Intrinsics.checkNotNullParameter(bad, "this$0");
            this.h = bad;
        }

        public final String toString() {
            String str;
            StringBuilder sb = new StringBuilder("MPFIndexIFD(\n                count=");
            sb.append((int) this.f2280a);
            sb.append(", \n                version=");
            sb.append((Object) this.b);
            sb.append(", \n                numberOfImages=");
            sb.append(this.c);
            sb.append(", \n                entryOffset=");
            sb.append(this.d);
            sb.append(",\n                individualImageUniqueIdList=");
            byte[] bArr = this.e;
            String str2 = null;
            if (bArr == null) {
                str = null;
            } else {
                str = Arrays.toString(bArr);
                Intrinsics.checkNotNullExpressionValue(str, "toString(this)");
            }
            sb.append((Object) str);
            sb.append(", \n                totalNumberOfCapturedFrames=");
            byte[] bArr2 = this.f;
            if (bArr2 != null) {
                str2 = Arrays.toString(bArr2);
                Intrinsics.checkNotNullExpressionValue(str2, "toString(this)");
            }
            sb.append((Object) str2);
            sb.append(", \n                offsetOfNextIFD=");
            return cic.a(sb, this.g, "\n                )");
        }
    }

    /* compiled from: MpfInfo.kt */
    /* loaded from: classes9.dex */
    public final class e {

        /* renamed from: a  reason: collision with root package name */
        public List<b> f2281a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public e(bad bad) {
            Intrinsics.checkNotNullParameter(bad, "this$0");
        }

        public final String toString() {
            return irl.a(new StringBuilder("MPFValue(mpEntries="), this.f2281a, ')');
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0172  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0183  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0185  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x01b3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] a() {
        /*
        // Method dump skipped, instructions count: 587
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bad.a():byte[]");
    }

    public final String toString() {
        return StringsKt.trimIndent("\n            MPFData(\n            " + this.f2277a + ", \n            " + this.b + ", \n            " + this.c + "\n            )");
    }
}
