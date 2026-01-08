package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import androidx.core.app.NotificationCompat;
import com.oplus.gallery.standard_lib.scheduler.KeepAliveService;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: KeepAliveUtil.kt */
@SourceDebugExtension({"SMAP\nKeepAliveUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeepAliveUtil.kt\ncom/oplus/gallery/standard_lib/scheduler/KeepAliveUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
/* loaded from: classes10.dex */
public final class geb {

    /* renamed from: a  reason: collision with root package name */
    public static final CopyOnWriteArrayList<feb> f4549a = new CopyOnWriteArrayList<>();
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: KeepAliveUtil.kt */
    @SourceDebugExtension({"SMAP\nKeepAliveUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeepAliveUtil.kt\ncom/oplus/gallery/standard_lib/scheduler/KeepAliveUtil$KeepAliveHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final Context f4550a;
        public final PowerManager b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            Context context = zt4.f13129a;
            PowerManager powerManager = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            this.f4550a = context;
            Object systemService = context.getSystemService("power");
            this.b = systemService instanceof PowerManager ? (PowerManager) systemService : powerManager;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            Boolean bool;
            int i;
            Context context = this.f4550a;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            if (message.what == 1) {
                try {
                    Result.Companion companion = Result.Companion;
                    PowerManager powerManager = this.b;
                    Integer num = null;
                    if (powerManager != null) {
                        bool = Boolean.valueOf(powerManager.isInteractive());
                    } else {
                        bool = null;
                    }
                    kg8.e("KeepAliveHandler", "handleMessage, start keep alive service, isInteractive:" + bool, null);
                    if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                        CopyOnWriteArrayList<feb> copyOnWriteArrayList = geb.f4549a;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            context.startForegroundService(new Intent(context, KeepAliveService.class));
                            Iterator<feb> it = copyOnWriteArrayList.iterator();
                            if (it.hasNext()) {
                                Integer valueOf = Integer.valueOf(it.next().b);
                                loop0: while (true) {
                                    num = valueOf;
                                    while (it.hasNext()) {
                                        valueOf = Integer.valueOf(it.next().b);
                                        if (num.compareTo(valueOf) > 0) {
                                            break;
                                        }
                                    }
                                }
                            }
                            if (num != null) {
                                i = num.intValue();
                            } else {
                                i = 60000;
                            }
                            sendMessageDelayed(obtainMessage(1), (long) i);
                        }
                    }
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r6 = Result.m102exceptionOrNullimpl(obj);
                if (r6 != null) {
                    kg8.o("KeepAliveHandler", "handleMessage", r6);
                }
            }
        }
    }

    /* compiled from: KeepAliveUtil.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<a> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            HandlerThread a2 = de3.a("KeepAliveHandlerThread");
            if (a2.getLooper() == null) {
                return null;
            }
            Looper looper = a2.getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
            return new a(looper);
        }
    }

    @JvmStatic
    public static final synchronized void a(int i, int i2) {
        feb feb;
        Handler handler;
        boolean z;
        synchronized (geb.class) {
            Iterator<feb> it = f4549a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    feb = null;
                    break;
                }
                feb = it.next();
                if (feb.f4097a == i) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            if (feb != null) {
                kg8.e("KeepAliveUtil", "keepGalleryAlive, already keep alive, return", null);
                return;
            }
            feb feb2 = new feb(i, i2);
            kg8.e("KeepAliveUtil", "keepGalleryAlive, jobId = " + i + ", intervalMs = " + i2, null);
            CopyOnWriteArrayList<feb> copyOnWriteArrayList = f4549a;
            if (copyOnWriteArrayList.isEmpty() && (handler = (Handler) b.getValue()) != null) {
                handler.removeMessages(1);
                handler.sendMessageDelayed(handler.obtainMessage(1), (long) Math.min(i2, 60000));
            }
            copyOnWriteArrayList.add(feb2);
        }
    }

    @JvmStatic
    public static final synchronized void b(int i) {
        feb feb;
        Handler handler;
        boolean z;
        synchronized (geb.class) {
            kg8.e("KeepAliveUtil", "stopKeepAlive, jobId = " + i, null);
            Iterator<feb> it = f4549a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    feb = null;
                    break;
                }
                feb = it.next();
                if (feb.f4097a == i) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            feb feb2 = feb;
            if (feb2 == null) {
                kg8.e("KeepAliveUtil", "stopKeepAlive, keepAliveConfigs not contains the job id, do nothing", null);
                return;
            }
            CopyOnWriteArrayList<feb> copyOnWriteArrayList = f4549a;
            copyOnWriteArrayList.remove(feb2);
            if (copyOnWriteArrayList.isEmpty() && (handler = (Handler) b.getValue()) != null) {
                handler.removeMessages(1);
            }
        }
    }
}
