package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.oplus.anim.network.FileExtension;
import com.platform.usercenter.network.header.HeaderConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* compiled from: NetworkFetcher.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes7.dex */
public final class hid {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final shd f5091a;
    @NonNull
    public final xz6 b;

    public hid(@Nullable shd shd, @NonNull ea5 ea5) {
        this.f5091a = shd;
        this.b = ea5;
    }

    @NonNull
    public final dz6<ky6> a(Context context, @NonNull String str, @NonNull InputStream inputStream, @Nullable String str2, @Nullable String str3) {
        dz6<ky6> dz6;
        FileExtension fileExtension;
        dz6<ky6> dz62;
        if (str2 == null) {
            str2 = HeaderConstant.HEAD_V_APPLICATION_JSON;
        }
        boolean contains = str2.contains("application/zip");
        shd shd = this.f5091a;
        if (contains || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || s9n.f(str.split("\\?")[0], ".lottie")) {
            l0c.a();
            FileExtension fileExtension2 = FileExtension.ZIP;
            if (str3 == null || shd == null) {
                dz62 = sz6.f(context, new ZipInputStream(inputStream), null);
            } else {
                dz62 = sz6.f(context, new ZipInputStream(new FileInputStream(shd.c(str, inputStream, fileExtension2))), str);
            }
            dz6 = dz62;
            fileExtension = fileExtension2;
        } else {
            l0c.a();
            fileExtension = FileExtension.JSON;
            if (str3 == null || shd == null) {
                dz6 = sz6.c(inputStream, null);
            } else {
                dz6 = sz6.c(new FileInputStream(shd.c(str, inputStream, fileExtension).getAbsolutePath()), str);
            }
        }
        if (!(str3 == null || dz6.f3483a == null || shd == null)) {
            File file = new File(shd.b(), shd.a(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean renameTo = file.renameTo(file2);
            file2.toString();
            l0c.a();
            if (!renameTo) {
                l0c.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return dz6;
    }
}
