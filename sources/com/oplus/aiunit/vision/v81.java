package com.oplus.aiunit.vision;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.ViewModelKt;
import com.oplus.gallery.collagepage.cache.TemporaryFileCategory;
import com.oplus.gallery.collagepage.viewmodel.CollagePrebuildArtifact;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AssetsPrebuildViewModel.kt */
@SourceDebugExtension({"SMAP\nAssetsPrebuildViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetsPrebuildViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/assetsprebuild/AssetsPrebuildViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,871:1\n1#2:872\n1#2:886\n1#2:897\n1549#3:873\n1620#3,3:874\n2634#3:885\n288#3,2:887\n766#3:889\n857#3,2:890\n766#3:892\n857#3,2:893\n1855#3:895\n2634#3:896\n1856#3:898\n29#4:877\n29#4:879\n81#5:878\n81#5:880\n11095#6:881\n11430#6,3:882\n*S KotlinDebug\n*F\n+ 1 AssetsPrebuildViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/assetsprebuild/AssetsPrebuildViewModel\n*L\n690#1:886\n716#1:897\n272#1:873\n272#1:874,3\n690#1:885\n691#1:887,2\n709#1:889\n709#1:890,2\n710#1:892\n710#1:893,2\n713#1:895\n716#1:896\n713#1:898\n402#1:877\n552#1:879\n402#1:878\n552#1:880\n689#1:881\n689#1:882,3\n*E\n"})
/* loaded from: classes8.dex */
public final class v81 {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f11130a;
    public final du5 b;
    public final Function1<Integer, u74> c;
    public final Function3<TemporaryFileCategory, String, String, File> d;
    public final Function2<TemporaryFileCategory, File, Unit> e;
    public final Application f;
    public final MutableStateFlow<Set<CollagePrebuildArtifact>> g = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    public final cwc<CollagePrebuildArtifact> h = new cwc<>(5);
    public toa i;
    public uoa j;

    /* compiled from: AssetsPrebuildViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.assetsprebuild.AssetsPrebuildViewModel$notifyExecuteActionsInRange$1", f = "AssetsPrebuildViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {153, 157}, m = "invokeSuspend", n = {"dataSource", "$this$forEach$iv", TrackHelper.KEY_ACTION_NAME, "mark$iv$iv", "dataSource", "$this$forEach$iv", TrackHelper.KEY_ACTION_NAME, "mark$iv$iv"}, s = {"L$3", "L$4", "L$5", "J$0", "L$3", "L$4", "L$5", "J$0"})
    @SourceDebugExtension({"SMAP\nAssetsPrebuildViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetsPrebuildViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/assetsprebuild/AssetsPrebuildViewModel$notifyExecuteActionsInRange$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,871:1\n11095#2:872\n11430#2,3:873\n13309#2:877\n13310#2:889\n12474#2,2:891\n1855#3:876\n1856#3:890\n18#4,4:878\n50#4,7:882\n*S KotlinDebug\n*F\n+ 1 AssetsPrebuildViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/assetsprebuild/AssetsPrebuildViewModel$notifyExecuteActionsInRange$1\n*L\n148#1:872\n148#1:873,3\n150#1:877\n150#1:889\n168#1:891,2\n149#1:876\n149#1:890\n151#1:878,4\n151#1:882,7\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ulh[] $actions;
        final /* synthetic */ int[] $targetSlots;
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        final /* synthetic */ v81 this$0;

        /* compiled from: AssetsPrebuildViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.v81$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0509a extends Lambda implements Function0<String> {
            final /* synthetic */ ulh $action;
            final /* synthetic */ u74 $dataSource;
            final /* synthetic */ long $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0509a(u74 u74, ulh ulh, long j) {
                super(0);
                this.$dataSource = u74;
                this.$action = ulh;
                this.$it = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[notifyExecuteActionsInRange] slot = " + this.$dataSource.b + ", action = " + this.$action + ", cost time = " + ((Object) Duration.m1465toStringimpl(this.$it));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int[] iArr, v81 v81, ulh[] ulhArr, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$targetSlots = iArr;
            this.this$0 = v81;
            this.$actions = ulhArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$targetSlots, this.this$0, this.$actions, continuation);
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(14:204|121|216|122|123|214|124|125|208|126|135|(1:137)|138|(1:140)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(4:144|145|212|146) */
        /* JADX WARNING: Code restructure failed: missing block: B:127:0x0425, code lost:
            r0 = th;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:128:0x0427, code lost:
            r0 = th;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:129:0x0428, code lost:
            r6 = r2;
            r29 = r12;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:130:0x042c, code lost:
            r0 = th;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:131:0x042d, code lost:
            r23 = r14;
            r20 = r10;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:134:0x043b, code lost:
            r3 = kotlin.Result.Companion;
            r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:148:0x0497, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:149:0x0498, code lost:
            r3 = kotlin.Result.Companion;
            r0 = kotlin.Result.m99constructorimpl(kotlin.ResultKt.createFailure(r0));
         */
        /* JADX WARNING: Removed duplicated region for block: B:137:0x044b  */
        /* JADX WARNING: Removed duplicated region for block: B:140:0x0450  */
        /* JADX WARNING: Removed duplicated region for block: B:144:0x0478 A[Catch: all -> 0x0484, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x0497, blocks: (B:146:0x0480, B:147:0x048d, B:144:0x0478), top: B:212:0x0480 }] */
        /* JADX WARNING: Removed duplicated region for block: B:152:0x04a9  */
        /* JADX WARNING: Removed duplicated region for block: B:155:0x04b9  */
        /* JADX WARNING: Removed duplicated region for block: B:162:0x04d3  */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x009d  */
        /* JADX WARNING: Removed duplicated region for block: B:173:0x0556  */
        /* JADX WARNING: Removed duplicated region for block: B:181:0x05b4  */
        /* JADX WARNING: Removed duplicated region for block: B:182:0x05c9  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x00af  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
            // Method dump skipped, instructions count: 1536
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v81.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public v81(CollageViewModel collageViewModel, du5 du5, CollageViewModel.d0.c cVar, CollageViewModel.d0.a aVar, CollageViewModel.d0.b bVar) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        Intrinsics.checkNotNullParameter(du5, "downsampleAdapter");
        Intrinsics.checkNotNullParameter(cVar, "getCollageDataSource");
        Intrinsics.checkNotNullParameter(aVar, "onCreateTemporaryFile");
        Intrinsics.checkNotNullParameter(bVar, "onReleaseTemporaryFile");
        this.f11130a = collageViewModel;
        this.b = du5;
        this.c = cVar;
        this.d = aVar;
        this.e = bVar;
        this.f = collageViewModel.getApplication();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00f4, code lost:
        if ((!r17) != false) goto L_0x00f8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0040  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.oplus.aiunit.vision.v81 r35, com.oplus.aiunit.vision.u74 r36, com.oplus.aiunit.vision.ulh.d r37, kotlin.coroutines.Continuation r38) {
        /*
        // Method dump skipped, instructions count: 615
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v81.a(com.oplus.aiunit.vision.v81, com.oplus.aiunit.vision.u74, com.oplus.aiunit.vision.ulh$d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object b(com.oplus.aiunit.vision.v81 r39, com.oplus.aiunit.vision.u74 r40, kotlin.coroutines.Continuation r41) {
        /*
        // Method dump skipped, instructions count: 543
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.v81.b(com.oplus.aiunit.vision.v81, com.oplus.aiunit.vision.u74, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final CollagePrebuildArtifact c(u74 u74) {
        CollagePrebuildArtifact collagePrebuildArtifact;
        Object obj;
        Object obj2;
        boolean z;
        MutableStateFlow<Set<CollagePrebuildArtifact>> mutableStateFlow = this.g;
        Iterator<T> it = mutableStateFlow.getValue().iterator();
        while (true) {
            collagePrebuildArtifact = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((CollagePrebuildArtifact) obj).f13856a, u74)) {
                break;
            }
        }
        CollagePrebuildArtifact collagePrebuildArtifact2 = (CollagePrebuildArtifact) obj;
        if (collagePrebuildArtifact2 != null) {
            return collagePrebuildArtifact2;
        }
        Iterator<T> it2 = mutableStateFlow.getValue().iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            CollagePrebuildArtifact collagePrebuildArtifact3 = (CollagePrebuildArtifact) obj2;
            if (!Intrinsics.areEqual(collagePrebuildArtifact3.f13856a.f10686a, u74.f10686a) || !collagePrebuildArtifact3.d()) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                break;
            }
        }
        CollagePrebuildArtifact collagePrebuildArtifact4 = (CollagePrebuildArtifact) obj2;
        if (collagePrebuildArtifact4 != null) {
            Intrinsics.checkNotNullParameter(u74, "dataSource");
            for (CollagePrebuildArtifact.ArtifactType artifactType : CollagePrebuildArtifact.ArtifactType.getEntries()) {
                LinkedHashMap linkedHashMap = collagePrebuildArtifact4.b;
                Uri uri = (Uri) linkedHashMap.get(artifactType);
                LinkedHashMap linkedHashMap2 = collagePrebuildArtifact4.c;
                if (uri == null || Intrinsics.areEqual(uri, Uri.EMPTY)) {
                    linkedHashMap2.put(artifactType, new CollagePrebuildArtifact.a.c(artifactType));
                    linkedHashMap.put(artifactType, null);
                } else {
                    linkedHashMap2.put(artifactType, new CollagePrebuildArtifact.a.e(artifactType, uri));
                }
            }
            collagePrebuildArtifact4.f13856a = u74;
            String uri2 = u74.f10686a.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            cwc<CollagePrebuildArtifact> cwc = this.h;
            cwc.getClass();
            Intrinsics.checkNotNullParameter(uri2, "key");
            cwc.f3021a.remove(uri2);
            collagePrebuildArtifact = collagePrebuildArtifact4;
        }
        if (collagePrebuildArtifact != null) {
            return collagePrebuildArtifact;
        }
        CollagePrebuildArtifact collagePrebuildArtifact5 = new CollagePrebuildArtifact(u74);
        mutableStateFlow.setValue(SetsKt.plus(mutableStateFlow.getValue(), collagePrebuildArtifact5));
        return collagePrebuildArtifact5;
    }

    public final void d(int[] iArr, boolean z) {
        cwc<CollagePrebuildArtifact> cwc;
        MutableStateFlow<Set<CollagePrebuildArtifact>> mutableStateFlow;
        File d;
        boolean z2;
        Intrinsics.checkNotNullParameter(iArr, "targetSlots");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(this.c.invoke(Integer.valueOf(i)));
        }
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            Object obj = null;
            cwc = this.h;
            mutableStateFlow = this.g;
            if (!hasNext) {
                break;
            }
            u74 u74 = (u74) it.next();
            Iterator<T> it2 = mutableStateFlow.getValue().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (Intrinsics.areEqual(u74, ((CollagePrebuildArtifact) next).f13856a)) {
                    obj = next;
                    break;
                }
            }
            CollagePrebuildArtifact collagePrebuildArtifact = (CollagePrebuildArtifact) obj;
            if (collagePrebuildArtifact != null) {
                if (z) {
                    collagePrebuildArtifact.a();
                    String uri = collagePrebuildArtifact.f13856a.f10686a.toString();
                    Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
                    cwc.b(collagePrebuildArtifact, uri);
                } else {
                    collagePrebuildArtifact.a();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : mutableStateFlow.getValue()) {
            if (((CollagePrebuildArtifact) obj2).d()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            String uri2 = ((CollagePrebuildArtifact) next2).f13856a.f10686a.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            if (cwc.a(uri2) == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                arrayList3.add(next2);
            }
        }
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            CollagePrebuildArtifact collagePrebuildArtifact2 = (CollagePrebuildArtifact) it4.next();
            mutableStateFlow.setValue(SetsKt.minus(mutableStateFlow.getValue(), collagePrebuildArtifact2));
            for (Uri uri3 : collagePrebuildArtifact2.c().values()) {
                if (!(uri3 == null || Intrinsics.areEqual(uri3, collagePrebuildArtifact2.f13856a.f10686a) || (d = m81.d(uri3)) == null)) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.f11130a), Dispatchers.getIO(), null, new k91(d, this, null), 2, null);
                }
            }
        }
    }

    public final void e(int[] iArr, ulh... ulhArr) {
        Intrinsics.checkNotNullParameter(iArr, "targetSlots");
        Intrinsics.checkNotNullParameter(ulhArr, "actions");
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this.f11130a), Dispatchers.getIO(), null, new a(iArr, this, ulhArr, null), 2, null);
    }
}
