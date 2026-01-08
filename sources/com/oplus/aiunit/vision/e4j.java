package com.oplus.aiunit.vision;

import com.allawn.cryptography.teesdk.type.CeMemType;
import com.allawn.cryptography.teesdk.type.CryptoEngCmdType;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: ResultParser.java */
/* loaded from: classes.dex */
public final class e4j {

    /* compiled from: ResultParser.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public CeMemType f3539a = null;
        public byte[] b = null;
    }

    /* compiled from: ResultParser.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public CryptoEngCmdType f3540a = null;
        public boolean b = false;
        public final HashMap<CeMemType, a> c = new HashMap<>();
    }

    public static b a(byte[] bArr) {
        if (j9n.c(bArr)) {
            a0c.a("ResultParser", "parse buffer is empty");
            return null;
        }
        b bVar = new b();
        int length = bArr.length;
        int i = 12;
        if (length >= 12) {
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, 4);
            if (!j9n.c(copyOfRange)) {
                int a2 = j9n.a(copyOfRange);
                if (a2 > 0) {
                    CryptoEngCmdType cryptoEngCmdType = CryptoEngCmdType.get(a2);
                    if (cryptoEngCmdType != null) {
                        bVar.f3540a = cryptoEngCmdType;
                        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, 4, 8);
                        if (!j9n.c(copyOfRange2)) {
                            int a3 = j9n.a(copyOfRange2);
                            if (a3 == 0) {
                                bVar.b = true;
                                byte[] copyOfRange3 = Arrays.copyOfRange(bArr, 8, 12);
                                if (!j9n.c(copyOfRange3)) {
                                    int a4 = j9n.a(copyOfRange3);
                                    if (a4 > 0) {
                                        for (int i2 = 0; i2 < a4; i2++) {
                                            int i3 = i + 8;
                                            if (i3 < length) {
                                                a aVar = new a();
                                                int i4 = i + 4;
                                                byte[] copyOfRange4 = Arrays.copyOfRange(bArr, i, i4);
                                                if (!j9n.c(copyOfRange4)) {
                                                    CeMemType ceMemType = CeMemType.get(j9n.a(copyOfRange4));
                                                    if (ceMemType != null) {
                                                        aVar.f3539a = ceMemType;
                                                        int i5 = i4 + 4;
                                                        byte[] copyOfRange5 = Arrays.copyOfRange(bArr, i4, i5);
                                                        if (!j9n.c(copyOfRange5)) {
                                                            int a5 = j9n.a(copyOfRange5);
                                                            if (a5 > 0) {
                                                                i4 = i5 + a5;
                                                                if (i4 <= length) {
                                                                    byte[] copyOfRange6 = Arrays.copyOfRange(bArr, i5, i4);
                                                                    if (!j9n.c(copyOfRange6)) {
                                                                        aVar.b = copyOfRange6;
                                                                        CeMemType ceMemType2 = aVar.f3539a;
                                                                        if (ceMemType2 != null) {
                                                                            bVar.c.put(ceMemType2, aVar);
                                                                        }
                                                                    } else {
                                                                        a0c.d("ResultParser", "parse resultBuffer is empty i = " + i2);
                                                                        return null;
                                                                    }
                                                                } else {
                                                                    StringBuilder a6 = bl2.a("parse bufferLenBytes is empty i = ", i2, ", hasParsedBytesNum = ", i5, ", bufferlen = ");
                                                                    a6.append(a5);
                                                                    a6.append(", totalBufferNum = ");
                                                                    a6.append(length);
                                                                    a0c.d("ResultParser", a6.toString());
                                                                    return null;
                                                                }
                                                            } else {
                                                                a0c.d("ResultParser", "parse bufferLen is invalid, i = " + i2);
                                                            }
                                                            i = i4;
                                                        } else {
                                                            a0c.d("ResultParser", "parse bufferLenBytes is empty i = " + i2);
                                                            return null;
                                                        }
                                                    } else {
                                                        a0c.d("ResultParser", "parse ceMemType is null, i = " + i2);
                                                        return null;
                                                    }
                                                } else {
                                                    a0c.d("ResultParser", "parse CeMemTypeBytes is empty i = " + i2);
                                                    return null;
                                                }
                                            } else {
                                                a0c.d("ResultParser", "parse invalid (hasParsedBytesNum + RESULT_PARAM_HEAD_LEN) = " + i3 + ", totalBufferNum = " + length);
                                                return null;
                                            }
                                        }
                                    } else {
                                        a0c.d("ResultParser", "parse invalid paramsNum = " + a4);
                                    }
                                } else {
                                    a0c.d("ResultParser", "parse paramsNumBytes is empty");
                                    return null;
                                }
                            } else {
                                a0c.b("ResultParser", "parse exeResultCode = " + a3);
                                return bVar;
                            }
                        } else {
                            a0c.d("ResultParser", "parse isExeSuccessBytes is empty");
                            return null;
                        }
                    } else {
                        a0c.d("ResultParser", "parse invalid methodType is null");
                        return null;
                    }
                } else {
                    a0c.d("ResultParser", "parse invalid methodTypeCode = " + a2);
                    return null;
                }
            } else {
                a0c.d("ResultParser", "parse methodTypeBytes is empty");
                return null;
            }
        } else {
            a0c.a("ResultParser", "parse totalBufferNum = " + length);
        }
        return bVar;
    }
}
