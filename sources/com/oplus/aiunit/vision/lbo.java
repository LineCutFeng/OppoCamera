package com.oplus.aiunit.vision;

import com.heytap.nearx.cloudconfig.stat.Const;
import com.oplus.log.Logger;
import com.oplus.log.Settings;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* compiled from: FileZipper.java */
/* loaded from: classes.dex */
public final class lbo {

    /* compiled from: FileZipper.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(int i, File file);

        void a(int i, String str);
    }

    public static void a(long j, long j2, Settings settings, String str, String str2, a aVar) {
        long j3;
        File[] listFiles;
        String path = settings.getPath();
        String namePrefix = settings.getNamePrefix();
        ArrayList arrayList = new ArrayList();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HH");
        try {
            j3 = simpleDateFormat.parse(simpleDateFormat.format(new Date(j))).getTime();
        } catch (ParseException e) {
            e.printStackTrace();
            j3 = j;
        }
        File a2 = e01.a(path);
        int i = 0;
        if (!(a2 == null || (listFiles = a2.listFiles(new mao(namePrefix))) == null || listFiles.length <= 0)) {
            int length = listFiles.length;
            char c = 0;
            while (i < length) {
                File file = listFiles[i];
                try {
                    String[] split = file.getName().split("\\.")[c].split("_");
                    long time = simpleDateFormat.parse(split[split.length - 4] + "-" + split[split.length - 3] + "-" + split[split.length - 2] + "-" + split[split.length - 1]).getTime();
                    if (j <= 0 || j2 <= 0 || (time >= j3 && time <= j2)) {
                        arrayList.add(file);
                    }
                } catch (Exception e2) {
                    if (Logger.isDebug()) {
                        e2.printStackTrace();
                    }
                }
                i++;
                c = 0;
            }
            Collections.sort(arrayList, new sao());
        }
        if (arrayList.size() == 0) {
            aVar.a(Const.STEP_CHECK_UPDATE_FAILED, "no match file");
            return;
        }
        StringBuilder a3 = yxh.a("opluslog_", str2, "_");
        a3.append(UUID.randomUUID());
        a3.append(".zip");
        String sb = a3.toString();
        File a4 = e01.a(str);
        if (a4 == null || !a4.isDirectory() || arrayList.size() == 0) {
            aVar.a(-102, "");
            return;
        }
        File file2 = new File(vdo.a(wdo.a(str), File.separator, sb));
        if (!file2.exists()) {
            try {
                file2.createNewFile();
            } catch (IOException unused) {
                file2 = null;
            }
        }
        if (file2 == null) {
            aVar.a(-103, "");
            return;
        }
        byte[] bArr = new byte[1024];
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
            Iterator it = arrayList.iterator();
            int i2 = 100;
            long j4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                File file3 = (File) it.next();
                j4 += file3.length();
                if (j4 >= 3145728) {
                    i2 = 101;
                    break;
                }
                try {
                    FileInputStream fileInputStream = new FileInputStream(file3);
                    try {
                        zipOutputStream.putNextEntry(new ZipEntry(file3.getName()));
                        while (true) {
                            int read = fileInputStream.read(bArr);
                            if (read <= 0) {
                                break;
                            }
                            zipOutputStream.write(bArr, 0, read);
                        }
                        zipOutputStream.closeEntry();
                        fileInputStream.close();
                    } finally {
                        break;
                    }
                } catch (Exception unused2) {
                    i2 = 102;
                }
            }
            zipOutputStream.close();
            fileOutputStream.close();
            if (file2.length() > 0) {
                aVar.a(i2, file2);
            } else {
                aVar.a(-105, "zip file is empty");
            }
        } catch (Exception e3) {
            aVar.a(-104, e3.toString());
        }
    }

    public static void b(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return;
        }
        File[] listFiles = file.listFiles();
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                b(file2);
            } else {
                file2.delete();
            }
        }
    }
}
