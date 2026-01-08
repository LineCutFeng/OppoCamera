package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.FileUtils;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.bv4;
import com.oplus.aiunit.vision.bw7;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.x2b;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: LegacyFileAccessImp.java */
/* loaded from: classes9.dex */
public final class cmb implements jaa {

    /* renamed from: a  reason: collision with root package name */
    public static volatile cmb f2897a;

    public static Uri i(String str, String str2, boolean z) {
        Object[] objArr;
        Uri uri;
        Throwable th;
        Cursor cursor;
        Exception e;
        int i;
        int i2;
        int i3 = 1;
        String t = a.t(str, true);
        String t2 = a.t(str2, true);
        if (!a.E(t) || a.E(t2)) {
            objArr = null;
        } else {
            objArr = 1;
        }
        Closeable closeable = null;
        r3 = null;
        r3 = null;
        Uri uri2 = null;
        if (objArr != null) {
            ContentValues a2 = xn.a("_data", str2);
            a2.put("relative_path", a.t(str2, true));
            a2.put("title", a.z(str2));
            a2.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_DISPLAY_NAME, a.m(str2));
            a2.put(GalleryOpenProvider.COLUMN_BUCKET_DISPLAY_NAME, a.h(str2));
            a2.put("bucket_id", a.d(str2));
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            a2.put("media_type", Integer.valueOf(i));
            x2b.a aVar = new x2b.a();
            aVar.f6623a = 3;
            if (z) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            aVar.b = i2;
            aVar.d = a.w(str2);
            aVar.f = new bmb(a2);
            uri = new x2b(aVar).a();
        } else {
            uri = null;
        }
        try {
            if (uri != null) {
                return uri;
            }
            try {
                ebi.a aVar2 = new ebi.a();
                aVar2.f6623a = 3;
                aVar2.b = 0;
                aVar2.f = new String[]{"_id"};
                aVar2.g = "_data = ? ";
                aVar2.h = new String[]{str2};
                aVar2.m = new e93();
                cursor = (Cursor) new ebi(aVar2).a();
                if (cursor != null) {
                    try {
                        if (cursor.moveToNext()) {
                            String valueOf = String.valueOf(cursor.getLong(0));
                            if (!z) {
                                i3 = 3;
                            }
                            uri2 = wnc.h(i3, str2, valueOf);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        kg8.o("FileAccessImp", "getUriFromMediaStore, fail ", e);
                        yfa.a(cursor);
                        uri = uri2;
                        return uri;
                    }
                }
            } catch (Exception e3) {
                e = e3;
                cursor = null;
            } catch (Throwable th2) {
                th = th2;
                yfa.a(closeable);
                throw th;
            }
            yfa.a(cursor);
            uri = uri2;
            return uri;
        } catch (Throwable th3) {
            closeable = uri;
            th = th3;
        }
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final InputStream a(Context context, yce yce) {
        tt7 tt7 = yce.f12496a;
        if (tt7 == null) {
            kg8.e("FileAccessImp", "getInputStream request == null || request.getFile() == null ", null);
            return null;
        } else if (tt7.e() && tt7.q()) {
            return new FileInputStream(tt7.b);
        } else {
            kg8.o("FileAccessImp", "[getInputStream], File does not exist, is not a file, or cannot be read", null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final ParcelFileDescriptor b(Context context, yce yce) {
        int i;
        tt7 tt7 = yce.f12496a;
        if (tt7 == null) {
            kg8.e("FileAccessImp", "openFile request == null || request.getFile() == null ", null);
            return null;
        }
        int i2 = yce.e;
        if (i2 == 1) {
            i = 536870912;
        } else if (i2 != 2) {
            i = 268435456;
        } else {
            i = 805306368;
        }
        return ParcelFileDescriptor.open(tt7.b, i);
    }

    @Override // com.oplus.aiunit.vision.jaa
    @Nullable
    public final bw7 c(Context context, bri bri) {
        tt7 tt7;
        tt7 tt72 = bri.f2484a;
        Uri uri = null;
        if (tt72 == null || (tt7 = bri.b) == null) {
            return null;
        }
        boolean y = pv7.y(tt72, tt7);
        String f = tt72.f();
        String a2 = bri.a();
        boolean booleanValue = bri.c.booleanValue();
        if (y) {
            uri = i(f, a2, booleanValue);
        }
        bw7.a aVar = new bw7.a();
        aVar.c = 1;
        aVar.d = tt7;
        aVar.f2553a = y;
        aVar.b = uri;
        return new bw7(aVar);
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final boolean d(Context context, rc5 rc5) {
        tt7 tt7 = rc5.f9366a;
        if (tt7 == null) {
            kg8.e("FileAccessImp", "delete file == null ", null);
            return false;
        } else if (tt7.e()) {
            return tt7.b.delete();
        } else {
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final ParcelFileDescriptor e(Context context, Uri uri) {
        if (context == null || uri == null) {
            return null;
        }
        try {
            return context.getContentResolver().openFileDescriptor(uri, "r");
        } catch (Throwable th) {
            kg8.n("FileAccessImp", "openFile, th = " + th);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final OutputStream f(Context context, yce yce) {
        tt7 tt7 = yce.f12496a;
        if (tt7 == null) {
            kg8.e("FileAccessImp", "getOutStream request == null || request.getFile() == null ", null);
            return null;
        } else if (tt7.e() && tt7.q()) {
            return new FileOutputStream(tt7.b);
        } else {
            kg8.o("FileAccessImp", "[getOutStream], File does not exist, is not a file, or cannot be read", null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final bw7 g(Context context, gjd gjd) {
        boolean z;
        tt7 tt7 = gjd.f4607a;
        if (tt7 == null) {
            kg8.e("FileAccessImp", "newCreateFile request == null || request.getFile() == null ", null);
            return null;
        }
        try {
            tt7 n = tt7.n();
            if (!n.e()) {
                n.x();
            }
            z = tt7.b();
        } catch (IOException e) {
            kg8.o("FileAccessImp", "newCreateFile ", e);
            z = false;
        }
        bw7.a aVar = new bw7.a();
        aVar.f2553a = z;
        aVar.c = 1;
        aVar.d = tt7;
        return new bw7(aVar);
    }

    @Override // com.oplus.aiunit.vision.jaa
    @Nullable
    public final bw7 h(Context context, bv4 bv4) {
        tt7 tt7;
        Throwable th;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        IOException e;
        FileInputStream fileInputStream2 = null;
        tt7 tt72 = bv4.f2539a;
        if (tt72 == null || (tt7 = bv4.b) == null) {
            kg8.e("FileAccessImp", "copyFile srcRequest == null || targetRequest== null ", null);
            return null;
        }
        try {
            if (!tt72.e()) {
                kg8.K("FileAccessImp", "copyFile, srcFile not exist", null);
                yfa.c(null, null);
                return null;
            } else if (!pv7.r(tt7.n())) {
                kg8.K("FileAccessImp", "copyFile, targetFile mkdirs fail!", null);
                yfa.c(null, null);
                return null;
            } else {
                fileInputStream = new FileInputStream(tt72.b);
                try {
                    fileOutputStream = new FileOutputStream(tt7.b);
                    try {
                        try {
                            bv4.b bVar = bv4.h;
                            if (bVar != null) {
                                byte[] bArr = new byte[32768];
                                while (true) {
                                    int read = fileInputStream.read(bArr, 0, 32768);
                                    if (read == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, read);
                                    bVar.b(Long.valueOf((long) read));
                                }
                            } else {
                                FileUtils.copy(fileInputStream, fileOutputStream);
                            }
                            Uri i = i(tt72.f(), tt7.f(), bv4.d.booleanValue());
                            bw7.a aVar = new bw7.a();
                            aVar.f2553a = true;
                            aVar.b = i;
                            aVar.d = tt7;
                            aVar.c = 1;
                            bw7 bw7 = new bw7(aVar);
                            yfa.c(fileInputStream, fileOutputStream);
                            return bw7;
                        } catch (IOException e2) {
                            e = e2;
                            kg8.o("FileAccessImp", "copyFile, IOException e = " + e, null);
                            yfa.c(fileInputStream, fileOutputStream);
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        yfa.c(fileInputStream2, fileOutputStream);
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                    fileInputStream2 = fileInputStream;
                    yfa.c(fileInputStream2, fileOutputStream);
                    throw th;
                }
            }
        } catch (IOException e4) {
            e = e4;
            fileInputStream = null;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            yfa.c(fileInputStream2, fileOutputStream);
            throw th;
        }
    }
}
