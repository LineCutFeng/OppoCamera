package com.oplus.aiunit.vision;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.io.File;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONException;

/* compiled from: CryptoKeyStore.java */
/* loaded from: classes.dex */
public final class e05 {

    /* renamed from: a  reason: collision with root package name */
    public static final ReentrantReadWriteLock f3492a = new ReentrantReadWriteLock();

    public static SecretKey a(String str, Runnable runnable) {
        KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
        instance.load(null);
        if (instance.containsAlias(str)) {
            return ((KeyStore.SecretKeyEntry) instance.getEntry(str, null)).getSecretKey();
        }
        runnable.run();
        KeyGenerator instance2 = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        instance2.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("CTR", "GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        return instance2.generateKey();
    }

    public static SecretKey b(Context context, String str, String str2) {
        try {
            return a(str, new d05(0, str2, context));
        } catch (IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException e) {
            a0c.b("CryptoKeyStore", "createOrGetSecretKeyToSP error. " + e);
            throw new KeyStoreException(e);
        }
    }

    public static void c(Context context, String str) {
        try {
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load(null);
            if (instance.containsAlias(str)) {
                a0c.a("CryptoKeyStore", "deleteEcKeyPair key pair is recorded in the android keystore, delete now, alias = ".concat(str));
                instance.deleteEntry(str);
                return;
            }
            File b = ow7.b(context, ow7.a("eckeypairstore", str));
            if (b.exists()) {
                a0c.a("CryptoKeyStore", "deleteEcKeyPair key pair is recorded in the private directory, delete now, alias = ".concat(str));
                b.delete();
            }
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            throw new EncryptException(e);
        }
    }

    public static void d(String str) {
        KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
        instance.load(null);
        if (instance.containsAlias(str)) {
            instance.deleteEntry(str);
        }
    }

    public static KeyPair e(Context context, p06 p06) {
        int i;
        String str = p06.f8294a;
        try {
            int i2 = p06.b;
            if ((i2 & 64) != 0 && (i2 & 4) != 0) {
                i = 68;
            } else if ((i2 & 64) != 0) {
                i = 64;
            } else {
                i = 4;
            }
            KeyPairGenerator instance = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            KeyGenParameterSpec.Builder digests = new KeyGenParameterSpec.Builder(str, i).setAlgorithmParameterSpec(new ECGenParameterSpec("secp256r1")).setDigests("NONE", MessageDigestAlgorithms.SHA_1, MessageDigestAlgorithms.SHA_224, MessageDigestAlgorithms.SHA_256, MessageDigestAlgorithms.SHA_384, MessageDigestAlgorithms.SHA_512);
            Date date = p06.c;
            if (date != null) {
                digests.setCertificateNotAfter(date);
            }
            instance.initialize(digests.build());
            File b = ow7.b(context, ow7.a("eckeypairstore", str));
            if (b.exists()) {
                b.delete();
            }
            a0c.a("CryptoKeyStore", "generateEcKeyPair generate success(android keystore solution), alias = " + str);
            return instance.generateKeyPair();
        } catch (InvalidArgumentException | IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException | JSONException e) {
            throw new EncryptException(e);
        }
    }

    public static KeyPair f(Context context, String str) {
        try {
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load(null);
            if (instance.containsAlias(str)) {
                a0c.a("CryptoKeyStore", "getEcKeyPair key pair is recorded in the android keystore, alias = " + str);
                X509Certificate x509Certificate = (X509Certificate) instance.getCertificate(str);
                if (!x509Certificate.getNotAfter().before(Calendar.getInstance().getTime())) {
                    return new KeyPair(x509Certificate.getPublicKey(), (PrivateKey) instance.getKey(str, null));
                }
                a0c.a("CryptoKeyStore", "getEcKeyPair certificate has expired and has been deleted, alias = " + str);
                instance.deleteEntry(str);
                return null;
            }
            File b = ow7.b(context, ow7.a("eckeypairstore", str));
            if (b.exists()) {
                a0c.a("CryptoKeyStore", "getEcKeyPair key pair is recorded in the private directory, alias = " + str);
                ueb g = g(context, str);
                if (g != null) {
                    if (!g.a()) {
                        return g.f10773a;
                    }
                    a0c.a("CryptoKeyStore", "getEcKeyPair key pair has expired and has been deleted, alias = " + str);
                    b.delete();
                    return null;
                }
            }
            return null;
        } catch (InvalidArgumentException | IOException | InvalidAlgorithmParameterException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableEntryException | CertificateException | InvalidKeySpecException | JSONException e) {
            throw new EncryptException(e);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
        jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 7, insn: 0x0211: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:91:0x0211
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
        	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
        	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
        	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
        */
    public static com.oplus.aiunit.vision.ueb g(
/*
[614] Method generation error in method: com.oplus.aiunit.vision.e05.g(android.content.Context, java.lang.String):com.oplus.aiunit.vision.ueb, file: classes.dex
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r11v0 ??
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
