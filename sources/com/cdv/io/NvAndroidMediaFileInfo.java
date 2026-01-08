package com.cdv.io;

/* loaded from: classes5.dex */
public class NvAndroidMediaFileInfo {
    public static final int DYNAMIC_META_DATA_TYPE_DOLBYVISION = 2;
    public static final int DYNAMIC_META_DATA_TYPE_HDR10PLUS = 1;

    /* loaded from: classes5.dex */
    public static class MediaInfo {
        String mime;
        boolean hasVideoStream = false;
        long videoStreamDurationUs = 0;
        int height = 0;
        int width = 0;
        int rotation = 0;
        int frameRate = 0;
        int profile = -1;
        int level = -1;
        boolean hasAudioStream = false;
        long audioStreamDurationUs = 0;
        int channelCount = 0;
        int sampleRate = 0;
        int colorTransfer = 3;
        int dynamicMetaDataType = 0;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 14, insn: 0x0156: MOVE  (r7 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:73:0x0156
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public static com.cdv.io.NvAndroidMediaFileInfo.MediaInfo getMediaInfoFromFile(
/*
[349] Method generation error in method: com.cdv.io.NvAndroidMediaFileInfo.getMediaInfoFromFile(java.lang.String, android.content.Context, android.content.res.AssetManager, long, long):com.cdv.io.NvAndroidMediaFileInfo$MediaInfo, file: classes5.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r15v0 ??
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
