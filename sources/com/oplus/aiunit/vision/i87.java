package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.core.app.NotificationCompat;
import com.oplus.travelengine.IBinderPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Engine.kt */
/* loaded from: classes4.dex */
public abstract class i87 {
    public static IBinderPool b;
    public static Context c;
    public static int d;

    /* renamed from: a  reason: collision with root package name */
    public static final c f5384a = new c();
    public static final ArrayList e = new ArrayList();
    public static final ArrayList f = new ArrayList();
    public static final HashMap<Context, Boolean> g = new HashMap<>();
    public static final ArrayList<i87> h = new ArrayList<>();
    public static final b i = new b();

    /* compiled from: Engine.kt */
    /* loaded from: classes4.dex */
    public static final class a implements e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f5385a;
        public final /* synthetic */ Function0<Unit> b;

        public a(Function0<Unit> function0, Function0<Unit> function02) {
            this.f5385a = function0;
            this.b = function02;
        }

        @Override // com.oplus.aiunit.vision.i87.e
        public final void n() {
            this.b.invoke();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f5385a.invoke();
        }
    }

    /* compiled from: Engine.kt */
    @SourceDebugExtension({"SMAP\nEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Engine.kt\ncom/oplus/travelengine/engine/Engine$Companion$mConnection$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,241:1\n1855#2,2:242\n1855#2,2:244\n1855#2,2:246\n*S KotlinDebug\n*F\n+ 1 Engine.kt\ncom/oplus/travelengine/engine/Engine$Companion$mConnection$1\n*L\n54#1:242,2\n70#1:244,2\n89#1:246,2\n*E\n"})
    /* loaded from: classes4.dex */
    public static final class b implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "name");
            try {
                d0c.b("Engine", "onBindingDied, component name is " + componentName);
                synchronized (i87.f5384a) {
                    i87.d = 0;
                    Iterator it = i87.e.iterator();
                    while (it.hasNext()) {
                        ((e) it.next()).n();
                    }
                    i87.e.clear();
                    Unit unit = Unit.INSTANCE;
                }
                new Handler(Looper.getMainLooper()).postDelayed(new i31(2), 1000);
            } catch (Throwable th) {
                d0c.d("Engine", "onBindingDied", th);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Intrinsics.checkNotNullParameter(componentName, "name");
            Intrinsics.checkNotNullParameter(iBinder, NotificationCompat.CATEGORY_SERVICE);
            try {
                synchronized (i87.f5384a) {
                    d0c.a("Engine", "onServiceConnected, component name is " + componentName);
                    i87.d = 2;
                    ArrayList<i87> arrayList = i87.h;
                    int size = arrayList.size();
                    d0c.e("Engine", "serviceConnected engineInstance = " + size);
                    Iterator<i87> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().e();
                    }
                    HashMap<Context, Boolean> hashMap = i87.g;
                    c cVar = i87.f5384a;
                    Context context = i87.c;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                        context = null;
                    }
                    hashMap.put(context, Boolean.TRUE);
                    i87.b = IBinderPool.Stub.asInterface(iBinder);
                    Iterator it2 = i87.e.iterator();
                    while (it2.hasNext()) {
                        ((e) it2.next()).run();
                    }
                    i87.e.clear();
                    Unit unit = Unit.INSTANCE;
                }
                Iterator it3 = i87.f.iterator();
                while (it3.hasNext()) {
                    ((d) it3.next()).c();
                }
            } catch (Throwable th) {
                d0c.d("Engine", "onServiceConnected", th);
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "name");
            try {
                d0c.b("Engine", "onServiceDisconnected, component name is " + componentName);
                i87.b = null;
                i87.d = 0;
                Iterator it = i87.f.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).b();
                }
            } catch (Throwable th) {
                d0c.d("Engine", "onServiceDisconnected", th);
            }
        }
    }

    /* compiled from: Engine.kt */
    @SourceDebugExtension({"SMAP\nEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Engine.kt\ncom/oplus/travelengine/engine/Engine$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,241:1\n1855#2,2:242\n*S KotlinDebug\n*F\n+ 1 Engine.kt\ncom/oplus/travelengine/engine/Engine$Companion\n*L\n101#1:242,2\n*E\n"})
    /* loaded from: classes4.dex */
    public static final class c {
    }

    /* compiled from: Engine.kt */
    /* loaded from: classes4.dex */
    public interface d {
        void a();

        void b();

        void c();
    }

    /* compiled from: Engine.kt */
    /* loaded from: classes4.dex */
    public interface e extends Runnable {
        void n();
    }

    public i87() {
        h.add(this);
        d();
    }

    public static boolean a() {
        try {
            d0c.a("Engine", "start bind service");
            d = 1;
            Intent intent = new Intent("android.intent.action.RoamService");
            intent.setPackage("com.oplus.travelengine");
            Context context = c;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            boolean bindService = context.bindService(intent, i, 65);
            d0c.a("Engine", "bind service result： " + bindService);
            if (!bindService) {
                d = 0;
                d0c.g("Engine", "Bind service failed.");
            }
            return bindService;
        } catch (Exception e2) {
            d = 0;
            d0c.c("Engine", "bind service failed.", e2);
            return false;
        }
    }

    public static void b(Context context, Function0 function0, Function0 function02) {
        IBinderPool iBinderPool;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function0, "connSuccess");
        Intrinsics.checkNotNullParameter(function02, "connFailed");
        synchronized (f5384a) {
            try {
                c(context);
                iBinderPool = b;
            } catch (Exception e2) {
                d0c.c("Engine", "check service connect error.", e2);
                function02.invoke();
            }
            if (iBinderPool != null) {
                Intrinsics.checkNotNull(iBinderPool);
                if (iBinderPool.asBinder().isBinderAlive()) {
                    IBinderPool iBinderPool2 = b;
                    Intrinsics.checkNotNull(iBinderPool2);
                    if (iBinderPool2.asBinder().pingBinder() && d == 2) {
                        function0.invoke();
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            e.add(new a(function0, function02));
            if (d == 0 && !a()) {
                function02.invoke();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static void c(Context context) {
        if (j87.f5798a == null) {
            synchronized (j87.class) {
                if (j87.f5798a == null) {
                    j87.f5798a = new j87();
                }
            }
        }
        j87 j87 = j87.f5798a;
        context.getApplicationContext();
        j87.getClass();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        Intrinsics.checkNotNullParameter(applicationContext, "<set-?>");
        c = applicationContext;
    }

    public abstract void e();

    public void d() {
    }
}
