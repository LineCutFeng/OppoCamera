package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.network.FileExtension;
import com.platform.usercenter.network.header.HeaderConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* compiled from: NetworkFetcher.java */
/* loaded from: classes.dex */
public final class iid {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final uhd f5509a;
    @NonNull
    public final fb5 b;

    public iid(@NonNull uhd uhd, @NonNull fb5 fb5) {
        this.f5509a = uhd;
        this.b = fb5;
    }

    @NonNull
    public final n1c<y0c> a(@NonNull String str, @NonNull InputStream inputStream, @Nullable String str2, @Nullable String str3) {
        FileExtension fileExtension;
        n1c<y0c> n1c;
        if (str2 == null) {
            str2 = HeaderConstant.HEAD_V_APPLICATION_JSON;
        }
        boolean contains = str2.contains("application/zip");
        uhd uhd = this.f5509a;
        if (contains || str.split("\\?")[0].endsWith(".lottie")) {
            p0c.a();
            fileExtension = FileExtension.ZIP;
            if (str3 == null) {
                n1c = a1c.f(new ZipInputStream(inputStream), null);
            } else {
                n1c = a1c.f(new ZipInputStream(new FileInputStream(uhd.c(str, inputStream, fileExtension))), str);
            }
        } else {
            p0c.a();
            fileExtension = FileExtension.JSON;
            if (str3 == null) {
                n1c = a1c.c(inputStream, null);
            } else {
                n1c = a1c.c(new FileInputStream(new File(uhd.c(str, inputStream, fileExtension).getAbsolutePath())), str);
            }
        }
        if (!(str3 == null || n1c.f7408a == null)) {
            uhd.getClass();
            File file = new File(uhd.b(), uhd.a(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean renameTo = file.renameTo(file2);
            file2.toString();
            p0c.a();
            if (!renameTo) {
                p0c.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return n1c;
    }
}
