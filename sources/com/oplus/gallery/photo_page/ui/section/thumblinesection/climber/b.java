package com.oplus.gallery.photo_page.ui.section.thumblinesection.climber;

import android.graphics.drawable.Drawable;
import androidx.core.util.Pools;
import com.oplus.aiunit.vision.g1m;
import com.oplus.aiunit.vision.i4m;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pbe;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.a;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThumbLineClimberStateMachine.kt */
@SourceDebugExtension({"SMAP\nThumbLineClimberStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineClimberStateMachine.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/climber/ThumbLineClimberStateMachine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,504:1\n1#2:505\n1855#3,2:506\n1855#3,2:508\n*S KotlinDebug\n*F\n+ 1 ThumbLineClimberStateMachine.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/climber/ThumbLineClimberStateMachine\n*L\n214#1:506,2\n222#1:508,2\n*E\n"})
/* loaded from: classes9.dex */
public final class b extends ClimberStateMachine {
    public static final a o = a.INSTANCE;
    public static final Pools.SimplePool<b> p = new Pools.SimplePool<>(10);
    public e e;
    public final f f;
    public final C0859b g;
    public final p h;
    public ClimberStateMachine.b i;
    public final List<a<ClimberStateMachine.b, ClimberStateMachine.a>.c> j;
    public i4m l;
    public final LinkedHashSet k = new LinkedHashSet();
    public Function1<? super b, Boolean> m = o;
    public Function1<? super b, Unit> n = e.INSTANCE;

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<b, Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        public final Boolean invoke(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<anonymous parameter 0>");
            return Boolean.FALSE;
        }
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b$b  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public final class C0859b extends ClimberStateMachine.b {

        /* compiled from: ThumbLineClimberStateMachine.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b$b$a */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<Drawable, Unit> {
            final /* synthetic */ i4m $currentSlot;
            final /* synthetic */ C0859b this$0;
            final /* synthetic */ b this$1;

            /* compiled from: ThumbLineClimberStateMachine.kt */
            /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0860a extends Lambda implements Function0<String> {
                final /* synthetic */ i4m $currentSlot;
                final /* synthetic */ b this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0860a(b bVar, i4m i4m) {
                    super(0);
                    this.this$0 = bVar;
                    this.$currentSlot = i4m;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("[upgrade] DataLoadedState failed, need retry. stateMachine:");
                    sb.append(this.this$0);
                    sb.append(", slot:");
                    i4m i4m = this.$currentSlot;
                    StringBuilder sb2 = new StringBuilder("instance:");
                    sb2.append(i4m.hashCode());
                    sb2.append(", position:");
                    sb2.append(i4m.f5348a);
                    sb2.append(", viewData:");
                    PhotoItemViewData photoItemViewData = i4m.b;
                    sb2.append(photoItemViewData != null ? photoItemViewData.c : null);
                    sb2.append(", content:");
                    Drawable drawable = i4m.c;
                    sb2.append(drawable != null ? drawable.hashCode() : 0);
                    sb.append(sb2.toString());
                    return sb.toString();
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(i4m i4m, C0859b bVar, b bVar2) {
                super(1);
                this.$currentSlot = i4m;
                this.this$0 = bVar;
                this.this$1 = bVar2;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                invoke(drawable);
                return Unit.INSTANCE;
            }

            public final void invoke(Drawable drawable) {
                i4m i4m = this.$currentSlot;
                if (i4m.c == null) {
                    b bVar = this.this$1;
                    kg8.P("ThumbLineClimber", null, new C0860a(bVar, i4m), 2);
                    bVar.d = true;
                    return;
                }
                this.this$1.e(i.f14531a);
            }
        }

        /* compiled from: ThumbLineClimberStateMachine.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0861b extends Lambda implements Function0<String> {
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0861b(b bVar) {
                super(0);
                this.this$0 = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("DataLoadedState upgrade failed, position:");
                b bVar = this.this$0;
                a aVar = b.o;
                sb.append(bVar.f());
                sb.append(", cause photoItemViewData is null, falloff to IdleState");
                return sb.toString();
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public C0859b() {
            super(2);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void a() {
            b.this.e(u.f14539a);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void b() {
            Unit unit;
            b bVar = b.this;
            i4m i4m = bVar.l;
            if (i4m == null || i4m.b == null) {
                unit = null;
            } else {
                bVar.e(j.f14532a);
                bVar.e.d(i4m, new a(i4m, this, bVar));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                bVar.c(bVar.f);
                kg8.P("ThumbLineClimber", null, new C0861b(bVar), 2);
            }
        }
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public final class c extends ClimberStateMachine.b {

        /* compiled from: ThumbLineClimberStateMachine.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ i4m $slot;
            final /* synthetic */ b this$0;

            /* compiled from: ThumbLineClimberStateMachine.kt */
            /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes9.dex */
            public static final class C0862a extends Lambda implements Function0<String> {
                final /* synthetic */ b this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0862a(b bVar) {
                    super(0);
                    this.this$0 = bVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("[DataLoadingState] bind data failed. position ");
                    b bVar = this.this$0;
                    a aVar = b.o;
                    sb.append(bVar.f());
                    return sb.toString();
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, i4m i4m) {
                super(1);
                this.this$0 = bVar;
                this.$slot = i4m;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                PhotoItemViewData photoItemViewData;
                if (z) {
                    b bVar = this.this$0;
                    i4m i4m = bVar.l;
                    if (i4m == null || (photoItemViewData = i4m.b) == null) {
                        kg8.P("ThumbLineClimber", null, g1m.INSTANCE, 2);
                    } else {
                        for (pbe pbe : bVar.k) {
                            pbe.g(photoItemViewData);
                        }
                    }
                    this.this$0.e(g.f14529a);
                    return;
                }
                kg8.u("ThumbLineClimber", null, new C0862a(this.this$0), 2);
                this.this$0.d = true;
            }
        }

        /* compiled from: ThumbLineClimberStateMachine.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b$c$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0863b extends Lambda implements Function0<String> {
            final /* synthetic */ String $message;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0863b(String str) {
                super(0);
                this.$message = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.$message;
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c() {
            super(1);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void a() {
            b bVar = b.this;
            i4m i4m = bVar.l;
            if (i4m != null) {
                bVar.e.b(i4m);
            }
            bVar.e(t.f14538a);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void b() {
            b bVar = b.this;
            i4m i4m = bVar.l;
            if (i4m == null) {
                kg8.u("ThumbLineClimber", null, new C0863b("thumbLineSlot should not be null in DataLoadingState"), 2);
            } else {
                bVar.e.c(i4m, new a(bVar, i4m));
            }
        }
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class d implements e {

        /* renamed from: a  reason: collision with root package name */
        public static final d f14528a = new d();

        /* compiled from: ThumbLineClimberStateMachine.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[unbindData] invalid operation";
            }
        }

        /* compiled from: ThumbLineClimberStateMachine.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b$d$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0864b extends Lambda implements Function0<String> {
            public static final C0864b INSTANCE = new C0864b();

            public C0864b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[unloadContent] invalid operation";
            }
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.e
        public final void a(k kVar) {
            Intrinsics.checkNotNullParameter(kVar, "stateReply");
            kg8.P("EmptyLoadingProxy", null, C0864b.INSTANCE, 2);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.e
        public final void b(i4m i4m) {
            Intrinsics.checkNotNullParameter(i4m, "thumbLineSlot");
            kg8.P("EmptyLoadingProxy", null, a.INSTANCE, 2);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.e
        public final void c(i4m i4m, c.a aVar) {
            Intrinsics.checkNotNullParameter(i4m, "thumbLineSlot");
            Intrinsics.checkNotNullParameter(aVar, "bindDataReply");
            kg8.P("EmptyLoadingProxy", null, c.INSTANCE, 2);
            aVar.invoke((c.a) Boolean.FALSE);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.e
        public final void d(i4m i4m, C0859b.a aVar) {
            Intrinsics.checkNotNullParameter(i4m, "thumbLineSlot");
            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
            kg8.P("EmptyLoadingProxy", null, d.INSTANCE, 2);
            aVar.invoke((C0859b.a) null);
        }
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public interface e {
        void a(k kVar);

        void b(i4m i4m);

        void c(i4m i4m, c.a aVar);

        void d(i4m i4m, C0859b.a aVar);
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class g extends ClimberStateMachine.a {

        /* renamed from: a  reason: collision with root package name */
        public static final g f14529a = new g();
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class h extends ClimberStateMachine.a {

        /* renamed from: a  reason: collision with root package name */
        public static final h f14530a = new h();
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class i extends ClimberStateMachine.a {

        /* renamed from: a  reason: collision with root package name */
        public static final i f14531a = new i();
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class j extends ClimberStateMachine.a {

        /* renamed from: a  reason: collision with root package name */
        public static final j f14532a = new j();
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class k extends l {
        public final boolean b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(b bVar, i4m i4m) {
            super(i4m);
            boolean z;
            Intrinsics.checkNotNullParameter(i4m, "slot");
            Intrinsics.checkNotNullParameter(bVar, "stateMachine");
            C0859b bVar2 = bVar.g;
            Intrinsics.checkNotNullParameter(bVar2, "state");
            ClimberStateMachine.b bVar3 = bVar.f14524a;
            if (bVar3 == null || bVar3.f14525a <= bVar2.f14525a) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
        }
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static class l {

        /* renamed from: a  reason: collision with root package name */
        public final i4m f14533a;

        public l(i4m i4m) {
            Intrinsics.checkNotNullParameter(i4m, "thumbLineSlot");
            this.f14533a = i4m;
        }
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class m extends ClimberStateMachine.a {

        /* renamed from: a  reason: collision with root package name */
        public static final m f14534a = new m();
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public final class n extends ClimberStateMachine.b {

        /* compiled from: ThumbLineClimberStateMachine.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(0);
                this.this$0 = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[upgrade] ThumbLoadedState upgrade failed , position : ");
                b bVar = this.this$0;
                a aVar = b.o;
                sb.append(bVar.f());
                sb.append(" , cause image is null , fall off to DataLoadedState");
                return sb.toString();
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public n() {
            super(4);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void a() {
            b.this.e(s.f14537a);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void b() {
            Drawable drawable;
            b bVar = b.this;
            i4m i4m = bVar.l;
            if (i4m == null || (drawable = i4m.c) == null) {
                bVar.c(bVar.g);
                kg8.P("ThumbLineClimber", null, new a(bVar), 2);
                return;
            }
            for (pbe pbe : bVar.k) {
                pbe.r(drawable);
            }
            bVar.e(m.f14534a);
        }
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class q extends ClimberStateMachine.a {

        /* renamed from: a  reason: collision with root package name */
        public static final q f14535a = new q();
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class r extends ClimberStateMachine.a {

        /* renamed from: a  reason: collision with root package name */
        public static final r f14536a = new r();
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class s extends ClimberStateMachine.a {

        /* renamed from: a  reason: collision with root package name */
        public static final s f14537a = new s();
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class t extends ClimberStateMachine.a {

        /* renamed from: a  reason: collision with root package name */
        public static final t f14538a = new t();
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class u extends ClimberStateMachine.a {

        /* renamed from: a  reason: collision with root package name */
        public static final u f14539a = new u();
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public static final class v extends Lambda implements Function1<b, Unit> {
        public static final v INSTANCE = new v();

        public v() {
            super(1);
        }

        public final void invoke(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "it");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(b bVar) {
            invoke(bVar);
            return Unit.INSTANCE;
        }
    }

    public b(f fVar) {
        this.e = fVar;
        f fVar2 = new f();
        this.f = fVar2;
        c cVar = new c();
        C0859b bVar = new C0859b();
        this.g = bVar;
        o oVar = new o();
        n nVar = new n();
        p pVar = new p();
        this.h = pVar;
        this.i = fVar2;
        this.j = CollectionsKt.listOf((Object[]) new a.c[]{new a.c(fVar2, cVar, h.f14530a), new a.c(cVar, bVar, g.f14529a), new a.c(bVar, oVar, j.f14532a), new a.c(oVar, nVar, i.f14531a), new a.c(nVar, pVar, m.f14534a), new a.c(pVar, nVar, q.f14535a), new a.c(nVar, oVar, s.f14537a), new a.c(oVar, bVar, r.f14536a), new a.c(bVar, cVar, u.f14539a), new a.c(cVar, fVar2, t.f14538a)});
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.a$b] */
    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.a
    public final void a(ClimberStateMachine.b bVar) {
        ClimberStateMachine.b bVar2 = bVar;
        Intrinsics.checkNotNullParameter(bVar2, "value");
        if (this.i != bVar2) {
            this.i = bVar2;
            if (Intrinsics.areEqual(bVar2, this.f)) {
                this.n.invoke(this);
            }
        }
    }

    public final int f() {
        i4m i4m = this.l;
        if (i4m != null) {
            return i4m.f5348a;
        }
        return -1;
    }

    public final void g() {
        this.f14524a = null;
        this.b = null;
        this.c = ClimberStateMachine.ClimbOperation.Climb;
        v vVar = v.INSTANCE;
        this.n = vVar;
        ClimberStateMachine.b bVar = this.i;
        f fVar = this.f;
        if (bVar == fVar) {
            vVar.invoke((v) this);
        }
        Intrinsics.checkNotNullParameter(fVar, "value");
        if (this.i != fVar) {
            this.i = fVar;
            if (Intrinsics.areEqual(fVar, fVar)) {
                this.n.invoke(this);
            }
        }
        this.k.clear();
        this.e = d.f14528a;
    }

    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine
    public final String toString() {
        return "instance:" + hashCode() + " position: " + f() + ", " + super.toString();
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public final class f extends ClimberStateMachine.b {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public f() {
            super(0);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void b() {
            b.this.e(h.f14530a);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void a() {
        }
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public final class o extends ClimberStateMachine.b {

        /* compiled from: ThumbLineClimberStateMachine.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(0);
                this.this$0 = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                PhotoItemViewData photoItemViewData;
                StringBuilder sb = new StringBuilder("[ThumbLoadingState] ignore release content. position:");
                b bVar = this.this$0;
                a aVar = b.o;
                sb.append(bVar.f());
                sb.append(", id:");
                i4m i4m = this.this$0.l;
                sb.append((i4m == null || (photoItemViewData = i4m.b) == null) ? null : photoItemViewData.c);
                return sb.toString();
            }
        }

        /* compiled from: ThumbLineClimberStateMachine.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b$o$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0865b extends Lambda implements Function0<String> {
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0865b(b bVar) {
                super(0);
                this.this$0 = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[ThumbLoadingState] ignore release content,cause thumbLineSlot is null . position:");
                b bVar = this.this$0;
                a aVar = b.o;
                sb.append(bVar.f());
                return sb.toString();
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public o() {
            super(3);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void a() {
            b bVar = b.this;
            i4m i4m = bVar.l;
            if (i4m == null) {
                kg8.P("ThumbLineClimber", null, new C0865b(bVar), 2);
                bVar.e(r.f14536a);
            } else if (bVar.m.invoke(bVar).booleanValue()) {
                kg8.i("ThumbLineClimber", new a(bVar), 2);
                bVar.e(r.f14536a);
            } else {
                bVar.e.a(new k(bVar, i4m));
                bVar.e(r.f14536a);
            }
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void b() {
        }
    }

    /* compiled from: ThumbLineClimberStateMachine.kt */
    /* loaded from: classes9.dex */
    public final class p extends ClimberStateMachine.b {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public p() {
            super(5);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void a() {
            b.this.e(q.f14535a);
        }

        @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.ClimberStateMachine.b
        public final void b() {
        }
    }
}
