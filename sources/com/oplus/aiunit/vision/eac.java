package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Range;
import com.oplus.aiunit.eraser.data.InpaintingResult;
import com.oplus.aiunit.vision.y27;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import com.oplus.gallery.photoeditor.track.EditExceptionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MaskEliminateRequester.kt */
@SourceDebugExtension({"SMAP\nMaskEliminateRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaskEliminateRequester.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/MaskEliminateRequester\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Rect.kt\nandroidx/core/graphics/RectKt\n+ 5 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,425:1\n1855#2,2:426\n1549#2:428\n1620#2,3:429\n1549#2:432\n1620#2,3:433\n1603#2,9:437\n1855#2:446\n1856#2:453\n1612#2:454\n766#2:455\n857#2,2:456\n766#2:458\n857#2,2:459\n766#2:461\n857#2,2:462\n1549#2:464\n1620#2,3:465\n1603#2,9:468\n1855#2:477\n1856#2:479\n1612#2:480\n1549#2:481\n1620#2,3:482\n1045#2:485\n1855#2,2:486\n1#3:436\n1#3:452\n1#3:478\n344#4,3:447\n76#5,2:450\n*S KotlinDebug\n*F\n+ 1 MaskEliminateRequester.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/MaskEliminateRequester\n*L\n122#1:426,2\n190#1:428\n190#1:429,3\n205#1:432\n205#1:433,3\n239#1:437,9\n239#1:446\n239#1:453\n239#1:454\n329#1:455\n329#1:456,2\n331#1:458\n331#1:459,2\n342#1:461\n342#1:462,2\n344#1:464\n344#1:465,3\n373#1:468,9\n373#1:477\n373#1:479\n373#1:480\n373#1:481\n373#1:482,3\n373#1:485\n376#1:486,2\n239#1:452\n373#1:478\n240#1:447,3\n241#1:450,2\n*E\n"})
/* loaded from: classes10.dex */
public abstract class eac extends f27 {
    public final o07 d;
    public final Bitmap e;
    public int f = -1;
    public Bitmap g;

    /* compiled from: MaskEliminateRequester.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.engine.ai.MaskEliminateRequester$cancelScope$1", f = "MaskEliminateRequester.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ eac this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(eac eac, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = eac;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                eac.e(this.this$0);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MaskEliminateRequester.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.engine.ai.MaskEliminateRequester$execute$1", f = "MaskEliminateRequester.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ eac this$0;

        /* compiled from: MaskEliminateRequester.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.engine.ai.MaskEliminateRequester$execute$1$1", f = "MaskEliminateRequester.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ykb $layerRecognizeResult;
            final /* synthetic */ long $startTime;
            int label;
            final /* synthetic */ eac this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(eac eac, ykb ykb, long j, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = eac;
                this.$layerRecognizeResult = ykb;
                this.$startTime = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$layerRecognizeResult, this.$startTime, continuation);
            }

            /* JADX WARNING: Removed duplicated region for block: B:28:0x00b6  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r22) {
                /*
                // Method dump skipped, instructions count: 224
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.eac.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(eac eac, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = eac;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.this$0, continuation);
            bVar.L$0 = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap bitmap;
            boolean z;
            Unit unit;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                long currentTimeMillis = System.currentTimeMillis();
                ykb p = this.this$0.p();
                if (p == null) {
                    eac eac = this.this$0;
                    kg8.e(eac.d(), "[execute] nothing is recognized", null);
                    eac.q(eac, EliminateState.CANCELED, null, null, 0, false, null, null, 0, 254);
                    return Unit.INSTANCE;
                } else if (p.e) {
                    eac.q(this.this$0, EliminateState.REFUSE_ELIMINATE_SELECT_INCOMPLETE_PERSON, null, null, 0, false, null, null, 0, 254);
                    return Unit.INSTANCE;
                } else {
                    eac.q(this.this$0, EliminateState.LAYER_RECOGNIZE_START, null, null, 0, false, null, null, 0, 254);
                    Deferred unused = BuildersKt__Builders_commonKt.async$default(coroutineScope, u1a.a(Dispatchers.INSTANCE), null, new a(this.this$0, p, currentTimeMillis, null), 2, null);
                    eac eac2 = this.this$0;
                    eac2.getClass();
                    List<vkb> list = p.g;
                    Iterator<T> it = list.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        bitmap = p.f12586a;
                        z = true;
                        if (!hasNext) {
                            break;
                        }
                        vkb vkb = (vkb) it.next();
                        RectF rectF = vkb.e;
                        if (rectF == null || rectF.isEmpty()) {
                            z = false;
                        }
                        if (!z) {
                            vkb a2 = new ay6(eac2.d).a(eac2.f3933a.b, bitmap, p.d);
                            if (a2 != null) {
                                Intrinsics.checkNotNullParameter(a2, "source");
                                vkb.c = a2.c;
                                vkb.b = a2.b;
                                vkb.d = a2.d;
                                RectF rectF2 = a2.e;
                                if (rectF2 != null) {
                                    vkb.e = new RectF(rectF2);
                                }
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            if (unit == null) {
                                kg8.o(eac2.d(), "[updateLayerInfo] extractSelectLayer error", null);
                                z = false;
                                break;
                            }
                        }
                    }
                    if (!z) {
                        kg8.o(this.this$0.d(), "[execute] can't updateLayer info, send error_process state", null);
                        eac.q(this.this$0, EliminateState.ERROR_PROCESS, null, null, 0, false, null, null, 0, 254);
                        this.this$0.f();
                    }
                    eac eac3 = this.this$0;
                    eac3.getClass();
                    int intValue = z07.a(bitmap.getWidth(), bitmap.getHeight()).getFirst().intValue();
                    ArrayList arrayList = new ArrayList();
                    for (vkb vkb2 : list) {
                        RectF rectF3 = vkb2.e;
                        if (rectF3 != null) {
                            arrayList.add(rectF3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        RectF rectF4 = (RectF) it2.next();
                        arrayList2.add(Range.create(Integer.valueOf((int) rectF4.left), Integer.valueOf((int) rectF4.right)));
                    }
                    int i = 0;
                    int i2 = 0;
                    for (Range range : CollectionsKt.sortedWith(arrayList2, new gac())) {
                        Comparable lower = range.getLower();
                        Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
                        i += Math.max(((Number) range.getUpper()).intValue() - Math.max(((Number) lower).intValue(), i2), 0);
                        Comparable upper = range.getUpper();
                        Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
                        i2 = Math.max(i2, ((Number) upper).intValue());
                    }
                    sum.a("[getLayerValidLength] length:", i, eac3.d(), null);
                    int i3 = 6000;
                    if (i <= 0) {
                        kg8.o(eac3.d(), "[calculatePreCompleteEffectDuration] realLayerLength less than 0", null);
                    } else {
                        i3 = ((Number) tgc.f(2500, Integer.valueOf((int) ((((float) 2500) * ((float) intValue)) / ((float) i))), 6000)).intValue();
                        d3c.a(bl2.a("[calculatePreCompleteEffectDuration] total:", intValue, ", realLayerLength:", i, ", duration:"), i3, eac3.d(), null);
                    }
                    eac.q(this.this$0, EliminateState.LAYER_RECOGNIZED, p.g, null, 0, false, null, null, i3, 124);
                    wy5.a(currentTimeMillis, new StringBuilder("[execute] recognize layers cost time:"), "ms", this.this$0.d(), null);
                    return Unit.INSTANCE;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eac(o07 o07, g9a g9a, d27 d27, y27.c cVar, Bitmap bitmap) {
        super(g9a, d27, cVar);
        Intrinsics.checkNotNullParameter(o07, "clientManager");
        Intrinsics.checkNotNullParameter(g9a, "glScope");
        Intrinsics.checkNotNullParameter(d27, "requesterParams");
        Intrinsics.checkNotNullParameter(cVar, "eliminateListener");
        this.d = o07;
        this.e = bitmap;
    }

    public static final void e(eac eac) {
        CoroutineScopeKt.cancel$default(eac, "cancel by:" + eac.d(), null, 2, null);
    }

    public static List j(List list, float f, float f2) {
        boolean z;
        Intrinsics.checkNotNullParameter(list, "overlapLayers");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((qne) obj).f9073a.a()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            float f3 = ((qne) next).c;
            if (f > f3 || f3 > f2) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt.toList(arrayList2);
    }

    public static void q(eac eac, EliminateState eliminateState, List list, Bitmap bitmap, int i, boolean z, Bitmap bitmap2, List list2, int i2, int i3) {
        List list3;
        Bitmap bitmap3;
        int i4;
        boolean z2;
        Bitmap bitmap4;
        List list4;
        int i5;
        if ((i3 & 2) != 0) {
            list3 = CollectionsKt.emptyList();
        } else {
            list3 = list;
        }
        if ((i3 & 4) != 0) {
            bitmap3 = null;
        } else {
            bitmap3 = bitmap;
        }
        if ((i3 & 8) != 0) {
            i4 = 0;
        } else {
            i4 = i;
        }
        if ((i3 & 16) != 0) {
            z2 = false;
        } else {
            z2 = z;
        }
        if ((i3 & 32) != 0) {
            bitmap4 = null;
        } else {
            bitmap4 = bitmap2;
        }
        if ((i3 & 64) != 0) {
            list4 = CollectionsKt.emptyList();
        } else {
            list4 = list2;
        }
        if ((i3 & 128) != 0) {
            i5 = 0;
        } else {
            i5 = i2;
        }
        eac.getClass();
        Intrinsics.checkNotNullParameter(eliminateState, "state");
        Intrinsics.checkNotNullParameter(list3, "layerInfoList");
        Intrinsics.checkNotNullParameter(list4, "eliminatedLayers");
        iac iac = new iac(eac, eliminateState, bitmap3, list3, i4, z2, bitmap4, list4, i5);
        if (s6o.j()) {
            iac.invoke();
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(eac, tfj.i(Dispatchers.INSTANCE), null, new hac(iac, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.n9a
    public final void cancel() {
        CoroutineScopeKt.cancel$default(this, "cancel by:" + d(), null, 2, null);
        ((q07) this.d.f.getValue()).b.stopAsync();
        q(this, EliminateState.CANCELED, null, null, 0, false, null, null, 0, 254);
    }

    @Override // com.oplus.aiunit.vision.n9a
    public final void execute() {
        kg8.e(d(), "[execute]", null);
        this.f = -1;
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, u1a.b(Dispatchers.INSTANCE), null, new b(this, null), 2, null);
    }

    public final void f() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new a(this, null), 2, null);
    }

    public final Bitmap h() {
        Pair<Integer, Integer> pair;
        Bitmap bitmap;
        sqj b2 = b();
        if (b2 == null || (bitmap = b2.f10041a) == null) {
            pair = i();
        } else {
            pair = new Pair<>(Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        }
        int intValue = pair.component1().intValue();
        int intValue2 = pair.component2().intValue();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap f = w42.f(intValue, intValue2, config);
        if (f != null) {
            return f;
        }
        Bitmap createBitmap = Bitmap.createBitmap(intValue, intValue2, config);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        return createBitmap;
    }

    public final Pair<Integer, Integer> i() {
        d27 d27 = this.f3933a;
        float min = ((float) 512) / ((float) Math.min(d27.b.getWidth(), d27.b.getHeight()));
        return new Pair<>(Integer.valueOf((int) (((float) d27.b.getWidth()) * min)), Integer.valueOf((int) (((float) d27.b.getHeight()) * min)));
    }

    public final Bitmap l() {
        sqj b2 = b();
        if (b2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : b2.c.f13104a) {
            if (((yqj) obj).a()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((yqj) it.next()).b));
        }
        Bitmap bitmap = b2.f10041a;
        return j17.b(b2.b, bitmap.getWidth(), bitmap.getHeight(), arrayList2, true);
    }

    public final List<vkb> m(ykb ykb, Bitmap bitmap) {
        vkb vkb;
        d27 d27 = this.f3933a;
        Pair<Integer, Integer> a2 = z07.a(d27.b.getWidth(), d27.b.getHeight());
        int intValue = a2.component1().intValue();
        int intValue2 = a2.component2().intValue();
        ArrayList arrayList = new ArrayList();
        for (vkb vkb2 : ykb.g) {
            RectF rectF = vkb2.e;
            if (rectF != null) {
                vkb = new vkb(vkb2.f11305a, w52.l(Bitmap.createScaledBitmap(bitmap, intValue, intValue2, true), tue.a(rectF)), false, 124);
            } else {
                vkb = null;
                kg8.K(d(), "[getPreCompleteLayerInfo] maskRect is null", null);
            }
            if (vkb != null) {
                arrayList.add(vkb);
            }
        }
        return CollectionsKt.toList(arrayList);
    }

    public final void n(InpaintingResult inpaintingResult) {
        EliminateState eliminateState;
        qlc qlc;
        qlc qlc2;
        if (inpaintingResult == null) {
            eliminateState = EliminateState.ERROR_PROCESS;
        } else {
            eliminateState = w07.h(Integer.valueOf(inpaintingResult.getCode()), Integer.valueOf(inpaintingResult.getSpecificCode()));
            if (eliminateState == null) {
                eliminateState = EliminateState.ERROR_PROCESS;
            }
        }
        q(this, eliminateState, null, null, 0, false, null, null, 0, 254);
        f();
        if (inpaintingResult != null) {
            String str = "";
            if (inpaintingResult.getSpecificCode() > 0) {
                int ordinal = EditExceptionType.CLOUD_EXCEPTION.ordinal();
                int specificCode = inpaintingResult.getSpecificCode();
                String msg = inpaintingResult.getMsg();
                if (y37.c != -1 && (qlc2 = y37.f12385a) != null) {
                    if (msg != null) {
                        str = msg;
                    }
                    sh6.a(ordinal, specificCode, str, R$id.strategy_ai_eliminate, qlc2);
                }
            } else if (inpaintingResult.getCode() > 0) {
                int ordinal2 = EditExceptionType.AIUNIT_EXCEPTION.ordinal();
                int code = inpaintingResult.getCode();
                String msg2 = inpaintingResult.getMsg();
                if (y37.c != -1 && (qlc = y37.f12385a) != null) {
                    if (msg2 != null) {
                        str = msg2;
                    }
                    sh6.a(ordinal2, code, str, R$id.strategy_ai_eliminate, qlc);
                }
            }
        }
    }

    public final boolean o(int i) {
        Pair<Integer, Integer> pair;
        Bitmap bitmap;
        sqj b2 = b();
        if (b2 == null || (bitmap = b2.f10041a) == null) {
            pair = i();
        } else {
            pair = new Pair<>(Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        }
        if (((double) (((float) i) / ((float) (pair.component1().intValue() * pair.component2().intValue())))) > 0.8d) {
            return true;
        }
        return false;
    }

    public abstract ykb p();
}
