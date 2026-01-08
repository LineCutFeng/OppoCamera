package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.cobox.solutions.SolutionType;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoBox.kt */
/* loaded from: classes8.dex */
public final class rw3 extends Lambda implements Function1<a0l, Unit> {
    final /* synthetic */ cx3 this$0;

    /* compiled from: CoBox.kt */
    @SourceDebugExtension({"SMAP\nCoBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBox.kt\ncom/oplus/gallery/cobox/CoBox$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,603:1\n1864#2,3:604\n*S KotlinDebug\n*F\n+ 1 CoBox.kt\ncom/oplus/gallery/cobox/CoBox$2$1\n*L\n238#1:604,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<d0l, Unit> {
        final /* synthetic */ cx3 this$0;

        /* compiled from: CoBox.kt */
        /* renamed from: com.oplus.aiunit.vision.rw3$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0446a extends Lambda implements Function0<String> {
            final /* synthetic */ d0l $solutions;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0446a(d0l d0l) {
                super(0);
                this.$solutions = d0l;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return onb.a("[onSolutionsLoaded] ", this.$solutions.getCount(), " solutions have been scanned");
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $index;
            final /* synthetic */ szk $solution;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, szk szk) {
                super(0);
                this.$index = i;
                this.$solution = szk;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                int i = this.$index;
                String id = this.$solution.getId();
                int d = this.$solution.d();
                SolutionType type = this.$solution.getType();
                Uri a2 = this.$solution.a();
                Uri b = this.$solution.b();
                Set<y61> c = this.$solution.c();
                StringBuilder b2 = s13.b("[onSolutionsLoaded] - ", i, ". Solution(id:'", id, "', capacity:");
                b2.append(d);
                b2.append(", type:");
                b2.append(type);
                b2.append(", src:");
                b2.append(a2);
                b2.append(", thumb:");
                b2.append(b);
                b2.append(", aspectRatio:[");
                b2.append(c);
                b2.append("])");
                return b2.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(cx3 cx3) {
            super(1);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(d0l d0l) {
            invoke(d0l);
            return Unit.INSTANCE;
        }

        public final void invoke(d0l d0l) {
            Intrinsics.checkNotNullParameter(d0l, "solutions");
            cj.a("CoBox", new C0446a(d0l));
            int i = 0;
            for (Object obj : d0l.g()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                cj.a("CoBox", new b(i, (szk) obj));
                i = i2;
            }
            c.C0722c cVar = this.this$0.c.e;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(d0l, "solutions");
            cVar.f13790a.invoke(d0l);
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<szk, Unit> {
        final /* synthetic */ cx3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cx3 cx3) {
            super(1);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(szk szk) {
            invoke(szk);
            return Unit.INSTANCE;
        }

        public final void invoke(szk szk) {
            Intrinsics.checkNotNullParameter(szk, "solution");
            c.C0722c cVar = this.this$0.c.e;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(szk, "solution");
            cVar.b.invoke((c.C0722c.q) szk);
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<szk, Unit> {
        final /* synthetic */ cx3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(cx3 cx3) {
            super(1);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(szk szk) {
            invoke(szk);
            return Unit.INSTANCE;
        }

        public final void invoke(szk szk) {
            Intrinsics.checkNotNullParameter(szk, "solution");
            c.C0722c cVar = this.this$0.c.e;
            cVar.getClass();
            Intrinsics.checkNotNullParameter(szk, "solution");
            cVar.c.invoke(szk);
            cx3 cx3 = this.this$0;
            cx3.l.g = szk;
            cx3.m.b();
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<szk, Unit> {
        final /* synthetic */ cx3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(cx3 cx3) {
            super(1);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(szk szk) {
            invoke(szk);
            return Unit.INSTANCE;
        }

        public final void invoke(szk szk) {
            Intrinsics.checkNotNullParameter(szk, "solution");
            this.this$0.c.e.v(szk);
            this.this$0.e();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rw3(cx3 cx3) {
        super(1);
        this.this$0 = cx3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a0l a0l) {
        invoke(a0l);
        return Unit.INSTANCE;
    }

    public final void invoke(a0l a0l) {
        Intrinsics.checkNotNullParameter(a0l, "$this$invoke");
        a0l.b(new a(this.this$0));
        a0l.c(new b(this.this$0));
        a0l.d(new c(this.this$0));
        a0l.a(new d(this.this$0));
    }
}
