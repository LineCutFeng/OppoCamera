package com.oplus.aiunit.vision;

import android.animation.Animator;
import com.oplus.dmp.sdk.common.log.Logger;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIAnimaPlayer.kt */
/* loaded from: classes8.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArrayList<hnk> f4871a = new CopyOnWriteArrayList<>();
    public final k5o b = new k5o("anima", 1, 1, 0, 8);

    /* compiled from: AIAnimaPlayer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ String $sceneName;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$sceneName = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Logger.d("AIAnimaPlayer", lda.b("cancel anima fail invalid scene:", this.$sceneName), new Object[0]);
        }
    }

    /* compiled from: AIAnimaPlayer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ hnk $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(hnk hnk) {
            super(0);
            this.$it = hnk;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return if3.a("duplicate scene:", this.$it.c, " is running, can't play again");
        }
    }

    /* compiled from: AIAnimaPlayer.kt */
    /* loaded from: classes8.dex */
    public static final class c implements icb<hnk> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f4872a;

        public c(h hVar) {
            this.f4872a = hVar;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.icb
        public final void a(hnk hnk) {
            hnk hnk2 = hnk;
            Intrinsics.checkNotNullParameter(hnk2, "product");
            this.f4872a.f4871a.remove(hnk2);
            Logger.d("AIAnimaPlayer", new i(hnk2), new Object[0]);
        }
    }

    public final void a(String str) {
        s5o s5o;
        hnk hnk;
        int i;
        Intrinsics.checkNotNullParameter(str, "sceneName");
        CopyOnWriteArrayList<hnk> copyOnWriteArrayList = this.f4871a;
        Iterator<hnk> it = copyOnWriteArrayList.iterator();
        while (true) {
            s5o = null;
            if (!it.hasNext()) {
                hnk = null;
                break;
            }
            hnk = it.next();
            if (Intrinsics.areEqual(hnk.c, str)) {
                break;
            }
        }
        hnk hnk2 = hnk;
        if (hnk2 != null) {
            copyOnWriteArrayList.remove(hnk2);
            k5o k5o = this.b;
            k5o.getClass();
            Intrinsics.checkNotNullParameter(hnk2, "job");
            ReentrantReadWriteLock reentrantReadWriteLock = k5o.d;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i = 0;
            }
            for (int i2 = 0; i2 < i; i2++) {
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            LinkedList<s5o> linkedList = k5o.f;
            try {
                for (s5o s5o2 : linkedList) {
                    if (Intrinsics.areEqual(hnk2, s5o2.b)) {
                        s5o = s5o2;
                    }
                }
                if (s5o != null) {
                    linkedList.remove(s5o);
                    s5o.a();
                    for (int i3 = 0; i3 < i; i3++) {
                        readLock.lock();
                    }
                    writeLock.unlock();
                } else if (hnk2.cancel()) {
                    for (int i4 = 0; i4 < i; i4++) {
                        readLock.lock();
                    }
                    writeLock.unlock();
                } else {
                    int i5 = 0;
                }
                Logger.d("AIAnimaPlayer", lda.b("cancel anima scene:", str), new Object[0]);
                Unit unit = Unit.INSTANCE;
            } finally {
                for (int i6 = 0; i6 < i; i6++) {
                    readLock.lock();
                }
                writeLock.unlock();
            }
        } else {
            new a(str);
        }
    }

    public final void b(hnk hnk) {
        boolean z;
        Intrinsics.checkNotNullParameter(hnk, "scene");
        CopyOnWriteArrayList<hnk> copyOnWriteArrayList = this.f4871a;
        boolean z2 = !copyOnWriteArrayList.isEmpty();
        String str = hnk.c;
        if (z2) {
            hnk hnk2 = (hnk) CollectionsKt.last((List<? extends Object>) copyOnWriteArrayList);
            if (hnk2.b || hnk2.f5149a) {
                String str2 = hnk2.c;
                if (Intrinsics.areEqual(str2, str)) {
                    Animator animator = hnk2.e;
                    if (animator != null) {
                        z = animator.isRunning();
                    } else {
                        z = false;
                    }
                    if (z) {
                        Logger.d("AIAnimaPlayer", new b(hnk2), new Object[0]);
                        return;
                    }
                    a(str2);
                }
            } else {
                return;
            }
        }
        int hashCode = str.hashCode();
        if (hashCode != -1884259796) {
            if (hashCode != -1724845610) {
                if (hashCode == -1304465194 && str.equals("TvToResultAnimaScene")) {
                    a("TvToResultAnimaScene");
                    a("ResultToTvAnimaScene");
                }
            } else if (str.equals("ResultToTvAnimaScene")) {
                c("TvToResultAnimaScene");
            }
        } else if (str.equals("ResultToQueryAnimaScene")) {
            c("TvToResultAnimaScene");
            c("ResultToTvAnimaScene");
        }
        copyOnWriteArrayList.add(hnk);
        c cVar = new c(this);
        k5o k5o = this.b;
        k5o.getClass();
        Intrinsics.checkNotNullParameter(hnk, "job");
        Intrinsics.checkNotNullParameter(cVar, "jobFinishListener");
        k5o.b(k5o.f6163a, hnk, cVar);
    }

    public final void c(String str) {
        hnk hnk;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "sceneName");
        Iterator<hnk> it = this.f4871a.iterator();
        while (true) {
            if (!it.hasNext()) {
                hnk = null;
                break;
            }
            hnk = it.next();
            if (Intrinsics.areEqual(hnk.c, str)) {
                break;
            }
        }
        hnk hnk2 = hnk;
        if (hnk2 != null) {
            if (!hnk2.f5149a || hnk2.e == null || hnk2.f) {
                z = false;
            } else {
                z = true;
                hnk2.f = true;
                Animator animator = hnk2.e;
                if (animator != null) {
                    animator.pause();
                }
                Animator animator2 = hnk2.e;
                if (animator2 != null) {
                    animator2.removeAllListeners();
                }
                hnk2.e = null;
            }
            if (z) {
                this.f4871a.remove(hnk2);
                Logger.d("AIAnimaPlayer", "interrupt anima scene:".concat(str), new Object[0]);
            }
        }
    }
}
