package com.baidu.mapsdkplatform.comapi.map;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapapi.http.AsyncHttpClient;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapsdkplatform.comapi.commonutils.b.c;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.j5i;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.mu4;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.ydo;
import com.oplus.aiunit.vision.zm7;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.tblplayer.Constants;
import com.oua.albumclassifier.BuildConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CustomMapStyleLoader.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f916a = "c";
    private AsyncHttpClient b;

    /* compiled from: CustomMapStyleLoader.java */
    /* loaded from: classes.dex */
    public class a extends HttpClient.ProtoResultCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f917a;
        final /* synthetic */ String b;
        final /* synthetic */ AbstractC0031c c;

        public a(Context context, String str, AbstractC0031c cVar) {
            this.f917a = context;
            this.b = str;
            this.c = cVar;
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onFailed(HttpClient.HttpStateError httpStateError) {
            String a2 = c.this.a(this.f917a, this.b);
            if (!c.this.b(a2)) {
                a2 = null;
            }
            AbstractC0031c cVar = this.c;
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), a2);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.a a3 = com.baidu.mapsdkplatform.comapi.commonutils.a.a();
                a3.a("CustomMap failed error = " + httpStateError.ordinal());
            }
        }

        @Override // com.baidu.mapapi.http.HttpClient.ProtoResultCallback
        public void onSuccess(String str) {
            c.this.a(this.f917a, str, this.b, this.c);
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.a a2 = com.baidu.mapsdkplatform.comapi.commonutils.a.a();
                a2.a("CustomMap result = " + str);
            }
        }
    }

    /* compiled from: CustomMapStyleLoader.java */
    /* renamed from: com.baidu.mapsdkplatform.comapi.map.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0031c {
        void onCustomMapStyleLoadFailed(int i, String str, String str2);

        void onCustomMapStyleLoadSuccess(boolean z, String str);

        void onPreLoadLastCustomMapStyle(String str);
    }

    /* compiled from: CustomMapStyleLoader.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        private static final c f919a = new c(null);
    }

    public /* synthetic */ c(a aVar) {
        this();
    }

    /* access modifiers changed from: private */
    public boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return j5i.a(str);
    }

    private c() {
        this.b = new AsyncHttpClient();
    }

    public static c a() {
        return d.f919a;
    }

    private void b(Context context, String str, String str2, AbstractC0031c cVar) {
        this.b.get(str, new a(context, str2, cVar));
    }

    private String b(Context context, String str) {
        if (!b(a(context, str))) {
            return "";
        }
        try {
            JSONArray jSONArray = new JSONArray(a(context));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String optString = ((JSONObject) jSONArray.opt(i)).optString(str);
                if (!TextUtils.isEmpty(optString)) {
                    return optString;
                }
            }
            return "";
        } catch (JSONException unused) {
            return "";
        }
    }

    public void a(Context context, String str, AbstractC0031c cVar) {
        a(context, str, true, cVar);
    }

    private void a(Context context, String str, boolean z, AbstractC0031c cVar) {
        String a2 = a(context, str);
        if (!b(a2)) {
            a2 = null;
        }
        if (cVar != null) {
            cVar.onPreLoadLastCustomMapStyle(a2);
        }
        if (!NetworkUtil.isNetworkAvailable(context)) {
            if (cVar != null) {
                HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.NETWORK_ERROR;
                cVar.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), a2);
            }
        } else if (!TextUtils.isEmpty(str)) {
            String a3 = a(context, str, z);
            if (TextUtils.isEmpty(a3)) {
                Log.e(f916a, "build request url failed");
            } else {
                b(context, a3, str, cVar);
            }
        }
    }

    /* compiled from: CustomMapStyleLoader.java */
    /* loaded from: classes.dex */
    public class b implements c.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f918a;
        final /* synthetic */ String b;
        final /* synthetic */ AbstractC0031c c;
        final /* synthetic */ String d;
        final /* synthetic */ String e;

        public b(Context context, String str, AbstractC0031c cVar, String str2, String str3) {
            this.f918a = context;
            this.b = str;
            this.c = cVar;
            this.d = str2;
            this.e = str3;
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.b.c.d
        public void a(File file) {
            boolean a2 = c.this.a(this.f918a, file, this.b);
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.a a3 = com.baidu.mapsdkplatform.comapi.commonutils.a.a();
                a3.a("CustomMap loadStyleFile success ret = " + a2);
            }
            String str = null;
            if (!a2) {
                AbstractC0031c cVar = this.c;
                if (cVar != null) {
                    cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "UnZipStyleFile onFailed", null);
                    return;
                }
                return;
            }
            c.this.a(this.f918a, this.b, this.d);
            if (this.c != null) {
                if (c.this.b(this.e)) {
                    str = this.e;
                }
                this.c.onCustomMapStyleLoadSuccess(true, str);
            }
        }

        @Override // com.baidu.mapsdkplatform.comapi.commonutils.b.c.d
        public void a() {
            AbstractC0031c cVar = this.c;
            if (cVar != null) {
                cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "loadStyleFile onFailed", null);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                com.baidu.mapsdkplatform.comapi.commonutils.a.a().a("CustomMap loadStyleFile failed");
            }
        }
    }

    private String a(Context context, String str, boolean z) {
        if (context == null) {
            return "";
        }
        String b2 = b(context, str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MapBundleKey.MapObjKey.OBJ_STYLE_ID, str);
        if (z) {
            linkedHashMap.put("type", BuildConfig.BUILD_TYPE);
        } else {
            linkedHashMap.put("type", "edit");
        }
        linkedHashMap.put("md5", b2);
        linkedHashMap.put("token", SyncSysInfo.getAuthToken());
        StringBuilder a2 = wdo.a(a(linkedHashMap));
        a2.append(SyncSysInfo.getPhoneInfo());
        String sb = a2.toString();
        StringBuilder b3 = zm7.b(sb, "&sign=");
        b3.append(AppMD5.getSignMD5String(sb));
        return o58.a(new StringBuilder(), a("api.map.baidu.com/sdkproxy/v2/lbs_androidsdk/custom/v2/getjsonstyle"), Constants.STRING_VALUE_UNSET, b3.toString());
    }

    private String a(Map<String, String> map) {
        if (map.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str : map.keySet()) {
            String encodeUrlParamsValue = AppMD5.encodeUrlParamsValue(map.get(str));
            if (i == 0) {
                mu4.c(sb, str, "=", encodeUrlParamsValue);
            } else {
                ydo.a(sb, BuildHeader.CONNECT_CHAR, str, "=", encodeUrlParamsValue);
            }
            i++;
        }
        return sb.toString();
    }

    private String a(String str) {
        if (HttpClient.isHttpsEnable) {
            return lda.b("https://", str);
        }
        return lda.b("http://", str);
    }

    /* access modifiers changed from: private */
    public void a(Context context, String str, String str2, AbstractC0031c cVar) {
        String a2 = a(context, str2);
        String str3 = b(a2) ? a2 : null;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("status");
                String optString = jSONObject.optString("message");
                if (!a(optInt, a2)) {
                    if (cVar != null) {
                        cVar.onCustomMapStyleLoadSuccess(false, str3);
                    }
                } else if (optInt == 0) {
                    JSONObject optJSONObject = jSONObject.optJSONObject("data");
                    if (optJSONObject != null && optJSONObject.length() != 0) {
                        a(context, optJSONObject.optString("pb_url", ""), str2, optJSONObject.optString("md5", ""), cVar);
                    } else if (cVar != null) {
                        cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.SERVER_ERROR.ordinal(), "custom style data is null", str3);
                    }
                } else if (cVar != null) {
                    cVar.onCustomMapStyleLoadFailed(optInt, optString, str3);
                }
            } catch (JSONException unused) {
                if (cVar != null) {
                    cVar.onCustomMapStyleLoadFailed(HttpClient.HttpStateError.INNER_ERROR.ordinal(), "parse response result failed", str3);
                }
            }
        } else if (cVar != null) {
            HttpClient.HttpStateError httpStateError = HttpClient.HttpStateError.SERVER_ERROR;
            cVar.onCustomMapStyleLoadFailed(httpStateError.ordinal(), httpStateError.name(), str3);
        }
    }

    private boolean a(int i, String str) {
        return 103 != i || !b(str);
    }

    /* access modifiers changed from: private */
    public String a(Context context, String str) {
        if (context == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        return fu.a(sb, File.separator, "sc_sty_", str, ".sty");
    }

    private void a(Context context, String str, String str2, String str3, AbstractC0031c cVar) {
        if (!TextUtils.isEmpty(str) && context != null) {
            String a2 = a(str);
            String a3 = a(context, str2);
            new com.baidu.mapsdkplatform.comapi.commonutils.b.c().a(a2, context.getFilesDir().getAbsolutePath(), eq.a(str2, ".zip"), 2, new b(context, str2, cVar, str3, a3));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String a(android.content.Context r5) {
        /*
            r4 = this;
            r4 = 0
            if (r5 != 0) goto L_0x0004
            return r4
        L_0x0004:
            java.io.File r5 = r5.getFilesDir()
            java.lang.String r5 = r5.getAbsolutePath()
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "ver.cfg"
            r0.<init>(r5, r1)
            boolean r5 = r0.exists()
            java.lang.String r1 = ""
            if (r5 != 0) goto L_0x001d
            return r1
        L_0x001d:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: IOException -> 0x0047, all -> 0x0045
            java.io.FileReader r3 = new java.io.FileReader     // Catch: IOException -> 0x0047, all -> 0x0045
            r3.<init>(r0)     // Catch: IOException -> 0x0047, all -> 0x0045
            r2.<init>(r3)     // Catch: IOException -> 0x0047, all -> 0x0045
        L_0x002c:
            java.lang.String r4 = r2.readLine()     // Catch: IOException -> 0x0043, all -> 0x0058
            if (r4 == 0) goto L_0x0036
            r5.append(r4)     // Catch: IOException -> 0x0043, all -> 0x0058
            goto L_0x002c
        L_0x0036:
            r2.close()     // Catch: IOException -> 0x003a
            goto L_0x003e
        L_0x003a:
            r4 = move-exception
            r4.printStackTrace()
        L_0x003e:
            java.lang.String r4 = r5.toString()
            return r4
        L_0x0043:
            r4 = move-exception
            goto L_0x004a
        L_0x0045:
            r5 = move-exception
            goto L_0x005b
        L_0x0047:
            r5 = move-exception
            r2 = r4
            r4 = r5
        L_0x004a:
            r4.printStackTrace()     // Catch: all -> 0x0058
            if (r2 == 0) goto L_0x0057
            r2.close()     // Catch: IOException -> 0x0053
            goto L_0x0057
        L_0x0053:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0057:
            return r1
        L_0x0058:
            r4 = move-exception
            r5 = r4
            r4 = r2
        L_0x005b:
            if (r4 == 0) goto L_0x0065
            r4.close()     // Catch: IOException -> 0x0061
            goto L_0x0065
        L_0x0061:
            r4 = move-exception
            r4.printStackTrace()
        L_0x0065:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapsdkplatform.comapi.map.c.a(android.content.Context):java.lang.String");
    }

    /* access modifiers changed from: private */
    public void a(Context context, String str, String str2) {
        Throwable th;
        Exception e;
        JSONArray jSONArray;
        PrintWriter printWriter;
        if (context != null) {
            File file = new File(context.getFilesDir().getAbsolutePath(), "ver.cfg");
            String a2 = a(context);
            PrintWriter printWriter2 = null;
            try {
                try {
                    if (TextUtils.isEmpty(a2)) {
                        jSONArray = new JSONArray();
                    } else {
                        jSONArray = new JSONArray(a2);
                    }
                    int length = jSONArray.length();
                    if (length == 0) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(str, str2);
                        jSONArray.put(jSONObject);
                    } else {
                        int i = 0;
                        JSONObject jSONObject2 = null;
                        while (true) {
                            if (i >= length) {
                                i = -1;
                                break;
                            }
                            jSONObject2 = (JSONObject) jSONArray.opt(i);
                            if (jSONObject2 != null && jSONObject2.has(str)) {
                                break;
                            }
                            i++;
                        }
                        if (i == -1 || jSONObject2 == null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put(str, str2);
                            jSONArray.put(jSONObject3);
                        } else {
                            jSONObject2.put(str, str2);
                            jSONArray.put(i, jSONObject2);
                        }
                    }
                    printWriter = new PrintWriter(new FileWriter(file.getAbsoluteFile()));
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                printWriter.write(jSONArray.toString());
                printWriter.close();
            } catch (Exception e3) {
                e = e3;
                printWriter2 = printWriter;
                e.printStackTrace();
                if (printWriter2 != null) {
                    printWriter2.close();
                }
            } catch (Throwable th3) {
                th = th3;
                printWriter2 = printWriter;
                if (printWriter2 != null) {
                    printWriter2.close();
                }
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public boolean a(Context context, File file, String str) {
        Throwable th;
        ZipFile zipFile;
        FileNotFoundException e;
        ZipException e2;
        IOException e3;
        NullPointerException e4;
        IllegalStateException e5;
        SecurityException e6;
        ZipFile zipFile2;
        if (file == null || context == null) {
            return false;
        }
        try {
            try {
                zipFile = null;
                try {
                    zipFile2 = new ZipFile(file.getAbsoluteFile());
                } catch (FileNotFoundException e7) {
                    e = e7;
                } catch (IOException e8) {
                    e3 = e8;
                } catch (IllegalStateException e9) {
                    e5 = e9;
                } catch (NullPointerException e10) {
                    e4 = e10;
                } catch (SecurityException e11) {
                    e6 = e11;
                } catch (ZipException e12) {
                    e2 = e12;
                } catch (Exception unused) {
                }
            } catch (IOException e13) {
                Log.e(f916a, "Close zipFile failed", e13);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ZipEntry entry = zipFile2.getEntry(str + ".sty");
            if (entry == null) {
                try {
                    zipFile2.close();
                } catch (IOException e14) {
                    Log.e(f916a, "Close zipFile failed", e14);
                }
                return false;
            }
            boolean a2 = a(zipFile2.getInputStream(entry), new FileOutputStream(new File(a(context, str))));
            file.delete();
            try {
                zipFile2.close();
            } catch (IOException e15) {
                Log.e(f916a, "Close zipFile failed", e15);
            }
            return a2;
        } catch (FileNotFoundException e16) {
            e = e16;
            zipFile = zipFile2;
            Log.e(f916a, "unzip style file FileNotFoundException", e);
            if (zipFile != null) {
                zipFile.close();
            }
            return false;
        } catch (IOException e17) {
            e3 = e17;
            zipFile = zipFile2;
            Log.e(f916a, "unzip style file IOException", e3);
            if (zipFile != null) {
                zipFile.close();
            }
            return false;
        } catch (IllegalStateException e18) {
            e5 = e18;
            zipFile = zipFile2;
            Log.e(f916a, "unzip style file IllegalStateException", e5);
            if (zipFile != null) {
                zipFile.close();
            }
            return false;
        } catch (NullPointerException e19) {
            e4 = e19;
            zipFile = zipFile2;
            Log.e(f916a, "unzip style file NullPointerException", e4);
            if (zipFile != null) {
                zipFile.close();
            }
            return false;
        } catch (SecurityException e20) {
            e6 = e20;
            zipFile = zipFile2;
            Log.e(f916a, "unzip style file SecurityException", e6);
            if (zipFile != null) {
                zipFile.close();
            }
            return false;
        } catch (ZipException e21) {
            e2 = e21;
            zipFile = zipFile2;
            Log.e(f916a, "unzip style file ZipException", e2);
            if (zipFile != null) {
                zipFile.close();
            }
            return false;
        } catch (Exception unused2) {
            zipFile = zipFile2;
            if (zipFile != null) {
                zipFile.close();
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException e22) {
                    Log.e(f916a, "Close zipFile failed", e22);
                }
            }
            throw th;
        }
    }

    private boolean a(InputStream inputStream, FileOutputStream fileOutputStream) {
        if (inputStream == null || fileOutputStream == null) {
            return false;
        }
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    Log.e(f916a, "Close InputStream error", e);
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e2) {
                    Log.e(f916a, "Close OutputStream error", e2);
                }
                throw th;
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException e3) {
            Log.e(f916a, "Close InputStream error", e3);
        }
        try {
            fileOutputStream.close();
            return true;
        } catch (IOException e4) {
            Log.e(f916a, "Close OutputStream error", e4);
            return true;
        }
    }
}
