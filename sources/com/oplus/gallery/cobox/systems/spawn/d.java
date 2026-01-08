package com.oplus.gallery.cobox.systems.spawn;

import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.clb;
import com.oplus.aiunit.vision.dlb;
import com.oplus.aiunit.vision.fs4;
import com.oplus.aiunit.vision.gv5;
import com.oplus.aiunit.vision.jcc;
import com.oplus.aiunit.vision.k38;
import com.oplus.aiunit.vision.k81;
import com.oplus.aiunit.vision.kbh;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.pt4;
import com.oplus.aiunit.vision.pz9;
import com.oplus.aiunit.vision.qb7;
import com.oplus.aiunit.vision.qkm;
import com.oplus.aiunit.vision.ra7;
import com.oplus.aiunit.vision.red;
import com.oplus.aiunit.vision.szk;
import com.oplus.aiunit.vision.unb;
import com.oplus.aiunit.vision.va7;
import com.oplus.aiunit.vision.y06;
import com.oplus.aiunit.vision.za7;
import com.oplus.gallery.cobox.components.AspectMode;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.systems.spawn.SpawnSystem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpawnSystem.kt */
/* loaded from: classes8.dex */
public final class d extends Lambda implements Function1<qb7, Unit> {
    final /* synthetic */ SpawnSystem.b $buildingContext;
    final /* synthetic */ y06 $ecs;
    final /* synthetic */ szk $this_createScene;
    final /* synthetic */ SpawnSystem this$0;

    /* compiled from: SpawnSystem.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<za7, Unit> {
        final /* synthetic */ SpawnSystem.b $buildingContext;
        final /* synthetic */ y06 $ecs;
        final /* synthetic */ qb7 $this_scene;
        final /* synthetic */ SpawnSystem this$0;

        /* compiled from: SpawnSystem.kt */
        @SourceDebugExtension({"SMAP\nSpawnSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$createScene$2$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,816:1\n1#2:817\n*E\n"})
        /* renamed from: com.oplus.gallery.cobox.systems.spawn.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0732a extends Lambda implements Function2<va7, ra7, Unit> {
            final /* synthetic */ SpawnSystem.b $buildingContext;
            final /* synthetic */ za7 $entityDesc;
            final /* synthetic */ SpawnSystem this$0;

            /* compiled from: SpawnSystem.kt */
            /* renamed from: com.oplus.gallery.cobox.systems.spawn.d$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0733a extends Lambda implements Function1<nn4<?>, Unit> {
                final /* synthetic */ SpawnSystem.b $buildingContext;
                final /* synthetic */ va7 $this_entity;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0733a(va7 va7, SpawnSystem.b bVar) {
                    super(1);
                    this.$this_entity = va7;
                    this.$buildingContext = bVar;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(nn4<?> nn4) {
                    invoke(nn4);
                    return Unit.INSTANCE;
                }

                public final void invoke(nn4<?> nn4) {
                    Intrinsics.checkNotNullParameter(nn4, "component");
                    this.$this_entity.b(nn4);
                    if (nn4 instanceof clb) {
                        this.$buildingContext.e.d.add(nn4);
                    }
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0732a(za7 za7, SpawnSystem spawnSystem, SpawnSystem.b bVar) {
                super(2);
                this.$entityDesc = za7;
                this.this$0 = spawnSystem;
                this.$buildingContext = bVar;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(va7 va7, ra7 ra7) {
                invoke(va7, ra7);
                return Unit.INSTANCE;
            }

            /* JADX WARNING: Removed duplicated region for block: B:109:0x01b3  */
            /* JADX WARNING: Removed duplicated region for block: B:115:0x01c1  */
            /* JADX WARNING: Removed duplicated region for block: B:116:0x01c8  */
            /* JADX WARNING: Removed duplicated region for block: B:147:0x02b6  */
            /* JADX WARNING: Removed duplicated region for block: B:99:0x0196  */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void invoke(com.oplus.aiunit.vision.va7 r26, com.oplus.aiunit.vision.ra7 r27) {
                /*
                // Method dump skipped, instructions count: 872
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cobox.systems.spawn.d.a.C0732a.invoke(com.oplus.aiunit.vision.va7, com.oplus.aiunit.vision.ra7):void");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(qb7 qb7, y06 y06, SpawnSystem.b bVar, SpawnSystem spawnSystem) {
            super(1);
            this.$this_scene = qb7;
            this.$ecs = y06;
            this.$buildingContext = bVar;
            this.this$0 = spawnSystem;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(za7 za7) {
            invoke(za7);
            return Unit.INSTANCE;
        }

        public final void invoke(za7 za7) {
            Intrinsics.checkNotNullParameter(za7, "entityDesc");
            SpawnSystem.b.a aVar = new SpawnSystem.b.a(null);
            this.$buildingContext.f = aVar;
            aVar.f13829a = za7;
            this.$this_scene.d(this.$ecs, za7.getId(), new C0732a(za7, this.this$0, this.$buildingContext));
            aVar.b.clear();
            aVar.h.clear();
            aVar.c = null;
            aVar.d = null;
            aVar.e = null;
            aVar.f = null;
            aVar.g = null;
        }
    }

    /* compiled from: SpawnSystem.kt */
    @SourceDebugExtension({"SMAP\nSpawnSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$createScene$2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,816:1\n1#2:817\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function2<va7, ra7, Unit> {
        final /* synthetic */ SpawnSystem.b $buildingContext;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SpawnSystem.b bVar) {
            super(2);
            this.$buildingContext = bVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(va7 va7, ra7 ra7) {
            invoke(va7, ra7);
            return Unit.INSTANCE;
        }

        public final void invoke(va7 va7, ra7 ra7) {
            Intrinsics.checkNotNullParameter(va7, "$this$entity");
            Intrinsics.checkNotNullParameter(ra7, "it");
            va7.a("root");
            clb clb = new clb();
            LayoutManager layoutManager = this.$buildingContext.d;
            if (layoutManager != null) {
                layoutManager.H0(true, clb);
            }
            va7.b(clb);
            pt4 pt4 = new pt4();
            AspectMode aspectMode = AspectMode.Fill;
            Intrinsics.checkNotNullParameter(aspectMode, "<set-?>");
            pt4.k = aspectMode;
            va7.b(pt4);
            va7.b(new fs4());
            va7.b(new dlb());
            va7.b(new jcc());
            va7.b(new qkm());
            va7.b(new kbh());
            va7.b(new gv5());
        }
    }

    /* compiled from: SpawnSystem.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function2<String, ra7, Unit> {
        final /* synthetic */ y06 $ecs;

        /* compiled from: SpawnSystem.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function2<va7, ra7, Unit> {
            final /* synthetic */ qkm $removingTouchable;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(qkm qkm) {
                super(2);
                this.$removingTouchable = qkm;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(va7 va7, ra7 ra7) {
                invoke(va7, ra7);
                return Unit.INSTANCE;
            }

            public final void invoke(va7 va7, ra7 ra7) {
                Intrinsics.checkNotNullParameter(va7, "$this$configEntity");
                Intrinsics.checkNotNullParameter(ra7, "it");
                va7.c(this.$removingTouchable);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(y06 y06) {
            super(2);
            this.$ecs = y06;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, ra7 ra7) {
            invoke(str, ra7);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, ra7 ra7) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(ra7, Downloads.Impl.COLUMN_APP_DATA);
            if (((k81) pz9.c(ra7, k81.c)) != null) {
                y06 y06 = this.$ecs;
                qkm qkm = (qkm) pz9.c(ra7, qkm.f);
                if (qkm != null) {
                    y06.a().c(str, new a(qkm));
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(y06 y06, szk szk, SpawnSystem spawnSystem, SpawnSystem.b bVar) {
        super(1);
        this.$ecs = y06;
        this.$this_createScene = szk;
        this.this$0 = spawnSystem;
        this.$buildingContext = bVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(qb7 qb7) {
        invoke(qb7);
        return Unit.INSTANCE;
    }

    public final void invoke(qb7 qb7) {
        Intrinsics.checkNotNullParameter(qb7, "$this$scene");
        y06 y06 = this.$ecs;
        Intrinsics.checkNotNullParameter(y06, "<this>");
        y06.a().b();
        unb<za7> a2 = this.$this_createScene.i().a();
        a aVar = new a(qb7, this.$ecs, this.$buildingContext, this.this$0);
        a2.getClass();
        Intrinsics.checkNotNullParameter(aVar, "scope");
        int b2 = a2.b();
        for (int i = 0; i < b2; i++) {
            aVar.invoke((a) a2.a(i));
        }
        SpawnSystem spawnSystem = this.this$0;
        SpawnSystem.b bVar = this.$buildingContext;
        spawnSystem.getClass();
        SpawnSystem.b.C0731b bVar2 = bVar.e;
        clb clb = bVar2.c;
        LayoutManager layoutManager = bVar.d;
        if (clb != null) {
            int i2 = SpawnSystem.c.c[bVar2.f13830a.ordinal()];
            red red = bVar.b;
            if (i2 == 1) {
                clb.c = 0.0f;
                clb.e = red.d;
            } else if (i2 == 2) {
                clb.d = 0.0f;
                clb.f = red.e;
            }
            if (layoutManager != null) {
                layoutManager.I(new k38(red.d, red.e));
            }
        }
        for (clb clb2 : bVar.e.d) {
            if (layoutManager != null) {
                layoutManager.l0(clb2);
            }
            if (layoutManager != null) {
                layoutManager.H0(false, clb2);
            }
        }
        qb7.d(this.$ecs, "draggingAsset", new b(this.$buildingContext));
        this.$ecs.a().a(new c(this.$ecs));
        this.this$0.i(this.$ecs);
    }
}
