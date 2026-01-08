package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.codec.language.Soundex;

/* compiled from: AIBestTakeDetectHelper.kt */
@SourceDebugExtension({"SMAP\nAIBestTakeDetectHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIBestTakeDetectHelper.kt\ncom/oplus/gallery/framework/abilities/scan2/flaw/besttake/AIBestTakeDetectHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,508:1\n1726#2,3:509\n12643#3,3:512\n12643#3,3:515\n12643#3,3:518\n*S KotlinDebug\n*F\n+ 1 AIBestTakeDetectHelper.kt\ncom/oplus/gallery/framework/abilities/scan2/flaw/besttake/AIBestTakeDetectHelper\n*L\n189#1:509,3\n410#1:512,3\n428#1:515,3\n446#1:518,3\n*E\n"})
/* loaded from: classes9.dex */
public final class i1 {

    /* compiled from: AIBestTakeDetectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.FloatRef $score;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.FloatRef floatRef) {
            super(0);
            this.$score = floatRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "atti score is score " + this.$score.element;
        }
    }

    /* compiled from: AIBestTakeDetectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ ub $faceInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(ub ubVar) {
            super(0);
            this.$faceInfo = ubVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[singleFiltrate] filter faceRect error. faceRect: " + this.$faceInfo.j();
        }
    }

    /* compiled from: AIBestTakeDetectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ ub $faceInfo;
        final /* synthetic */ Rect $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Rect rect, ub ubVar) {
            super(0);
            this.$it = rect;
            this.$faceInfo = ubVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[singleFiltrate] filter faceRect range error. faceRect: " + this.$it + " faceInfo.orgSize： " + this.$faceInfo.r() + Soundex.SILENT_MARKER + this.$faceInfo.q();
        }
    }

    /* compiled from: AIBestTakeDetectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ ub $faceInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(ub ubVar) {
            super(0);
            this.$faceInfo = ubVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[singleFiltrate] filter angle error. angle: [" + this.$faceInfo.t() + ", " + this.$faceInfo.w() + ", " + this.$faceInfo.s() + ']';
        }
    }

    /* compiled from: AIBestTakeDetectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ ub $faceInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ub ubVar) {
            super(0);
            this.$faceInfo = ubVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[singleFiltrate] filter faceQuality error. faceQuality: " + this.$faceInfo.i();
        }
    }

    /* compiled from: AIBestTakeDetectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $leftEyeVisible;
        final /* synthetic */ boolean $rightEyeVisible;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z, boolean z2) {
            super(0);
            this.$leftEyeVisible = z;
            this.$rightEyeVisible = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[singleFiltrate] filter one eyeVisible, leftEyeVisible: " + this.$leftEyeVisible + ", rightEyeVisible: " + this.$rightEyeVisible;
        }
    }

    /* compiled from: AIBestTakeDetectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $leftEyeVisible;
        final /* synthetic */ boolean $mouthVisible;
        final /* synthetic */ boolean $rightEyeVisible;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z, boolean z2, boolean z3) {
            super(0);
            this.$leftEyeVisible = z;
            this.$rightEyeVisible = z2;
            this.$mouthVisible = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[singleFiltrate] filter eyeVisible mouthVisible error. target leftEyeVisible: " + this.$leftEyeVisible + ", rightEyeVisible: " + this.$rightEyeVisible + ", mouthVisible: " + this.$mouthVisible;
        }
    }

    /* compiled from: AIBestTakeDetectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ ub $faceInfo;
        final /* synthetic */ boolean $mouthVisible;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ub ubVar, boolean z) {
            super(0);
            this.$faceInfo = ubVar;
            this.$mouthVisible = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[singleFiltrate] filter eyeOpenWidth error. target face open width " + this.$faceInfo.e() + " && " + this.$mouthVisible;
        }
    }

    /* compiled from: AIBestTakeDetectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ ub $faceInfo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(ub ubVar) {
            super(0);
            this.$faceInfo = ubVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[singleFiltrate] filter faceTotalAttiScore " + this.$faceInfo.k();
        }
    }

    /* compiled from: AIBestTakeDetectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $leftEyeVisible;
        final /* synthetic */ boolean $mouthVisible;
        final /* synthetic */ boolean $rightEyeVisible;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z, boolean z2, boolean z3) {
            super(0);
            this.$leftEyeVisible = z;
            this.$rightEyeVisible = z2;
            this.$mouthVisible = z3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[singleFiltrate] filter faceVisible error. leftEyeVisible: " + this.$leftEyeVisible + ", rightEyeVisible: " + this.$rightEyeVisible + ", mouthVisible: " + this.$mouthVisible;
        }
    }

    /* compiled from: AIBestTakeDetectHelper.kt */
    /* loaded from: classes9.dex */
    public static final class k extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[singleFiltrate] filter faceVisible error: "));
        }
    }

    public static float a(float f2, float f3, boolean z) {
        Ref.FloatRef floatRef = new Ref.FloatRef();
        if (z) {
            floatRef.element = Math.max(0.0f, (float) (((double) 1.0f) - (((double) (f2 / f3)) * 0.5d)));
        } else {
            floatRef.element = Math.max(0.0f, 1.0f - (f2 / f3));
        }
        kg8.x("AIBestTakeDetectHelper", 3, new a(floatRef));
        return floatRef.element;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: float[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public static ub b(z1a z1a, w15 w15) {
        float[] fArr;
        float[] fArr2;
        vm7 vm7 = new vm7(0, 0, 0.0f, 0, false, 0.0f, false, 0.0f, false, 0.0f, false, 0.0f, 0, 0, 0, 0, 0, false, 0.0f, false, 0.0f, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1, 511);
        faa faa = (faa) z1a.c(faa.class);
        th = 0;
        if (faa != null) {
            try {
                faa = faa.B2();
                vm7 = faa.a(w15);
                byte[] bArr = w15.r;
                if (bArr != null) {
                    fArr = faa.c(bArr);
                    Unit unit = Unit.INSTANCE;
                } else {
                    fArr = null;
                }
                AutoCloseableKt.closeFinally(faa, null);
                fArr2 = fArr;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return l22.a(w15, vm7, fArr2);
    }

    public static float c(ub ubVar, ub ubVar2) {
        boolean z;
        float abs = Math.abs(ubVar2.t() - ubVar.t());
        float abs2 = Math.abs(ubVar2.w() - ubVar.w());
        float abs3 = Math.abs(ubVar2.s() - ubVar.s());
        boolean z2 = true;
        float a2 = a(abs, 60.0f, true);
        if (Math.abs(ubVar2.w()) > Math.abs(ubVar.w())) {
            z = true;
        } else {
            z = false;
        }
        float a3 = a(abs2, 60.0f, z);
        if (Math.abs(ubVar2.s()) <= Math.abs(ubVar.s())) {
            z2 = false;
        }
        return ubVar.f() + ((float) (((((double) a(abs3, 30.0f, z2)) * 0.4d) + (((double) a3) * 0.4d) + (((double) a2) * 0.2d)) * ((double) 3)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x01ae A[Catch: all -> 0x027f, TryCatch #0 {all -> 0x027f, blocks: (B:3:0x0011, B:5:0x001a, B:7:0x0022, B:10:0x002b, B:12:0x0040, B:14:0x004d, B:17:0x0056, B:18:0x0059, B:20:0x0062, B:25:0x006f, B:27:0x007d, B:29:0x008b, B:32:0x009b, B:34:0x00a3, B:36:0x00ac, B:42:0x00bd, B:45:0x00c8, B:48:0x00d6, B:51:0x00dc, B:53:0x00ec, B:58:0x00f5, B:59:0x00f7, B:60:0x00fa, B:64:0x0106, B:67:0x010d, B:70:0x0113, B:72:0x0123, B:77:0x012c, B:78:0x012e, B:79:0x0131, B:83:0x013d, B:86:0x0144, B:89:0x014a, B:91:0x015a, B:96:0x0163, B:97:0x0165, B:98:0x0168, B:107:0x0180, B:112:0x018f, B:115:0x019a, B:117:0x01a5, B:119:0x01ae, B:122:0x01c5, B:124:0x01d3, B:127:0x01e2, B:130:0x01ec, B:136:0x0200, B:139:0x0217, B:142:0x0226, B:144:0x0239, B:147:0x0243, B:153:0x0252, B:155:0x025c, B:162:0x026d, B:164:0x0276), top: B:175:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:135:0x01ff A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x0200 A[Catch: all -> 0x027f, TryCatch #0 {all -> 0x027f, blocks: (B:3:0x0011, B:5:0x001a, B:7:0x0022, B:10:0x002b, B:12:0x0040, B:14:0x004d, B:17:0x0056, B:18:0x0059, B:20:0x0062, B:25:0x006f, B:27:0x007d, B:29:0x008b, B:32:0x009b, B:34:0x00a3, B:36:0x00ac, B:42:0x00bd, B:45:0x00c8, B:48:0x00d6, B:51:0x00dc, B:53:0x00ec, B:58:0x00f5, B:59:0x00f7, B:60:0x00fa, B:64:0x0106, B:67:0x010d, B:70:0x0113, B:72:0x0123, B:77:0x012c, B:78:0x012e, B:79:0x0131, B:83:0x013d, B:86:0x0144, B:89:0x014a, B:91:0x015a, B:96:0x0163, B:97:0x0165, B:98:0x0168, B:107:0x0180, B:112:0x018f, B:115:0x019a, B:117:0x01a5, B:119:0x01ae, B:122:0x01c5, B:124:0x01d3, B:127:0x01e2, B:130:0x01ec, B:136:0x0200, B:139:0x0217, B:142:0x0226, B:144:0x0239, B:147:0x0243, B:153:0x0252, B:155:0x025c, B:162:0x026d, B:164:0x0276), top: B:175:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:152:0x0251 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x0252 A[Catch: all -> 0x027f, TryCatch #0 {all -> 0x027f, blocks: (B:3:0x0011, B:5:0x001a, B:7:0x0022, B:10:0x002b, B:12:0x0040, B:14:0x004d, B:17:0x0056, B:18:0x0059, B:20:0x0062, B:25:0x006f, B:27:0x007d, B:29:0x008b, B:32:0x009b, B:34:0x00a3, B:36:0x00ac, B:42:0x00bd, B:45:0x00c8, B:48:0x00d6, B:51:0x00dc, B:53:0x00ec, B:58:0x00f5, B:59:0x00f7, B:60:0x00fa, B:64:0x0106, B:67:0x010d, B:70:0x0113, B:72:0x0123, B:77:0x012c, B:78:0x012e, B:79:0x0131, B:83:0x013d, B:86:0x0144, B:89:0x014a, B:91:0x015a, B:96:0x0163, B:97:0x0165, B:98:0x0168, B:107:0x0180, B:112:0x018f, B:115:0x019a, B:117:0x01a5, B:119:0x01ae, B:122:0x01c5, B:124:0x01d3, B:127:0x01e2, B:130:0x01ec, B:136:0x0200, B:139:0x0217, B:142:0x0226, B:144:0x0239, B:147:0x0243, B:153:0x0252, B:155:0x025c, B:162:0x026d, B:164:0x0276), top: B:175:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0123 A[Catch: all -> 0x027f, TryCatch #0 {all -> 0x027f, blocks: (B:3:0x0011, B:5:0x001a, B:7:0x0022, B:10:0x002b, B:12:0x0040, B:14:0x004d, B:17:0x0056, B:18:0x0059, B:20:0x0062, B:25:0x006f, B:27:0x007d, B:29:0x008b, B:32:0x009b, B:34:0x00a3, B:36:0x00ac, B:42:0x00bd, B:45:0x00c8, B:48:0x00d6, B:51:0x00dc, B:53:0x00ec, B:58:0x00f5, B:59:0x00f7, B:60:0x00fa, B:64:0x0106, B:67:0x010d, B:70:0x0113, B:72:0x0123, B:77:0x012c, B:78:0x012e, B:79:0x0131, B:83:0x013d, B:86:0x0144, B:89:0x014a, B:91:0x015a, B:96:0x0163, B:97:0x0165, B:98:0x0168, B:107:0x0180, B:112:0x018f, B:115:0x019a, B:117:0x01a5, B:119:0x01ae, B:122:0x01c5, B:124:0x01d3, B:127:0x01e2, B:130:0x01ec, B:136:0x0200, B:139:0x0217, B:142:0x0226, B:144:0x0239, B:147:0x0243, B:153:0x0252, B:155:0x025c, B:162:0x026d, B:164:0x0276), top: B:175:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0143 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0144 A[Catch: all -> 0x027f, TryCatch #0 {all -> 0x027f, blocks: (B:3:0x0011, B:5:0x001a, B:7:0x0022, B:10:0x002b, B:12:0x0040, B:14:0x004d, B:17:0x0056, B:18:0x0059, B:20:0x0062, B:25:0x006f, B:27:0x007d, B:29:0x008b, B:32:0x009b, B:34:0x00a3, B:36:0x00ac, B:42:0x00bd, B:45:0x00c8, B:48:0x00d6, B:51:0x00dc, B:53:0x00ec, B:58:0x00f5, B:59:0x00f7, B:60:0x00fa, B:64:0x0106, B:67:0x010d, B:70:0x0113, B:72:0x0123, B:77:0x012c, B:78:0x012e, B:79:0x0131, B:83:0x013d, B:86:0x0144, B:89:0x014a, B:91:0x015a, B:96:0x0163, B:97:0x0165, B:98:0x0168, B:107:0x0180, B:112:0x018f, B:115:0x019a, B:117:0x01a5, B:119:0x01ae, B:122:0x01c5, B:124:0x01d3, B:127:0x01e2, B:130:0x01ec, B:136:0x0200, B:139:0x0217, B:142:0x0226, B:144:0x0239, B:147:0x0243, B:153:0x0252, B:155:0x025c, B:162:0x026d, B:164:0x0276), top: B:175:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x015a A[Catch: all -> 0x027f, TryCatch #0 {all -> 0x027f, blocks: (B:3:0x0011, B:5:0x001a, B:7:0x0022, B:10:0x002b, B:12:0x0040, B:14:0x004d, B:17:0x0056, B:18:0x0059, B:20:0x0062, B:25:0x006f, B:27:0x007d, B:29:0x008b, B:32:0x009b, B:34:0x00a3, B:36:0x00ac, B:42:0x00bd, B:45:0x00c8, B:48:0x00d6, B:51:0x00dc, B:53:0x00ec, B:58:0x00f5, B:59:0x00f7, B:60:0x00fa, B:64:0x0106, B:67:0x010d, B:70:0x0113, B:72:0x0123, B:77:0x012c, B:78:0x012e, B:79:0x0131, B:83:0x013d, B:86:0x0144, B:89:0x014a, B:91:0x015a, B:96:0x0163, B:97:0x0165, B:98:0x0168, B:107:0x0180, B:112:0x018f, B:115:0x019a, B:117:0x01a5, B:119:0x01ae, B:122:0x01c5, B:124:0x01d3, B:127:0x01e2, B:130:0x01ec, B:136:0x0200, B:139:0x0217, B:142:0x0226, B:144:0x0239, B:147:0x0243, B:153:0x0252, B:155:0x025c, B:162:0x026d, B:164:0x0276), top: B:175:0x0011 }] */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean d(com.oplus.aiunit.vision.ub r16, com.oplus.aiunit.vision.ub r17, boolean r18) {
        /*
        // Method dump skipped, instructions count: 682
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.i1.d(com.oplus.aiunit.vision.ub, com.oplus.aiunit.vision.ub, boolean):boolean");
    }
}
