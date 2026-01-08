package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.fx3;
import com.oplus.aiunit.vision.n24;
import com.oplus.gallery.cobox.assets.b;
import com.oplus.gallery.cobox.systemdependencies.abnormal.IllegalFormat;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.cobox.systemdependencies.config.t1;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CoBox.kt */
/* loaded from: classes8.dex */
public final class sw3 extends Lambda implements Function1<fx3.d, Unit> {
    final /* synthetic */ cx3 this$0;

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<b71, Unit> {
        final /* synthetic */ cx3 this$0;

        /* compiled from: CoBox.kt */
        /* renamed from: com.oplus.aiunit.vision.sw3$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0465a extends Lambda implements Function1<t1, Unit> {
            final /* synthetic */ cx3 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0465a(cx3 cx3) {
                super(1);
                this.this$0 = cx3;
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
                cx3 cx3 = this.this$0;
                c.b bVar = cx3.c.k;
                bVar.c.setValue(bVar, c.b.m[0], Integer.valueOf(cx3.f.h.getCount()));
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
        public /* bridge */ /* synthetic */ Unit invoke(b71 b71) {
            invoke(b71);
            return Unit.INSTANCE;
        }

        public final void invoke(b71 b71) {
            Intrinsics.checkNotNullParameter(b71, "it");
            cx3 cx3 = this.this$0;
            cx3.c.M0(new C0465a(cx3));
            this.this$0.e();
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Unit> {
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
                return "[onUserAssetAllReady]";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cx3 cx3) {
            super(0);
            this.this$0 = cx3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            cj.f("CoBox", a.INSTANCE);
            this.this$0.e();
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Unit> {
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
                return "[onDecorationAssetAllReady]";
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(cx3 cx3) {
            super(0);
            this.this$0 = cx3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            cj.f("CoBox", a.INSTANCE);
            this.this$0.e();
        }
    }

    /* compiled from: CoBox.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function2<b71, b71, Unit> {
        final /* synthetic */ cx3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(cx3 cx3) {
            super(2);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(b71 b71, b71 b712) {
            invoke(b71, b712);
            return Unit.INSTANCE;
        }

        public final void invoke(b71 b71, b71 b712) {
            Intrinsics.checkNotNullParameter(b712, "<anonymous parameter 1>");
            c.k kVar = this.this$0.c.p;
            kVar.d.setValue(kVar, c.k.f[2], Boolean.TRUE);
            cx3 cx3 = this.this$0;
            cx3.l.j = true;
            cx3.m.b();
            this.this$0.e();
        }
    }

    /* compiled from: CoBox.kt */
    @SourceDebugExtension({"SMAP\nCoBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoBox.kt\ncom/oplus/gallery/cobox/CoBox$3$5\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,603:1\n1#2:604\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function2<b71, com.oplus.gallery.cobox.assets.b, Unit> {
        final /* synthetic */ cx3 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(cx3 cx3) {
            super(2);
            this.this$0 = cx3;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(b71 b71, com.oplus.gallery.cobox.assets.b bVar) {
            invoke(b71, bVar);
            return Unit.INSTANCE;
        }

        public final void invoke(b71 b71, com.oplus.gallery.cobox.assets.b bVar) {
            boolean z;
            ry3 dVar;
            ry3 bVar2;
            IllegalFormat illegalFormat;
            Intrinsics.checkNotNullParameter(b71, "asset");
            Intrinsics.checkNotNullParameter(bVar, "assetError");
            vy3 vy3 = this.this$0.h;
            vy3.getClass();
            Intrinsics.checkNotNullParameter(bVar, "error");
            lz3 lz3 = vy3.l;
            ry3 ry3 = null;
            if (lz3 == null) {
                cj.d("CoBoxExportManager", null, ez3.INSTANCE, 2);
                z = false;
            } else {
                Intrinsics.checkNotNullParameter(bVar, "error");
                lz3.x = bVar;
                z = true;
            }
            if (!z) {
                this.this$0.f.getClass();
                Intrinsics.checkNotNullParameter(b71, "asset");
                Intrinsics.checkNotNullParameter(bVar, "assetError");
                if (!(Intrinsics.areEqual(bVar, b.g.f13761a) ? true : Intrinsics.areEqual(bVar, b.C0707b.f13758a))) {
                    if (bVar instanceof b.a) {
                        dVar = new n24.a(b71);
                    } else {
                        if (bVar instanceof b.e) {
                            b.e eVar = (b.e) bVar;
                            bVar2 = new n24.g(b71);
                        } else if (bVar instanceof b.f) {
                            b.f fVar = (b.f) bVar;
                            bVar2 = new n24.f(b71);
                        } else if (bVar instanceof b.c) {
                            if (fx3.f.f4322a[((b.c) bVar).f13759a.ordinal()] == 1) {
                                dVar = new n24.e(b71);
                            } else {
                                dVar = new n24.c(b71);
                            }
                        } else if (bVar instanceof b.d) {
                            b.d dVar2 = (b.d) bVar;
                            Intrinsics.checkNotNullParameter(dVar2, "<this>");
                            int i = l54.f6621a[dVar2.f13760a.ordinal()];
                            if (i == 1) {
                                illegalFormat = IllegalFormat.ASSET_FORMAT_VIDEO_CODEC;
                            } else if (i == 2) {
                                illegalFormat = IllegalFormat.ASSET_FORMAT_AUDIO_CODEC;
                            } else if (i == 3) {
                                illegalFormat = IllegalFormat.ASSET_FORMAT_IMAGE_CODEC;
                            } else if (i == 4) {
                                illegalFormat = IllegalFormat.ASSET_FORMAT_WATERMARK_TYPE;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                            bVar2 = new n24.b(b71, illegalFormat);
                        } else if (bVar instanceof b.h) {
                            dVar = new n24.d(b71);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        ry3 = bVar2;
                    }
                    ry3 = dVar;
                }
                if (ry3 != null) {
                    this.this$0.c.e.j(ry3);
                }
            }
            this.this$0.e();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sw3(cx3 cx3) {
        super(1);
        this.this$0 = cx3;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(fx3.d dVar) {
        invoke(dVar);
        return Unit.INSTANCE;
    }

    public final void invoke(fx3.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$invoke");
        dVar.e(new a(this.this$0));
        dVar.b(new b(this.this$0));
        dVar.c(new c(this.this$0));
        dVar.a(new d(this.this$0));
        dVar.d(new e(this.this$0));
    }
}
