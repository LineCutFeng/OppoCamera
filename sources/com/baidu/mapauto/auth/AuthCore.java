package com.baidu.mapauto.auth;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.media3.common.MediaLibraryInfo;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.net.c;
import com.baidu.mapauto.auth.util.LogUtil;
import com.oplus.tblplayer.ffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

/* loaded from: classes.dex */
public class AuthCore {
    public static final String TAG = "AuthCore";
    public static final int TYPE_LICENSE_ALL = 3;
    public static final int TYPE_LICENSE_FILE = 1;
    public static final int TYPE_LICENSE_FUNCTION = 2;

    /* renamed from: a  reason: collision with root package name */
    public final com.baidu.mapauto.auth.data.license.impl.a f785a;
    public volatile com.baidu.mapauto.auth.data.license.impl.b b;
    public final ThreadPoolExecutor c;
    public final ThreadPoolExecutor d;
    public volatile com.baidu.mapauto.auth.process.a e;
    public volatile com.baidu.mapauto.auth.process.b f;
    public String g;
    public String h;
    public String i = "";

    /* loaded from: classes.dex */
    public static class AuthParam extends HashMap<String, Object> {
        public static final String KEY_EXTRA_APP_VERSION = "extra_app_version";
        public static final String KEY_EXTRA_CUID = "extra_cuid";
        public static final String KEY_EXTRA_MODE = "extra_mode";
        public static final String KEY_EXTRA_MODEL = "extra_model";
        public static final String KEY_EXTRA_OS_VERSION = "extra_os_version";

        public AuthParam() {
        }

        public AuthParam(String str, String str2, String str3, String str4, String str5, int i, Map<String, Object> map) {
            put("ak", str);
            put("channel", str2);
            put("device_id", str3);
            put(FFmpegMediaMetadataRetriever.METADATA_KEY_SERVICE_NAME, str4);
            put("function_name", str5);
            put("need_active", Integer.valueOf(i));
            if (map != null) {
                putAll(map);
            }
            put("sdk_version_name", MediaLibraryInfo.VERSION);
            put("sdk_version_code", 1);
        }

        public final AuthParam a() {
            AuthParam authParam = new AuthParam();
            for (String str : keySet()) {
                authParam.put(str, get(str));
            }
            return authParam;
        }

        public final String b() {
            Object obj = get("ak");
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }

        public final String c() {
            Object obj = get("channel");
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }

        public final String d() {
            Object obj = get("device_id");
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }

        public final String e() {
            Object obj = get(FFmpegMediaMetadataRetriever.METADATA_KEY_SERVICE_NAME);
            if (obj instanceof String) {
                return (String) obj;
            }
            return null;
        }

        public final boolean a(int i) {
            boolean z = !TextUtils.isEmpty(b()) && !TextUtils.isEmpty(e());
            if ((i & 2) == 2) {
                z = z && !TextUtils.isEmpty(c());
            }
            if ((i & 1) == 1) {
                return z && !TextUtils.isEmpty(d());
            }
            return z;
        }
    }

    /* loaded from: classes.dex */
    public class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            if (TextUtils.isEmpty(str) || !"https://api.map.baidu.com".contains(str)) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements ILicenseAuthListener {

        /* renamed from: a  reason: collision with root package name */
        public final ILicenseAuthListener f786a;
        public final Handler b = new Handler(Looper.getMainLooper());

        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Map f787a;

            public a(Map map) {
                this.f787a = map;
            }

            @Override // java.lang.Runnable
            public final void run() {
                LogUtil instance = LogUtil.getInstance();
                String str = AuthCore.TAG;
                StringBuilder a2 = b.a("授权成功(回调 ");
                a2.append(b.this.f786a);
                a2.append("): ");
                a2.append(this.f787a);
                instance.i(str, a2.toString());
                ILicenseAuthListener iLicenseAuthListener = b.this.f786a;
                if (iLicenseAuthListener != null) {
                    iLicenseAuthListener.onSuccess(this.f787a);
                }
            }
        }

        /* renamed from: com.baidu.mapauto.auth.AuthCore$b$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0018b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f788a;
            public final /* synthetic */ String b;
            public final /* synthetic */ Exception c;

            public RunnableC0018b(int i, String str, Exception exc) {
                this.f788a = i;
                this.b = str;
                this.c = exc;
            }

            @Override // java.lang.Runnable
            public final void run() {
                LogUtil instance = LogUtil.getInstance();
                String str = AuthCore.TAG;
                StringBuilder a2 = b.a("授权失败(回调 ");
                a2.append(b.this.f786a);
                a2.append("): code = ");
                a2.append(this.f788a);
                a2.append(", msg = ");
                a2.append(this.b);
                instance.e(str, a2.toString());
                ILicenseAuthListener iLicenseAuthListener = b.this.f786a;
                if (iLicenseAuthListener != null) {
                    iLicenseAuthListener.onError(this.f788a, this.b, this.c);
                }
            }
        }

        public b(ILicenseAuthListener iLicenseAuthListener) {
            this.f786a = iLicenseAuthListener;
        }

        @Override // com.baidu.mapauto.auth.ILicenseAuthListener
        public final void onError(int i, String str, Exception exc) {
            RunnableC0018b bVar = new RunnableC0018b(i, str, exc);
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                bVar.run();
            } else {
                this.b.post(bVar);
            }
        }

        @Override // com.baidu.mapauto.auth.ILicenseAuthListener
        public final void onSuccess(Map<String, Integer> map) {
            a aVar = new a(map);
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                aVar.run();
            } else {
                this.b.post(aVar);
            }
        }
    }

    public AuthCore() {
        HashMap hashMap = new HashMap(2);
        hashMap.put("sdk_version_name", MediaLibraryInfo.VERSION);
        hashMap.put("sdk_version_code", 1);
        this.f785a = new com.baidu.mapauto.auth.data.license.impl.a(new com.baidu.mapauto.auth.net.a(new c.a().d().c().b().a(hashMap).a(new a()).a()));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.c = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 60, timeUnit, new LinkedBlockingQueue());
        this.d = new ThreadPoolExecutor(3, Integer.MAX_VALUE, 60, timeUnit, new LinkedBlockingQueue());
    }

    public final void a(Context context, AuthParam authParam, int i, ILicenseAuthListener iLicenseAuthListener) {
        LogUtil.getInstance().i(TAG, "开始授权");
        b bVar = new b(iLicenseAuthListener);
        if (context == null) {
            bVar.onError(-1002, "context 不可以为空", null);
        } else if (!authParam.a(i)) {
            bVar.onError(-1002, "参数错误, 请确保 ak, channel, serviceName 、 file 类型下时的 deviceId 不为空", null);
        } else {
            this.g = authParam.b();
            this.h = authParam.d();
            this.i = authParam.c();
            if (this.b == null) {
                synchronized (AuthCore.class) {
                    if (this.b == null) {
                        this.b = new com.baidu.mapauto.auth.data.license.impl.b(new com.baidu.mapauto.auth.store.a(context));
                    }
                }
            }
            if (this.e == null) {
                synchronized (AuthCore.class) {
                    if (this.e == null) {
                        this.e = new com.baidu.mapauto.auth.process.a(3, this.f785a, this.b);
                    }
                }
            }
            if (this.f == null) {
                synchronized (AuthCore.class) {
                    if (this.f == null) {
                        this.f = new com.baidu.mapauto.auth.process.b(3, this.f785a, this.b);
                    }
                }
            }
            if (this.b instanceof com.baidu.mapauto.auth.data.license.impl.b) {
                com.baidu.mapauto.auth.data.license.impl.b bVar2 = this.b;
                String b2 = authParam.b();
                authParam.c();
                authParam.e();
                Object obj = authParam.get("function_name");
                if (obj instanceof String) {
                    String str = (String) obj;
                }
                String d = authParam.d();
                bVar2.getClass();
                bVar2.b = b2 + d;
            }
            this.c.submit(new a(this, i, bVar, authParam));
        }
    }

    public final HashMap a(Context context, String str, String str2, String str3, String str4, String str5, int i) {
        LogUtil instance = LogUtil.getInstance();
        String str6 = TAG;
        instance.i(str6, "本地: 开始授权");
        if (context != null) {
            String str7 = TextUtils.isEmpty(str) ? this.g : str;
            String str8 = TextUtils.isEmpty(str2) ? this.h : str2;
            AuthParam authParam = new AuthParam(str7, TextUtils.isEmpty(str3) ? this.i : str3, str8, str4, str5, 0, new HashMap(0));
            if (authParam.a(i)) {
                if (this.b == null) {
                    synchronized (AuthCore.class) {
                        if (this.b == null) {
                            this.b = new com.baidu.mapauto.auth.data.license.impl.b(new com.baidu.mapauto.auth.store.a(context));
                        }
                    }
                }
                if (this.b instanceof com.baidu.mapauto.auth.data.license.impl.b) {
                    com.baidu.mapauto.auth.data.license.impl.b bVar = this.b;
                    bVar.getClass();
                    bVar.b = str7 + str8;
                }
                ArrayList arrayList = new ArrayList(2);
                if ((i & 1) == 1) {
                    arrayList.add(new com.baidu.mapauto.auth.process.a(2, this.f785a, this.b));
                    LogUtil.getInstance().i(str6, "本地: 添加 license file 授权流程");
                }
                if ((i & 2) == 2) {
                    arrayList.add(new com.baidu.mapauto.auth.process.b(2, this.f785a, this.b));
                    LogUtil.getInstance().i(str6, "本地: 添加 license function 授权流程");
                }
                if (arrayList.isEmpty()) {
                    LogUtil.getInstance().i(str6, "本地: 没有发现任何授权流程");
                    return new HashMap(0);
                }
                HashMap hashMap = new HashMap();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    try {
                        hashMap.putAll(((BaseLicenseAuthDataStandardProcess) it.next()).a(authParam));
                    } catch (BaseLicenseAuthDataStandardProcess.ProcessException e) {
                        LogUtil instance2 = LogUtil.getInstance();
                        String str9 = TAG;
                        StringBuilder a2 = b.a("本地: 授权异常结束（");
                        a2.append(e.getMessage());
                        a2.append(")");
                        instance2.i(str9, a2.toString());
                        throw e;
                    }
                }
                LogUtil.getInstance().i(TAG, "本地: 授权成功结束");
                return hashMap;
            }
            LogUtil.getInstance().i(str6, "本地: 核心参数检测失败");
            throw new BaseLicenseAuthDataStandardProcess.ProcessException(-1002, "参数错误, 请确保 ak, channel, serviceName 、 file 类型下时的 deviceId 不为空");
        }
        LogUtil.getInstance().i(str6, "本地: context 为空");
        throw new BaseLicenseAuthDataStandardProcess.ProcessException(-1002, "context 不可以为空");
    }
}
