package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.view.View;
import com.meicam.sdk.NvsCaptionSpan;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.cobox.components.PlaybackOrder;
import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.cobox.preview.CoBoxView;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.v1;
import com.oplus.gallery.cobox.systemdependencies.task.TaskManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Job;

/* compiled from: CoBox.kt */
/* loaded from: classes8.dex */
public final class uw3 extends Lambda implements Function1<hq4, Unit> {
    final /* synthetic */ cx3 this$0;

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<v1, Unit> {
        final /* synthetic */ cx3 this$0;

        /* compiled from: CoBox.kt */
        /* renamed from: com.oplus.aiunit.vision.uw3$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0493a extends Lambda implements Function1<List<? extends Uri>, Unit> {
            final /* synthetic */ cx3 this$0;

            /* compiled from: CoBox.kt */
            /* renamed from: com.oplus.aiunit.vision.uw3$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0494a extends Lambda implements Function0<String> {
                final /* synthetic */ List<Uri> $directories;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends android.net.Uri> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0494a(List<? extends Uri> list) {
                    super(0);
                    this.$directories = list;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return onb.a("[onSolutionDirectoriesSetup] ", this.$directories.size(), " solution directories has setup, scan solutions...");
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0493a(cx3 cx3) {
                super(1);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends Uri> list) {
                invoke(list);
                return Unit.INSTANCE;
            }

            public final void invoke(List<? extends Uri> list) {
                Intrinsics.checkNotNullParameter(list, "directories");
                cj.a("CoBox", new C0494a(list));
                g44 g44 = this.this$0.e;
                g44.getClass();
                Intrinsics.checkNotNullParameter(list, "rootSolutionDirectories");
                synchronized (g44.e) {
                    Job job = (Job) g44.e.get("job.solutions.scan");
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    LinkedHashMap linkedHashMap = g44.e;
                    TaskManager taskManager = g44.d;
                    Job D0 = taskManager.D0(taskManager.O0(), new e44(list, g44, null));
                    f44 f44 = new f44(g44);
                    Intrinsics.checkNotNullParameter(D0, "<this>");
                    Intrinsics.checkNotNullParameter(f44, "block");
                    D0.invokeOnCompletion(f44);
                    linkedHashMap.put("job.solutions.scan", D0);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function1<szk, Unit> {
            final /* synthetic */ cx3 this$0;

            /* compiled from: CoBox.kt */
            /* renamed from: com.oplus.aiunit.vision.uw3$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0495a extends Lambda implements Function0<String> {
                final /* synthetic */ szk $solution;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0495a(szk szk) {
                    super(0);
                    this.$solution = szk;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return if3.a("[onSolutionSetup] solution('", this.$solution.getId(), "') is applying...");
                }
            }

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
                cj.a("CoBox", new C0495a(szk));
                g44 g44 = this.this$0.e;
                g44.getClass();
                Intrinsics.checkNotNullParameter(szk, "solution");
                h44 h44 = g44.b;
                h44.getClass();
                Intrinsics.checkNotNullParameter(szk, "solution");
                synchronized (h44.e) {
                    df5 df5 = (df5) h44.e.get(szk);
                    if (df5 != null) {
                        szk = df5;
                    }
                }
                synchronized (g44.e) {
                    Job job = (Job) g44.e.get("job.solution.parse");
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    LinkedHashMap linkedHashMap = g44.e;
                    TaskManager taskManager = g44.d;
                    Job D0 = taskManager.D0(taskManager.O0(), new c44(szk, g44, null));
                    d44 d44 = new d44(g44);
                    Intrinsics.checkNotNullParameter(D0, "<this>");
                    Intrinsics.checkNotNullParameter(d44, "block");
                    D0.invokeOnCompletion(d44);
                    linkedHashMap.put("job.solution.parse", D0);
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function2<y61, y61, Unit> {
            final /* synthetic */ cx3 this$0;

            /* compiled from: CoBox.kt */
            /* renamed from: com.oplus.aiunit.vision.uw3$a$c$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0496a extends Lambda implements Function0<String> {
                final /* synthetic */ y61 $newAspect;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0496a(y61 y61) {
                    super(0);
                    this.$newAspect = y61;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    y61 y61 = this.$newAspect;
                    return "[onExceptedAspectRatioChanged] excepted aspect ratio " + y61 + " is requesting...";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(y61 y61, y61 y612) {
                invoke(y61, y612);
                return Unit.INSTANCE;
            }

            public final void invoke(y61 y61, y61 y612) {
                Intrinsics.checkNotNullParameter(y61, "oldAspect");
                Intrinsics.checkNotNullParameter(y612, "newAspect");
                cj.a("CoBox", new C0496a(y612));
                this.this$0.e();
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function2<Configs.PresentationView, Configs.PresentationView, Unit> {
            final /* synthetic */ cx3 this$0;

            /* compiled from: CoBox.kt */
            /* renamed from: com.oplus.aiunit.vision.uw3$a$d$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0497a extends Lambda implements Function0<String> {
                final /* synthetic */ Configs.PresentationView $newView;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0497a(Configs.PresentationView presentationView) {
                    super(0);
                    this.$newView = presentationView;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    Configs.PresentationView presentationView = this.$newView;
                    return "[onPresentationViewChanged] request " + presentationView;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Configs.PresentationView presentationView, Configs.PresentationView presentationView2) {
                invoke(presentationView, presentationView2);
                return Unit.INSTANCE;
            }

            public final void invoke(Configs.PresentationView presentationView, Configs.PresentationView presentationView2) {
                Intrinsics.checkNotNullParameter(presentationView, "oldView");
                Intrinsics.checkNotNullParameter(presentationView2, "newView");
                cj.a("CoBox", new C0497a(presentationView2));
                this.this$0.e();
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class e extends Lambda implements Function2<szk, szk, Unit> {
            public static final e INSTANCE = new e();

            /* compiled from: CoBox.kt */
            /* renamed from: com.oplus.aiunit.vision.uw3$a$e$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0498a extends Lambda implements Function0<String> {
                final /* synthetic */ szk $new;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0498a(szk szk) {
                    super(0);
                    this.$new = szk;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    szk szk = this.$new;
                    return "[onUsingSolutionChanged] new " + szk;
                }
            }

            public e() {
                super(2);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(szk szk, szk szk2) {
                invoke(szk, szk2);
                return Unit.INSTANCE;
            }

            public final void invoke(szk szk, szk szk2) {
                Intrinsics.checkNotNullParameter(szk, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(szk2, EventType.CityFenceExtra.BUNDLE_KEY_NEW);
                cj.a("CoBox", new C0498a(szk2));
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
        public /* bridge */ /* synthetic */ Unit invoke(v1 v1Var) {
            invoke(v1Var);
            return Unit.INSTANCE;
        }

        public final void invoke(v1 v1Var) {
            Intrinsics.checkNotNullParameter(v1Var, "$this$invoke");
            v1Var.b(new C0493a(this.this$0));
            v1Var.a(new b(this.this$0));
            v1Var.c(new c(this.this$0));
            v1Var.e(new d(this.this$0));
            v1Var.d(e.INSTANCE);
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<oth, Unit> {
        final /* synthetic */ cx3 this$0;

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function2<CoBoxView, CoBoxView, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(CoBoxView coBoxView, CoBoxView coBoxView2) {
                invoke(coBoxView, coBoxView2);
                return Unit.INSTANCE;
            }

            public final void invoke(CoBoxView coBoxView, CoBoxView coBoxView2) {
                o24 o24 = this.this$0.i;
                o24.d.e();
                q24 q24 = o24.c;
                View view = q24.f8784a;
                if (view != null) {
                    view.setOnKeyListener(null);
                }
                q24.f8784a = null;
                if (coBoxView2 != null) {
                    cx3 cx3 = this.this$0;
                    o24 o242 = cx3.i;
                    o242.getClass();
                    Intrinsics.checkNotNullParameter(coBoxView2, "view");
                    r44 r44 = o242.d;
                    r44.getClass();
                    Intrinsics.checkNotNullParameter(coBoxView2, "view");
                    r44.e();
                    r44.f9271a = coBoxView2;
                    Context context = coBoxView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    hy8 hy8 = new hy8(context);
                    ull ull = r44.c;
                    Intrinsics.checkNotNullParameter(ull, "<set-?>");
                    hy8.e = ull;
                    hy8.d.setIsLongpressEnabled(r44.d);
                    ldj ldj = hy8.c;
                    ldj.b = false;
                    ldj.c = false;
                    ldj.e = true;
                    ldj.d = true;
                    coBoxView2.setOnTouchListener(new q44(r44, hy8));
                    r44.b = hy8;
                    q24 q242 = o242.c;
                    q242.getClass();
                    Intrinsics.checkNotNullParameter(coBoxView2, "view");
                    View view2 = q242.f8784a;
                    if (view2 != null) {
                        view2.setOnKeyListener(null);
                    }
                    q242.f8784a = coBoxView2;
                    coBoxView2.setOnKeyListener(new p24(q242));
                    j34 j34 = cx3.g;
                    j34.getClass();
                    j34.f.setValue(j34, j34.B[0], coBoxView2);
                    CoBoxView.g selectedStyles = coBoxView2.getSelectedStyles();
                    com.oplus.gallery.cobox.systemdependencies.config.c cVar = cx3.c;
                    selectedStyles.f(cVar.o.i());
                    CoBoxView.g selectedStyles2 = coBoxView2.getSelectedStyles();
                    c.t tVar = cVar.o;
                    selectedStyles2.a(tVar.h());
                    coBoxView2.getHoveredStyles().b(tVar.g());
                    coBoxView2.getHoveredStyles().d(tVar.f());
                    coBoxView2.getFocusedStyles().e(tVar.e());
                    coBoxView2.getFocusedStyles().c(tVar.d());
                    coBoxView2.setPreviewArea(cVar.h.c());
                }
            }
        }

        /* compiled from: CoBox.kt */
        /* renamed from: com.oplus.aiunit.vision.uw3$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0499b extends Lambda implements Function2<tii, tii, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0499b(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(tii tii, tii tii2) {
                invoke(tii, tii2);
                return Unit.INSTANCE;
            }

            public final void invoke(tii tii, tii tii2) {
                Intrinsics.checkNotNullParameter(tii, "oldArea");
                Intrinsics.checkNotNullParameter(tii2, "newArea");
                CoBoxView e = this.this$0.c.h.e();
                if (e != null) {
                    cx3 cx3 = this.this$0;
                    j34 j34 = cx3.g;
                    j34.getClass();
                    j34.f.setValue(j34, j34.B[0], e);
                    CoBoxView.g selectedStyles = e.getSelectedStyles();
                    com.oplus.gallery.cobox.systemdependencies.config.c cVar = cx3.c;
                    selectedStyles.f(cVar.o.i());
                    CoBoxView.g selectedStyles2 = e.getSelectedStyles();
                    c.t tVar = cVar.o;
                    selectedStyles2.a(tVar.h());
                    e.getHoveredStyles().b(tVar.g());
                    e.getHoveredStyles().d(tVar.f());
                    e.getFocusedStyles().e(tVar.e());
                    e.getFocusedStyles().c(tVar.d());
                    e.setPreviewArea(tii2);
                    cx3.e();
                }
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function2<wj4, wj4, Unit> {
            public static final c INSTANCE = new c();

            public c() {
                super(2);
            }

            public final void invoke(wj4 wj4, wj4 wj42) {
                Intrinsics.checkNotNullParameter(wj4, "oldBackground");
                Intrinsics.checkNotNullParameter(wj42, "newBackground");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(wj4 wj4, wj4 wj42) {
                invoke(wj4, wj42);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cx3 cx3) {
            super(1);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(oth oth) {
            invoke(oth);
            return Unit.INSTANCE;
        }

        public final void invoke(oth oth) {
            Intrinsics.checkNotNullParameter(oth, "$this$invoke");
            oth.c(new a(this.this$0));
            oth.b(new C0499b(this.this$0));
            oth.a(c.INSTANCE);
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<klb, Unit> {
        final /* synthetic */ cx3 this$0;

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function2<Float, Float, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                invoke(f.floatValue(), f2.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2) {
                this.this$0.e();
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function2<Float, Float, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                invoke(f.floatValue(), f2.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2) {
                this.this$0.e();
            }
        }

        /* compiled from: CoBox.kt */
        /* renamed from: com.oplus.aiunit.vision.uw3$c$c  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0500c extends Lambda implements Function2<Float, Float, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0500c(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                invoke(f.floatValue(), f2.floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f, float f2) {
                this.this$0.e();
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function2<wj4, wj4, Unit> {
            final /* synthetic */ cx3 this$0;

            /* compiled from: CoBox.kt */
            /* loaded from: classes8.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ wj4 $newBackgroundTint;
                final /* synthetic */ wj4 $oldBackgroundTint;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(wj4 wj4, wj4 wj42) {
                    super(0);
                    this.$oldBackgroundTint = wj4;
                    this.$newBackgroundTint = wj42;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    wj4 wj4 = this.$oldBackgroundTint;
                    wj4 wj42 = this.$newBackgroundTint;
                    return "[onBackgroundChanged] " + wj4 + " > " + wj42;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(wj4 wj4, wj4 wj42) {
                invoke(wj4, wj42);
                return Unit.INSTANCE;
            }

            public final void invoke(wj4 wj4, wj4 wj42) {
                Intrinsics.checkNotNullParameter(wj4, "oldBackgroundTint");
                Intrinsics.checkNotNullParameter(wj42, "newBackgroundTint");
                cj.a("CoBox", new a(wj4, wj42));
                this.this$0.e();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(cx3 cx3) {
            super(1);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(klb klb) {
            invoke(klb);
            return Unit.INSTANCE;
        }

        public final void invoke(klb klb) {
            Intrinsics.checkNotNullParameter(klb, "$this$invoke");
            klb.d(new a(this.this$0));
            klb.b(new b(this.this$0));
            klb.c(new C0500c(this.this$0));
            klb.a(new d(this.this$0));
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function1<och, Unit> {
        final /* synthetic */ cx3 this$0;

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function2<PlaybackOrder, PlaybackOrder, Unit> {
            final /* synthetic */ cx3 this$0;

            /* compiled from: CoBox.kt */
            /* renamed from: com.oplus.aiunit.vision.uw3$d$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0501a extends Lambda implements Function0<String> {
                final /* synthetic */ PlaybackOrder $newOlder;
                final /* synthetic */ PlaybackOrder $oldOlder;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0501a(PlaybackOrder playbackOrder, PlaybackOrder playbackOrder2) {
                    super(0);
                    this.$oldOlder = playbackOrder;
                    this.$newOlder = playbackOrder2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    PlaybackOrder playbackOrder = this.$oldOlder;
                    PlaybackOrder playbackOrder2 = this.$newOlder;
                    return "[onPlaybackOrderChanged] playback order: " + playbackOrder + " > " + playbackOrder2;
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(PlaybackOrder playbackOrder, PlaybackOrder playbackOrder2) {
                invoke(playbackOrder, playbackOrder2);
                return Unit.INSTANCE;
            }

            public final void invoke(PlaybackOrder playbackOrder, PlaybackOrder playbackOrder2) {
                Intrinsics.checkNotNullParameter(playbackOrder, "oldOlder");
                Intrinsics.checkNotNullParameter(playbackOrder2, "newOlder");
                cj.a("CoBox", new C0501a(playbackOrder, playbackOrder2));
                com.oplus.gallery.cobox.systemdependencies.config.c cVar = this.this$0.c;
                c.k kVar = cVar.p;
                kVar.e.setValue(kVar, c.k.f[3], Boolean.valueOf(playbackOrder2 != cVar.j.c));
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function2<PlaybackState, PlaybackState, Unit> {
            public static final b INSTANCE = new b();

            /* compiled from: CoBox.kt */
            /* loaded from: classes8.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ PlaybackState $newState;
                final /* synthetic */ PlaybackState $oldState;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(PlaybackState playbackState, PlaybackState playbackState2) {
                    super(0);
                    this.$oldState = playbackState;
                    this.$newState = playbackState2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    PlaybackState playbackState = this.$oldState;
                    PlaybackState playbackState2 = this.$newState;
                    return "[onPlaybackStateChanged] playback state: " + playbackState + " > " + playbackState2;
                }
            }

            public b() {
                super(2);
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(PlaybackState playbackState, PlaybackState playbackState2) {
                invoke(playbackState, playbackState2);
                return Unit.INSTANCE;
            }

            public final void invoke(PlaybackState playbackState, PlaybackState playbackState2) {
                Intrinsics.checkNotNullParameter(playbackState, "oldState");
                Intrinsics.checkNotNullParameter(playbackState2, "newState");
                cj.a("CoBox", new a(playbackState, playbackState2));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(cx3 cx3) {
            super(1);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(och och) {
            invoke(och);
            return Unit.INSTANCE;
        }

        public final void invoke(och och) {
            Intrinsics.checkNotNullParameter(och, "$this$invoke");
            och.b(new a(this.this$0));
            och.a(b.INSTANCE);
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<com.oplus.gallery.cobox.systemdependencies.config.a, Unit> {
        final /* synthetic */ cx3 this$0;

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function3<Integer, Float, Float, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(3);
            }

            public final void invoke(int i, float f, float f2) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Float f, Float f2) {
                invoke(num.intValue(), f.floatValue(), f2.floatValue());
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function3<Integer, Configs.MirrorState, Configs.MirrorState, Unit> {
            public static final b INSTANCE = new b();

            public b() {
                super(3);
            }

            public final void invoke(int i, Configs.MirrorState mirrorState, Configs.MirrorState mirrorState2) {
                Intrinsics.checkNotNullParameter(mirrorState, "oldState");
                Intrinsics.checkNotNullParameter(mirrorState2, "newState");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.MirrorState mirrorState, Configs.MirrorState mirrorState2) {
                invoke(num.intValue(), mirrorState, mirrorState2);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function3<Integer, Configs.WatermarkState, Configs.WatermarkState, Unit> {
            public static final c INSTANCE = new c();

            public c() {
                super(3);
            }

            public final void invoke(int i, Configs.WatermarkState watermarkState, Configs.WatermarkState watermarkState2) {
                Intrinsics.checkNotNullParameter(watermarkState, "oldState");
                Intrinsics.checkNotNullParameter(watermarkState2, "newState");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.WatermarkState watermarkState, Configs.WatermarkState watermarkState2) {
                invoke(num.intValue(), watermarkState, watermarkState2);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function3<Integer, Configs.MuteState, Configs.MuteState, Unit> {
            public static final d INSTANCE = new d();

            public d() {
                super(3);
            }

            public final void invoke(int i, Configs.MuteState muteState, Configs.MuteState muteState2) {
                Intrinsics.checkNotNullParameter(muteState, "oldState");
                Intrinsics.checkNotNullParameter(muteState2, "newState");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.MuteState muteState, Configs.MuteState muteState2) {
                invoke(num.intValue(), muteState, muteState2);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBox.kt */
        /* renamed from: com.oplus.aiunit.vision.uw3$e$e  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0502e extends Lambda implements Function3<Integer, Configs.SelectedState, Configs.SelectedState, Unit> {
            public static final C0502e INSTANCE = new C0502e();

            public C0502e() {
                super(3);
            }

            public final void invoke(int i, Configs.SelectedState selectedState, Configs.SelectedState selectedState2) {
                Intrinsics.checkNotNullParameter(selectedState, "oldState");
                Intrinsics.checkNotNullParameter(selectedState2, "newState");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.SelectedState selectedState, Configs.SelectedState selectedState2) {
                invoke(num.intValue(), selectedState, selectedState2);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class f extends Lambda implements Function3<Integer, tii, tii, Unit> {
            public static final f INSTANCE = new f();

            public f() {
                super(3);
            }

            public final void invoke(int i, tii tii, tii tii2) {
                Intrinsics.checkNotNullParameter(tii, "oldState");
                Intrinsics.checkNotNullParameter(tii2, "newState");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, tii tii, tii tii2) {
                invoke(num.intValue(), tii, tii2);
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class g extends Lambda implements Function3<Integer, Configs.b, Configs.b, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public g(cx3 cx3) {
                super(3);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Configs.b bVar, Configs.b bVar2) {
                invoke(num.intValue(), bVar, bVar2);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, Configs.b bVar, Configs.b bVar2) {
                Intrinsics.checkNotNullParameter(bVar, "oldBounds");
                Intrinsics.checkNotNullParameter(bVar2, "newBounds");
                this.this$0.e();
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class h extends Lambda implements Function3<Integer, Integer, Integer, Unit> {
            public static final h INSTANCE = new h();

            public h() {
                super(3);
            }

            public final void invoke(int i, int i2, int i3) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3) {
                invoke(num.intValue(), num2.intValue(), num3.intValue());
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class i extends Lambda implements Function3<Integer, g38, g38, Unit> {
            public static final i INSTANCE = new i();

            public i() {
                super(3);
            }

            public final void invoke(int i, g38 g38, g38 g382) {
                Intrinsics.checkNotNullParameter(g38, "oldState");
                Intrinsics.checkNotNullParameter(g382, "newState");
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, g38 g38, g38 g382) {
                invoke(num.intValue(), g38, g382);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(cx3 cx3) {
            super(1);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.cobox.systemdependencies.config.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.cobox.systemdependencies.config.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$invoke");
            aVar.b(a.INSTANCE);
            aVar.d(b.INSTANCE);
            aVar.h(c.INSTANCE);
            aVar.e(d.INSTANCE);
            aVar.f(C0502e.INSTANCE);
            aVar.i(f.INSTANCE);
            aVar.g(new g(this.this$0));
            aVar.a(h.INSTANCE);
            aVar.c(i.INSTANCE);
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function1<zx6, Unit> {
        public static final f INSTANCE = new f();

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function2<Boolean, Boolean, Unit> {
            public static final a INSTANCE = new a();

            public a() {
                super(2);
            }

            public final void invoke(boolean z, boolean z2) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                invoke(bool.booleanValue(), bool2.booleanValue());
                return Unit.INSTANCE;
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function2<i06, i06, Unit> {
            public static final b INSTANCE = new b();

            public b() {
                super(2);
            }

            public final void invoke(i06 i06, i06 i062) {
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(i06 i06, i06 i062) {
                invoke(i06, i062);
                return Unit.INSTANCE;
            }
        }

        public f() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(zx6 zx6) {
            invoke(zx6);
            return Unit.INSTANCE;
        }

        public final void invoke(zx6 zx6) {
            Intrinsics.checkNotNullParameter(zx6, "$this$invoke");
            zx6.a(a.INSTANCE);
            zx6.b(b.INSTANCE);
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function1<hgl, Unit> {
        final /* synthetic */ cx3 this$0;

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function2<wj4, wj4, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(wj4 wj4, wj4 wj42) {
                invoke(wj4, wj42);
                return Unit.INSTANCE;
            }

            public final void invoke(wj4 wj4, wj4 wj42) {
                CoBoxView.g selectedStyles;
                Intrinsics.checkNotNullParameter(wj4, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(wj42, NvsCaptionSpan.SPAN_TYPE_OUTLINE_COLOR);
                CoBoxView X0 = this.this$0.g.X0();
                if (X0 != null && (selectedStyles = X0.getSelectedStyles()) != null) {
                    float[] fArr = wj42.f8797a;
                    selectedStyles.a(Color.argb(fArr[3], fArr[0], fArr[1], fArr[2]));
                }
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function2<Integer, Integer, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                invoke(num.intValue(), num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i, int i2) {
                CoBoxView.g selectedStyles;
                CoBoxView X0 = this.this$0.g.X0();
                if (X0 != null && (selectedStyles = X0.getSelectedStyles()) != null) {
                    selectedStyles.f(i2);
                }
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function2<Integer, Integer, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                invoke(num.intValue(), num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i, int i2) {
                CoBoxView.f hoveredStyles;
                CoBoxView X0 = this.this$0.g.X0();
                if (X0 != null && (hoveredStyles = X0.getHoveredStyles()) != null) {
                    hoveredStyles.b(i2);
                }
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function2<wj4, wj4, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public d(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(wj4 wj4, wj4 wj42) {
                invoke(wj4, wj42);
                return Unit.INSTANCE;
            }

            public final void invoke(wj4 wj4, wj4 wj42) {
                CoBoxView.f hoveredStyles;
                Intrinsics.checkNotNullParameter(wj4, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(wj42, NvsCaptionSpan.SPAN_TYPE_OUTLINE_COLOR);
                CoBoxView X0 = this.this$0.g.X0();
                if (X0 != null && (hoveredStyles = X0.getHoveredStyles()) != null) {
                    float[] fArr = wj42.f8797a;
                    hoveredStyles.d(Color.argb(fArr[3], fArr[0], fArr[1], fArr[2]));
                }
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class e extends Lambda implements Function2<Integer, Integer, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                invoke(num.intValue(), num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i, int i2) {
                CoBoxView.d focusedStyles;
                CoBoxView X0 = this.this$0.g.X0();
                if (X0 != null && (focusedStyles = X0.getFocusedStyles()) != null) {
                    focusedStyles.e(i2);
                }
            }
        }

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class f extends Lambda implements Function2<wj4, wj4, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public f(cx3 cx3) {
                super(2);
                this.this$0 = cx3;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(wj4 wj4, wj4 wj42) {
                invoke(wj4, wj42);
                return Unit.INSTANCE;
            }

            public final void invoke(wj4 wj4, wj4 wj42) {
                CoBoxView.d focusedStyles;
                Intrinsics.checkNotNullParameter(wj4, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(wj42, NvsCaptionSpan.SPAN_TYPE_OUTLINE_COLOR);
                CoBoxView X0 = this.this$0.g.X0();
                if (X0 != null && (focusedStyles = X0.getFocusedStyles()) != null) {
                    float[] fArr = wj42.f8797a;
                    focusedStyles.c(Color.argb(fArr[3], fArr[0], fArr[1], fArr[2]));
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(cx3 cx3) {
            super(1);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(hgl hgl) {
            invoke(hgl);
            return Unit.INSTANCE;
        }

        public final void invoke(hgl hgl) {
            Intrinsics.checkNotNullParameter(hgl, "$this$invoke");
            hgl.a(new a(this.this$0));
            hgl.f(new b(this.this$0));
            hgl.b(new c(this.this$0));
            hgl.d(new d(this.this$0));
            hgl.e(new e(this.this$0));
            hgl.c(new f(this.this$0));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uw3(cx3 cx3) {
        super(1);
        this.this$0 = cx3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(hq4 hq4) {
        invoke(hq4);
        return Unit.INSTANCE;
    }

    public final void invoke(hq4 hq4) {
        Intrinsics.checkNotNullParameter(hq4, "$this$invoke");
        hq4.g().f(new a(this.this$0));
        hq4.f().d(new b(this.this$0));
        hq4.j().e(new c(this.this$0));
        hq4.d().c(new d(this.this$0));
        hq4.k().j(new e(this.this$0));
        hq4.h().c(f.INSTANCE);
        hq4.e().g(new g(this.this$0));
    }
}
