package org.apache.commons.codec.cli;

import androidx.webkit.ProxyConfig;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.wdo;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.File;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public class Digest {
    private final String algorithm;
    private final String[] args;
    private final String[] inputs;

    private Digest(String[] strArr) {
        if (strArr != null) {
            int length = strArr.length;
            if (length != 0) {
                this.args = strArr;
                this.algorithm = strArr[0];
                if (length <= 1) {
                    this.inputs = null;
                } else {
                    this.inputs = (String[]) Arrays.copyOfRange(strArr, 1, length);
                }
            } else {
                throw new IllegalArgumentException(String.format("Usage: java %s [algorithm] [FILE|DIRECTORY|string] ...", Digest.class.getName()));
            }
        } else {
            throw new IllegalArgumentException(Constants.MessagerConstants.ARGS_KEY);
        }
    }

    public static void main(String[] strArr) {
        new Digest(strArr).run();
    }

    private void println(String str, byte[] bArr) {
        println(str, bArr, null);
    }

    private void run() {
        if (this.algorithm.equalsIgnoreCase("ALL") || this.algorithm.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
            run(MessageDigestAlgorithms.values());
            return;
        }
        MessageDigest digest = DigestUtils.getDigest(this.algorithm, null);
        if (digest != null) {
            run("", digest);
        } else {
            run("", DigestUtils.getDigest(this.algorithm.toUpperCase(Locale.ROOT)));
        }
    }

    public String toString() {
        return String.format("%s %s", super.toString(), Arrays.toString(this.args));
    }

    private void println(String str, byte[] bArr, String str2) {
        PrintStream printStream = System.out;
        StringBuilder a2 = wdo.a(str);
        a2.append(Hex.encodeHexString(bArr));
        a2.append(str2 != null ? "  ".concat(str2) : "");
        printStream.println(a2.toString());
    }

    private void run(String[] strArr) {
        for (String str : strArr) {
            if (DigestUtils.isAvailable(str)) {
                run(eq.a(str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR), str);
            }
        }
    }

    private void run(String str, MessageDigest messageDigest) {
        String[] strArr = this.inputs;
        if (strArr == null) {
            println(str, DigestUtils.digest(messageDigest, System.in));
            return;
        }
        for (String str2 : strArr) {
            File file = new File(str2);
            if (file.isFile()) {
                println(str, DigestUtils.digest(messageDigest, file), str2);
            } else if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    run(str, messageDigest, listFiles);
                }
            } else {
                println(str, DigestUtils.digest(messageDigest, str2.getBytes(Charset.defaultCharset())));
            }
        }
    }

    private void run(String str, MessageDigest messageDigest, File[] fileArr) {
        for (File file : fileArr) {
            if (file.isFile()) {
                println(str, DigestUtils.digest(messageDigest, file), file.getName());
            }
        }
    }

    private void run(String str, String str2) {
        run(str, DigestUtils.getDigest(str2));
    }
}
