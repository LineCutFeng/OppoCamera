package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: GalleryScanUtils.java */
/* loaded from: classes9.dex */
public final class at8 {

    /* renamed from: a  reason: collision with root package name */
    public static final int f2072a = fo7.j("debug.gallery.scan.types", -1);
    public static final boolean b = fo7.h("debug.gallery.scan.label.update", false);
    public static final SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
    public static final boolean d = fo7.h("debug.gallery.scan.testmodel", false);
    public static final boolean e = fo7.h("debug.gallery.scan.normalpolicy", true);
    public static final boolean f = fo7.h("debug.gallery.scan.count.test", false);
    public static final boolean g = fo7.h("debug.gallery.scan.cost.time.test", false);
    public static final boolean h = fo7.h("debug.gallery.model.verify", false);
    public static final boolean i = fo7.h("debug.gallery.scan.recode.info", false);
    public static final long j;

    static {
        int i2 = 0;
        fo7.h("debug.gallery.label.test", false);
        int j2 = fo7.j("debug.gallery.face.max.cost.time", 0);
        if (j2 >= 0) {
            i2 = j2;
        }
        kg8.b("GalleryScanUtils", 3, "getMaxScanCostTimeTest, maxCostTimeMinutes: " + i2 + "minutes.");
        j = ((long) i2) * 60000;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 5, insn: 0x00a4: MOVE  (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:23:0x00a4
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public static java.lang.String a(
/*
[218] Method generation error in method: com.oplus.aiunit.vision.at8.a(android.content.Context):java.lang.String, file: classes9.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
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

    public static void b(Context context, String str, long j2, long j3) {
        float a2 = uul.a();
        boolean c2 = qz1.c(false);
        float a3 = qz1.a(context);
        boolean y = e01.c().y();
        StringBuilder sb = new StringBuilder();
        sb.append(c.format(new Date(System.currentTimeMillis())));
        sb.append(",");
        sb.append(str);
        sb.append(",");
        sb.append(y);
        sb.append(",");
        sb.append(a3);
        sb.append(",");
        sb.append(a2);
        sb.append(",");
        sb.append(c2);
        ogc.b(sb, ",", j2, ",");
        String a4 = tmc.a(sb, j3, "\n");
        if (context == null) {
            kg8.l("GalleryScanUtils", 3, "writeScanInfoToFile, context is null!", null);
        } else if (TextUtils.isEmpty(a4)) {
            kg8.l("GalleryScanUtils", 3, "writeScanInfoToFile, scanInfo is empty!", null);
        } else {
            tt7 h2 = tt7.h(context.getExternalFilesDir(null));
            if (h2 != null) {
                if (!pv7.r(h2)) {
                    kg8.G(3, "GalleryScanUtils", "writeScanInfoToFile, mkDir failed!");
                    return;
                }
                tt7 tt7 = new tt7(h2.f(), "scan_info.csv");
                if (!tt7.e() || !tt7.p() || tt7.d()) {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(tt7.b, true);
                        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
                        outputStreamWriter.write(a4);
                        outputStreamWriter.flush();
                        kg8.b("GalleryScanUtils", 3, "writeScanInfoToFile, success!");
                        outputStreamWriter.close();
                        fileOutputStream.close();
                    } catch (Exception e2) {
                        kg8.l("GalleryScanUtils", 3, "writeScanInfoToFile, e " + e2, null);
                    }
                } else {
                    kg8.G(3, "GalleryScanUtils", "writeScanInfoToFile, scanInfo file is a directory, but delete it failed!");
                }
            }
        }
    }
}
