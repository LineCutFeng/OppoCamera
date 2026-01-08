package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bv4;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.rc5;
import com.oplus.aiunit.vision.yce;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: BaseFileCopyProcessor.java */
/* loaded from: classes9.dex */
public abstract class kp1 {

    /* renamed from: a  reason: collision with root package name */
    public bv4.b f6414a;

    public static void f(boolean z, boolean z2, String str, ContentValues contentValues, Uri uri) {
        int i;
        ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
        if (z && z2) {
            arrayList.add(ContentProviderOperation.newDelete(MediaStore.Images.Media.EXTERNAL_CONTENT_URI).withSelection("_data = ? ", new String[]{str}).build());
        }
        ContentValues contentValues2 = new ContentValues();
        boolean z3 = false;
        contentValues2.put("is_pending", (Integer) 0);
        Integer asInteger = contentValues.getAsInteger("is_trashed");
        if (asInteger != null) {
            i = asInteger.intValue();
        } else {
            i = 0;
        }
        if (i == 1) {
            z3 = true;
        }
        if (z3) {
            contentValues2.put("is_trashed", (Integer) 1);
        }
        if (z) {
            contentValues2.put("relative_path", a.t(str, true));
            contentValues2.put("title", a.z(str));
            contentValues2.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, a.m(str));
        }
        arrayList.add(ContentProviderOperation.newUpdate(uri).withValues(contentValues2).build());
        zt4.f13129a.getContentResolver().applyBatch("media", arrayList);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(11:5|(1:7)(1:8)|9|(4:55|10|(1:12)(1:13)|14)|(2:16|(1:18)(6:19|22|23|52|24|(1:26)(5:27|28|54|29|(1:31)(5:32|(1:34)(4:35|36|50|37)|38|48|49))))(1:20)|21|22|23|52|24|(0)(0)) */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0164, code lost:
        r0 = e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x009d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009e A[Catch: OperationApplicationException | RemoteException | IllegalArgumentException -> 0x0164, TRY_LEAVE, TryCatch #1 {OperationApplicationException | RemoteException | IllegalArgumentException -> 0x0164, blocks: (B:24:0x0095, B:27:0x009e), top: B:52:0x0095 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.bw7 a(android.content.Context r22, com.oplus.aiunit.vision.tt7 r23, android.net.Uri r24, com.oplus.aiunit.vision.tt7 r25, @androidx.annotation.Nullable android.content.ContentValues r26, @androidx.annotation.Nullable java.lang.Boolean r27, boolean r28, boolean r29, com.oplus.aiunit.vision.e8i r30) {
        /*
        // Method dump skipped, instructions count: 416
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kp1.a(android.content.Context, com.oplus.aiunit.vision.tt7, android.net.Uri, com.oplus.aiunit.vision.tt7, android.content.ContentValues, java.lang.Boolean, boolean, boolean, com.oplus.aiunit.vision.e8i):com.oplus.aiunit.vision.bw7");
    }

    @Nullable
    public final bw7 b(@NonNull Context context, @NonNull tt7 tt7, Uri uri, @NonNull tt7 tt72, Uri uri2, ContentValues contentValues, boolean z, boolean z2) {
        FileOutputStream fileOutputStream;
        gjd.a aVar = new gjd.a();
        aVar.f4608a = tt72;
        aVar.d = uri2;
        aVar.b = contentValues;
        aVar.c = Boolean.valueOf(z2);
        bw7 a2 = gnc.a(context, new gjd(aVar));
        if (!a2.f2552a) {
            kg8.o(d(), "createAndCopySrcFile create file failed.", null);
            return a2;
        }
        FileInputStream e = e(context, uri, tt7);
        Uri uri3 = a2.c;
        boolean z3 = true;
        try {
            yce.a aVar2 = new yce.a();
            aVar2.b = 1;
            aVar2.d = uri3;
            fileOutputStream = (FileOutputStream) mh5.c(context, new yce(aVar2));
        } catch (FileNotFoundException e2) {
            kg8.e(d(), "openTargetFile FileNotFoundException: " + e2, null);
            fileOutputStream = null;
        }
        if (fileOutputStream != null && e != null) {
            try {
                int i = 32768;
                try {
                    byte[] bArr = new byte[32768];
                    while (true) {
                        int read = e.read(bArr, 0, i);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                        long j = (long) read;
                        bv4.b bVar = this.f6414a;
                        if (bVar != null) {
                            bVar.b(Long.valueOf(j));
                        }
                        i = 32768;
                    }
                } catch (IOException e3) {
                    kg8.e(d(), "writeFile IOException: " + e3, null);
                    yfa.c(e, fileOutputStream);
                    z3 = false;
                }
            } catch (Throwable th) {
                yfa.c(e, fileOutputStream);
                throw th;
            }
        }
        yfa.c(e, fileOutputStream);
        if (!z3) {
            rc5.a aVar3 = new rc5.a();
            aVar3.c = a2.c;
            aVar3.f9367a = tt72;
            x16.f(context, new rc5(aVar3));
        } else if (z) {
            c(context, uri, tt7);
        }
        a2.f2552a = z3;
        return a2;
    }

    public void c(Context context, @Nullable Uri uri, tt7 tt7) {
        rc5.a aVar = new rc5.a();
        aVar.c = uri;
        aVar.f9367a = tt7;
        x16.f(context, new rc5(aVar));
    }

    public abstract String d();

    @Nullable
    public FileInputStream e(Context context, @Nullable Uri uri, tt7 tt7) {
        try {
            yce.a aVar = new yce.a();
            aVar.b = 0;
            aVar.f12497a = tt7;
            aVar.d = uri;
            return (FileInputStream) mh5.b(context, new yce(aVar));
        } catch (FileNotFoundException e) {
            String d = d();
            kg8.d(d, "openSrcFile openSrcFile: " + e);
            return null;
        }
    }

    public final boolean g(ContentValues contentValues, @Nullable String str) {
        long j;
        if (TextUtils.isEmpty(str)) {
            kg8.K(d(), "updateModifyTime fail, pendingOrTrashedFilePath is empty", null);
            return false;
        }
        Long asLong = contentValues.getAsLong(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
        if (asLong == null || asLong.longValue() <= 0) {
            j = 0;
        } else {
            j = asLong.longValue();
        }
        if (j <= 0) {
            return true;
        }
        pv7.x(j, str);
        return true;
    }
}
