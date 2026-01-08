package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.C;
import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DmpSearchSyncHelper.kt */
@SourceDebugExtension({"SMAP\nDmpSearchSyncHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpSearchSyncHelper.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/DmpSearchSyncHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,528:1\n1#2:529\n*E\n"})
/* loaded from: classes9.dex */
public final class co5 {
    public static boolean b;
    public static d c;
    @SuppressLint({"StaticFieldLeak"})
    public static c d;
    @SuppressLint({"StaticFieldLeak"})
    public static Context e;
    public static final kn5 f;
    public static final mn5 g;
    public static final bo5 h;
    public static final uo5 i;
    public static final uo5 j;
    public static final uo5 k;

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f2919a = Uri.parse("content://com.oplus.dmp.index");
    public static final AtomicBoolean l = new AtomicBoolean(false);
    public static final f m = new f();
    public static final g n = new g();
    public static final h o = new h();
    public static final b p = new b();
    public static final Lazy q = LazyKt.lazy(e.INSTANCE);

    /* compiled from: DmpSearchSyncHelper.kt */
    @SourceDebugExtension({"SMAP\nDmpSearchSyncHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DmpSearchSyncHelper.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/DmpSearchSyncHelper$DmpSyncHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,528:1\n1864#2,3:529\n1855#2,2:532\n1855#2,2:534\n*S KotlinDebug\n*F\n+ 1 DmpSearchSyncHelper.kt\ncom/oplus/gallery/framework/abilities/search/dmpsync/DmpSearchSyncHelper$DmpSyncHandler\n*L\n365#1:529,3\n395#1:532,2\n407#1:534,2\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a extends Handler {
        public static final String[] e = {GalleryOpenProvider.COLUMN_MEDIA_ID, "is_trashed", "invalid"};

        /* renamed from: a  reason: collision with root package name */
        public final LinkedList f2920a = new LinkedList();
        public final LinkedList b = new LinkedList();
        public final RunnableC0137a c = new RunnableC0137a();
        public final b d = new b();

        /* compiled from: DmpSearchSyncHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.co5$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public final class RunnableC0137a implements Runnable {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public RunnableC0137a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                a.a(aVar, aVar.c, aVar.f2920a, 1);
            }
        }

        /* compiled from: DmpSearchSyncHelper.kt */
        /* loaded from: classes9.dex */
        public final class b implements Runnable {
            /* JADX WARN: Incorrect args count in method signature: ()V */
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                a.a(aVar, aVar.d, aVar.b, 2);
            }
        }

        /* compiled from: DmpSearchSyncHelper.kt */
        /* loaded from: classes9.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "isNotAllowToCallIndexProvider in is game mode";
            }
        }

        /* compiled from: DmpSearchSyncHelper.kt */
        /* loaded from: classes9.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "handleMessage, isAllowToSyncDmp is false";
            }
        }

        /* compiled from: DmpSearchSyncHelper.kt */
        /* loaded from: classes9.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "handleMessage no type";
            }
        }

        /* compiled from: DmpSearchSyncHelper.kt */
        /* loaded from: classes9.dex */
        public static final class f extends Lambda implements Function0<String> {
            public static final f INSTANCE = new f();

            public f() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "handleMessage error";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [java.util.HashSet, T] */
        /* JADX WARN: Type inference failed for: r12v15, types: [java.util.HashSet, T] */
        /* JADX WARN: Type inference failed for: r12v16, types: [java.util.HashSet, T] */
        public static final void a(a aVar, Runnable runnable, LinkedList linkedList, int i) {
            Object obj;
            aVar.getClass();
            try {
                Result.Companion companion = Result.Companion;
                kg8.c("DmpSyncHandler", 3, new do5(i));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (linkedList.isEmpty()) {
                kg8.H("DmpSyncHandler", 3, new eo5(i));
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new HashSet();
            if (i == 1) {
                objectRef.element = c(linkedList, i);
            } else if (i == 2) {
                objectRef.element = c(linkedList, i);
            }
            kg8.c("DmpSyncHandler", 3, new fo5(objectRef, i));
            if (!((HashSet) objectRef.element).isEmpty()) {
                int i2 = 0;
                for (Object obj2 : CollectionsKt.chunked((Iterable) objectRef.element, 4999)) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    List list = (List) obj2;
                    String str = CollectionsKt___CollectionsKt.joinToString$default(list, ",", "(", ")", 0, null, null, 56, null);
                    Bundle bundle = new Bundle();
                    bundle.putString("selection", "media_id IN " + str);
                    Message message = new Message();
                    message.what = i;
                    message.obj = bundle;
                    co5.a().sendMessage(message);
                    kg8.c("DmpSyncHandler", 3, new go5(list, i, i2));
                    i2 = i3;
                }
                if (co5.a().hasCallbacks(runnable)) {
                    co5.a().removeCallbacks(runnable);
                }
                obj = Result.m99constructorimpl(Unit.INSTANCE);
                Throwable r11 = Result.m102exceptionOrNullimpl(obj);
                if (r11 != null) {
                    kg8.m("DmpSyncHandler", 3, r11, ho5.INSTANCE);
                }
            }
        }

        public static HashSet c(LinkedList linkedList, int i) {
            Object obj;
            HashSet hashSet = new HashSet();
            if (i == 2) {
                HashSet hashSet2 = new HashSet();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    Bundle bundle = (Bundle) it.next();
                    long[] longArray = bundle.getLongArray(GalleryOpenProvider.COLUMN_MEDIA_ID);
                    if (longArray != null) {
                        Intrinsics.checkNotNull(longArray);
                        hashSet.addAll(ArraysKt.toList(longArray));
                    }
                    String[] stringArray = bundle.getStringArray("path");
                    if (stringArray != null) {
                        Intrinsics.checkNotNull(stringArray);
                        hashSet2.addAll(ArraysKt.toList(stringArray));
                    }
                }
                if (!hashSet2.isEmpty()) {
                    HashSet hashSet3 = new HashSet();
                    if (!hashSet2.isEmpty()) {
                        try {
                            Result.Companion companion = Result.Companion;
                            List list = CollectionsKt.toList(hashSet2);
                            io5 io5 = new io5(hashSet3);
                            Intrinsics.checkNotNullParameter(list, "list");
                            Intrinsics.checkNotNullParameter(io5, "onBatch");
                            obj = Result.m99constructorimpl(new lz1(list, 999, io5).a());
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
                        if (r6 != null) {
                            kg8.m("DmpSyncHandler", 3, r6, jo5.INSTANCE);
                        }
                    }
                    hashSet.addAll(hashSet3);
                }
            } else {
                Iterator it2 = linkedList.iterator();
                while (it2.hasNext()) {
                    long[] longArray2 = ((Bundle) it2.next()).getLongArray(GalleryOpenProvider.COLUMN_MEDIA_ID);
                    if (longArray2 != null) {
                        Intrinsics.checkNotNull(longArray2);
                        hashSet.addAll(ArraysKt.toList(longArray2));
                    }
                }
            }
            linkedList.clear();
            return hashSet;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable] */
        public static void d(int i, Bundle bundle) {
            ContentProviderClient acquireUnstableContentProviderClient;
            bundle.putString("uri", "content://com.open.gallery.smart.provider/searchInfo");
            bundle.putInt("resourceVersion", 100);
            Context context = co5.e;
            th = 0;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = th;
            }
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver != null && (acquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(co5.f2919a)) != null) {
                try {
                    if (i == 1) {
                        d dVar = co5.c;
                        if (dVar != null) {
                            dVar.b();
                        }
                        acquireUnstableContentProviderClient.call("deleteFiles", "gallery", bundle);
                    } else if (i == 2) {
                        d dVar2 = co5.c;
                        if (dVar2 != null) {
                            dVar2.a();
                        }
                        acquireUnstableContentProviderClient.call("updateFiles", "gallery", bundle);
                    }
                    kg8.c("DmpSyncHandler", 3, new oo5(i));
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        AutoCloseableKt.closeFinally(acquireUnstableContentProviderClient, th);
                    }
                }
            }
        }

        public final void b(Bundle bundle, Runnable runnable, LinkedList linkedList, int i) {
            if (bundle.isEmpty()) {
                kg8.H("DmpSyncHandler", 3, new ko5(i));
                return;
            }
            linkedList.offer(bundle);
            if (hasCallbacks(runnable)) {
                kg8.c("DmpSyncHandler", 3, new lo5(i));
                return;
            }
            postDelayed(runnable, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
            kg8.c("DmpSyncHandler", 3, new mo5(i));
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Object obj;
            boolean z;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            try {
                Result.Companion companion = Result.Companion;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (co5.b) {
                kg8.H("DmpSyncHandler", 3, c.INSTANCE);
                return;
            }
            boolean b2 = uul.b(TemperatureThreshold.TEMPERATE_ALLOW_SYNC_DMP_LEVEL);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            float a2 = qz1.a(context);
            kg8.c("DmpSyncHandler", 3, new no5(b2, a2));
            if (!b2 || a2 < 0.3f) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                kg8.H("DmpSyncHandler", 3, d.INSTANCE);
                return;
            }
            wm2.a(Process.myTid());
            Object obj2 = message.obj;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.os.Bundle");
            Bundle bundle = (Bundle) obj2;
            int i = message.what;
            if (i == 1 || i == 2) {
                d(i, bundle);
            } else if (i == 3) {
                b(bundle, this.c, this.f2920a, 1);
            } else if (i != 4) {
                kg8.H("DmpSyncHandler", 3, e.INSTANCE);
            } else {
                b(bundle, this.d, this.b, 2);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
            Throwable r5 = Result.m102exceptionOrNullimpl(obj);
            if (r5 != null) {
                kg8.m("DmpSyncHandler", 3, r5, f.INSTANCE);
            }
        }
    }

    /* compiled from: DmpSearchSyncHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends HandlerThread {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b() {
            super("DmpSyncHandlerThread", 10);
            Intrinsics.checkNotNullParameter("DmpSyncHandlerThread", "name");
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            super.onLooperPrepared();
            wm2.a(getThreadId());
        }

        @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            super.run();
            wm2.a(getThreadId());
        }
    }

    /* compiled from: DmpSearchSyncHelper.kt */
    /* loaded from: classes9.dex */
    public static final class c extends dn9 {
        public final Context b;

        /* compiled from: DmpSearchSyncHelper.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onChange error";
            }
        }

        /* compiled from: DmpSearchSyncHelper.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onChange game mode " + co5.b;
            }
        }

        public c(Context context) {
            super(null);
            this.b = context.getApplicationContext();
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            Object obj;
            ContentResolver contentResolver;
            super.onChange(z, uri);
            try {
                Result.Companion companion = Result.Companion;
                Uri uri2 = co5.f2919a;
                Context context = this.b;
                if (context != null) {
                    contentResolver = context.getContentResolver();
                } else {
                    contentResolver = null;
                }
                co5.b = TextUtils.equals(Settings.Global.getString(contentResolver, "debug_gamemode_value"), "1");
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.m("GameModeObserver", 3, r1, a.INSTANCE);
            }
            kg8.c("GameModeObserver", 3, b.INSTANCE);
        }
    }

    /* compiled from: DmpSearchSyncHelper.kt */
    /* loaded from: classes9.dex */
    public interface d {
        void a();

        void b();
    }

    /* compiled from: DmpSearchSyncHelper.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<a> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            b bVar = co5.p;
            bVar.start();
            Looper looper = bVar.getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
            return new a(looper);
        }
    }

    /* compiled from: DmpSearchSyncHelper.kt */
    /* loaded from: classes9.dex */
    public static final class f implements q8a {
        @Override // com.oplus.aiunit.vision.q8a
        public final void a(int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            kg8.c("DmpSearchSyncHelper", 3, ro5.INSTANCE);
            Message message = new Message();
            message.what = i;
            message.obj = bundle;
            co5.a().sendMessage(message);
            if (i == 3) {
                d dVar = co5.c;
                if (dVar != null) {
                    dVar.b();
                    return;
                }
                return;
            }
            d dVar2 = co5.c;
            if (dVar2 != null) {
                dVar2.a();
            }
        }
    }

    /* compiled from: DmpSearchSyncHelper.kt */
    /* loaded from: classes9.dex */
    public static final class g implements q8a {
        @Override // com.oplus.aiunit.vision.q8a
        public final void a(int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            kg8.c("DmpSearchSyncHelper", 3, so5.INSTANCE);
            Message message = new Message();
            message.what = i;
            message.obj = bundle;
            co5.a().sendMessage(message);
            d dVar = co5.c;
            if (dVar != null) {
                dVar.a();
            }
        }
    }

    /* compiled from: DmpSearchSyncHelper.kt */
    /* loaded from: classes9.dex */
    public static final class h implements q8a {
        @Override // com.oplus.aiunit.vision.q8a
        public final void a(int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            kg8.c("DmpSearchSyncHelper", 3, to5.INSTANCE);
            Message message = new Message();
            message.what = i;
            message.obj = bundle;
            co5.a().sendMessage(message);
            d dVar = co5.c;
            if (dVar != null) {
                dVar.a();
            }
        }
    }

    static {
        kn5 kn5 = new kn5();
        f = kn5;
        mn5 mn5 = new mn5();
        g = mn5;
        bo5 bo5 = new bo5();
        h = bo5;
        i = new uo5(kn5);
        j = new uo5(mn5);
        k = new uo5(bo5);
    }

    public static final Handler a() {
        return (Handler) q.getValue();
    }
}
