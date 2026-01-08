package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;

/* compiled from: JointHelper.kt */
@SourceDebugExtension({"SMAP\nJointHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JointHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/joint/JointHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,581:1\n1855#2,2:582\n1549#2:588\n1620#2,3:589\n11065#3:584\n11400#3,3:585\n*S KotlinDebug\n*F\n+ 1 JointHelper.kt\ncom/oplus/gallery/videoeditorpage/video/business/joint/JointHelper\n*L\n441#1:582,2\n542#1:588\n542#1:589,3\n540#1:584\n540#1:585,3\n*E\n"})
/* loaded from: classes11.dex */
public final class ocb {
    public static e0b c;
    public static Job f;

    /* renamed from: a  reason: collision with root package name */
    public static final ocb f7983a = new ocb();
    public static final ArrayList b = new ArrayList();
    public static final Lazy d = LazyKt.lazy(b.INSTANCE);
    public static final Lazy e = LazyKt.lazy(a.INSTANCE);

    /* compiled from: JointHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<Long> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(fo7.k("debug.delay.brightness.time", 500));
        }
    }

    /* compiled from: JointHelper.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Handler> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    public static void a() {
        Job job = f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        f = null;
        e0b e0b = c;
        if (e0b != null) {
            e0b.a(false);
        }
        c = null;
    }
}
