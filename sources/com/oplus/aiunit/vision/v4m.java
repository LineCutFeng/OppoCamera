package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.task.IThumbTask;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThumbTaskDispatcher.kt */
@SourceDebugExtension({"SMAP\nThumbTaskDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbTaskDispatcher.kt\ncom/oplus/gallery/basebiz/task/ThumbTaskDispatcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
/* loaded from: classes8.dex */
public abstract class v4m<Task extends IThumbTask> extends itl<Task> {
    public final t5o i;
    public boolean j = true;
    public a.C0505a k;
    public final Lazy l;

    /* compiled from: ThumbTaskDispatcher.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0 {
        final /* synthetic */ String $tag;
        final /* synthetic */ v4m<Task> this$0;

        /* compiled from: ThumbTaskDispatcher.kt */
        /* renamed from: com.oplus.aiunit.vision.v4m$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0505a implements uka {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f11100a;
            public final /* synthetic */ v4m<Task> b;

            /* compiled from: ThumbTaskDispatcher.kt */
            /* renamed from: com.oplus.aiunit.vision.v4m$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0506a extends Lambda implements Function0<String> {
                final /* synthetic */ int $scene;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0506a(int i) {
                    super(0);
                    this.$scene = i;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return cic.a(new StringBuilder("receiveScene: "), this.$scene, "==32");
                }
            }

            public C0505a(String str, v4m<Task> v4m) {
                this.f11100a = str;
                this.b = v4m;
            }

            @Override // com.oplus.aiunit.vision.uka
            public final int a() {
                return 48;
            }

            @Override // com.oplus.aiunit.vision.uka
            public final void b(int i) {
                boolean z;
                kg8.c(this.f11100a, 3, new C0506a(i));
                if (i != 32) {
                    z = true;
                } else {
                    z = false;
                }
                v4m<Task> v4m = this.b;
                v4m.j = z;
                if (z) {
                    v4m.c(0);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, v4m<Task> v4m) {
            super(0);
            this.$tag = str;
            this.this$0 = v4m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final C0505a invoke() {
            return new C0505a(this.$tag, this.this$0);
        }
    }

    /* compiled from: ThumbTaskDispatcher.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ v4m<Task> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(v4m<Task> v4m) {
            super(0);
            this.this$0 = v4m;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "activate appForeground=" + this.this$0.j + ' ' + this.this$0.k;
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public v4m(java.lang.String r3, com.oplus.aiunit.vision.qtl<Task> r4, com.oplus.aiunit.vision.t5o r5) {
        /*
            r2 = this;
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "taskManager"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.os.HandlerThread r0 = new android.os.HandlerThread
            r0.<init>(r3)
            r0.start()
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r0 = r0.getLooper()
            r1.<init>(r0)
            r2.<init>(r3, r4, r1)
            r2.i = r5
            r4 = 1
            r2.j = r4
            com.oplus.aiunit.vision.v4m$a r4 = new com.oplus.aiunit.vision.v4m$a
            r4.<init>(r3, r2)
            kotlin.Lazy r3 = kotlin.LazyKt.lazy(r4)
            r2.l = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v4m.<init>(java.lang.String, com.oplus.aiunit.vision.qtl, com.oplus.aiunit.vision.t5o):void");
    }

    @Override // com.oplus.aiunit.vision.itl
    public boolean b() {
        if (!this.j || this.f) {
            return false;
        }
        if (this.i.d() < 4) {
            return true;
        }
        e(1000);
        return false;
    }

    public final void h() {
        kg8.c(this.f5633a, 3, new b(this));
        if (this.k == null) {
            this.k = (a.C0505a) this.l.getValue();
            Lazy lazy = jfj.f5878a;
            a.C0505a aVar = (a.C0505a) this.l.getValue();
            Intrinsics.checkNotNullParameter(aVar, "receiver");
            ((HashSet) jfj.f5878a.getValue()).add(aVar);
            Unit unit = Unit.INSTANCE;
        }
        kg8.c(this.f5633a, 3, htl.INSTANCE);
        this.f = false;
        c(0);
    }

    public final void i() {
        kg8.c(this.f5633a, 3, jtl.INSTANCE);
        this.f = true;
        this.c.removeCallbacksAndMessages(null);
        this.c.getLooper().quitSafely();
        a.C0505a aVar = this.k;
        if (aVar != null) {
            Lazy lazy = jfj.f5878a;
            Intrinsics.checkNotNullParameter(aVar, "receiver");
            ((HashSet) jfj.f5878a.getValue()).remove(aVar);
        }
        this.k = null;
    }
}
