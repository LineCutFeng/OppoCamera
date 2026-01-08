package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.EncodeStrategy;

/* compiled from: BitmapEncoder.java */
/* loaded from: classes5.dex */
public final class t32 implements oxi<Bitmap> {
    public static final sie<Integer> b = sie.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");
    public static final sie<Bitmap.CompressFormat> c = new sie<>("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, sie.e);
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final k61 f10195a;

    public t32(@NonNull k61 k61) {
        this.f10195a = k61;
    }

    @Override // com.oplus.aiunit.vision.oxi
    @NonNull
    public final EncodeStrategy a(@NonNull uie uie) {
        return EncodeStrategy.TRANSFORMED;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 6, insn: 0x00b9: MOVE  (r7 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:34:0x00b9
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    @Override // com.oplus.aiunit.vision.l77
    public final boolean b(
/*
[195] Method generation error in method: com.oplus.aiunit.vision.t32.b(java.lang.Object, java.io.File, com.oplus.aiunit.vision.uie):boolean, file: classes5.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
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
}
