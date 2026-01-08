package com.oplus.gallery.cobox.systems.spawn;

import com.oplus.aiunit.vision.b71;
import com.oplus.aiunit.vision.c71;
import com.oplus.aiunit.vision.clb;
import com.oplus.aiunit.vision.jcc;
import com.oplus.aiunit.vision.k38;
import com.oplus.aiunit.vision.k81;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.qkm;
import com.oplus.aiunit.vision.ra7;
import com.oplus.aiunit.vision.red;
import com.oplus.aiunit.vision.t71;
import com.oplus.aiunit.vision.va7;
import com.oplus.gallery.cobox.systemdependencies.layout.LayoutManager;
import com.oplus.gallery.cobox.systems.spawn.SpawnSystem;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpawnSystem.kt */
@SourceDebugExtension({"SMAP\nSpawnSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$createAssetEntities$1$3$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,816:1\n1855#2,2:817\n*S KotlinDebug\n*F\n+ 1 SpawnSystem.kt\ncom/oplus/gallery/cobox/systems/spawn/SpawnSystem$createAssetEntities$1$3$1\n*L\n636#1:817,2\n*E\n"})
/* loaded from: classes8.dex */
public final class c extends Lambda implements Function2<va7, ra7, Unit> {
    final /* synthetic */ red $assetEntityGroupLayoutSize;
    final /* synthetic */ SpawnSystem.b $buildingContext;
    final /* synthetic */ List<nn4<?>> $components;
    final /* synthetic */ SpawnSystem.b.a $currentEntityContext;
    final /* synthetic */ LayoutManager.LayoutClassification $layoutOrientation;
    final /* synthetic */ int $slot;
    final /* synthetic */ b71 $userAsset;
    final /* synthetic */ b71 $userOverlayAsset;
    final /* synthetic */ SpawnSystem this$0;

    /* compiled from: SpawnSystem.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13832a;

        static {
            int[] iArr = new int[LayoutManager.LayoutClassification.values().length];
            try {
                iArr[LayoutManager.LayoutClassification.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LayoutManager.LayoutClassification.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13832a = iArr;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.nn4<?>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(List<? extends nn4<?>> list, LayoutManager.LayoutClassification layoutClassification, SpawnSystem spawnSystem, b71 b71, SpawnSystem.b bVar, red red, b71 b712, SpawnSystem.b.a aVar, int i) {
        super(2);
        this.$components = list;
        this.$layoutOrientation = layoutClassification;
        this.this$0 = spawnSystem;
        this.$userAsset = b71;
        this.$buildingContext = bVar;
        this.$assetEntityGroupLayoutSize = red;
        this.$userOverlayAsset = b712;
        this.$currentEntityContext = aVar;
        this.$slot = i;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(va7 va7, ra7 ra7) {
        invoke(va7, ra7);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: java.util.List<com.oplus.aiunit.vision.clb> */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: java.util.List<com.oplus.aiunit.vision.clb> */
    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(va7 va7, ra7 ra7) {
        Intrinsics.checkNotNullParameter(va7, "$this$create");
        Intrinsics.checkNotNullParameter(ra7, "it");
        LayoutManager.LayoutClassification layoutClassification = this.$layoutOrientation;
        SpawnSystem spawnSystem = this.this$0;
        b71 b71 = this.$userAsset;
        SpawnSystem.b bVar = this.$buildingContext;
        red red = this.$assetEntityGroupLayoutSize;
        b71 b712 = this.$userOverlayAsset;
        SpawnSystem.b.a aVar = this.$currentEntityContext;
        Iterator<T> it = this.$components.iterator();
        while (it.hasNext()) {
            nn4 nn4 = (nn4) it.next();
            if (nn4 instanceof clb) {
                int i = a.f13832a[layoutClassification.ordinal()];
                if (i == 1) {
                    k38 k38 = new k38(c71.d(b71), c71.b(b71));
                    float f = bVar.b.e;
                    spawnSystem.getClass();
                    float f2 = k38.f6138a * (f / k38.b);
                    new k38(f2, f);
                    clb clb = (clb) nn4;
                    clb.d = 0.0f;
                    clb.f = f;
                    float f3 = red.d;
                    clb.c = f3;
                    float f4 = f3 + f2;
                    clb.e = f4;
                    red.d = f4;
                    red.e = f;
                    Unit unit = Unit.INSTANCE;
                } else if (i != 2) {
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    k38 k382 = new k38(c71.d(b71), c71.b(b71));
                    float f5 = bVar.b.d;
                    spawnSystem.getClass();
                    float f6 = k382.b * (f5 / k382.f6138a);
                    new k38(f5, f6);
                    clb clb2 = (clb) nn4;
                    float f7 = red.e;
                    clb2.d = f7;
                    float f8 = f7 + f6;
                    clb2.f = f8;
                    clb2.c = 0.0f;
                    clb2.e = f5;
                    red.d = f5;
                    red.e = f8;
                    Unit unit3 = Unit.INSTANCE;
                }
                aVar.h.add(nn4);
                bVar.e.d.add(nn4);
            } else if (nn4 instanceof qkm) {
                ((qkm) nn4).d = false;
            } else if (nn4 instanceof jcc) {
                jcc jcc = (jcc) nn4;
                jcc.b = b71;
                jcc.c = b712;
            } else if (!(nn4 instanceof t71) && !(nn4 instanceof k81)) {
            }
            va7.b(nn4);
        }
        t71 t71 = new t71();
        t71.b = this.$slot;
        va7.b(t71);
    }
}
