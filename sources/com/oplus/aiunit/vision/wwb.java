package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.util.ArrayMap;
import android.util.Log;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.preference.PreferenceManager;
import com.google.gson.Gson;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: LocalSourceManager.java */
/* loaded from: classes11.dex */
public abstract class wwb<T, U> {

    /* renamed from: a  reason: collision with root package name */
    public final String f11881a;
    public final String b;
    public final nq1 c;
    public int f;
    public final HashMap e = new HashMap();
    public boolean g = false;
    public final HashMap h = new HashMap();
    public final int i = 3;
    public final LocalBroadcastManager d = LocalBroadcastManager.getInstance(zt4.f13129a);

    /* compiled from: LocalSourceManager.java */
    /* loaded from: classes11.dex */
    public class a implements s6i {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ dt5 f11882a;

        public a(dt5 dt5) {
            this.f11882a = dt5;
        }

        @Override // com.oplus.aiunit.vision.s6i
        public final void a(long j, long j2, boolean z) {
            dt5 dt5 = this.f11882a;
            if (dt5 != null && j2 != 0) {
                dt5.onProgress((int) (((((float) j) * 1.0f) / ((float) j2)) * 100.0f));
            }
        }
    }

    /* compiled from: LocalSourceManager.java */
    /* loaded from: classes11.dex */
    public class b implements x41<tt7> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f11883a;
        public final /* synthetic */ dt5 b;

        public b(String str, dt5 dt5) {
            this.f11883a = str;
            this.b = dt5;
        }

        @Override // com.oplus.aiunit.vision.x41
        public final void onFailed(int i, String str) {
            kg8.d("LocalSourceManager", "onFailed, code=" + i + ", msg=" + str);
            dt5 dt5 = this.b;
            if (dt5 != null) {
                dt5.onError(i);
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.x41
        public final void onSuccess(tt7 tt7) {
            tt7 tt72 = tt7;
            Log.i("LocalSourceManager", "onSuccess, file=" + this.f11883a + ", fileExist=" + tt72.e());
            dt5 dt5 = this.b;
            if (dt5 != null) {
                dt5.a(0, tt72.f());
            }
        }
    }

    public wwb(String str, nq1 nq1, String str2) {
        this.f11881a = str;
        this.c = nq1;
        this.b = str2;
    }

    public static String d(String str, String str2, dt5 dt5, boolean z) {
        Context context = zt4.f13129a;
        IDownloadAbility iDownloadAbility = (IDownloadAbility) ((GalleryApplication) context).a(IDownloadAbility.class);
        if (iDownloadAbility == null) {
            dt5.onError(-1);
            return null;
        }
        String Y = iDownloadAbility.Y(context, new b(str2, dt5), new vs5(context, str, str2, new a(dt5), z));
        iDownloadAbility.close();
        return Y;
    }

    public static String e(String str) {
        Context context = zt4.f13129a;
        if (context == null) {
            kg8.o("LocalSourceManager", "context is null", null);
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String str2 = tt7.c;
        return fu.a(sb, str2, "resource", str2, str);
    }

    public static List k(Context context, String str, Type type) {
        Throwable th;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Exception e;
        BufferedReader bufferedReader2 = null;
        try {
            inputStreamReader = new InputStreamReader(context.getAssets().open(str), "UTF-8");
            try {
                bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    try {
                        StringBuffer stringBuffer = new StringBuffer();
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                stringBuffer.append(readLine);
                                stringBuffer.append("\n");
                            } else {
                                List list = (List) new Gson().fromJson(stringBuffer.toString(), type);
                                yfa.a(bufferedReader);
                                yfa.a(inputStreamReader);
                                return list;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        kg8.o("LocalSourceManager", "parseConfig error", e);
                        yfa.a(bufferedReader);
                        yfa.a(inputStreamReader);
                        return null;
                    }
                } catch (Throwable th2) {
                    bufferedReader2 = bufferedReader;
                    th = th2;
                    yfa.a(bufferedReader2);
                    yfa.a(inputStreamReader);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                yfa.a(bufferedReader2);
                yfa.a(inputStreamReader);
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            bufferedReader = null;
            inputStreamReader = null;
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = null;
        }
    }

    public final void a() {
        if (!this.g) {
            this.g = true;
            kg8.e("LocalSourceManager", "cancelAll", null);
            ihd c = ihd.c();
            ReentrantReadWriteLock reentrantReadWriteLock = c.d;
            try {
                reentrantReadWriteLock.writeLock().lock();
                c.f5500a.clear();
                LinkedList<hhd> linkedList = c.b;
                linkedList.clear();
                ArrayMap arrayMap = c.c;
                for (hhd hhd : arrayMap.values()) {
                    hhd.a(true);
                }
                arrayMap.clear();
                kg8.b("NetTaskManager", 3, "cancelAll : unRun task size:" + linkedList.size() + ",Running task size :" + arrayMap.size());
            } finally {
                reentrantReadWriteLock.writeLock().unlock();
            }
        }
    }

    public final synchronized void b(int i, int i2) {
        kg8.e("LocalSourceManager", "change resourceId " + i + ",from " + ((Integer) this.e.get(Integer.valueOf(i))) + " to " + i2, null);
        this.e.put(Integer.valueOf(i), Integer.valueOf(i2));
        if (i2 == 2) {
            this.f = i;
        } else if (this.f == i) {
            this.f = -1;
        }
    }

    public final synchronized void c() {
        kg8.e("LocalSourceManager", "clearDownloadInfo", null);
        this.h.clear();
    }

    public final synchronized int f(int i) {
        int i2;
        Integer num = (Integer) this.h.get(Integer.valueOf(i));
        if (num == null) {
            i2 = -1;
        } else {
            i2 = num.intValue();
        }
        return i2;
    }

    public final synchronized ArrayList g() {
        if (this.h.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : this.h.keySet()) {
            if (!(((Integer) this.h.get(num)).intValue() == 100 || num.intValue() == this.f || ((Integer) this.h.get(num)).intValue() == -1)) {
                arrayList.add(num);
            }
        }
        return arrayList;
    }

    public final synchronized boolean h(int i) {
        Integer num = (Integer) this.e.get(Integer.valueOf(i));
        boolean z = false;
        if (num == null) {
            return false;
        }
        if (num.intValue() == 2) {
            z = true;
        }
        return z;
    }

    public final synchronized boolean i(int i) {
        Integer num = (Integer) this.h.get(Integer.valueOf(i));
        if (num != null && num.intValue() < 100) {
            if (num.intValue() >= 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        Context context = zt4.f13129a;
        if (context == null) {
            kg8.o("LocalSourceManager", "context is null", null);
            return false;
        }
        long j = 0;
        try {
            j = PreferenceManager.getDefaultSharedPreferences(context).getLong(this.f11881a, 0);
        } catch (Exception unused) {
        }
        if (System.currentTimeMillis() - j < 1800000) {
            return true;
        }
        return false;
    }

    public final synchronized void l(int i) {
        if (this.h.containsKey(Integer.valueOf(i))) {
            this.h.put(Integer.valueOf(i), -1);
        }
    }

    public final void m(int i, int i2, int i3, boolean z) {
        StringBuilder a2 = bl2.a("[sendBroadcast] state->", i, ",code->", i2, ",needDownloadTheme->");
        a2.append(z);
        a2.append(".mActionDownloadState->");
        String str = this.b;
        a2.append(str);
        kg8.d("LocalSourceManager", a2.toString());
        Intent intent = new Intent(str);
        intent.putExtra("download_state", i);
        intent.putExtra("download_code", i2);
        intent.putExtra("download_resource_id", i3);
        intent.putExtra("download_theme", z);
        this.d.sendBroadcast(intent);
        if (i == 2) {
            o(i3, 100);
        }
    }

    public final void n(int i, int i2) {
        o(i, i2);
        Intent intent = new Intent(this.b);
        intent.putExtra("download_state", 1);
        intent.putExtra("download_resource_id", i);
        intent.putExtra("download_progress", i2);
        this.d.sendBroadcast(intent);
    }

    public final synchronized void o(int i, int i2) {
        if (!this.g) {
            this.h.put(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }
}
