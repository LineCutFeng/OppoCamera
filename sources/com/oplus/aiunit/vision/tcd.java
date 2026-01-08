package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;

/* compiled from: MultiProcessSpUtil.java */
/* loaded from: classes9.dex */
public final class tcd {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f10289a = {"value"};
    public static final Context b = zt4.f13129a;

    public static boolean a(String str, boolean z) {
        String b2 = b(str, "boolean");
        if (b2 == null) {
            return z;
        }
        return Boolean.parseBoolean(b2);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 0, insn: 0x0066: MOVE  (r8 I:??[OBJECT, ARRAY]) = (r0 I:??[OBJECT, ARRAY]), block:B:23:0x0065
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public static java.lang.String b(
/*
[107] Method generation error in method: com.oplus.aiunit.vision.tcd.b(java.lang.String, java.lang.String):java.lang.String, file: classes9.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v0 ??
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

    public static void c(Context context, String str, dn9 dn9) {
        et4.a(context, Uri.parse("content://com.oplus.gallery.multiprocess.sharepreference/boolean/" + str), true, dn9);
    }

    public static synchronized void d(Boolean bool, String str) {
        synchronized (tcd.class) {
            ContentResolver contentResolver = b.getContentResolver();
            Uri parse = Uri.parse("content://com.oplus.gallery.multiprocess.sharepreference/boolean/" + str);
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", bool);
            try {
                contentResolver.update(parse, contentValues, null, null);
            } catch (Exception e) {
                kg8.o("MultiProcessSpUtil", "save Boolean found exception", e);
            }
        }
    }

    public static synchronized void e(String str) {
        synchronized (tcd.class) {
            ContentResolver contentResolver = b.getContentResolver();
            Uri parse = Uri.parse("content://com.oplus.gallery.multiprocess.sharepreference/string/KEY_ACCOUNT_INFO");
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", str);
            try {
                contentResolver.update(parse, contentValues, null, null);
            } catch (Exception e) {
                kg8.o("MultiProcessSpUtil", "save String found exception", e);
            }
        }
    }
}
