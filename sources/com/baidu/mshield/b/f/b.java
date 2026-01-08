package com.baidu.mshield.b.f;

import android.content.pm.Signature;
import android.text.TextUtils;
import com.baidu.mshield.b.c.a;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/* compiled from: CertUtil.java */
/* loaded from: classes.dex */
public class b {
    public static Certificate[] a(JarFile jarFile, JarEntry jarEntry, byte[] bArr) {
        Throwable th;
        BufferedInputStream bufferedInputStream = null;
        Certificate[] certificateArr = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(jarFile.getInputStream(jarEntry));
            while (bufferedInputStream2.read(bArr, 0, bArr.length) != -1) {
                try {
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    try {
                        a.a(th);
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        return new Certificate[0];
                    } finally {
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                }
            }
            if (jarEntry != null) {
                certificateArr = jarEntry.getCertificates();
            }
            return certificateArr;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static PublicKey a(Signature signature) {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
            try {
                PublicKey publicKey = instance.generateCertificate(byteArrayInputStream).getPublicKey();
                try {
                    byteArrayInputStream.close();
                } catch (IOException unused) {
                }
                return publicKey;
            } catch (Throwable th2) {
                th = th2;
                try {
                    a.a(th);
                    return null;
                } finally {
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream = null;
        }
    }

    public static PublicKey a(String str) {
        JarFile jarFile;
        byte[] bArr;
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            bArr = new byte[8192];
            jarFile = new JarFile(str);
        } catch (Throwable unused) {
            jarFile = null;
        }
        try {
            Enumeration<JarEntry> entries = jarFile.entries();
            Certificate[] certificateArr = null;
            while (entries.hasMoreElements()) {
                JarEntry nextElement = entries.nextElement();
                if (!nextElement.isDirectory()) {
                    String name = nextElement.getName();
                    if (!name.contains("../") && !name.startsWith("META-INF/")) {
                        Certificate[] a2 = a(jarFile, nextElement, bArr);
                        if (!(a2 == null || a2.length == 0)) {
                            if (certificateArr == null) {
                                certificateArr = a2;
                            } else {
                                for (Certificate certificate : certificateArr) {
                                    int i = 0;
                                    while (true) {
                                        if (i >= a2.length) {
                                            z = false;
                                            break;
                                        }
                                        if (certificate != null && certificate.equals(a2[i])) {
                                            z = true;
                                            break;
                                        }
                                        i++;
                                    }
                                    if (z && certificateArr.length == a2.length) {
                                    }
                                    jarFile.close();
                                    try {
                                        jarFile.close();
                                    } catch (IOException unused2) {
                                    }
                                    return null;
                                }
                                continue;
                            }
                        }
                        jarFile.close();
                        try {
                            jarFile.close();
                        } catch (IOException unused3) {
                        }
                        return null;
                    }
                }
            }
            if (certificateArr == null || certificateArr.length <= 0) {
                try {
                    jarFile.close();
                } catch (IOException unused4) {
                }
                return null;
            }
            PublicKey publicKey = certificateArr[0].getPublicKey();
            try {
                jarFile.close();
            } catch (IOException unused5) {
            }
            return publicKey;
        } catch (Throwable unused6) {
            if (jarFile != null) {
                try {
                    jarFile.close();
                } catch (IOException unused7) {
                }
            }
            return null;
        }
    }
}
