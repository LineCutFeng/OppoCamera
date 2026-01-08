package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.oplus.aiunit.vision.bv4;
import com.oplus.aiunit.vision.bw7;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: FileStreamAccessImp.kt */
/* loaded from: classes9.dex */
public final class hw7 implements jaa {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy<hw7> f5248a = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) a.INSTANCE);

    /* compiled from: FileStreamAccessImp.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<hw7> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final hw7 invoke() {
            return new hw7();
        }
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final InputStream a(Context context, yce yce) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final ParcelFileDescriptor b(Context context, yce yce) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final bw7 c(Context context, bri bri) {
        Intrinsics.checkNotNullParameter(bri, "renameRequest");
        long currentTimeMillis = System.currentTimeMillis();
        tt7 tt7 = bri.b;
        if (tt7.e() && bri.f) {
            tt7.d();
        }
        tt7 tt72 = bri.f2484a;
        Intrinsics.checkNotNullExpressionValue(tt72, "getSrcFile(...)");
        tt7 tt73 = bri.b;
        Intrinsics.checkNotNullExpressionValue(tt73, "getTargetFile(...)");
        bw7 i = i(tt72, tt73, false, false, null);
        if (bri.g) {
            bri.f2484a.d();
        }
        StringBuilder sb = new StringBuilder("renameTo: cost = ");
        kg8 kg8 = kg8.f6299a;
        d61.b(currentTimeMillis, sb, "FileStreamAccessImp", 5);
        return i;
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final boolean d(Context context, rc5 rc5) {
        return false;
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final ParcelFileDescriptor e(Context context, Uri uri) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final OutputStream f(Context context, yce yce) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final bw7 g(Context context, gjd gjd) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.jaa
    public final bw7 h(Context context, bv4 bv4) {
        if (bv4.f2539a == null || bv4.b == null) {
            return null;
        }
        s6o.b();
        tt7 tt7 = bv4.f2539a;
        Intrinsics.checkNotNullExpressionValue(tt7, "getSrcFile(...)");
        tt7 tt72 = bv4.b;
        Intrinsics.checkNotNullExpressionValue(tt72, "getTargetFile(...)");
        return i(tt7, tt72, bv4.j, bv4.k, bv4.h);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.io.Closeable[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: java.io.Closeable[] */
    /* JADX DEBUG: Multi-variable search result rejected for r11v5, resolved type: java.io.RandomAccessFile */
    /* JADX WARN: Multi-variable type inference failed */
    public final bw7 i(tt7 tt7, tt7 tt72, boolean z, boolean z2, bv4.b bVar) {
        RandomAccessFile randomAccessFile;
        Object obj;
        Object obj2;
        Throwable th;
        Object obj3;
        FileChannel fileChannel;
        Exception e;
        RandomAccessFile randomAccessFile2;
        long j;
        try {
            File file = tt7.b;
            File file2 = tt72.b;
            FileChannel fileChannel2 = null;
            try {
                randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    randomAccessFile2 = new RandomAccessFile(file, "r");
                } catch (Exception e2) {
                    e = e2;
                    fileChannel = null;
                    obj3 = null;
                } catch (Throwable th2) {
                    th = th2;
                    obj2 = null;
                    obj = null;
                    yfa.c(fileChannel2, obj2, obj, randomAccessFile);
                    throw th;
                }
                try {
                    fileChannel = randomAccessFile2.getChannel();
                    try {
                        fileChannel2 = randomAccessFile.getChannel();
                        long size = fileChannel.size();
                        ByteBuffer allocate = ByteBuffer.allocate(65536);
                        if (size >= 2147483647L || z || z2) {
                            for (int read = fileChannel.read(allocate); read != -1; read = fileChannel.read(allocate)) {
                                allocate.flip();
                                fileChannel2.write(allocate);
                                long j2 = (long) read;
                                if (bVar != null) {
                                    bVar.b(Long.valueOf(j2));
                                }
                                allocate.clear();
                            }
                        } else {
                            long j3 = 131072;
                            long j4 = 0;
                            while (size != j4) {
                                long j5 = size - j4;
                                if (j5 < j3) {
                                    j = j5;
                                } else {
                                    j = j3;
                                }
                                fileChannel.transferTo(j4, j, fileChannel2);
                                if (bVar != null) {
                                    bVar.b(Long.valueOf(j));
                                }
                                j4 += j;
                                j3 = j;
                            }
                        }
                        bw7.a aVar = new bw7.a();
                        aVar.f2553a = true;
                        aVar.d = tt72;
                        bw7 bw7 = new bw7(aVar);
                        yfa.c(randomAccessFile2, fileChannel, fileChannel2, randomAccessFile);
                        return bw7;
                    } catch (Exception e3) {
                        e = e3;
                        obj3 = randomAccessFile2;
                        kg8.K("FileStreamAccessImp", "copyFile failed: ", e);
                        if (file2.exists()) {
                            file2.delete();
                        }
                        bw7.a aVar2 = new bw7.a();
                        aVar2.f2553a = false;
                        aVar2.e = "Exception";
                        bw7 bw72 = new bw7(aVar2);
                        yfa.c(obj3, fileChannel, fileChannel2, randomAccessFile);
                        return bw72;
                    }
                } catch (Exception e4) {
                    e = e4;
                    fileChannel = null;
                    obj3 = randomAccessFile2;
                } catch (Throwable th3) {
                    th = th3;
                    obj2 = null;
                    obj = null;
                    fileChannel2 = randomAccessFile2;
                    yfa.c(fileChannel2, obj2, obj, randomAccessFile);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                fileChannel = null;
                randomAccessFile = null;
                obj3 = null;
            } catch (Throwable th4) {
                th = th4;
                obj2 = null;
                obj = null;
                randomAccessFile = null;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
