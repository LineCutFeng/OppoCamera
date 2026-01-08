package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.ebi;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: DirectoryTrashedAbnormalProcessor.kt */
@SourceDebugExtension({"SMAP\nDirectoryTrashedAbnormalProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DirectoryTrashedAbnormalProcessor.kt\ncom/oplus/gallery/recyclebinpage/abnormaldataprocess/DirectoryTrashedAbnormalProcessor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,490:1\n215#2,2:491\n215#2,2:495\n215#2,2:497\n1855#3,2:493\n1855#3,2:499\n*S KotlinDebug\n*F\n+ 1 DirectoryTrashedAbnormalProcessor.kt\ncom/oplus/gallery/recyclebinpage/abnormaldataprocess/DirectoryTrashedAbnormalProcessor\n*L\n88#1:491,2\n199#1:495,2\n235#1:497,2\n109#1:493,2\n271#1:499,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ek5 implements b2a {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy<String> f3723a = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<String> b = LazyKt.lazy(a.INSTANCE);
    public static final Lazy<tt7> c = LazyKt.lazy(d.INSTANCE);
    public static final Lazy<String> d = LazyKt.lazy(c.INSTANCE);

    /* compiled from: DirectoryTrashedAbnormalProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return OplusEnvironment.g() + "/Pictures/";
        }
    }

    /* compiled from: DirectoryTrashedAbnormalProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return OplusEnvironment.g() + "/DCIM/.mediaTrash/";
        }
    }

    /* compiled from: DirectoryTrashedAbnormalProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return w07.d(m65.w("local_media") + " AND _data LIKE \"%.mediaTrash%\"");
        }
    }

    /* compiled from: DirectoryTrashedAbnormalProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<tt7> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final tt7 invoke() {
            Lazy<String> lazy = ek5.f3723a;
            return new tt7(ek5.f3723a.getValue());
        }
    }

    /* compiled from: DirectoryTrashedAbnormalProcessor.kt */
    /* loaded from: classes10.dex */
    public static final class e {
    }

    /* compiled from: DirectoryTrashedAbnormalProcessor.kt */
    @DebugMetadata(c = "com.oplus.gallery.recyclebinpage.abnormaldataprocess.DirectoryTrashedAbnormalProcessor$processAbnormalData$1", f = "DirectoryTrashedAbnormalProcessor.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ek5 this$0;

        /* compiled from: DirectoryTrashedAbnormalProcessor.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ long $startTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j) {
                super(0);
                this.$startTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("processAbnormalData, cost = ");
                long j = this.$startTime;
                kg8 kg8 = kg8.f6299a;
                return wr3.a(j, sb);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(ek5 ek5, Continuation<? super f> continuation) {
            super(2, continuation);
            this.this$0 = ek5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.this$0, continuation);
        }

        /* JADX WARNING: Removed duplicated region for block: B:103:0x0456  */
        /* JADX WARNING: Removed duplicated region for block: B:104:0x0458  */
        /* JADX WARNING: Removed duplicated region for block: B:106:0x045b  */
        /* JADX WARNING: Removed duplicated region for block: B:152:0x045d A[SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:89:0x0353  */
        /* JADX WARNING: Removed duplicated region for block: B:92:0x0360  */
        /* JADX WARNING: Removed duplicated region for block: B:93:0x0365  */
        /* JADX WARNING: Removed duplicated region for block: B:96:0x040e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
            // Method dump skipped, instructions count: 1222
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ek5.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        new e();
    }

    public static void b(tt7 tt7, HashSet hashSet) {
        tt7[] u;
        if (tt7.e() && (u = tt7.u()) != null) {
            for (tt7 tt72 : u) {
                if (tt72.p()) {
                    Intrinsics.checkNotNull(tt72);
                    b(tt72, hashSet);
                } else {
                    hashSet.add(tt72.f());
                }
            }
        }
    }

    public static String c(String str) {
        String m = com.oplus.gallery.standard_lib.file.utils.a.m(str);
        Intrinsics.checkNotNull(m);
        int i = StringsKt__StringsKt.indexOf$default((CharSequence) m, "@-@", 0, false, 6, (Object) null);
        if (i == -1) {
            String b2 = t0d.b(str, null);
            if (t0d.j(b2) || t0d.n(b2)) {
                return vdo.a(new StringBuilder(), b.getValue(), m);
            }
            return null;
        }
        String substring = m.substring(i, m.length());
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        String str2 = tt7.c;
        Intrinsics.checkNotNullExpressionValue(str2, "separator");
        return StringsKt__StringsJVMKt.replace$default(substring, "@-@", str2, false, 4, (Object) null);
    }

    public static boolean d(String str) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 32;
        aVar.f = new String[]{"count(*)"};
        aVar.g = "_data = ? ";
        aVar.h = new String[]{str};
        aVar.m = new gw4();
        Integer num = (Integer) qci.a(aVar);
        Intrinsics.checkNotNull(num);
        if (num.intValue() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.b2a
    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new f(this, null), 2, null);
    }
}
