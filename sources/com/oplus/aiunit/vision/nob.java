package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.camera.livephoto.coverenhancer.CoverEnhancerJNI;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.security.MessageDigest;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: LivePhotoCoverFrameEnhancerAPI.java */
/* loaded from: classes7.dex */
public final class nob {

    /* renamed from: a  reason: collision with root package name */
    public final CoverEnhancerJNI f7684a = new CoverEnhancerJNI();

    public static String a(String str) {
        int i;
        MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[8192];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                instance.update(bArr, 0, read);
            }
            byte[] digest = instance.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
            String sb2 = sb.toString();
            fileInputStream.close();
            return sb2;
        } catch (IOException e) {
            Log.e("coverenhancer", "computeMD5 error e=" + e);
            return "";
        }
    }

    public static int b(String str, String str2) {
        File file = new File(str2);
        if (file.exists()) {
            file.delete();
        }
        try {
            Files.copy(new File(str).toPath(), file.toPath(), new CopyOption[0]);
            return 0;
        } catch (IOException unused) {
            Log.e("coverenhancer", "aigcface copy error: " + str);
            return -1;
        }
    }
}
