package com.oplus.aiunit.vision;

import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.profileinstaller.ProfileVerifier;
import com.google.android.material.internal.ViewUtils;
import com.oplus.gallery.foundation.exif.oplus.OplusExifInvalidFormatException;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TimeZone;
import kotlin.UShort;

/* compiled from: OplusExifInterface.java */
@Deprecated
/* loaded from: classes9.dex */
public final class ahe {
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int k;
    public static final int o;
    public static final int p0;
    public static final HashSet<Short> v1;

    /* renamed from: a  reason: collision with root package name */
    public zge f1933a = new zge(w1);
    public SparseIntArray b = null;
    public static final int c = d(0, 256);
    public static final int d = d(0, 257);
    public static final int e = d(0, 258);
    public static final int f = d(0, 259);
    public static final int g = d(0, 262);
    public static final int h = d(0, 270);
    public static final int i = d(0, 271);
    public static final int j = d(0, 272);
    public static final int l = d(0, 274);
    public static final int m = d(0, 277);
    public static final int n = d(0, 278);
    public static final int p = d(0, 282);
    public static final int q = d(0, 283);
    public static final int r = d(0, 284);
    public static final int s = d(0, 296);
    public static final int t = d(0, 301);
    public static final int u = d(0, 305);
    public static final int v = d(0, 306);
    public static final int w = d(0, 315);
    public static final int x = d(0, 318);
    public static final int y = d(0, 319);
    public static final int z = d(0, 529);
    public static final int A = d(0, 530);
    public static final int B = d(0, 531);
    public static final int C = d(0, 532);
    public static final int D = d(0, -32104);
    public static final int I = d(2, -32102);
    public static final int J = d(2, -32099);
    public static final int K = d(2, -30686);
    public static final int L = d(2, -30684);
    public static final int M = d(2, -30681);
    public static final int N = d(2, -30680);
    public static final int O = d(2, -28672);
    public static final int P = d(2, -28669);
    public static final int Q = d(2, -28668);
    public static final int R = d(2, -28655);
    public static final int S = d(2, -28415);
    public static final int T = d(2, -28414);
    public static final int U = d(2, -28159);
    public static final int V = d(2, -28158);
    public static final int W = d(2, -28157);
    public static final int X = d(2, -28156);
    public static final int Y = d(2, -28155);
    public static final int Z = d(2, -28154);
    public static final int a0 = d(2, -28153);
    public static final int b0 = d(2, -28152);
    public static final int c0 = d(2, -28151);
    public static final int d0 = d(2, -28150);
    public static final int e0 = d(2, -28140);
    public static final int f0 = d(2, -28036);
    public static final int g0 = d(2, -28026);
    public static final int h0 = d(2, -28016);
    public static final int i0 = d(2, -28015);
    public static final int j0 = d(2, -28014);
    public static final int k0 = d(2, -24576);
    public static final int l0 = d(2, -24575);
    public static final int m0 = d(2, -24574);
    public static final int n0 = d(2, -24573);
    public static final int o0 = d(2, -24572);
    public static final int q0 = d(2, -24053);
    public static final int r0 = d(2, -24052);
    public static final int s0 = d(2, -24050);
    public static final int t0 = d(2, -24049);
    public static final int u0 = d(2, -24048);
    public static final int v0 = d(2, -24044);
    public static final int w0 = d(2, -24043);
    public static final int x0 = d(2, -24041);
    public static final int y0 = d(2, -23808);
    public static final int z0 = d(2, -23807);
    public static final int A0 = d(2, -23806);
    public static final int B0 = d(2, -23551);
    public static final int C0 = d(2, -23550);
    public static final int D0 = d(2, -23549);
    public static final int E0 = d(2, -23548);
    public static final int F0 = d(2, -23547);
    public static final int G0 = d(2, -23546);
    public static final int H0 = d(2, -23545);
    public static final int I0 = d(2, -23544);
    public static final int J0 = d(2, -23543);
    public static final int K0 = d(2, -23542);
    public static final int L0 = d(2, -23541);
    public static final int M0 = d(2, -23540);
    public static final int N0 = d(2, -23520);
    public static final int O0 = d(2, -23502);
    public static final int P0 = d(2, -23501);
    public static final int Q0 = d(2, -23500);
    public static final int R0 = d(4, 0);
    public static final int S0 = d(4, 1);
    public static final int T0 = d(4, 2);
    public static final int U0 = d(4, 3);
    public static final int V0 = d(4, 4);
    public static final int W0 = d(4, 5);
    public static final int X0 = d(4, 6);
    public static final int Y0 = d(4, 7);
    public static final int Z0 = d(4, 8);
    public static final int a1 = d(4, 9);
    public static final int b1 = d(4, 10);
    public static final int c1 = d(4, 11);
    public static final int d1 = d(4, 12);
    public static final int e1 = d(4, 13);
    public static final int f1 = d(4, 14);
    public static final int g1 = d(4, 15);
    public static final int h1 = d(4, 16);
    public static final int i1 = d(4, 17);
    public static final int j1 = d(4, 18);
    public static final int k1 = d(4, 19);
    public static final int l1 = d(4, 20);
    public static final int m1 = d(4, 23);
    public static final int n1 = d(4, 24);
    public static final int o1 = d(4, 25);
    public static final int p1 = d(4, 26);
    public static final int q1 = d(4, 27);
    public static final int r1 = d(4, 28);
    public static final int s1 = d(4, 29);
    public static final int t1 = d(4, 30);
    public static final int u1 = d(3, 1);
    public static final ByteOrder w1 = ByteOrder.BIG_ENDIAN;

    static {
        int d2 = d(0, 273);
        k = d2;
        int d3 = d(0, 279);
        o = d3;
        int d4 = d(0, -30871);
        E = d4;
        int d5 = d(0, -30683);
        F = d5;
        int d6 = d(1, 513);
        G = d6;
        int d7 = d(1, 514);
        H = d7;
        int d8 = d(2, -24571);
        p0 = d8;
        HashSet<Short> hashSet = new HashSet<>();
        v1 = hashSet;
        hashSet.add(Short.valueOf((short) d5));
        hashSet.add(Short.valueOf((short) d4));
        hashSet.add(Short.valueOf((short) d6));
        hashSet.add(Short.valueOf((short) d8));
        hashSet.add(Short.valueOf((short) d2));
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet2.add(Short.valueOf((short) -1));
        hashSet2.add(Short.valueOf((short) d7));
        hashSet2.add(Short.valueOf((short) d3));
    }

    public ahe() {
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd");
        Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static int d(int i2, short s2) {
        return (i2 << 16) | (s2 & UShort.MAX_VALUE);
    }

    public static int g(int[] iArr) {
        if (iArr.length == 0) {
            return 0;
        }
        int[] iArr2 = hhe.d;
        int i2 = 0;
        for (int i3 = 0; i3 < 5; i3++) {
            int length = iArr.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    break;
                }
                if (iArr2[i3] == iArr[i4]) {
                    i2 |= 1 << i3;
                    break;
                }
                i4++;
            }
        }
        return i2;
    }

    public static short h(int i2) {
        int i3 = i2 % 360;
        if (i3 < 0) {
            i3 += 360;
        }
        if (i3 < 90) {
            return 1;
        }
        if (i3 < 180) {
            return 6;
        }
        if (i3 < 270) {
            return 3;
        }
        return 8;
    }

    public final ehe a(int i2, Object obj) {
        boolean z2;
        Object[] objArr;
        byte b;
        long j2;
        int i3;
        int i4;
        int i5 = i2 >>> 16;
        int i6 = j().get(i2);
        if (!(i6 == 0 || obj == null)) {
            short s2 = (short) ((i6 >> 16) & 255);
            int i7 = i6 & 65535;
            boolean z3 = false;
            if (i7 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int[] iArr = hhe.d;
            int i8 = i6 >>> 24;
            int i9 = 0;
            while (true) {
                if (i9 >= 5) {
                    objArr = null;
                    break;
                }
                if (i5 == iArr[i9] && ((i8 >> i9) & 1) == 1) {
                    objArr = 1;
                    break;
                }
                i9++;
            }
            if (objArr != null) {
                ehe ehe = new ehe((short) i2, s2, i7, i5, z2);
                if (obj instanceof Short) {
                    z3 = ehe.i(((Short) obj).shortValue() & UShort.MAX_VALUE);
                } else if (obj instanceof String) {
                    z3 = ehe.j((String) obj);
                } else if (obj instanceof int[]) {
                    z3 = ehe.l((int[]) obj);
                } else if (obj instanceof long[]) {
                    z3 = ehe.m((long[]) obj);
                } else if (obj instanceof she) {
                    z3 = ehe.n(new she[]{(she) obj});
                } else if (obj instanceof she[]) {
                    z3 = ehe.n((she[]) obj);
                } else if (obj instanceof byte[]) {
                    z3 = ehe.k((byte[]) obj);
                } else if (obj instanceof Integer) {
                    z3 = ehe.i(((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    z3 = ehe.m(new long[]{((Long) obj).longValue()});
                } else if (obj instanceof Byte) {
                    z3 = ehe.k(new byte[]{((Byte) obj).byteValue()});
                } else if (obj instanceof Short[]) {
                    Short[] shArr = (Short[]) obj;
                    int[] iArr2 = new int[shArr.length];
                    for (int i10 = 0; i10 < shArr.length; i10++) {
                        Short sh = shArr[i10];
                        if (sh == null) {
                            i4 = 0;
                        } else {
                            i4 = sh.shortValue() & UShort.MAX_VALUE;
                        }
                        iArr2[i10] = i4;
                    }
                    z3 = ehe.l(iArr2);
                } else if (obj instanceof Integer[]) {
                    Integer[] numArr = (Integer[]) obj;
                    int[] iArr3 = new int[numArr.length];
                    for (int i11 = 0; i11 < numArr.length; i11++) {
                        Integer num = numArr[i11];
                        if (num == null) {
                            i3 = 0;
                        } else {
                            i3 = num.intValue();
                        }
                        iArr3[i11] = i3;
                    }
                    z3 = ehe.l(iArr3);
                } else if (obj instanceof Long[]) {
                    Long[] lArr = (Long[]) obj;
                    long[] jArr = new long[lArr.length];
                    for (int i12 = 0; i12 < lArr.length; i12++) {
                        Long l2 = lArr[i12];
                        if (l2 == null) {
                            j2 = 0;
                        } else {
                            j2 = l2.longValue();
                        }
                        jArr[i12] = j2;
                    }
                    z3 = ehe.m(jArr);
                } else if (obj instanceof Byte[]) {
                    Byte[] bArr = (Byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    for (int i13 = 0; i13 < bArr.length; i13++) {
                        Byte b2 = bArr[i13];
                        if (b2 == null) {
                            b = 0;
                        } else {
                            b = b2.byteValue();
                        }
                        bArr2[i13] = b;
                    }
                    z3 = ehe.k(bArr2);
                }
                if (z3) {
                    return ehe;
                }
            }
        }
        return null;
    }

    public final ehe b(int i2) {
        boolean z2;
        int i3 = j().get(i2);
        if (i3 == 0) {
            return null;
        }
        short s2 = (short) ((i3 >> 16) & 255);
        int i4 = i3 & 65535;
        if (i4 != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new ehe((short) i2, s2, i4, i2 >>> 16, z2);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 3, insn: 0x00d5: MOVE  (r11 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:53:0x00d5
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public final void e(
/*
[223] Method generation error in method: com.oplus.aiunit.vision.ahe.e(java.lang.String):void, file: classes9.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v0 ??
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

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:45:0x00df */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r2v14, resolved type: java.lang.String */
    /* JADX DEBUG: Multi-variable search result rejected for r2v15, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean f(FileDescriptor fileDescriptor) {
        FileOutputStream fileOutputStream;
        BufferedInputStream bufferedInputStream;
        Throwable th;
        String str;
        BufferedInputStream bufferedInputStream2;
        Throwable th2;
        long j2;
        FileChannel channel;
        FileOutputStream fileOutputStream2;
        boolean z2;
        ArrayList b = this.f1933a.b();
        if (b == null) {
            return false;
        }
        try {
            Os.lseek(fileDescriptor, 0, OsConstants.SEEK_SET);
            FileInputStream fileInputStream = new FileInputStream(fileDescriptor);
            bufferedInputStream2 = new BufferedInputStream(fileInputStream);
            try {
                try {
                    try {
                        j2 = (long) new dhe(bufferedInputStream2, 63, this).m;
                        channel = fileInputStream.getChannel();
                    } catch (Throwable th3) {
                        th2 = th3;
                        b = "readExif lseek fileDescriptor error:";
                    }
                } catch (OplusExifInvalidFormatException e2) {
                    throw new IOException("Invalid exif format : ", e2);
                }
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Throwable th5) {
            th2 = th5;
            b = "readExif lseek fileDescriptor error:";
        }
        try {
            long size = channel.size();
            if (size <= j2 || j2 >= 2147483647L) {
                throw new IOException("Exif size " + j2 + ", is greater than file size " + size);
            }
            ByteBuffer allocate = ByteBuffer.allocate((int) j2);
            int read = channel.read(allocate, 0);
            if (((long) read) >= j2) {
                c(bufferedInputStream2);
                try {
                    allocate.position(0);
                    if (l(allocate, b)) {
                        Os.lseek(fileDescriptor, 0, OsConstants.SEEK_SET);
                        FileOutputStream fileOutputStream3 = new FileOutputStream(fileDescriptor);
                        try {
                            FileChannel channel2 = fileOutputStream3.getChannel();
                            allocate.position(0);
                            channel2.write(allocate);
                            z2 = true;
                            fileOutputStream2 = fileOutputStream3;
                        } catch (Throwable th6) {
                            th = th6;
                            fileOutputStream = fileOutputStream3;
                            str = "readExif lseek fileDescriptor error:";
                            bufferedInputStream = null;
                            try {
                                Os.lseek(fileDescriptor, 0, OsConstants.SEEK_SET);
                            } catch (ErrnoException e3) {
                                Log.e("OplusExifInterface", str, e3);
                            }
                            c(bufferedInputStream);
                            c(fileOutputStream);
                            throw th;
                        }
                    } else {
                        z2 = false;
                        fileOutputStream2 = null;
                    }
                    try {
                        Os.lseek(fileDescriptor, 0, OsConstants.SEEK_SET);
                    } catch (ErrnoException e4) {
                        Log.e("OplusExifInterface", "readExif lseek fileDescriptor error:", e4);
                    }
                    c(fileOutputStream2);
                    return z2;
                } catch (Throwable th7) {
                    th2 = th7;
                    b = "readExif lseek fileDescriptor error:";
                    bufferedInputStream2 = null;
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    fileOutputStream = null;
                    str = b;
                    Os.lseek(fileDescriptor, 0, OsConstants.SEEK_SET);
                    c(bufferedInputStream);
                    c(fileOutputStream);
                    throw th;
                }
            } else {
                throw new IOException("Read channel read size " + read + ", expected " + j2);
            }
        } catch (Throwable th8) {
            th2 = th8;
            b = "readExif lseek fileDescriptor error:";
            th = th2;
            bufferedInputStream = bufferedInputStream2;
            fileOutputStream = null;
            str = b;
            Os.lseek(fileDescriptor, 0, OsConstants.SEEK_SET);
            c(bufferedInputStream);
            c(fileOutputStream);
            throw th;
        }
    }

    public final ehe i(int i2) {
        int i3;
        if (j().get(i2) == 0) {
            i3 = -1;
        } else {
            i3 = i2 >>> 16;
        }
        if (!ehe.h(i3)) {
            return null;
        }
        short s2 = (short) i2;
        hhe hhe = this.f1933a.f12991a[i3];
        if (hhe == null) {
            return null;
        }
        return hhe.b(s2);
    }

    public final SparseIntArray j() {
        if (this.b == null) {
            this.b = new SparseIntArray();
            int g2 = g(new int[]{0, 1}) << 24;
            SparseIntArray sparseIntArray = this.b;
            int i2 = g2 | 131072;
            int i3 = i2 | 0;
            int i4 = i;
            sparseIntArray.put(i4, i3);
            int i5 = g2 | 262144;
            int i6 = i5 | 1;
            this.b.put(c, i6);
            this.b.put(d, i6);
            SparseIntArray sparseIntArray2 = this.b;
            int i7 = g2 | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            sparseIntArray2.put(e, i7 | 3);
            int i8 = i7 | 1;
            this.b.put(f, i8);
            this.b.put(g, i8);
            this.b.put(l, i8);
            this.b.put(m, i8);
            this.b.put(r, i8);
            this.b.put(A, i7 | 2);
            this.b.put(B, i8);
            int i9 = g2 | 327680;
            int i10 = i9 | 1;
            this.b.put(p, i10);
            this.b.put(q, i10);
            this.b.put(s, i8);
            int i11 = i5 | 0;
            this.b.put(k, i11);
            this.b.put(n, i6);
            this.b.put(o, i11);
            this.b.put(t, i7 | ViewUtils.EDGE_TO_EDGE_FLAGS);
            this.b.put(x, i9 | 2);
            int i12 = i9 | 6;
            this.b.put(y, i12);
            this.b.put(z, i9 | 3);
            this.b.put(C, i12);
            this.b.put(v, i2 | 20);
            this.b.put(h, i3);
            this.b.put(i4, i3);
            this.b.put(j, i3);
            this.b.put(u, i3);
            this.b.put(w, i3);
            this.b.put(D, i3);
            this.b.put(E, i6);
            this.b.put(F, i6);
            int g3 = (g(new int[]{1}) << 24) | 262144 | 1;
            this.b.put(G, g3);
            this.b.put(H, g3);
            int g4 = g(new int[]{2}) << 24;
            int i13 = g4 | 458752;
            int i14 = i13 | 4;
            this.b.put(O, i14);
            this.b.put(k0, i14);
            SparseIntArray sparseIntArray3 = this.b;
            int i15 = g4 | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            int i16 = i15 | 1;
            sparseIntArray3.put(l0, i16);
            this.b.put(S, i14);
            int i17 = g4 | 327680;
            int i18 = i17 | 1;
            this.b.put(T, i18);
            int i19 = 262144 | g4 | 1;
            this.b.put(m0, i19);
            this.b.put(n0, i19);
            int i20 = i13 | 0;
            this.b.put(f0, i20);
            this.b.put(g0, i20);
            int i21 = g4 | 131072;
            this.b.put(o0, i21 | 13);
            int i22 = i21 | 20;
            this.b.put(P, i22);
            this.b.put(Q, i22);
            int i23 = i21 | 0;
            this.b.put(h0, i23);
            this.b.put(i0, i23);
            this.b.put(j0, i23);
            this.b.put(R, i23);
            this.b.put(N0, i21 | 33);
            this.b.put(O0, i17 | 0);
            this.b.put(P0, i23);
            this.b.put(Q0, i23);
            this.b.put(I, i18);
            this.b.put(J, i18);
            this.b.put(K, i16);
            this.b.put(L, i23);
            int i24 = i15 | 0;
            this.b.put(M, i24);
            this.b.put(N, i20);
            int i25 = g4 | 655360 | 1;
            this.b.put(U, i25);
            this.b.put(V, i18);
            this.b.put(W, i25);
            this.b.put(X, i25);
            this.b.put(Y, i18);
            this.b.put(Z, i18);
            this.b.put(a0, i16);
            this.b.put(b0, i16);
            this.b.put(c0, i16);
            this.b.put(d0, i18);
            this.b.put(e0, i24);
            this.b.put(q0, i18);
            this.b.put(r0, i20);
            this.b.put(s0, i18);
            this.b.put(t0, i18);
            this.b.put(u0, i16);
            this.b.put(v0, 2 | i15);
            this.b.put(w0, i18);
            this.b.put(x0, i16);
            int i26 = i13 | 1;
            this.b.put(y0, i26);
            this.b.put(z0, i26);
            this.b.put(A0, i20);
            this.b.put(B0, i16);
            this.b.put(C0, i16);
            this.b.put(D0, i16);
            this.b.put(E0, i18);
            this.b.put(F0, i16);
            this.b.put(G0, i16);
            this.b.put(H0, i18);
            this.b.put(I0, i16);
            this.b.put(J0, i16);
            this.b.put(K0, i16);
            this.b.put(L0, i20);
            this.b.put(M0, i16);
            this.b.put(p0, i19);
            int g5 = g(new int[]{4}) << 24;
            int i27 = 65536 | g5;
            this.b.put(R0, i27 | 4);
            int i28 = g5 | 131072;
            int i29 = i28 | 2;
            this.b.put(S0, i29);
            this.b.put(U0, i29);
            int i30 = g5 | 655360 | 3;
            this.b.put(T0, i30);
            this.b.put(V0, i30);
            this.b.put(W0, 1 | i27);
            int i31 = 327680 | g5;
            int i32 = i31 | 1;
            this.b.put(X0, i32);
            this.b.put(Y0, i31 | 3);
            int i33 = i28 | 0;
            this.b.put(Z0, i33);
            this.b.put(a1, i29);
            this.b.put(b1, i29);
            this.b.put(c1, i32);
            this.b.put(d1, i29);
            this.b.put(e1, i32);
            this.b.put(f1, i29);
            this.b.put(g1, i32);
            this.b.put(h1, i29);
            this.b.put(i1, i32);
            this.b.put(j1, i33);
            this.b.put(k1, i29);
            this.b.put(l1, i32);
            this.b.put(m1, i29);
            this.b.put(n1, i32);
            this.b.put(o1, i29);
            this.b.put(p1, i32);
            int i34 = 458752 | g5 | 0;
            this.b.put(q1, i34);
            this.b.put(r1, i34);
            this.b.put(s1, i28 | 11);
            this.b.put(t1, g5 | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | 11);
            this.b.put(u1, 0 | (g(new int[]{3}) << 24) | 131072);
        }
        return this.b;
    }

    public final void k(InputStream inputStream) {
        zge zge;
        if (inputStream != null) {
            try {
                zge = new q6o(this).c(inputStream);
            } catch (OplusExifInvalidFormatException e2) {
                throw new IOException("Invalid exif format : " + e2);
            } catch (Throwable th) {
                Log.e("OplusExifInterface", "e = " + th);
                zge = null;
            }
            this.f1933a = zge;
            return;
        }
        throw new IllegalArgumentException("Argument is null");
    }

    public final boolean l(ByteBuffer byteBuffer, ArrayList arrayList) {
        try {
            bhe bhe = new bhe(byteBuffer, this);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                bhe.b.a((ehe) it.next());
            }
            return bhe.a();
        } catch (OplusExifInvalidFormatException e2) {
            throw new IOException("Invalid exif format : " + e2);
        }
    }

    public final void m(String str, byte[] bArr) {
        che che;
        IOException e2;
        if (bArr == null || str == null) {
            throw new IllegalArgumentException("Argument is null");
        }
        try {
            che = new che(new FileOutputStream(str), this);
            che.f2798a = this.f1933a;
        } catch (IOException e3) {
            e2 = e3;
            che = null;
        }
        try {
            che.write(bArr, 0, bArr.length);
            che.flush();
            che.close();
        } catch (IOException e4) {
            e2 = e4;
            c(che);
            throw e2;
        }
    }
}
