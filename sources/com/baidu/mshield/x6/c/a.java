package com.baidu.mshield.x6.c;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.x6.f.f;
import com.baidu.platform.comapi.map.MapController;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.vision.xdo;
import com.oplus.backup.sdk.common.utils.Constants;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: NetworkInfoUtils.java */
/* loaded from: classes.dex */
public class a {
    public static int a(String str, String str2, String str3) {
        Method method;
        StringBuilder a2 = xdo.a("getAPH===", str, Constants.DataMigration.SPLIT_TAG, str2, Constants.DataMigration.SPLIT_TAG);
        a2.append(str3);
        com.baidu.mshield.b.c.a.b(a2.toString());
        try {
            Class<?> cls = Class.forName(str);
            if (!TextUtils.isEmpty(str3)) {
                String[] split = str3.split("#");
                if (split == null || split.length <= 0) {
                    method = cls.getDeclaredMethod(str2, new Class[0]);
                } else {
                    Class<?>[] clsArr = new Class[split.length];
                    for (int i = 0; i < split.length; i++) {
                        clsArr[i] = Class.forName(split[i]);
                    }
                    method = cls.getDeclaredMethod(str2, clsArr);
                }
            } else {
                method = cls.getDeclaredMethod(str2, new Class[0]);
            }
            if (method != null) {
                if (Modifier.isNative(method.getModifiers())) {
                    return 1;
                }
            }
        } catch (Throwable th) {
            f.b(th);
        }
        try {
            Field declaredField = Class.forName("de.robv.android.xposed.XposedHelpers", true, ClassLoader.getSystemClassLoader()).getDeclaredField("methodCache");
            declaredField.setAccessible(true);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append("#");
            stringBuffer.append(str2);
            for (String str4 : ((HashMap) declaredField.get(null)).keySet()) {
                if (str4.contains(stringBuffer.toString())) {
                    return 1;
                }
            }
        } catch (Throwable th2) {
            f.b(th2);
            com.baidu.mshield.b.c.a.b("getAPH exe===" + th2);
        }
        return 0;
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    public static String b(Context context) {
        return "";
    }

    public static void c(int i, String str, String str2, String str3, List<String> list) {
        try {
            com.baidu.mshield.b.c.a.b("hanldeEmulatorData13===" + i + Constants.DataMigration.SPLIT_TAG + str + Constants.DataMigration.SPLIT_TAG + str2 + Constants.DataMigration.SPLIT_TAG + str3);
            if (i == 0) {
                String[] split = str3.split("\\|");
                if (1 == a(str, split[0], split.length == 2 ? split[1].replace("$", "#") : null)) {
                    list.add(str2);
                }
            }
        } catch (Throwable th) {
            f.b(th);
        }
    }

    public static void d(int i, String str, String str2, String str3, List<String> list) {
        try {
            com.baidu.mshield.b.c.a.b("hanldeEmulatorData14===" + i + Constants.DataMigration.SPLIT_TAG + str + Constants.DataMigration.SPLIT_TAG + str2 + Constants.DataMigration.SPLIT_TAG + str3);
            if (i == 0) {
                String[] split = str3.split("\\|");
                if (split.length == 2) {
                    String str4 = (String) com.baidu.xclient.gdid.a.a(16, str, split[0], new long[]{Long.valueOf(split[1]).longValue(), c(str)});
                    com.baidu.mshield.b.c.a.b("GH jniCtl ===" + str4);
                    if ("1".equals(str4)) {
                        list.add(str2);
                    }
                }
            }
        } catch (Throwable th) {
            f.b(th);
        }
    }

    public static void e(int i, String str, String str2, String str3, List<String> list) {
        try {
            if (i == 1) {
                if (f(str) && !list.contains(str2)) {
                    list.add(str2);
                }
            } else if (i == 2) {
                if (!(f(str) || list.contains(str2))) {
                    list.add(str2);
                }
            } else if (i == 6 && !TextUtils.isEmpty(str3)) {
                if (!str.contains(com.oplus.tblplayer.Constants.STRING_VALUE_UNSET)) {
                    File[] listFiles = new File(str).listFiles();
                    if (listFiles != null && listFiles.length > 0) {
                        for (File file : listFiles) {
                            String name = file.getName();
                            if (name != null && name.contains(str3)) {
                                if (!list.contains(str2)) {
                                    list.add(str2);
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                } else if (a(str, str3, 2) && !list.contains(str2)) {
                    list.add(str2);
                }
            }
        } catch (Throwable th) {
            f.b(th);
        }
    }

    public static void f(int i, String str, String str2, String str3, List<String> list) {
        try {
            if (i == 1) {
                if (!TextUtils.isEmpty(d(str)) && !list.contains(str2)) {
                    list.add(str2);
                }
            } else if (i == 2) {
                if (TextUtils.isEmpty(d(str)) && !list.contains(str2)) {
                    list.add(str2);
                }
            } else if (i == 3) {
                String d = d(str);
                if (!TextUtils.isEmpty(d) && !TextUtils.isEmpty(str3) && d.contains(str3) && !list.contains(str2)) {
                    list.add(str2);
                }
            } else if (i == 4 && !TextUtils.isEmpty(str)) {
                String d2 = d(str);
                if (!TextUtils.isEmpty(d2) && !TextUtils.isEmpty(str3) && d2.startsWith(str3) && !list.contains(str2)) {
                    list.add(str2);
                }
            }
        } catch (Throwable th) {
            while (true) {
                f.b(th);
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0053, code lost:
        if (r6.contains(r4) != false) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0055, code lost:
        r6.add(r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.util.List<java.lang.String> r6) {
        /*
            r0 = 1
            if (r2 != r0) goto L_0x0017
            boolean r2 = f(r3)     // Catch: all -> 0x0014
            if (r2 == 0) goto L_0x0086
            boolean r2 = r6.contains(r4)     // Catch: all -> 0x0014
            if (r2 != 0) goto L_0x0086
            r6.add(r4)     // Catch: all -> 0x0014
            goto L_0x0086
        L_0x0014:
            r2 = move-exception
            goto L_0x0083
        L_0x0017:
            r0 = 2
            if (r2 != r0) goto L_0x002a
            boolean r2 = f(r3)     // Catch: all -> 0x0014
            if (r2 != 0) goto L_0x0086
            boolean r2 = r6.contains(r4)     // Catch: all -> 0x0014
            if (r2 != 0) goto L_0x0086
            r6.add(r4)     // Catch: all -> 0x0014
            goto L_0x0086
        L_0x002a:
            r0 = 3
            if (r2 != r0) goto L_0x0086
            boolean r2 = android.text.TextUtils.isEmpty(r5)     // Catch: all -> 0x0014
            if (r2 != 0) goto L_0x0086
            r2 = 0
            java.io.FileReader r0 = new java.io.FileReader     // Catch: all -> 0x0067
            java.io.File r1 = new java.io.File     // Catch: all -> 0x0067
            r1.<init>(r3)     // Catch: all -> 0x0067
            r0.<init>(r1)     // Catch: all -> 0x0067
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: all -> 0x0063
            r3.<init>(r0)     // Catch: all -> 0x0063
        L_0x0043:
            java.lang.String r2 = r3.readLine()     // Catch: all -> 0x005f
            if (r2 == 0) goto L_0x0058
            boolean r2 = r2.contains(r5)     // Catch: all -> 0x005f
            if (r2 == 0) goto L_0x0043
            boolean r2 = r6.contains(r4)     // Catch: all -> 0x005f
            if (r2 != 0) goto L_0x0058
            r6.add(r4)     // Catch: all -> 0x005f
        L_0x0058:
            r0.close()     // Catch: all -> 0x0014
            r3.close()     // Catch: all -> 0x0014
            goto L_0x0086
        L_0x005f:
            r2 = move-exception
            r4 = r3
            r3 = r2
            goto L_0x0065
        L_0x0063:
            r3 = move-exception
            r4 = r2
        L_0x0065:
            r2 = r0
            goto L_0x0069
        L_0x0067:
            r3 = move-exception
            r4 = r2
        L_0x0069:
            com.baidu.mshield.x6.f.f.b(r3)     // Catch: all -> 0x0077
            if (r2 == 0) goto L_0x0071
            r2.close()     // Catch: all -> 0x0014
        L_0x0071:
            if (r4 == 0) goto L_0x0086
            r4.close()     // Catch: all -> 0x0014
            goto L_0x0086
        L_0x0077:
            r3 = move-exception
            if (r2 == 0) goto L_0x007d
            r2.close()     // Catch: all -> 0x0014
        L_0x007d:
            if (r4 == 0) goto L_0x0082
            r4.close()     // Catch: all -> 0x0014
        L_0x0082:
            throw r3     // Catch: all -> 0x0014
        L_0x0083:
            com.baidu.mshield.x6.f.f.b(r2)
        L_0x0086:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x6.c.a.b(int, java.lang.String, java.lang.String, java.lang.String, java.util.List):void");
    }

    public static long c(String str) {
        String readLine;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile("proc/self/maps", "r");
            do {
                readLine = randomAccessFile.readLine();
                if (readLine == null) {
                    break;
                }
                readLine = readLine.trim();
            } while (!readLine.endsWith(str));
            long e = !TextUtils.isEmpty(readLine) ? e(readLine.split("-")[0]) : 0;
            randomAccessFile.close();
            return e;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String d(String str) {
        try {
            Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Throwable th) {
            f.b(th);
            return null;
        }
    }

    public static void d(int i, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            com.baidu.mshield.b.c.a.b("hanldeEmulatorData9 item=" + str);
            String str4 = (String) com.baidu.xclient.gdid.a.a(10, str, str3, (Object) null);
            com.baidu.mshield.b.c.a.b("hanldeEmulatorData9 prop=" + str4);
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put(str2, str4);
            } else {
                jSONObject.put(str2, "");
            }
        } catch (Throwable th) {
            while (true) {
                f.b(th);
                return;
            }
        }
    }

    public static void c(int i, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            com.baidu.mshield.b.c.a.b("hanldeEmulatorData20 item=" + str);
            if (i == 0) {
                String str4 = (String) com.baidu.xclient.gdid.a.a(24, str, str3, (Object) null);
                jSONObject.put(str2, str4);
                com.baidu.mshield.b.c.a.b("hanldeEmulatorData20 pat=0, jniRet=" + str4);
            } else if (i == 2) {
                String str5 = (String) com.baidu.xclient.gdid.a.a(25, str, str3, (Object) null);
                jSONObject.put(str2, str5);
                com.baidu.mshield.b.c.a.b("hanldeEmulatorData20 pat=2, jniRet=" + str5);
            } else if (i == 3) {
                String str6 = (String) com.baidu.xclient.gdid.a.a(26, str, str3, (Object) null);
                jSONObject.put(str2, str6);
                com.baidu.mshield.b.c.a.b("hanldeEmulatorData20 pat=3, jniRet=" + str6);
            }
        } catch (Throwable th) {
            while (true) {
                f.b(th);
                return;
            }
        }
    }

    public static long e(String str) {
        try {
            return Long.valueOf(str, 16).longValue();
        } catch (NumberFormatException e) {
            f.b(e);
            return -2147483648L;
        }
    }

    public static boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            String a2 = com.baidu.xclient.gdid.a.a(str);
            com.baidu.mshield.b.c.a.b("GH getFileInode===" + a2);
            if ("-1".equals(new JSONObject(a2).optString("0"))) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            f.b(th);
            return false;
        }
    }

    public static JSONObject b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                String valueOf = String.valueOf(jSONObject2.getInt("eid"));
                int i2 = jSONObject2.getInt("pattern");
                String string = jSONObject2.getString(MapController.ITEM_LAYER_TAG);
                int i3 = jSONObject2.getInt("type");
                String string2 = jSONObject2.getString("value");
                if (i3 == 9 && !TextUtils.isEmpty(string)) {
                    d(i2, string, valueOf, string2, jSONObject);
                } else if (i3 == 11 && !TextUtils.isEmpty(string)) {
                    a(i2, string, valueOf, string2, jSONObject);
                } else if (i3 == 12 && !TextUtils.isEmpty(string)) {
                    b(i2, string, valueOf, string2, jSONObject);
                } else if (i3 == 20 && !TextUtils.isEmpty(string)) {
                    c(i2, string, valueOf, string2, jSONObject);
                }
            }
            return jSONObject;
        } catch (Throwable th) {
            f.b(th);
            return null;
        }
    }

    public static void b(int i, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            com.baidu.mshield.b.c.a.b("hanldeEmulatorData12 item=" + str);
            com.baidu.mshield.b.c.a.b("hanldeEmulatorData12 value=" + str3);
            if (i == 0) {
                String str4 = (String) com.baidu.xclient.gdid.a.a(23, str, Integer.valueOf(Integer.parseInt(str3)), (Object) null);
                jSONObject.put(str2, str4);
                com.baidu.mshield.b.c.a.b("hanldeEmulatorData12 pat=0, jniRet=" + str4);
            }
        } catch (Throwable th) {
            f.b(th);
        }
    }

    @SuppressLint({"MissingPermission"})
    public static String a(Context context) {
        return "";
    }

    public static List<String> a(String str) {
        BufferedReader bufferedReader;
        FileReader fileReader;
        Throwable th;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String valueOf = String.valueOf(jSONObject.getInt("eid"));
                int i2 = jSONObject.getInt("pattern");
                String string = jSONObject.getString(MapController.ITEM_LAYER_TAG);
                int i3 = jSONObject.getInt("type");
                String string2 = jSONObject.getString("value");
                if (i3 == 0 && !TextUtils.isEmpty(string)) {
                    a(i2, string, valueOf, string2, arrayList);
                } else if (i3 == 1 && !TextUtils.isEmpty(string)) {
                    b(i2, string, valueOf, string2, arrayList);
                } else if (i3 == 2 && !TextUtils.isEmpty(string)) {
                    e(i2, string, valueOf, string2, arrayList);
                } else if (i3 == 3 && !TextUtils.isEmpty(string)) {
                    f(i2, string, valueOf, string2, arrayList);
                } else if (i3 == 4 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                    try {
                        fileReader = new FileReader(new File(UCDeviceInfoUtil.PROC_CPU_INFO));
                        try {
                            bufferedReader = new BufferedReader(fileReader);
                            while (true) {
                                try {
                                    String readLine = bufferedReader.readLine();
                                    if (readLine == null) {
                                        break;
                                    } else if (readLine.contains(string)) {
                                        String a2 = a(readLine, string);
                                        if (!TextUtils.isEmpty(a2) && a2.startsWith(string2)) {
                                            if (!arrayList.contains(valueOf)) {
                                                arrayList.add(valueOf);
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    f.b(th);
                                    if (fileReader != null) {
                                        fileReader.close();
                                    }
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                }
                            }
                            fileReader.close();
                            bufferedReader.close();
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedReader = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        fileReader = null;
                        bufferedReader = null;
                    }
                } else if (i3 == 13 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                    c(i2, string, valueOf, string2, arrayList);
                } else if (i3 == 14 && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string)) {
                    d(i2, string, valueOf, string2, arrayList);
                }
            }
            return arrayList;
        } catch (Throwable th5) {
            f.b(th5);
            return null;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:10:0x0022
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1148)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1020)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    public static void a(int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.util.List<java.lang.String> r7) {
        /*
            r6 = 1
            r0 = 0
            java.lang.String r1 = "."
            java.lang.String r2 = "/"
            if (r3 != r6) goto L_0x0024
            boolean r3 = r4.contains(r2)     // Catch: all -> 0x0022
            if (r3 == 0) goto L_0x003e
            java.lang.String r3 = r4.replace(r2, r1)     // Catch: all -> 0x0022
            java.lang.ClassLoader r4 = java.lang.ClassLoader.getSystemClassLoader()     // Catch: ClassNotFoundException -> 0x001d, all -> 0x0022
            java.lang.Class.forName(r3, r0, r4)     // Catch: ClassNotFoundException -> 0x001d, all -> 0x0022
            r7.add(r5)     // Catch: ClassNotFoundException -> 0x001d, all -> 0x0022
            goto L_0x003e
        L_0x001d:
            r3 = move-exception
            com.baidu.mshield.x6.f.f.b(r3)     // Catch: all -> 0x0022
            goto L_0x003e
        L_0x0022:
            r3 = move-exception
            goto L_0x003b
        L_0x0024:
            r6 = 2
            if (r3 != r6) goto L_0x003e
            java.lang.String r3 = r4.replace(r2, r1)     // Catch: all -> 0x0022
            java.lang.ClassLoader r4 = java.lang.ClassLoader.getSystemClassLoader()     // Catch: ClassNotFoundException -> 0x0033, all -> 0x0022
            java.lang.Class.forName(r3, r0, r4)     // Catch: ClassNotFoundException -> 0x0033, all -> 0x0022
            goto L_0x003e
        L_0x0033:
            r3 = move-exception
            com.baidu.mshield.x6.f.f.b(r3)     // Catch: all -> 0x0022
            r7.add(r5)     // Catch: all -> 0x0022
            goto L_0x003e
        L_0x003b:
            com.baidu.mshield.x6.f.f.b(r3)
        L_0x003e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x6.c.a.a(int, java.lang.String, java.lang.String, java.lang.String, java.util.List):void");
    }

    public static boolean a(String str, String str2, int i) {
        int i2 = i - 1;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String replaceAll = str.replaceAll("\\?", "");
                File[] listFiles = new File(replaceAll).listFiles();
                if (listFiles != null && listFiles.length > 0) {
                    for (File file : listFiles) {
                        String name = file.getName();
                        if (name != null && name.contains(str2)) {
                            return true;
                        }
                        if ((name == null || !name.equals(".")) && ((name == null || !name.equals("..")) && i > 0)) {
                            File file2 = new File(replaceAll, file.getName());
                            if (file2.isDirectory()) {
                                return a(file2.getAbsolutePath(), str2, i2);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                f.b(th);
            }
        }
        return false;
    }

    public static String a(String str, String str2) {
        try {
            Matcher matcher = Pattern.compile("(?i)" + str2 + "\t*: (.*)").matcher(str);
            if (matcher.matches()) {
                return matcher.group(1);
            }
            return null;
        } catch (Throwable th) {
            f.b(th);
            return null;
        }
    }

    public static void a(int i, String str, String str2, String str3, JSONObject jSONObject) {
        try {
            com.baidu.mshield.b.c.a.b("hanldeEmulatorData11 item=" + str);
            if (i == 0) {
                String str4 = (String) com.baidu.xclient.gdid.a.a(21, str, str3, (Object) null);
                jSONObject.put(str2, str4);
                com.baidu.mshield.b.c.a.b("hanldeEmulatorData11 pat=0, jniRet=" + str4);
            } else if (i == 1) {
                String str5 = (String) com.baidu.xclient.gdid.a.a(22, str, str3, (Object) null);
                jSONObject.put(str2, str5);
                com.baidu.mshield.b.c.a.b("hanldeEmulatorData11 pat=1, jniRet=" + str5);
            }
        } catch (Throwable th) {
            while (true) {
                f.b(th);
                return;
            }
        }
    }
}
