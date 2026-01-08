package com.oplus.aiunit.vision;

import android.net.Uri;
import android.view.Display;
import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.gallery.cobox.preview.CoBoxView;
import com.oplus.gallery.cobox.systemdependencies.abnormal.CoBoxExportReplyExistsException;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import com.oplus.gallery.cobox.workflow.ExportMediaType;
import com.oplus.gallery.cobox.workflow.ExportPixelFormat;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;

/* compiled from: CoBox.kt */
/* loaded from: classes8.dex */
public final class zw3 extends Lambda implements Function1<t1, Result<? extends xi7>> {
    final /* synthetic */ qi7 $options;
    final /* synthetic */ cx3 this$0;

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[export][exporting] already have an exporting reply";
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ qi7 $options;
        final /* synthetic */ kz3 $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(qi7 qi7, kz3 kz3) {
            super(0);
            this.$options = qi7;
            this.$this_apply = kz3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            qi7 qi7 = this.$options;
            ExportMediaType exportMediaType = qi7.f9001a;
            Uri uri = qi7.c;
            int hashCode = this.$this_apply.hashCode();
            return "[export][exporting] request export " + exportMediaType + " to '" + uri + "' replyHash=" + hashCode;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zw3(cx3 cx3, qi7 qi7) {
        super(1);
        this.this$0 = cx3;
        this.$options = qi7;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Result<? extends xi7> invoke(t1 t1Var) {
        return Result.m98boximpl(m59invokeIoAF18A(t1Var));
    }

    /* renamed from: invoke-IoAF18A  reason: not valid java name */
    public final Object m59invokeIoAF18A(t1 t1Var) {
        long j;
        Display display;
        Intrinsics.checkNotNullParameter(t1Var, "$this$lock");
        if (this.this$0.c.l.j() != null) {
            cj.f("CoBox", a.INSTANCE);
            Result.Companion companion = Result.Companion;
            return Result.m99constructorimpl(ResultKt.createFailure(new CoBoxExportReplyExistsException("already have an exporting reply")));
        }
        qi7 qi7 = this.$options;
        kz3 kz3 = new kz3(qi7, new b(this.this$0, qi7));
        cx3 cx3 = this.this$0;
        qi7 qi72 = this.$options;
        cj.f("CoBox", new c(qi72, kz3));
        c.u uVar = cx3.c.n;
        Configs.WorkflowMode workflowMode = Configs.WorkflowMode.EXPORT;
        uVar.getClass();
        Intrinsics.checkNotNullParameter(workflowMode, "<set-?>");
        uVar.b.setValue(uVar, c.u.c[0], workflowMode);
        com.oplus.gallery.cobox.systemdependencies.config.c cVar = cx3.c;
        cVar.j.d(PlaybackState.Resume);
        int i = qi72.e;
        c.h hVar = cVar.l;
        hVar.getClass();
        KProperty<?>[] kPropertyArr = c.h.q;
        hVar.d.setValue(hVar, kPropertyArr[2], Integer.valueOf(i));
        hVar.getClass();
        hVar.k.setValue(hVar, kPropertyArr[10], Float.valueOf(qi72.d));
        hVar.getClass();
        h3b h3b = qi72.f;
        Intrinsics.checkNotNullParameter(h3b, "<set-?>");
        hVar.c.setValue(hVar, kPropertyArr[1], h3b);
        hVar.getClass();
        h3b h3b2 = qi72.g;
        Intrinsics.checkNotNullParameter(h3b2, "<set-?>");
        hVar.e.setValue(hVar, kPropertyArr[4], h3b2);
        hVar.getClass();
        ExportPixelFormat exportPixelFormat = qi72.h;
        Intrinsics.checkNotNullParameter(exportPixelFormat, "<set-?>");
        hVar.m.setValue(hVar, kPropertyArr[12], exportPixelFormat);
        hVar.getClass();
        ExportPixelFormat exportPixelFormat2 = qi72.i;
        Intrinsics.checkNotNullParameter(exportPixelFormat2, "<set-?>");
        hVar.n.setValue(hVar, kPropertyArr[13], exportPixelFormat2);
        hVar.getClass();
        j73 j73 = qi72.j;
        Intrinsics.checkNotNullParameter(j73, "<set-?>");
        hVar.o.setValue(hVar, kPropertyArr[14], j73);
        hVar.getClass();
        om7 om7 = qi72.k;
        Intrinsics.checkNotNullParameter(om7, "<set-?>");
        hVar.p.setValue(hVar, kPropertyArr[15], om7);
        hVar.getClass();
        hVar.l.setValue(hVar, kPropertyArr[11], kz3);
        cx3.l.i = true;
        CoBoxView e = cVar.h.e();
        if (e == null || (display = e.getDisplay()) == null) {
            j = 60;
        } else {
            j = MathKt.roundToLong(display.getRefreshRate());
        }
        n6l n6l = cx3.m;
        lb3 lb3 = n6l.e;
        lb3.c = j;
        if (lb3.b) {
            lb3.b = false;
            lb3.f = 0;
        }
        n6l.b();
        return Result.m99constructorimpl(kz3);
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<xi7, Unit> {
        final /* synthetic */ qi7 $options;
        final /* synthetic */ cx3 this$0;

        /* compiled from: CoBox.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<t1, Unit> {
            final /* synthetic */ qi7 $options;
            final /* synthetic */ cx3 this$0;

            /* compiled from: CoBox.kt */
            /* renamed from: com.oplus.aiunit.vision.zw3$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0614a extends Lambda implements Function0<String> {
                final /* synthetic */ qi7 $options;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0614a(qi7 qi7) {
                    super(0);
                    this.$options = qi7;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    qi7 qi7 = this.$options;
                    ExportMediaType exportMediaType = qi7.f9001a;
                    Uri uri = qi7.c;
                    return "[export][exporting] " + exportMediaType + " to '" + uri + "' has completed, back to preview workflow";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cx3 cx3, qi7 qi7) {
                super(1);
                this.this$0 = cx3;
                this.$options = qi7;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t1 t1Var) {
                invoke(t1Var);
                return Unit.INSTANCE;
            }

            public final void invoke(t1 t1Var) {
                Intrinsics.checkNotNullParameter(t1Var, "$this$lock");
                cj.f("CoBox", new C0614a(this.$options));
                c.u uVar = this.this$0.c.n;
                Configs.WorkflowMode workflowMode = Configs.WorkflowMode.PREVIEW;
                uVar.getClass();
                Intrinsics.checkNotNullParameter(workflowMode, "<set-?>");
                uVar.b.setValue(uVar, c.u.c[0], workflowMode);
                this.this$0.c.j.d(PlaybackState.Pause);
                c.h hVar = this.this$0.c.l;
                int i = this.$options.e;
                hVar.getClass();
                KProperty<?>[] kPropertyArr = c.h.q;
                hVar.d.setValue(hVar, kPropertyArr[2], Integer.valueOf(i));
                c.h hVar2 = this.this$0.c.l;
                float f = this.$options.d;
                hVar2.getClass();
                hVar2.k.setValue(hVar2, kPropertyArr[10], Float.valueOf(f));
                c.h hVar3 = this.this$0.c.l;
                h3b h3b = this.$options.f;
                hVar3.getClass();
                Intrinsics.checkNotNullParameter(h3b, "<set-?>");
                hVar3.c.setValue(hVar3, kPropertyArr[1], h3b);
                c.h hVar4 = this.this$0.c.l;
                h3b h3b2 = this.$options.g;
                hVar4.getClass();
                Intrinsics.checkNotNullParameter(h3b2, "<set-?>");
                hVar4.e.setValue(hVar4, kPropertyArr[4], h3b2);
                c.h hVar5 = this.this$0.c.l;
                ExportPixelFormat exportPixelFormat = this.$options.h;
                hVar5.getClass();
                Intrinsics.checkNotNullParameter(exportPixelFormat, "<set-?>");
                hVar5.m.setValue(hVar5, kPropertyArr[12], exportPixelFormat);
                c.h hVar6 = this.this$0.c.l;
                ExportPixelFormat exportPixelFormat2 = this.$options.i;
                hVar6.getClass();
                Intrinsics.checkNotNullParameter(exportPixelFormat2, "<set-?>");
                hVar6.n.setValue(hVar6, kPropertyArr[13], exportPixelFormat2);
                c.h hVar7 = this.this$0.c.l;
                j73 j73 = this.$options.j;
                hVar7.getClass();
                Intrinsics.checkNotNullParameter(j73, "<set-?>");
                hVar7.o.setValue(hVar7, kPropertyArr[14], j73);
                c.h hVar8 = this.this$0.c.l;
                om7 om7 = this.$options.k;
                hVar8.getClass();
                Intrinsics.checkNotNullParameter(om7, "<set-?>");
                hVar8.p.setValue(hVar8, kPropertyArr[15], om7);
                c.h hVar9 = this.this$0.c.l;
                hVar9.getClass();
                hVar9.l.setValue(hVar9, kPropertyArr[11], null);
                cx3 cx3 = this.this$0;
                cx3.l.i = true;
                cx3.m.e.c = (long) cx3.c.l.l();
                n6l n6l = this.this$0.m;
                lb3 lb3 = n6l.e;
                if (!lb3.b) {
                    lb3.b = true;
                    lb3.f = 0;
                }
                n6l.b();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cx3 cx3, qi7 qi7) {
            super(1);
            this.this$0 = cx3;
            this.$options = qi7;
        }

        public final void invoke(xi7 xi7) {
            Intrinsics.checkNotNullParameter(xi7, "finishedReply");
            cx3 cx3 = this.this$0;
            cx3.c.M0(new a(cx3, this.$options));
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(xi7 xi7) {
            invoke(xi7);
            return Unit.INSTANCE;
        }
    }
}
