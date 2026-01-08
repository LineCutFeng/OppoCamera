package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.widget.Toast;
import com.google.crypto.tink.BinaryKeysetReader;
import com.google.crypto.tink.CleartextKeysetHandle;
import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.KeysetReader;
import com.oplus.gallery.foundation.exif.raw.a;
import com.oplus.supertext.ostatic.R$string;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: AppsECIESUtil.kt */
/* loaded from: classes9.dex */
public final class w51 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f11559a = {"_id", "media_type"};

    @JvmStatic
    @SuppressLint({"ClipboardManagerDetector"})
    public static final void a(Context context, String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "str");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager clipboardManager = (ClipboardManager) systemService;
        try {
            Result.Companion companion = Result.Companion;
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (TextUtils.isEmpty(str)) {
            Toast.makeText(context, R$string.super_text_copy_empty, 0).show();
            return;
        }
        Toast.makeText(context, R$string.oppo_copy_finish, 0).show();
        obj = Result.m99constructorimpl(Unit.INSTANCE);
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            c0c.b("DeepLinkUtils", "copyLink error=" + r2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Long] */
    public static boolean b(InputStream inputStream, tqk tqk, tqk tqk2) {
        long j;
        int i;
        int i2;
        if (inputStream == null) {
            kg8.o("ImageInfoUtils", "findTiffHeader() - No stream", null);
            return false;
        }
        try {
            od7 od7 = new od7(inputStream, 0);
            boolean z = inputStream instanceof FileInputStream;
            long j2 = 0;
            if (z) {
                j = ((FileInputStream) inputStream).getChannel().position();
            } else {
                if (inputStream.markSupported()) {
                    inputStream.mark(Integer.MAX_VALUE);
                }
                j = 0;
            }
            byte[] bArr = new byte[4099];
            long j3 = 0;
            while (true) {
                if (j3 == j2) {
                    i2 = od7.read(bArr, 0, 4096);
                    i = i2;
                } else {
                    int read = od7.read(bArr, 3, 4096);
                    i = read;
                    i2 = read + 3;
                }
                for (int i3 = 0; i3 < i2 - 3; i3++) {
                    if (e(bArr, i3, tqk2)) {
                        tqk.f10475a = Long.valueOf(j3 + j);
                        if (z) {
                            ((FileInputStream) inputStream).getChannel().position(j);
                        } else {
                            inputStream.reset();
                        }
                        od7.close();
                        return true;
                    }
                    j3++;
                }
                if (i < 4096) {
                    if (z) {
                        ((FileInputStream) inputStream).getChannel().position(j);
                    } else {
                        inputStream.reset();
                    }
                    od7.close();
                    return false;
                }
                for (int i4 = 0; i4 < 3; i4++) {
                    bArr[i4] = bArr[i2 - (3 - i4)];
                }
                j2 = 0;
            }
        } catch (Throwable th) {
            kg8.o("ImageInfoUtils", "findTiffHeader() - Unknown error", th);
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003a, code lost:
        if (r2 != false) goto L_0x003e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean c(java.io.InputStream r8) {
        /*
            r0 = 0
            boolean r1 = r8 instanceof java.io.FileInputStream     // Catch: all -> 0x0064
            r2 = 2
            if (r1 == 0) goto L_0x0012
            r3 = r8
            java.io.FileInputStream r3 = (java.io.FileInputStream) r3     // Catch: all -> 0x0064
            java.nio.channels.FileChannel r3 = r3.getChannel()     // Catch: all -> 0x0064
            long r3 = r3.position()     // Catch: all -> 0x0064
            goto L_0x001e
        L_0x0012:
            boolean r3 = r8.markSupported()     // Catch: all -> 0x0064
            r4 = 0
            if (r3 == 0) goto L_0x001d
            r8.mark(r2)     // Catch: all -> 0x0064
        L_0x001d:
            r3 = r4
        L_0x001e:
            byte[] r5 = new byte[r2]     // Catch: all -> 0x0037
            int r6 = r8.read(r5)     // Catch: all -> 0x0037
            if (r6 != r2) goto L_0x003d
            byte r2 = r5[r0]     // Catch: all -> 0x0037
            r6 = 255(0xff, float:3.57E-43)
            r2 = r2 & r6
            r7 = 1
            if (r2 != r6) goto L_0x0039
            byte r2 = r5[r7]     // Catch: all -> 0x0037
            r2 = r2 & r6
            r5 = 216(0xd8, float:3.03E-43)
            if (r2 != r5) goto L_0x0039
            r2 = r7
            goto L_0x003a
        L_0x0037:
            r2 = move-exception
            goto L_0x004e
        L_0x0039:
            r2 = r0
        L_0x003a:
            if (r2 == 0) goto L_0x003d
            goto L_0x003e
        L_0x003d:
            r7 = r0
        L_0x003e:
            if (r1 == 0) goto L_0x004a
            java.io.FileInputStream r8 = (java.io.FileInputStream) r8     // Catch: all -> 0x0064
            java.nio.channels.FileChannel r8 = r8.getChannel()     // Catch: all -> 0x0064
            r8.position(r3)     // Catch: all -> 0x0064
            goto L_0x004d
        L_0x004a:
            r8.reset()     // Catch: all -> 0x0064
        L_0x004d:
            return r7
        L_0x004e:
            if (r1 == 0) goto L_0x005c
            java.io.FileInputStream r8 = (java.io.FileInputStream) r8     // Catch: all -> 0x005a
            java.nio.channels.FileChannel r8 = r8.getChannel()     // Catch: all -> 0x005a
            r8.position(r3)     // Catch: all -> 0x005a
            goto L_0x0063
        L_0x005a:
            r8 = move-exception
            goto L_0x0060
        L_0x005c:
            r8.reset()     // Catch: all -> 0x005a
            goto L_0x0063
        L_0x0060:
            r2.addSuppressed(r8)     // Catch: all -> 0x0064
        L_0x0063:
            throw r2     // Catch: all -> 0x0064
        L_0x0064:
            r8 = move-exception
            java.lang.String r1 = "ImageInfoUtils"
            java.lang.String r2 = "isJfifHeader() - Unknown error"
            com.oplus.aiunit.vision.kg8.o(r1, r2, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.w51.c(java.io.InputStream):boolean");
    }

    public static boolean d(InputStream inputStream, tqk tqk) {
        long j;
        boolean z;
        try {
            boolean z2 = inputStream instanceof FileInputStream;
            if (z2) {
                j = ((FileInputStream) inputStream).getChannel().position();
            } else {
                if (inputStream.markSupported()) {
                    inputStream.mark(4);
                }
                j = 0;
            }
            byte[] bArr = new byte[4];
            if (inputStream.read(bArr) != 4 || !e(bArr, 0, tqk)) {
                z = false;
            } else {
                z = true;
            }
            if (z2) {
                ((FileInputStream) inputStream).getChannel().position(j);
            } else {
                inputStream.reset();
            }
            return z;
        } catch (Throwable th) {
            kg8.o("ImageInfoUtils", "isTiffHeader() - Unknown error", th);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Boolean] */
    public static boolean e(byte[] bArr, int i, tqk tqk) {
        if (bArr.length >= 4) {
            if (i < 0) {
                i = 0;
            }
            if (i > bArr.length - 4) {
                i = bArr.length - 4;
            }
            byte b = bArr[i];
            if ((b == 77 || b == 73) && bArr[i + 1] == b) {
                if (b == 77) {
                    if (bArr[i + 2] == 0 && bArr[i + 3] == 42) {
                        tqk.f10475a = Boolean.FALSE;
                        return true;
                    }
                } else if (bArr[i + 2] == 42 && bArr[i + 3] == 0) {
                    tqk.f10475a = Boolean.TRUE;
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static final byte[] f(byte[] bArr, byte[] bArr2) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        Intrinsics.checkNotNullParameter(bArr2, "publicKey");
        KeysetReader withBytes = BinaryKeysetReader.withBytes(bArr2);
        Intrinsics.checkNotNullExpressionValue(withBytes, "withBytes(...)");
        KeysetHandle read = CleartextKeysetHandle.read(withBytes);
        Intrinsics.checkNotNullExpressionValue(read, "read(...)");
        Object primitive = read.getPrimitive(HybridEncrypt.class);
        Intrinsics.checkNotNullExpressionValue(primitive, "getPrimitive(...)");
        byte[] bytes = "tink_ecies".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return ((HybridEncrypt) primitive).encrypt(bArr, bytes);
    }

    /* JADX WARN: Type inference failed for: r4v11, types: [T, java.lang.Long] */
    public static a g(InputStream inputStream) {
        long j;
        boolean z;
        if (inputStream == null) {
            kg8.o("ImageInfoUtils", "readPhotoMetadata() - No stream to check", null);
            return null;
        }
        try {
            boolean z2 = inputStream instanceof FileInputStream;
            if (z2) {
                j = ((FileInputStream) inputStream).getChannel().position();
            } else {
                if (inputStream.markSupported()) {
                    inputStream.mark(Integer.MAX_VALUE);
                }
                j = 0;
            }
            tqk tqk = new tqk(0L);
            tqk tqk2 = new tqk(Boolean.FALSE);
            boolean d = d(inputStream, tqk2);
            if (d) {
                tqk.f10475a = Long.valueOf(j);
            } else {
                if (!c(inputStream) || !b(inputStream, tqk, tqk2)) {
                    z = false;
                } else {
                    z = true;
                }
                d = z;
            }
            if (d) {
                long longValue = ((Long) tqk.f10475a).longValue() - j;
                long skip = inputStream.skip(longValue);
                if (skip != longValue) {
                    kg8.o("ImageInfoUtils", "readPhotoMetadata() -headerOffset = " + longValue + ",actual skippedBytes = " + skip, null);
                }
                a aVar = new a(inputStream);
                if (z2) {
                    ((FileInputStream) inputStream).getChannel().position(j);
                } else {
                    inputStream.reset();
                }
                return aVar;
            }
            if (z2) {
                ((FileInputStream) inputStream).getChannel().position(j);
            } else {
                inputStream.reset();
            }
            return null;
        } catch (Throwable th) {
            kg8.o("ImageInfoUtils", "readPhotoMetadata() - Unknown error", th);
            return null;
        }
    }

    public static a h(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            a g = g(fileInputStream);
            fileInputStream.close();
            return g;
        } catch (Throwable unused) {
            kg8.o("ImageInfoUtils", "readPhotoMetadata() - Fail to read file", null);
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        fue fue;
        Cursor cursor = (Cursor) obj;
        ArrayList arrayList = new ArrayList();
        if (cursor == null) {
            kg8.o("MediaItemPathListConvert", "convert cursor is null!", null);
        } else if (cursor.getCount() <= 0) {
            kg8.K("MediaItemPathListConvert", "convert cursor is empty!", null);
        } else {
            while (cursor.moveToNext()) {
                int i = cursor.getInt(0);
                if (cursor.getInt(1) == 1) {
                    fue = uvb.q0.c(i);
                } else {
                    fue = lxb.n0.c(i);
                }
                Intrinsics.checkNotNull(fue);
                arrayList.add(fue);
            }
        }
        return arrayList;
    }
}
