package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.bri;
import com.oplus.gallery.foundation.exif.raw.b;
import com.oplus.gallery.foundation.fileaccess.extension.CloneMode;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExtKt;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* compiled from: HeifTranscodeJpegSaveFileTask.java */
/* loaded from: classes8.dex */
public final class cx9 extends cbj implements ecb<tt7> {
    public final String o;
    public final qlc p;

    /* compiled from: HeifTranscodeJpegSaveFileTask.java */
    /* loaded from: classes8.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3033a;

        static {
            int[] iArr = new int[Bitmap.CompressFormat.values().length];
            f3033a = iArr;
            try {
                iArr[Bitmap.CompressFormat.JPEG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3033a[Bitmap.CompressFormat.PNG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3033a[Bitmap.CompressFormat.WEBP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public cx9(Context context, qlc qlc, km9 km9) {
        super(context, qlc.e(), km9);
        this.p = qlc;
        this.o = qlc.w();
    }

    public static tt7 b(Context context, tt7 tt7, String str) {
        if (!tt7.e() || !tt7.p()) {
            return tt7;
        }
        if (tt7.d()) {
            return new tt7(d(context).b, str);
        }
        kg8.K("HeifTranscodeJpegSaveFileTask", "HeifTranscodingJpegTask, delete fail!", null);
        return tt7;
    }

    public static void c(FileInputStream fileInputStream, FileOutputStream fileOutputStream, int i, tt7 tt7, tt7 tt72, bw7 bw7) {
        tt7 tt73;
        boolean z = false;
        yfa.c(fileInputStream, fileOutputStream);
        if (i == 1) {
            z = true;
        }
        if (!z) {
            kg8.o("HeifTranscodeJpegSaveFileTask", "saveBitmap, Saving bitmap failed, delete pre-created file: " + tt7, null);
            if (tt7 != null && tt7.e() && tt7.q()) {
                tt7.d();
            }
            if (bw7 != null && !bw7.f2552a && (tt73 = bw7.e) != null && tt73.e()) {
                tt73.d();
            }
            kg8.G(3, "HeifTranscodeJpegSaveFileTask", " transcode failed deleteTmpFile: " + tt72);
            if (tt72 != null && tt72.e()) {
                tt72.d();
            }
            if (i == 0) {
                kg8.G(3, "HeifTranscodeJpegSaveFileTask", "transcode, TRANSCODE_CODE_INIT!");
            } else if (i == 2) {
                kg8.G(3, "HeifTranscodeJpegSaveFileTask", "transcode, ERROR_CODE_CONVERT_FAILED!");
            } else if (i == 3) {
                kg8.G(3, "HeifTranscodeJpegSaveFileTask", "transcode, ERROR_CODE_MIGRATE_META_AND_EXIF_FAILED!");
            } else if (i == 4) {
                kg8.G(3, "HeifTranscodeJpegSaveFileTask", "transcode, ERROR_CODE_RENAME_FAILED!");
            }
        }
    }

    public static tt7 d(Context context) {
        tt7 tt7 = new tt7(context.getExternalCacheDir() + "/edit/");
        if (!tt7.e()) {
            tt7.x();
        }
        return tt7;
    }

    public static bw7 g(Context context, tt7 tt7, tt7 tt72, ContentValues contentValues) {
        Boolean bool = Boolean.TRUE;
        tt7 J = com.oplus.gallery.standard_lib.file.utils.a.J(tt7, bool);
        bri.a aVar = new bri.a();
        aVar.f2485a = tt72;
        aVar.c = J;
        aVar.b = bool;
        aVar.e = contentValues;
        return pnc.e(context, new bri(aVar));
    }

    public static void j(Context context, bw7 bw7) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_pending", (Integer) 0);
        context.getContentResolver().update(bw7.c, contentValues, null, null);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0265  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x02a1 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x02ab  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02b4  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02bc  */
    @Override // com.oplus.aiunit.vision.ecb
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.tt7 e(com.oplus.aiunit.vision.fcb r18) {
        /*
        // Method dump skipped, instructions count: 743
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cx9.e(com.oplus.aiunit.vision.fcb):java.lang.Object");
    }

    public final ParcelFileDescriptor f(Uri uri, String str) {
        try {
            return this.f2712a.getContentResolver().openFileDescriptor(uri, str);
        } catch (FileNotFoundException e) {
            kg8.I("HeifTranscodeJpegSaveFileTask", "getFileDescriptorSafely, open fd fail:" + e.getMessage());
            return null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.oplus.aiunit.vision.cx9, com.oplus.aiunit.vision.cbj] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.net.Uri] */
    public final boolean h(tt7 tt7) {
        ParcelFileDescriptor parcelFileDescriptor;
        File file = tt7.b;
        if (file != null) {
            try {
                Uri fromFile = Uri.fromFile(file);
                Context context = this.f2712a;
                parcelFileDescriptor = new FileExtendedContainer();
                try {
                    FileExtendedContainerExtKt.setDataSource(parcelFileDescriptor, context, this.o, -1, OpenFileMode.MODE_READ);
                    boolean clone = parcelFileDescriptor.clone(context, fromFile, CloneMode.EXTENSION_ONLY);
                    kg8.A("HeifTranscodeJpegSaveFileTask", "migrateExtensionData clone files result: " + clone);
                } catch (Exception e) {
                    kg8.o("HeifTranscodeJpegSaveFileTask", "migrateExtensionData, exp: ", e);
                }
                yfa.a(parcelFileDescriptor);
                OpenFileMode openFileMode = OpenFileMode.MODE_READ_AND_WRITE;
                String mode = openFileMode.getMode();
                parcelFileDescriptor = this.b;
                parcelFileDescriptor = f(parcelFileDescriptor, mode);
                if (parcelFileDescriptor == null) {
                    return true;
                }
                b.c t = b.t(parcelFileDescriptor.getFileDescriptor());
                if (t == null) {
                    kg8.o("HeifTranscodeJpegSaveFileTask", "migrateExifData exifEntry is null.", null);
                    return true;
                }
                t.f13976a = String.valueOf((int) ahe.h(this.p.K()));
                parcelFileDescriptor = f(fromFile, openFileMode.getMode());
                if (parcelFileDescriptor == null) {
                    return true;
                }
                b.D(parcelFileDescriptor.getFileDescriptor(), t);
                return true;
            } finally {
                yfa.a(parcelFileDescriptor);
            }
        } else {
            kg8.G(3, "HeifTranscodeJpegSaveFileTask", "processMigrateMetaDataAndExif real file null");
            return false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 13, insn: 0x011b: MOVE  (r4 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:74:0x011a
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public final com.oplus.aiunit.vision.bw7 i(
/*
[349] Method generation error in method: com.oplus.aiunit.vision.cx9.i(android.content.Context, java.lang.String, com.oplus.aiunit.vision.tt7, java.lang.String, android.content.ContentValues):com.oplus.aiunit.vision.bw7, file: classes8.dex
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
