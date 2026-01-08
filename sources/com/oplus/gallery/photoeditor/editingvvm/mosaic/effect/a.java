package com.oplus.gallery.photoeditor.editingvvm.mosaic.effect;

import android.graphics.PointF;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.eg1;
import com.oplus.aiunit.vision.gg1;
import com.oplus.aiunit.vision.k7d;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mp6;
import com.oplus.aiunit.vision.p4d;
import com.oplus.aiunit.vision.q4d;
import com.oplus.aiunit.vision.r4d;
import com.oplus.aiunit.vision.s4d;
import com.oplus.aiunit.vision.x4d;
import com.oplus.aiunit.vision.z4d;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.ManualMosaicRecord;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: MosaicEffector.kt */
@SourceDebugExtension({"SMAP\nMosaicEffector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicEffector.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/effect/MosaicEffector\n+ 2 ArrayMap.kt\nandroidx/collection/ArrayMapKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,306:1\n22#2:307\n22#2:308\n1855#3,2:309\n1855#3,2:311\n1864#3,3:313\n1#4:316\n*S KotlinDebug\n*F\n+ 1 MosaicEffector.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/effect/MosaicEffector\n*L\n52#1:307\n53#1:308\n71#1:309,2\n135#1:311,2\n203#1:313,3\n*E\n"})
/* loaded from: classes10.dex */
public final class a implements CoroutineScope {

    /* renamed from: a  reason: collision with root package name */
    public final CoroutineScope f14849a;
    public final AbstractC0932a b;
    public ManualMosaicRecord f;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayMap<ManualMosaicRecord, Boolean> g = new ArrayMap<>();
    public final ArrayMap<ManualMosaicRecord, Boolean> h = new ArrayMap<>();

    /* compiled from: MosaicEffector.kt */
    /* renamed from: com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a$a  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public interface AbstractC0932a {
        void a(ManualMosaicRecord manualMosaicRecord, OperatingType operatingType, Function1 function1, g gVar);

        void b(x4d x4d, OperatingType operatingType, r4d r4d);

        void c(ManualMosaicRecord manualMosaicRecord);
    }

    /* compiled from: MosaicEffector.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ MosaicStatus.BrushStyle $brushStyle;
        final /* synthetic */ Set<MosaicStatus.b> $regionDataSet;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MosaicStatus.BrushStyle brushStyle, Set<MosaicStatus.b> set) {
            super(0);
            this.$brushStyle = brushStyle;
            this.$regionDataSet = set;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[autoBrush] brushStyle=" + this.$brushStyle + ", regionDataSize=" + this.$regionDataSet.size();
        }
    }

    /* compiled from: MosaicEffector.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int $index;
        final /* synthetic */ MosaicStatus.b $regionData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i, MosaicStatus.b bVar) {
            super(0);
            this.$index = i;
            this.$regionData = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[autoBrush] skip invalid size regionData, index=" + this.$index + ", regionData=" + this.$regionData;
        }
    }

    /* compiled from: MosaicEffector.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ ManualMosaicRecord $previewingRecord;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar, ManualMosaicRecord manualMosaicRecord) {
            super(0);
            this.this$0 = aVar;
            this.$previewingRecord = manualMosaicRecord;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[finishBrush] isManualRendering=" + this.this$0.h.get(this.$previewingRecord);
        }
    }

    /* compiled from: MosaicEffector.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<mp6, Unit> {
        final /* synthetic */ List<Float> $paintPoints;
        final /* synthetic */ ManualMosaicRecord $record;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ManualMosaicRecord manualMosaicRecord, List<Float> list, a aVar) {
            super(1);
            this.$record = manualMosaicRecord;
            this.$paintPoints = list;
            this.this$0 = aVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
            invoke(mp6);
            return Unit.INSTANCE;
        }

        public final void invoke(mp6 mp6) {
            Intrinsics.checkNotNullParameter(mp6, "it");
            this.$record.q(ManualMosaicRecord.TouchStage.Combine);
            this.$record.p(this.$paintPoints.size());
            this.$record.o(0);
            this.this$0.g.remove(this.$record);
            this.this$0.h.remove(this.$record);
        }
    }

    /* compiled from: MosaicEffector.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[finishBrush] no previewingManualRecord";
        }
    }

    /* compiled from: MosaicEffector.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<Unit> {
        final /* synthetic */ ManualMosaicRecord $record;
        final /* synthetic */ a this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(a aVar, ManualMosaicRecord manualMosaicRecord) {
            super(0);
            this.this$0 = aVar;
            this.$record = manualMosaicRecord;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.h.put(this.$record, Boolean.FALSE);
            a.a(this.this$0);
        }
    }

    /* compiled from: MosaicEffector.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[moveBrush] no previewingManualRecord";
        }
    }

    public a(CoroutineScope coroutineScope, k7d.f fVar) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(fVar, "effectEmitter");
        this.f14849a = coroutineScope;
        this.b = fVar;
    }

    public static final void a(a aVar) {
        aVar.getClass();
        kg8.c("MosaicEffector", 3, new s4d(aVar));
        ArrayList arrayList = aVar.e;
        List<? extends PointF> list = CollectionsKt.toList(arrayList);
        if (!list.isEmpty()) {
            arrayList.clear();
            aVar.f(list);
        } else if (Intrinsics.areEqual(aVar.g.get(aVar.f), Boolean.TRUE)) {
            aVar.e();
        }
    }

    public final void b(MosaicStatus.BrushStyle brushStyle, Set<MosaicStatus.b> set) {
        Intrinsics.checkNotNullParameter(brushStyle, "brushStyle");
        Intrinsics.checkNotNullParameter(set, "regionDataSet");
        kg8.c("MosaicEffector", 3, new b(brushStyle, set));
        float[] fArr = new float[set.size() * 8];
        int i = 0;
        for (Object obj : set) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MosaicStatus.b bVar = (MosaicStatus.b) obj;
            float[] fArr2 = bVar.b;
            if (fArr2.length < 8) {
                kg8.s("MosaicEffector", 3, null, new c(i, bVar), 4);
            } else {
                System.arraycopy(fArr2, 0, fArr, i * 8, 8);
            }
            i = i2;
        }
        d(new gg1(new eg1(this.c.compareAndSet(false, true), brushStyle, fArr)), OperatingType.RECORD_AND_EFFECT, p4d.INSTANCE);
    }

    public final void d(x4d x4d, OperatingType operatingType, Function1 function1) {
        kg8.c("MosaicEffector", 3, new q4d(x4d));
        this.b.b(x4d, operatingType, new r4d(this, function1));
    }

    public final void e() {
        ManualMosaicRecord manualMosaicRecord = this.f;
        if (manualMosaicRecord == null) {
            kg8.H("MosaicEffector", 3, f.INSTANCE);
            return;
        }
        kg8.c("MosaicEffector", 3, new d(this, manualMosaicRecord));
        Boolean bool = this.h.get(manualMosaicRecord);
        Boolean bool2 = Boolean.TRUE;
        boolean areEqual = Intrinsics.areEqual(bool, bool2);
        ArrayMap<ManualMosaicRecord, Boolean> arrayMap = this.g;
        if (areEqual) {
            arrayMap.put(manualMosaicRecord, bool2);
            return;
        }
        List list = CollectionsKt.toList(this.d);
        KProperty<?>[] kPropertyArr = ManualMosaicRecord.u;
        KProperty<?> kProperty = kPropertyArr[0];
        Boolean bool3 = Boolean.FALSE;
        manualMosaicRecord.k.setValue(manualMosaicRecord, kProperty, bool3);
        manualMosaicRecord.q(ManualMosaicRecord.TouchStage.Up);
        KProperty<?> kProperty2 = kPropertyArr[5];
        z4d z4d = manualMosaicRecord.p;
        MosaicStatus.BrushStyle brushStyle = (MosaicStatus.BrushStyle) z4d.getValue(manualMosaicRecord, kProperty2);
        Intrinsics.checkNotNullParameter(brushStyle, "<set-?>");
        z4d.setValue(manualMosaicRecord, kPropertyArr[5], brushStyle);
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        manualMosaicRecord.q.setValue(manualMosaicRecord, kPropertyArr[6], list);
        manualMosaicRecord.p(0);
        manualMosaicRecord.o(list.size());
        arrayMap.put(manualMosaicRecord, bool3);
        d(manualMosaicRecord, OperatingType.ONLY_EFFECT, new e(manualMosaicRecord, list, this));
    }

    public final void f(List<? extends PointF> list) {
        Intrinsics.checkNotNullParameter(list, "positions");
        ManualMosaicRecord manualMosaicRecord = this.f;
        if (manualMosaicRecord == null) {
            kg8.H("MosaicEffector", 3, h.INSTANCE);
            return;
        }
        ArrayMap<ManualMosaicRecord, Boolean> arrayMap = this.h;
        if (Intrinsics.areEqual(arrayMap.get(manualMosaicRecord), Boolean.TRUE)) {
            this.e.addAll(list);
            return;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            ArrayList arrayList = this.d;
            if (hasNext) {
                PointF pointF = (PointF) it.next();
                arrayList.add(Float.valueOf(pointF.x));
                arrayList.add(Float.valueOf(pointF.y));
            } else {
                List list2 = CollectionsKt.toList(arrayList);
                KProperty<?>[] kPropertyArr = ManualMosaicRecord.u;
                manualMosaicRecord.k.setValue(manualMosaicRecord, kPropertyArr[0], Boolean.FALSE);
                manualMosaicRecord.q(ManualMosaicRecord.TouchStage.Move);
                KProperty<?> kProperty = kPropertyArr[5];
                z4d z4d = manualMosaicRecord.p;
                MosaicStatus.BrushStyle brushStyle = (MosaicStatus.BrushStyle) z4d.getValue(manualMosaicRecord, kProperty);
                Intrinsics.checkNotNullParameter(brushStyle, "<set-?>");
                z4d.setValue(manualMosaicRecord, kPropertyArr[5], brushStyle);
                Intrinsics.checkNotNullParameter(list2, "<set-?>");
                manualMosaicRecord.q.setValue(manualMosaicRecord, kPropertyArr[6], list2);
                manualMosaicRecord.p(list.size() * 2);
                manualMosaicRecord.o(list2.size() - (list.size() * 2));
                arrayMap.put(manualMosaicRecord, Boolean.TRUE);
                this.b.a(manualMosaicRecord, OperatingType.ONLY_EFFECT, null, new g(this, manualMosaicRecord));
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f14849a.getCoroutineContext();
    }
}
