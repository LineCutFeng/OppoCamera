package com.oua.util;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.f67;
import com.oplus.aiunit.vision.ook;
import com.oplus.aiunit.vision.pok;
import com.oplus.aiunit.vision.qum;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes4.dex */
public class OUAFileCipher {

    /* loaded from: classes4.dex */
    public interface OuaDataReader {
        byte[] read();
    }

    /* loaded from: classes4.dex */
    public interface Reader {
        int read(byte[] bArr);
    }

    /* loaded from: classes4.dex */
    public interface Writer {
        void write(byte[] bArr);
    }

    /* loaded from: classes4.dex */
    public static class a implements Serializable {
        public int encryptedSize;
        public byte[] iv;
        public int originSize;
        public int sampleRate;
    }

    public static String a(String str) {
        if (str.length() >= 16) {
            return str.length() == 16 ? str : str.substring(0, 16);
        }
        throw new Exception("Invalid Password! Too short. Expected >= 16");
    }

    public static Cipher a(int i, String str, byte[] bArr) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS5Padding");
        if (bArr != null) {
            instance.init(i, secretKeySpec, new IvParameterSpec(bArr));
        } else {
            instance.init(i, secretKeySpec);
        }
        return instance;
    }

    @NonNull
    public static String b(InputStream inputStream, String str) {
        a aVar = (a) IOStreamUtil.readObject(inputStream, (Class<Object>) a.class);
        StringUtil.toString(aVar);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a(new qum(inputStream), new f67(byteArrayOutputStream), str, aVar.iv, aVar.sampleRate, aVar.encryptedSize);
        return byteArrayOutputStream.toString("UTF-8");
    }

    public static void a(OuaDataReader ouaDataReader, Writer writer, String str, byte[] bArr, int i, int i2) {
        Cipher a2 = a(2, a(str), bArr);
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            byte[] read = ouaDataReader.read();
            i3 += read.length + 4;
            if (i4 % i == 0) {
                read = a2.doFinal(read);
            }
            int length = read.length;
            writer.write(read);
            String.format("read total %d/%d ", Integer.valueOf(i3), Integer.valueOf(i2));
            i4++;
        }
    }

    @NonNull
    public static ByteBuffer a(InputStream inputStream, String str) {
        a aVar = (a) IOStreamUtil.readObject(inputStream, (Class<Object>) a.class);
        StringUtil.toString(aVar);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(aVar.originSize);
        allocateDirect.order(ByteOrder.nativeOrder());
        a(new ook(inputStream), new pok(allocateDirect), str, aVar.iv, aVar.sampleRate, aVar.encryptedSize);
        allocateDirect.flip();
        return allocateDirect;
    }

    public static int a(InputStream inputStream, OutputStream outputStream, String str, byte[] bArr) {
        a aVar = new a();
        aVar.sampleRate = 10;
        aVar.iv = bArr;
        aVar.originSize = inputStream.available();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = aVar.iv;
        int i = aVar.sampleRate;
        Cipher a2 = a(1, a(str), bArr2);
        byte[] bArr3 = new byte[65536];
        int i2 = 0;
        while (true) {
            int read = inputStream.read(bArr3);
            if (read > 0) {
                byte[] doFinal = i2 % i == 0 ? a2.doFinal(bArr3, 0, read) : read < 65536 ? Arrays.copyOf(bArr3, read) : bArr3;
                int length = doFinal.length;
                IOStreamUtil.writeBytes(byteArrayOutputStream, doFinal);
                i2++;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                aVar.encryptedSize = byteArray.length;
                StringUtil.toString(aVar);
                int writeObject = IOStreamUtil.writeObject(outputStream, aVar);
                outputStream.write(byteArray);
                return writeObject + byteArray.length;
            }
        }
    }
}
