package com.oplus.aiunit.vision;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.IOUtils;

/* compiled from: BytesBufferPool.kt */
@SourceDebugExtension({"SMAP\nBytesBufferPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BytesBufferPool.kt\ncom/oplus/gallery/foundation/cache/memorycache/BytesBufferPool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,464:1\n1855#2,2:465\n1855#2,2:467\n288#2,2:469\n1855#2,2:471\n1002#2,2:473\n*S KotlinDebug\n*F\n+ 1 BytesBufferPool.kt\ncom/oplus/gallery/foundation/cache/memorycache/BytesBufferPool\n*L\n178#1:465,2\n188#1:467,2\n205#1:469,2\n214#1:471,2\n223#1:473,2\n*E\n"})
/* loaded from: classes9.dex */
public final class bi2 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f2377a = LazyKt.lazy(b.INSTANCE);
    public static final Lazy b = LazyKt.lazy(c.INSTANCE);
    public static final CopyOnWriteArrayList<lhh> c = new CopyOnWriteArrayList<>();
    public static final ArrayList d = new ArrayList();
    public static int e;
    public static int f;

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class a implements ComponentCallbacks2 {

        /* compiled from: BytesBufferPool.kt */
        /* renamed from: com.oplus.aiunit.vision.bi2$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0111a extends Lambda implements Function0<String> {
            public static final C0111a INSTANCE = new C0111a();

            public C0111a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onLowMemory]";
            }
        }

        /* compiled from: BytesBufferPool.kt */
        /* loaded from: classes9.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $level;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i) {
                super(0);
                this.$level = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onTrimMemory]  level:" + this.$level;
            }
        }

        @Override // android.content.ComponentCallbacks
        public final void onConfigurationChanged(Configuration configuration) {
            Intrinsics.checkNotNullParameter(configuration, "newConfig");
        }

        @Override // android.content.ComponentCallbacks
        public final void onLowMemory() {
            kg8.c("BytesBufferPool", 3, C0111a.INSTANCE);
            Lazy lazy = bi2.f2377a;
            kg8.c("BytesBufferPool", 3, ci2.INSTANCE);
            ArrayList arrayList = bi2.d;
            synchronized (arrayList) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((a5a) it.next()).a();
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // android.content.ComponentCallbacks2
        public final void onTrimMemory(int i) {
            kg8.c("BytesBufferPool", 3, new b(i));
            ArrayList arrayList = bi2.d;
            synchronized (arrayList) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((a5a) it.next()).c(i);
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bi8.k());
        }
    }

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<lhh> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final lhh invoke() {
            return new lhh("default", 10485760);
        }
    }

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ ai2 $buffer;
        final /* synthetic */ int $length;
        final /* synthetic */ a5a $pool;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, ai2 ai2, a5a a5a) {
            super(0);
            this.$length = i;
            this.$buffer = ai2;
            this.$pool = a5a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[get] hitCount/totalCount:" + bi2.f + IOUtils.DIR_SEPARATOR_UNIX + bi2.e + " length:" + this.$length + " buffer:" + this.$buffer + ' ' + this.$pool;
        }
    }

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ ai2 $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ai2 ai2) {
            super(0);
            this.$this_apply = ai2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[get] new buffer:" + this.$this_apply;
        }
    }

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ int $length;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i) {
            super(0);
            this.$length = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[get] not found cache pool. length:" + this.$length;
        }
    }

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ ai2 $buffer;
        final /* synthetic */ a5a $pool;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(ai2 ai2, a5a a5a) {
            super(0);
            this.$buffer = ai2;
            this.$pool = a5a;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recycle] buffer:" + this.$buffer + " \n " + this.$pool;
        }
    }

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<String> {
        final /* synthetic */ ai2 $buffer;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(ai2 ai2) {
            super(0);
            this.$buffer = ai2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recycle] not found cache pool. release buffer:" + this.$buffer;
        }
    }

    /* compiled from: BytesBufferPool.kt */
    /* loaded from: classes9.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            ArrayList arrayList;
            lhh lhh;
            Lazy lazy = bi2.f2377a;
            StringBuilder sb = new StringBuilder("globalPools init, ");
            Iterator<lhh> it = bi2.c.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                arrayList = bi2.d;
                if (!hasNext) {
                    break;
                }
                lhh next = it.next();
                Intrinsics.checkNotNull(next);
                Intrinsics.checkNotNullParameter(next, "config");
                if (next.a()) {
                    lhh = next;
                } else {
                    lhh = (lhh) bi2.b.getValue();
                }
                arrayList.add(new e2c(lhh));
                if (bi8.z()) {
                    Context context = zt4.f13129a;
                    Context context2 = null;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    String A = com.oplus.gallery.standard_lib.file.utils.a.A(next.b, context);
                    Context context3 = zt4.f13129a;
                    if (context3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context3 = null;
                    }
                    String A2 = com.oplus.gallery.standard_lib.file.utils.a.A(next.c, context3);
                    Context context4 = zt4.f13129a;
                    if (context4 != null) {
                        context2 = context4;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                    }
                    String A3 = com.oplus.gallery.standard_lib.file.utils.a.A(next.d, context2);
                    StringBuilder sb2 = new StringBuilder("[");
                    ydo.a(sb2, next.f6773a, ": total=", A, ", single=");
                    ydo.a(sb2, A2, ", idle=", A3, ", reuse=");
                    sb2.append(next.e);
                    sb2.append(']');
                    sb.append(sb2.toString());
                }
            }
            if (arrayList.size() > 1) {
                CollectionsKt.sortWith(arrayList, new di2());
            }
            if (bi8.z()) {
                kg8.c("BytesBufferPool", 3, new ei2(sb));
            }
        }
    }

    static {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        context.registerComponentCallbacks(new a());
    }

    @JvmStatic
    public static final ai2 a(int i2) {
        a5a d2 = d(i2);
        if (d2 == null) {
            if (b()) {
                kg8.s("BytesBufferPool", 3, null, new f(i2), 4);
            }
            return new ai2(i2);
        }
        ai2 b2 = d2.b(i2);
        if (b2 != null) {
            e++;
            f++;
        } else {
            e++;
            b2 = new ai2(i2);
            if (b()) {
                kg8.c("BytesBufferPool", 3, new e(b2));
            }
        }
        if (b()) {
            kg8.c("BytesBufferPool", 3, new d(i2, b2, d2));
        }
        return b2;
    }

    public static boolean b() {
        return ((Boolean) f2377a.getValue()).booleanValue();
    }

    @JvmStatic
    public static final void c(ai2 ai2) {
        Intrinsics.checkNotNullParameter(ai2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        a5a d2 = d(ai2.c.length);
        if (d2 == null) {
            if (bi8.f2380a) {
                kg8.s("BytesBufferPool", 3, null, new h(ai2), 4);
            }
            ai2.f1940a = 0;
            ai2.b = 0;
            return;
        }
        d2.d(ai2);
        if (b()) {
            kg8.c("BytesBufferPool", 3, new g(ai2, d2));
        }
    }

    public static a5a d(int i2) {
        a5a a5a;
        boolean z;
        ArrayList arrayList = d;
        if (arrayList.isEmpty() && (!c.isEmpty())) {
            synchronized (arrayList) {
                qi8.b("initGlobalPools<BytesBufferPool>", i.INSTANCE);
                Unit unit = Unit.INSTANCE;
            }
        }
        Object obj = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        synchronized (arrayList) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((long) i2) < ((a5a) next).f1793a) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    obj = next;
                    break;
                }
            }
            a5a = (a5a) obj;
            if (a5a == null) {
                a5a = (a5a) CollectionsKt.last((List<? extends Object>) d);
            }
        }
        return a5a;
    }
}
