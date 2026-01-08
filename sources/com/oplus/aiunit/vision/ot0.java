package com.oplus.aiunit.vision;

import android.webkit.MimeTypeMap;
import com.google.android.material.internal.ViewUtils;
import com.oplus.andes.photos.kit.search.data.AhoCorasickDoubleArrayTrie;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

/* compiled from: AndesDictUtil.java */
/* loaded from: classes7.dex */
public final class ot0 {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList f8209a = new ArrayList();
    public static final HashSet b = new HashSet();
    public static final HashMap c = new HashMap();
    public static final HashSet d = new HashSet();
    public static final HashSet e = new HashSet();
    public static boolean f = false;

    static {
        new AhoCorasickDoubleArrayTrie();
    }

    public static int a(String str) {
        str.getClass();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -2007354796:
                if (str.equals("ENTITY_FESTIVAL")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1942705046:
                if (str.equals("ENTITY_DISTRICT")) {
                    c2 = 1;
                    break;
                }
                break;
            case -996633650:
                if (str.equals("ENTITY_POI")) {
                    c2 = 2;
                    break;
                }
                break;
            case -831264697:
                if (str.equals("ENTITY_CITY")) {
                    c2 = 3;
                    break;
                }
                break;
            case -646519516:
                if (str.equals("ENTITY_ABNORMAL")) {
                    c2 = 4;
                    break;
                }
                break;
            case -1176845:
                if (str.equals("ENTITY_ALBUM")) {
                    c2 = 5;
                    break;
                }
                break;
            case 8653688:
                if (str.equals("ENTITY_LABEL")) {
                    c2 = 6;
                    break;
                }
                break;
            case 191954978:
                if (str.equals("ENTITY_MONTH_RANGE")) {
                    c2 = 7;
                    break;
                }
                break;
            case 421419230:
                if (str.equals("ENTITY_HOUR_RANGE")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 486691807:
                if (str.equals("ENTITY_STREET")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 526632113:
                if (str.equals("ENTITY_MEDIA_TYPE")) {
                    c2 = '\n';
                    break;
                }
                break;
            case 747294490:
                if (str.equals("ENTITY_COUNTRY")) {
                    c2 = 11;
                    break;
                }
                break;
            case 1075815436:
                if (str.equals("ENTITY_PROVINCE")) {
                    c2 = '\f';
                    break;
                }
                break;
            case 1197587403:
                if (str.equals("ENTITY_STOP_WORD")) {
                    c2 = '\r';
                    break;
                }
                break;
            case 1252140680:
                if (str.equals("ENTITY_RESOLUTION")) {
                    c2 = 14;
                    break;
                }
                break;
            case 1508864728:
                if (str.equals("ENTITY_RELATION")) {
                    c2 = 15;
                    break;
                }
                break;
            case 1682868986:
                if (str.equals("ENTITY_ILLEGAL")) {
                    c2 = 16;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return 10;
            case 1:
                return VideoUtils.VIDEO_RESOLUTION_1280;
            case 2:
                return 1792;
            case 3:
                return 1024;
            case 4:
                return 655360;
            case 5:
                return 16;
            case 6:
                return 4096;
            case 7:
                return 7;
            case '\b':
                return 9;
            case '\t':
                return 1536;
            case '\n':
                return 3145728;
            case 11:
                return 512;
            case '\f':
                return ViewUtils.EDGE_TO_EDGE_FLAGS;
            case '\r':
                return 524288;
            case 14:
                return 2097152;
            case 15:
                return 393216;
            case 16:
                return 589824;
            default:
                return 16711680;
        }
    }

    public static void b(String str, HashSet hashSet, String str2) {
        if (str == null || str.isEmpty()) {
            yzb.h("AndesDictUtil", "[loadDictToList] is empty.");
            return;
        }
        File file = new File(str);
        hashSet.clear();
        if (!file.exists()) {
            yzb.h("AndesDictUtil", "[loadDictToList] !dicDirFile.exists(). dicDirFile: " + file);
        } else if (file.isFile()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        if (str2 != null && readLine.contains(str2)) {
                            hashSet.addAll(Arrays.asList(readLine.trim().split(str2)));
                        }
                        hashSet.add(readLine.trim());
                    } else {
                        bufferedReader.close();
                        return;
                    }
                }
            } catch (IOException e2) {
                yzb.i("AndesDictUtil", "[loadDictToList] failed: ", e2);
            }
        } else {
            File[] listFiles = file.listFiles();
            if (listFiles == null || listFiles.length == 0) {
                yzb.h("AndesDictUtil", "[loadDictToList] dictFiles == null || dictFiles.length == 0.");
                return;
            }
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file2));
                        while (true) {
                            String readLine2 = bufferedReader2.readLine();
                            if (readLine2 == null) {
                                break;
                            }
                            if (str2 != null && readLine2.contains(str2)) {
                                hashSet.addAll(Arrays.asList(readLine2.trim().split(str2)));
                            }
                            hashSet.add(readLine2.trim());
                        }
                        bufferedReader2.close();
                    } catch (IOException e3) {
                        yzb.i("AndesDictUtil", "[loadDictToList] failed: ", e3);
                    }
                }
            }
        }
    }

    public static boolean c(String str, HashMap hashMap) {
        if (!j5i.a(str)) {
            yzb.h("AndesDictUtil", "[loadDictToMap] failed: file is not exists!");
            return false;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Files.newInputStream(Paths.get(str, new String[0]), new OpenOption[0])));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    String[] split = readLine.trim().split("\t");
                    if (split.length == 2) {
                        hashMap.put(split[0].toLowerCase(Locale.getDefault()).replace("﻿", ""), split[1]);
                    }
                } else {
                    yzb.a("AndesDictUtil", "[loadDictToMap] success, filePath: " + str);
                    bufferedReader.close();
                    return true;
                }
            }
        } catch (IOException e2) {
            yzb.i("AndesDictUtil", "[loadDictToMap] failed: ", e2);
            return false;
        }
    }

    public static ArrayList d(String str) {
        String mimeTypeFromExtension;
        yzb.a("AndesDictUtil", "[loadEntityDictDir] start load dictDir: " + str);
        ArrayList arrayList = f8209a;
        if (!arrayList.isEmpty()) {
            yzb.a("AndesDictUtil", "[loadEntityDictDir] PRIVATE_DATA_LIST is not empty.");
            yzb.a("AndesDictUtil", "[loadEntityDictDir] PRIVATE_DATA_LIST: " + arrayList);
            return arrayList;
        } else if (str == null || str.isEmpty()) {
            yzb.a("AndesDictUtil", "[loadEntityDictDir] dictDir is empty, try default dictDir.");
            return new ArrayList();
        } else if (!j5i.a(str)) {
            yzb.a("AndesDictUtil", "[loadEntityDictDir] failed, not exists dir: ".concat(str));
            return new ArrayList();
        } else {
            yzb.a("AndesDictUtil", "[loadEntityDictDir] dictDir: ".concat(str));
            File[] listFiles = new File(str).listFiles();
            if (listFiles == null || listFiles.length == 0) {
                yzb.a("AndesDictUtil", "[loadEntityDictDir] dictFiles is empty.");
                return new ArrayList();
            }
            ArrayList arrayList2 = new ArrayList();
            for (File file : listFiles) {
                if (file.isFile() && (mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(file.getName().split("\\.")[1])) != null && mimeTypeFromExtension.contains("text")) {
                    String path = file.getPath();
                    ArrayList arrayList3 = new ArrayList();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(path));
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            String[] split = readLine.trim().split("\t");
                            if (split.length == 3) {
                                arrayList3.addAll(e(split));
                            }
                        }
                        yzb.a("AndesDictUtil", "[loadEntityDict] success dictPath: " + path);
                        bufferedReader.close();
                    } catch (IOException e2) {
                        yzb.i("AndesDictUtil", "[loadEntityDict] failed.", e2);
                    }
                    arrayList2.addAll(arrayList3);
                }
            }
            yzb.a("AndesDictUtil", "[loadEntityDictDir] success.");
            arrayList.addAll(arrayList2);
            yzb.a("AndesDictUtil", "[loadEntityDictDir] entityList: " + arrayList2);
            return arrayList2;
        }
    }

    public static ArrayList e(String[] strArr) {
        String str;
        ArrayList arrayList = new ArrayList();
        if (strArr.length != 3) {
            yzb.b("AndesDictUtil", "[parseMultiValues] item == null || item.length != 3");
            return arrayList;
        }
        int a2 = a(strArr[1].trim());
        Optional findFirst = nb7.c.entrySet().stream().filter(new Predicate(a2) { // from class: com.oplus.aiunit.vision.ab7

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f1848a;

            {
                this.f1848a = r1;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                if (((Integer) ((Map.Entry) obj).getValue()).intValue() == this.f1848a) {
                    return true;
                }
                return false;
            }
        }).findFirst();
        if (findFirst.isPresent()) {
            str = (String) ((Map.Entry) findFirst.get()).getKey();
        } else {
            str = "unknown";
        }
        String replace = strArr[2].trim().replace("﻿", "");
        String replace2 = strArr[0].trim().replace("﻿", "");
        if (a2 == 9 || a2 == 7 || a2 == 2097152) {
            arrayList.add(new vu0(str, a2, replace, replace2));
        } else {
            for (String str2 : replace.split("[,，、]")) {
                arrayList.add(new vu0(str, a2, str2, replace2));
            }
        }
        return arrayList;
    }
}
