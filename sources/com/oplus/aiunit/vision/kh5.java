package com.oplus.aiunit.vision;

import android.os.Environment;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.io.FileInputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.IOUtils;

/* compiled from: DevCapture.kt */
@SourceDebugExtension({"SMAP\nDevCapture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DevCapture.kt\ncom/oplus/gallery/settingpage/dev/capture/DevCapture\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,157:1\n1855#2,2:158\n1#3:160\n13309#4,2:161\n*S KotlinDebug\n*F\n+ 1 DevCapture.kt\ncom/oplus/gallery/settingpage/dev/capture/DevCapture\n*L\n72#1:158,2\n145#1:161,2\n*E\n"})
/* loaded from: classes10.dex */
public final class kh5 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f6311a;
    public static final List<a> b = CollectionsKt.mutableListOf(new lnc(), new st8());

    /* compiled from: DevCapture.kt */
    /* loaded from: classes10.dex */
    public interface a {
        tt7 a(String str);
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append(OplusEnvironment.g());
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        f6311a = vdo.a(sb, Environment.DIRECTORY_DOCUMENTS, "/Gallery");
    }

    public static void a(ZipOutputStream zipOutputStream, String str, String str2) {
        tt7 tt7 = new tt7(str, str2);
        if (tt7.q()) {
            zipOutputStream.putNextEntry(new ZipEntry(str2));
            try {
                FileInputStream fileInputStream = new FileInputStream(tt7.b);
                byte[] bArr = new byte[40960];
                while (true) {
                    int read = fileInputStream.read(bArr, 0, 40960);
                    if (read != -1) {
                        zipOutputStream.write(bArr, 0, read);
                    } else {
                        return;
                    }
                }
            } finally {
                zipOutputStream.closeEntry();
            }
        } else {
            tt7[] u = tt7.u();
            Intrinsics.checkNotNullExpressionValue(u, "listFiles(...)");
            for (tt7 tt72 : u) {
                StringBuilder a2 = d61.a(str2, IOUtils.DIR_SEPARATOR_UNIX);
                a2.append(tt72.j());
                a(zipOutputStream, str, a2.toString());
            }
        }
    }
}
