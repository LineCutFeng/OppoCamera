package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gbj;
import com.oplus.aiunit.vision.na1;
import com.oplus.gallery.basebiz.R$array;
import com.oplus.gallery.foundation.exif.raw.b;
import java.nio.charset.StandardCharsets;

/* compiled from: EnhanceTextSaveFileTask.java */
/* loaded from: classes10.dex */
public final class o97 extends jke {
    public static final String[] C = zt4.f13129a.getResources().getStringArray(R$array.base_tagflags_prefixes);
    public final pil A;
    public final String B;

    public o97(pil pil, String str, Context context, Uri uri, String str2, gbj.a aVar) {
        super(context, new obj(new p1l(uri, pil.c), false, false, 100, pil.d.f2823a, str2), aVar);
        this.A = pil;
        this.B = str;
    }

    public static int n(Uri uri) {
        Cursor cursor;
        Throwable th;
        Exception e;
        long parseId = ContentUris.parseId(uri);
        Cursor cursor2 = null;
        try {
            if (parseId < 0) {
                kg8.o("EnhanceTextSaveFileTask", "getOrientation mediaId < 0", null);
                return 0;
            }
            try {
                ebi.a aVar = new ebi.a();
                aVar.f6623a = 0;
                aVar.b = 0;
                aVar.f = new String[]{"orientation"};
                aVar.g = "media_id = ? ";
                aVar.h = new String[]{String.valueOf(parseId)};
                aVar.m = new e93();
                cursor = (Cursor) new ebi(aVar).a();
                if (cursor != null) {
                    try {
                        if (cursor.moveToNext()) {
                            int i = cursor.getInt(cursor.getColumnIndexOrThrow("orientation"));
                            kg8.e("EnhanceTextSaveFileTask", "getOrientation orientation = " + i, null);
                            yfa.a(cursor);
                            return i;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        cursor2 = cursor;
                        kg8.o("EnhanceTextSaveFileTask", "getOrientation", e);
                        yfa.a(cursor2);
                        return 0;
                    } catch (Throwable th2) {
                        th = th2;
                        yfa.a(cursor);
                        throw th;
                    }
                }
                yfa.a(cursor);
            } catch (Exception e3) {
                e = e3;
            }
            return 0;
        } catch (Throwable th3) {
            th = th3;
            cursor = cursor2;
        }
    }

    @VisibleForTesting
    public static void o(b.c cVar) {
        byte[] bArr = cVar.I;
        if (bArr != null) {
            String trim = new String(bArr, StandardCharsets.US_ASCII).trim();
            long c = ae7.c(trim, C);
            if (c != -1) {
                if (trim.contains("_" + c)) {
                    String a2 = aw.a("_", c);
                    trim = trim.replace(a2, "_" + ((-29818881 & c) | 4096));
                }
            }
            cVar.F = trim;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gbj, com.oplus.aiunit.vision.na1.b
    @SuppressLint({"DefaultLocale"})
    public final /* bridge */ /* synthetic */ Bitmap b(na1.d dVar) {
        j();
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 14, insn: 0x0251: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:99:0x0251
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    @Override // com.oplus.aiunit.vision.gbj
    @android.annotation.SuppressLint({"DefaultLocale"})
    public final android.graphics.Bitmap j() {
        /*
        // Method dump skipped, instructions count: 654
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o97.j():android.graphics.Bitmap");
    }
}
