package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* compiled from: LocationReverseGeocodeImpl.kt */
@SourceDebugExtension({"SMAP\nLocationReverseGeocodeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationReverseGeocodeImpl.kt\ncom/oplus/gallery/business_lib/model/data/location/impl/LocationReverseGeocodeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n1#2:243\n*E\n"})
/* loaded from: classes8.dex */
public final class xyb extends wyb {
    public final Geocoder c;

    /* compiled from: LocationReverseGeocodeImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("lookupAddress, ");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xyb(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new Geocoder(context);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 1, insn: 0x00d0: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:34:0x00d0
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public static android.location.Address d(
/*
[213] Method generation error in method: com.oplus.aiunit.vision.xyb.d(byte[]):android.location.Address, file: classes8.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:228)
    	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:195)
    	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:344)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
    
*/

    public static String e(DataInputStream dataInputStream) {
        boolean z;
        String readUTF = dataInputStream.readUTF();
        Intrinsics.checkNotNull(readUTF);
        if (readUTF.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return readUTF;
        }
        return null;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:11:0x009a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.DataOutputStream, java.io.Closeable] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] f(android.location.Address r7) {
        /*
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: IOException -> 0x00a7, all -> 0x00a4
            r1.<init>()     // Catch: IOException -> 0x00a7, all -> 0x00a4
            java.io.DataOutputStream r2 = new java.io.DataOutputStream     // Catch: IOException -> 0x00a1, all -> 0x009c
            r2.<init>(r1)     // Catch: IOException -> 0x00a1, all -> 0x009c
            java.util.Locale r3 = r7.getLocale()     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r4 = r3.getLanguage()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r4)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r4 = r3.getCountry()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r4)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r3 = r3.getVariant()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r3 = r7.getSubThoroughfare()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r3 = r7.getThoroughfare()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            int r3 = r7.getMaxAddressLineIndex()     // Catch: IOException -> 0x009a, all -> 0x00b9
            r2.writeInt(r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            r4 = 0
        L_0x003a:
            if (r4 >= r3) goto L_0x0046
            java.lang.String r5 = r7.getAddressLine(r4)     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r5)     // Catch: IOException -> 0x009a, all -> 0x00b9
            int r4 = r4 + 1
            goto L_0x003a
        L_0x0046:
            java.lang.String r3 = r7.getFeatureName()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r3 = r7.getLocality()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r3 = r7.getAdminArea()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r3 = r7.getSubAdminArea()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r3 = r7.getSubLocality()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r3 = r7.getCountryName()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r3 = r7.getCountryCode()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r3 = r7.getPostalCode()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r3 = r7.getPhone()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r3)     // Catch: IOException -> 0x009a, all -> 0x00b9
            java.lang.String r7 = r7.getUrl()     // Catch: IOException -> 0x009a, all -> 0x00b9
            g(r2, r7)     // Catch: IOException -> 0x009a, all -> 0x00b9
            r2.flush()     // Catch: IOException -> 0x009a, all -> 0x00b9
            byte[] r7 = r1.toByteArray()     // Catch: IOException -> 0x009a, all -> 0x00b9
            com.oplus.aiunit.vision.yfa.a(r1)
            com.oplus.aiunit.vision.yfa.a(r2)
            return r7
        L_0x009a:
            r7 = move-exception
            goto L_0x00aa
        L_0x009c:
            r7 = move-exception
        L_0x009d:
            r6 = r1
            r1 = r0
            r0 = r6
            goto L_0x00bc
        L_0x00a1:
            r7 = move-exception
            r2 = r0
            goto L_0x00aa
        L_0x00a4:
            r7 = move-exception
            r1 = r0
            goto L_0x00bc
        L_0x00a7:
            r7 = move-exception
            r1 = r0
            r2 = r1
        L_0x00aa:
            java.lang.String r3 = "LocationReverseGeocodeImpl"
            java.lang.String r4 = "serializeAddress: "
            com.oplus.aiunit.vision.kg8.o(r3, r4, r7)     // Catch: all -> 0x00b9
            com.oplus.aiunit.vision.yfa.a(r1)
            com.oplus.aiunit.vision.yfa.a(r2)
            return r0
        L_0x00b9:
            r7 = move-exception
            r0 = r2
            goto L_0x009d
        L_0x00bc:
            com.oplus.aiunit.vision.yfa.a(r0)
            com.oplus.aiunit.vision.yfa.a(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xyb.f(android.location.Address):byte[]");
    }

    public static void g(DataOutputStream dataOutputStream, String str) {
        if (str == null) {
            dataOutputStream.writeUTF("");
        } else {
            dataOutputStream.writeUTF(str);
        }
    }

    @Override // com.oplus.aiunit.vision.wyb
    public final eq4 b(double d, double d2, int i) {
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        Address c = c(d, d2, i);
        iw8.j.getClass();
        eq4 eq4 = null;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl((eq4) BuildersKt__BuildersKt.runBlocking$default(null, new kw8(c, null), 1, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.o("GeoConfig", "convertToLegallyBlock: ", r4);
        }
        if (!Result.m105isFailureimpl(obj)) {
            eq4 = obj;
        }
        eq4 eq42 = eq4;
        kg8.c("LocationReverseGeocodeImpl", 5, new a(currentTimeMillis));
        return eq42;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: android.location.Address */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0241  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x024e  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0255  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x029d  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0265 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.wyb
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.location.Address c(double r50, double r52, int r54) {
        /*
        // Method dump skipped, instructions count: 672
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xyb.c(double, double, int):android.location.Address");
    }
}
