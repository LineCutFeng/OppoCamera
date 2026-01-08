package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: SearchClassifier.kt */
@SourceDebugExtension({"SMAP\nSearchClassifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchClassifier.kt\ncom/oplus/gallery/framework/abilities/search/utils/SearchClassifier\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,138:1\n37#2,2:139\n37#2,2:141\n*S KotlinDebug\n*F\n+ 1 SearchClassifier.kt\ncom/oplus/gallery/framework/abilities/search/utils/SearchClassifier\n*L\n95#1:139,2\n136#1:141,2\n*E\n"})
/* loaded from: classes9.dex */
public final class wij {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f11711a;
    public String[] b;
    public final hyb c;
    @JvmField
    public final r65 d;

    public wij(Context context) {
        this.c = new hyb(context);
        this.d = new r65(context);
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        this.f11711a = xxb.f(context2);
    }

    public final void a(int i, String str) {
        String[] strArr;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "keywords");
        if (i == 8 || i == 16 || i == 32 || i == 128) {
            strArr = new String[]{str};
        } else {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            if (xxb.d(context)) {
                String[] strArr2 = (String[]) yj3.b("\\s+", str, 0).toArray(new String[0]);
                ArrayList arrayList = new ArrayList();
                if (strArr2.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    for (String str2 : strArr2) {
                        if (!arrayList.contains(str2)) {
                            arrayList.add(str2);
                        }
                    }
                    if (!arrayList.contains(str) && !(StringsKt__StringsKt.contains$default(str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, false, 2, (Object) null))) {
                        arrayList.add(str);
                    }
                }
                StringBuffer stringBuffer = new StringBuffer();
                if (arrayList.size() > 0) {
                    stringBuffer.append((String) arrayList.get(0));
                    arrayList.remove(0);
                }
                StringBuffer stringBuffer2 = new StringBuffer();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    stringBuffer2.append((String) arrayList.get(i2));
                    stringBuffer2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                }
                int lastIndexOf = stringBuffer2.lastIndexOf(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                if (lastIndexOf != -1) {
                    stringBuffer2.deleteCharAt(lastIndexOf);
                }
                arrayList.clear();
                String stringBuffer3 = stringBuffer.toString();
                Intrinsics.checkNotNullExpressionValue(stringBuffer3, "toString(...)");
                if (!TextUtils.isEmpty(stringBuffer3)) {
                    arrayList.add(stringBuffer3);
                }
                String stringBuffer4 = stringBuffer2.toString();
                Intrinsics.checkNotNullExpressionValue(stringBuffer4, "toString(...)");
                if (!TextUtils.isEmpty(stringBuffer4)) {
                    arrayList.add(stringBuffer4);
                }
                strArr = (String[]) arrayList.toArray(new String[0]);
            } else {
                strArr = new String[]{str};
            }
        }
        this.b = strArr;
    }

    public final boolean b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, VideoUtils.STRING_VIDEO_ASPECT_RATIO_ORIGINAL);
        if (this.f11711a) {
            Intrinsics.checkNotNull(str2);
            return StringsKt__StringsKt.contains$default(str, str2, false, 2, (Object) null);
        }
        Intrinsics.checkNotNull(str2);
        return StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null);
    }

    public final String[] c() {
        String[] strArr;
        String[] strArr2 = this.b;
        if (strArr2 == null || (strArr = (String[]) strArr2.clone()) == null) {
            return new String[0];
        }
        return strArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:118:0x03bf, code lost:
        if (r3 != -1) goto L_0x044b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x03c7, code lost:
        r3 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x03c8, code lost:
        r12 = com.oplus.aiunit.vision.va3.d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x03ca, code lost:
        if (r3 >= 0) goto L_0x03ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x03cc, code lost:
        r13 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x03ce, code lost:
        r13 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x03d0, code lost:
        r12 = r12.c(r13, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x03d4, code lost:
        if (r3 == -1) goto L_0x03da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x03d6, code lost:
        if (r12 == -1) goto L_0x03de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x03da, code lost:
        if (r12 == -1) goto L_0x03de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x03dc, code lost:
        r3 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x03de, code lost:
        r12 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x03df, code lost:
        r13 = com.oplus.aiunit.vision.va3.c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x03e1, code lost:
        if (r12 >= 0) goto L_0x03e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x03e3, code lost:
        r14 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x03e5, code lost:
        r14 = r12 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x03e7, code lost:
        r13 = r13.c(r14, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x03eb, code lost:
        if (r12 == -1) goto L_0x03f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x03ed, code lost:
        if (r13 == -1) goto L_0x03f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x03f0, code lost:
        if (r13 == -1) goto L_0x03f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x03f2, code lost:
        r12 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x03f4, code lost:
        r0 = r0.f11162a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x03f6, code lost:
        if (r2 <= 0) goto L_0x040f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x03f8, code lost:
        r10 = com.oplus.aiunit.vision.va3.c(r2, r3, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x03fc, code lost:
        if (r10 >= r2) goto L_0x040f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x03fe, code lost:
        r10 = r0.a(r1.substring(r10 + 1, r2));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x040c, code lost:
        if (com.oplus.aiunit.vision.r65.d(r10) != false) goto L_0x0410;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x040f, code lost:
        r10 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0410, code lost:
        if (r3 <= 0) goto L_0x0429;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x0412, code lost:
        r13 = com.oplus.aiunit.vision.va3.c(r3, r2, r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x0416, code lost:
        if (r13 >= r3) goto L_0x0429;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x0418, code lost:
        r13 = r0.a(r1.substring(r13 + 1, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x0426, code lost:
        if (com.oplus.aiunit.vision.r65.c(r13) != false) goto L_0x042a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x0429, code lost:
        r13 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x042a, code lost:
        if (r12 <= 0) goto L_0x0443;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x042c, code lost:
        r2 = com.oplus.aiunit.vision.va3.c(r12, r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0430, code lost:
        if (r2 >= r12) goto L_0x0443;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x0432, code lost:
        r0 = r0.a(r1.substring(r2 + 1, r12));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x0440, code lost:
        if (com.oplus.aiunit.vision.r65.b(r10, r13, r0) != false) goto L_0x0444;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x0443, code lost:
        r0 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x0444, code lost:
        if (r10 > 0) goto L_0x0454;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0446, code lost:
        if (r13 > 0) goto L_0x0454;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0448, code lost:
        if (r0 <= 0) goto L_0x044b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0454, code lost:
        r2 = new com.oplus.aiunit.vision.r65.b();
        r3 = new java.lang.StringBuffer();
        r12 = new java.lang.StringBuffer();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x0464, code lost:
        if (r10 <= -1) goto L_0x047a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:167:0x0466, code lost:
        r3.append("-%Y");
        r12.append(java.lang.String.format(java.util.Locale.ENGLISH, "-%04d", java.lang.Integer.valueOf(r10)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x047a, code lost:
        if (r13 <= 0) goto L_0x0490;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:169:0x047c, code lost:
        r3.append("-%m");
        r12.append(java.lang.String.format(java.util.Locale.ENGLISH, "-%02d", java.lang.Integer.valueOf(r13)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x0490, code lost:
        if (r0 <= 0) goto L_0x04a6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:171:0x0492, code lost:
        r3.append("-%d");
        r12.append(java.lang.String.format(java.util.Locale.ENGLISH, "-%02d", java.lang.Integer.valueOf(r0)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:0x04ac, code lost:
        if (r3.length() <= 1) goto L_0x04b1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x04ae, code lost:
        r3.delete(0, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x04b5, code lost:
        if (r12.length() <= 1) goto L_0x04ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:0x04b7, code lost:
        r12.delete(0, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:0x04ba, code lost:
        r10 = r24;
        r2.c = com.oplus.aiunit.vision.v83.a(r3.toString(), r10, r12.toString(), r7);
        r0 = r2;
        r12 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:327:0x07f6, code lost:
        if (com.oplus.aiunit.vision.r65.d(r0) == false) goto L_0x093d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:335:0x0823, code lost:
        if (com.oplus.aiunit.vision.r65.c(r0) == false) goto L_0x093d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:356:0x08a3, code lost:
        if (com.oplus.aiunit.vision.r65.b(r11, r5, r4) == false) goto L_0x093d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:270:0x06df  */
    /* JADX WARNING: Removed duplicated region for block: B:286:0x071b  */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x0736  */
    /* JADX WARNING: Removed duplicated region for block: B:297:0x074c  */
    /* JADX WARNING: Removed duplicated region for block: B:298:0x0755  */
    /* JADX WARNING: Removed duplicated region for block: B:361:0x08b3 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:365:0x08c8  */
    /* JADX WARNING: Removed duplicated region for block: B:367:0x08e2  */
    /* JADX WARNING: Removed duplicated region for block: B:369:0x08f8  */
    /* JADX WARNING: Removed duplicated region for block: B:372:0x0916  */
    /* JADX WARNING: Removed duplicated region for block: B:375:0x091f  */
    /* JADX WARNING: Removed duplicated region for block: B:380:0x0940  */
    /* JADX WARNING: Removed duplicated region for block: B:430:0x0a49 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:435:0x0a61  */
    /* JADX WARNING: Removed duplicated region for block: B:437:0x0a77  */
    /* JADX WARNING: Removed duplicated region for block: B:439:0x0a8d  */
    /* JADX WARNING: Removed duplicated region for block: B:442:0x0aa9  */
    /* JADX WARNING: Removed duplicated region for block: B:445:0x0ab2  */
    /* JADX WARNING: Removed duplicated region for block: B:448:0x0ac5  */
    /* JADX WARNING: Removed duplicated region for block: B:471:0x0662 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.mjk d(java.lang.String r27) {
        /*
        // Method dump skipped, instructions count: 2966
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wij.d(java.lang.String):com.oplus.aiunit.vision.mjk");
    }
}
