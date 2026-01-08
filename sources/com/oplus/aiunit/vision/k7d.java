package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.Size;
import androidx.collection.ArrayMap;
import com.oplus.aiunit.vision.w5d;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.basebiz.uiflowinterceptor.aiunit.AIUnitPlugin;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.a;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.ManualMosaicRecord;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a;
import com.oplus.gallery.photoeditor.editingvvm.operating.OperatingType;
import com.oplus.tbluniformeditor.plugins.mosaic.Consts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: MosaicVM.kt */
@SourceDebugExtension({"SMAP\nMosaicVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM\n+ 2 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM$Companion\n*L\n1#1,840:1\n833#2:841\n837#2:842\n837#2:843\n837#2:844\n837#2:845\n837#2:846\n837#2:847\n837#2:848\n*S KotlinDebug\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM\n*L\n94#1:841\n96#1:842\n97#1:843\n98#1:844\n99#1:845\n100#1:846\n101#1:847\n102#1:848\n*E\n"})
/* loaded from: classes10.dex */
public final class k7d extends s96 {
    public static final com.oplus.gallery.framework.abilities.editing.sink.c P = b77.a(wh1.d);
    public boolean F;
    public String G;
    public boolean H;
    public final l f = new l(this);
    public final m g = new m(this);
    public final n h = new n(this);
    public final o i = new o(this);
    public final p j = new p(this);
    public final q k = new q(this);
    public final r l = new r(this);
    public final s m = new s(this);
    public final e n = new e(this);
    public final d o = new d(this);
    public k8i<MosaicStatus.a> p = new d7d();
    public k8i<MosaicStatus.OperationMode> q = new e7d();
    public k8i<MosaicStatus.PrivacyMosaic> r = new f7d();
    public k8i<MosaicStatus.SensitiveDetection> s = new g7d();
    public k8i<MosaicStatus.AutoMosaicPaintedStatus> t = new h7d();
    public k8i<MosaicStatus.BrushStyle> u = new i7d();
    public k8i<MosaicStatus.BrushStyle> v = new j7d();
    public final com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a w = new com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a(this, new f(this));
    public final w5d x = new w5d(this.d, this, new j(), new k());
    public final a y = new a(MosaicStatus.OperationMode.Manual);
    public final a z = new a(MosaicStatus.OperationMode.Auto);
    public final LinkedHashSet A = new LinkedHashSet();
    public b B = b.e;
    public final AtomicReference<IAvSink> C = new AtomicReference<>();
    public final AtomicReference<PointF> D = new AtomicReference<>();
    public final PointF E = new PointF();
    public final c7d O = new c7d();

    /* compiled from: MosaicVM.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final MosaicStatus.OperationMode f6187a;
        public MosaicStatus.BrushStyle b;
        public float c = 0.5f;

        public a(MosaicStatus.OperationMode operationMode) {
            MosaicStatus.BrushStyle brushStyle = MosaicStatus.BrushStyle.Pixel;
            Intrinsics.checkNotNullParameter(operationMode, "operationMode");
            Intrinsics.checkNotNullParameter(brushStyle, "brushStyle");
            this.f6187a = operationMode;
            this.b = brushStyle;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f6187a == (aVar = (a) obj).f6187a && this.b == aVar.b && Float.compare(this.c, aVar.c) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return Float.hashCode(this.c) + ((hashCode + (this.f6187a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OperationModeStatus(operationMode=");
            sb.append(this.f6187a);
            sb.append(", brushStyle=");
            sb.append(this.b);
            sb.append(", strokeWidth=");
            return tue.b(sb, this.c, ')');
        }
    }

    /* compiled from: MosaicVM.kt */
    @SourceDebugExtension({"SMAP\nMosaicVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM$SelectingRegionStatus\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,840:1\n766#2:841\n857#2,2:842\n766#2:844\n857#2,2:845\n13424#3,3:847\n*S KotlinDebug\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM$SelectingRegionStatus\n*L\n781#1:841\n781#1:842,2\n785#1:844\n785#1:845,2\n798#1:847,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b {
        public static final b e = new b(0);

        /* renamed from: a  reason: collision with root package name */
        public final PointF f6188a;
        public final Set<MosaicStatus.b> b;
        public final Set<MosaicStatus.b> c;
        public final Set<MosaicStatus.b> d;

        public b() {
            this(0);
        }

        public final Set<MosaicStatus.b> a(PointF pointF) {
            Intrinsics.checkNotNullParameter(pointF, "position");
            ArrayList arrayList = new ArrayList();
            for (Object obj : this.c) {
                if (c((MosaicStatus.b) obj, pointF)) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt.toSet(arrayList);
        }

        public final Set<MosaicStatus.b> b(PointF pointF) {
            Intrinsics.checkNotNullParameter(pointF, "position");
            ArrayList arrayList = new ArrayList();
            for (Object obj : this.d) {
                if (c((MosaicStatus.b) obj, pointF)) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt.toSet(arrayList);
        }

        public final boolean c(MosaicStatus.b bVar, PointF pointF) {
            boolean z;
            int i;
            Size size = bVar.f14840a;
            PointF pointF2 = new PointF();
            pointF2.x = pointF.x * ((float) size.getWidth());
            pointF2.y = pointF.y * ((float) size.getHeight());
            PointF pointF3 = new PointF();
            PointF pointF4 = this.f6188a;
            float f = pointF4.x;
            Size size2 = bVar.f14840a;
            pointF3.x = f * ((float) size2.getWidth());
            pointF3.y = pointF4.y * ((float) size2.getHeight());
            float[] fArr = bVar.b;
            int length = fArr.length;
            float[] fArr2 = new float[length];
            int length2 = fArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length2) {
                float f2 = fArr[i2];
                int i4 = i3 + 1;
                if (i3 % 2 == 0) {
                    i = size2.getWidth();
                } else {
                    i = size2.getHeight();
                }
                fArr2[i3] = f2 * ((float) i);
                i2++;
                i3 = i4;
            }
            zxi zxi = rgc.f9469a;
            Intrinsics.checkNotNullParameter(fArr2, "polygon");
            Intrinsics.checkNotNullParameter(pointF3, "lineStart");
            Intrinsics.checkNotNullParameter(pointF2, "lineEnd");
            if (Intrinsics.areEqual(pointF3, pointF2)) {
                Path path = new Path();
                int i5 = length / 2;
                for (int i6 = 0; i6 < i5; i6++) {
                    if (i6 == 0) {
                        path.moveTo(fArr2[0], fArr2[1]);
                    } else {
                        int i7 = i6 * 2;
                        path.lineTo(fArr2[i7], fArr2[i7 + 1]);
                    }
                }
                path.close();
                RectF rectF = new RectF();
                path.computeBounds(rectF, true);
                Region region = new Region();
                region.setPath(path, new Region((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom));
                return region.contains((int) pointF3.x, (int) pointF3.y);
            }
            if (length == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z || length % 4 != 0) {
                kg8.H("Math2DUtil", 3, new qgc(fArr2));
                return false;
            }
            PointF pointF5 = new PointF();
            PointF pointF6 = new PointF();
            IntProgression step = RangesKt.step(RangesKt.until(0, length - 1), 4);
            int first = step.getFirst();
            int last = step.getLast();
            int step2 = step.getStep();
            if ((step2 <= 0 || first > last) && (step2 >= 0 || last > first)) {
                return false;
            }
            while (true) {
                pointF5.x = fArr2[first];
                pointF5.y = fArr2[first + 1];
                pointF6.x = fArr2[first + 2];
                pointF6.y = fArr2[first + 3];
                if (rgc.b(pointF3, pointF2, pointF5, pointF6)) {
                    return true;
                }
                if (first == last) {
                    return false;
                }
                first += step2;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f6188a, bVar.f6188a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            int hashCode2 = this.c.hashCode();
            return this.d.hashCode() + ((hashCode2 + ((hashCode + (this.f6188a.hashCode() * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "SelectingRegionStatus(currentPosition=" + this.f6188a + ", selectingRegions=" + this.b + ", oldSelectedRegions=" + this.c + ", oldUnselectedRegions=" + this.d + ')';
        }

        public b(PointF pointF, Set<MosaicStatus.b> set, Set<MosaicStatus.b> set2, Set<MosaicStatus.b> set3) {
            Intrinsics.checkNotNullParameter(pointF, "currentPosition");
            Intrinsics.checkNotNullParameter(set, "selectingRegions");
            Intrinsics.checkNotNullParameter(set2, "oldSelectedRegions");
            Intrinsics.checkNotNullParameter(set3, "oldUnselectedRegions");
            this.f6188a = pointF;
            this.b = set;
            this.c = set2;
            this.d = set3;
        }

        public /* synthetic */ b(int i) {
            this(new PointF(), new LinkedHashSet(), SetsKt.emptySet(), SetsKt.emptySet());
        }
    }

    /* compiled from: MosaicVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6189a;

        static {
            int[] iArr = new int[MosaicStatus.OperationMode.values().length];
            try {
                iArr[MosaicStatus.OperationMode.Manual.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MosaicStatus.OperationMode.Auto.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6189a = iArr;
        }
    }

    /* compiled from: MosaicVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<ie7, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k7d f6190a;

        public d(k7d k7d) {
            this.f6190a = k7d;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(ie7 ie7) {
            xpa xpa;
            MosaicStatus.BrushStyle brushStyle;
            ie7 ie72 = ie7;
            Intrinsics.checkNotNullParameter(ie72, BusinessConstants.PARAM_ARG);
            k7d k7d = this.f6190a;
            if (k7d.H) {
                c7d c7d = k7d.O;
                if (c7d.f2668a > 0 || c7d.b > 0 || c7d.c) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(k7d, Dispatchers.getIO(), null, new b8d(k7d, null), 2, null);
                }
            }
            if (!(!k7d.p().isAutoMode() || (xpa = k7d.c) == null || (brushStyle = (MosaicStatus.BrushStyle) han.b(xpa, "MosaicVM/AutoBrushStyleStatus")) == null)) {
                String pattern = brushStyle.getPattern();
                Intrinsics.checkNotNullParameter(pattern, "autoMosaicPattern");
                b7d.c("2006024002", new x6d(pattern));
            }
            ie72.a(true, true);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MosaicVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<cee, Unit> {
        final /* synthetic */ k7d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(k7d k7d) {
            super(1);
            this.this$0 = k7d;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(cee cee) {
            invoke(cee);
            return Unit.INSTANCE;
        }

        public final void invoke(cee cee) {
            MosaicStatus.BrushStyle brushStyle;
            MosaicStatus.PrivacyMosaic privacyMosaic;
            MosaicStatus.OperationMode operationMode;
            Intrinsics.checkNotNullParameter(cee, "it");
            k7d k7d = this.this$0;
            yde yde = cee.f2759a;
            if (k7d.F) {
                k7d.H = !(yde instanceof hnd);
                Integer num = null;
                if (yde instanceof gg1) {
                    operationMode = MosaicStatus.OperationMode.Auto;
                    gg1 gg1 = (gg1) yde;
                    Intrinsics.checkNotNullParameter(gg1, "<this>");
                    Object obj = gg1.d().get(Consts.KEY_AUTO_MOSAIC_RECTS);
                    float[] fArr = obj instanceof float[] ? (float[]) obj : null;
                    boolean z = false;
                    if (fArr != null) {
                        if (!(fArr.length == 0)) {
                            z = true;
                        }
                    }
                    if (z) {
                        privacyMosaic = k7d.q().isSensitive() ? MosaicStatus.PrivacyMosaic.InUsing : MosaicStatus.PrivacyMosaic.NotSupport;
                    } else {
                        privacyMosaic = k7d.q().isSensitive() ? MosaicStatus.PrivacyMosaic.Unused : MosaicStatus.PrivacyMosaic.NotSupport;
                    }
                    Intrinsics.checkNotNullParameter(gg1, "<this>");
                    Object obj2 = gg1.d().get(Consts.KEY_AUTO_MOSAIC_TYPE);
                    if (obj2 instanceof Integer) {
                        num = (Integer) obj2;
                    }
                    if (num != null && num.intValue() == 0) {
                        brushStyle = MosaicStatus.BrushStyle.Pixel;
                    } else if (num != null && num.intValue() == 1) {
                        brushStyle = MosaicStatus.BrushStyle.Dot;
                    } else if (num != null && num.intValue() == 2) {
                        brushStyle = MosaicStatus.BrushStyle.Blur;
                    } else {
                        brushStyle = MosaicStatus.BrushStyle.Pixel;
                    }
                } else if (yde instanceof ManualMosaicRecord) {
                    operationMode = MosaicStatus.OperationMode.Manual;
                    privacyMosaic = k7d.q().isSensitive() ? MosaicStatus.PrivacyMosaic.Unused : MosaicStatus.PrivacyMosaic.NotSupport;
                    ManualMosaicRecord manualMosaicRecord = (ManualMosaicRecord) yde;
                    Intrinsics.checkNotNullParameter(manualMosaicRecord, "<this>");
                    Object obj3 = manualMosaicRecord.d().get(Consts.KEY_PAINT_TYPE);
                    if (obj3 instanceof Integer) {
                        num = (Integer) obj3;
                    }
                    if (num != null && num.intValue() == 0) {
                        brushStyle = MosaicStatus.BrushStyle.Pixel;
                    } else if (num != null && num.intValue() == 1) {
                        brushStyle = MosaicStatus.BrushStyle.Dot;
                    } else if (num != null && num.intValue() == 2) {
                        brushStyle = MosaicStatus.BrushStyle.Burnished;
                    } else if (num != null && num.intValue() == 3) {
                        brushStyle = MosaicStatus.BrushStyle.Blur;
                    } else {
                        brushStyle = MosaicStatus.BrushStyle.Pixel;
                    }
                } else {
                    operationMode = MosaicStatus.OperationMode.Manual;
                    privacyMosaic = k7d.q().isSensitive() ? MosaicStatus.PrivacyMosaic.Unused : MosaicStatus.PrivacyMosaic.NotSupport;
                    brushStyle = MosaicStatus.BrushStyle.Pixel;
                }
                a aVar = k7d.y;
                aVar.getClass();
                Intrinsics.checkNotNullParameter(brushStyle, "<set-?>");
                aVar.b = brushStyle;
                k7d.u(privacyMosaic);
                k7d.u(operationMode);
                k7d.u(brushStyle);
            }
        }
    }

    /* compiled from: MosaicVM.kt */
    /* loaded from: classes10.dex */
    public static final class f implements a.AbstractC0932a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k7d f6191a;

        public f(k7d k7d) {
            this.f6191a = k7d;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a.AbstractC0932a
        public final void a(ManualMosaicRecord manualMosaicRecord, OperatingType operatingType, Function1 function1, a.g gVar) {
            Intrinsics.checkNotNullParameter(manualMosaicRecord, "record");
            Intrinsics.checkNotNullParameter(operatingType, "operatingType");
            Intrinsics.checkNotNullParameter(gVar, "block");
            this.f6191a.d(manualMosaicRecord, operatingType, function1, gVar);
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a.AbstractC0932a
        public final void b(x4d x4d, OperatingType operatingType, r4d r4d) {
            Intrinsics.checkNotNullParameter(x4d, "record");
            Intrinsics.checkNotNullParameter(operatingType, "operatingType");
            this.f6191a.f(x4d, operatingType, true, r4d);
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a.AbstractC0932a
        public final void c(ManualMosaicRecord manualMosaicRecord) {
            Intrinsics.checkNotNullParameter(manualMosaicRecord, "record");
            k7d k7d = this.f6191a;
            k7d.getClass();
            Intrinsics.checkNotNullParameter(manualMosaicRecord, "record");
            xpa xpa = k7d.c;
            if (xpa != null) {
                han.e(xpa, "OperatingVM/CancelEffectAndRecord", manualMosaicRecord, Boolean.FALSE);
            }
        }
    }

    /* compiled from: MosaicVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicVM$notifyMosaicStatus$1", f = "MosaicVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ k7d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(k7d k7d, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = k7d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                k7d k7d = this.this$0;
                com.oplus.gallery.framework.abilities.editing.sink.c cVar = k7d.P;
                k7d.o();
                b7d.c("2006024001", new z6d(true, 1, k7d.G));
                k7d k7d2 = this.this$0;
                b7d.c("2006024003", new a7d(k7d2.G, k7d2.x.g.f4850a));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MosaicVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.mosaic.MosaicVM$notifyMosaicStatus$2", f = "MosaicVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class h extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MosaicStatus $status;
        int label;
        final /* synthetic */ k7d this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(k7d k7d, MosaicStatus mosaicStatus, Continuation<? super h> continuation) {
            super(2, continuation);
            this.this$0 = k7d;
            this.$status = mosaicStatus;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.this$0, this.$status, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                k7d k7d = this.this$0;
                MosaicStatus mosaicStatus = this.$status;
                com.oplus.gallery.framework.abilities.editing.sink.c cVar = k7d.P;
                k7d.v(mosaicStatus);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((h) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: MosaicVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ MosaicStatus $status;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(MosaicStatus mosaicStatus) {
            super(0);
            this.$status = mosaicStatus;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyMosaicStatus] " + this.$status.getStatusName() + '=' + this.$status;
        }
    }

    /* compiled from: MosaicVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class j implements w5d.a, FunctionAdapter {
        public j() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r11v1, resolved type: java.util.concurrent.atomic.AtomicReference<com.oplus.gallery.framework.abilities.editing.sink.IAvSink> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [T, com.oplus.gallery.framework.abilities.editing.sink.c] */
        /* JADX WARN: Type inference failed for: r8v0, types: [T, java.lang.Object, com.oplus.gallery.framework.abilities.editing.sink.a] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // com.oplus.aiunit.vision.w5d.a
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void a(com.oplus.aiunit.vision.d6d r11) {
            /*
                r10 = this;
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                com.oplus.aiunit.vision.k7d r10 = com.oplus.aiunit.vision.k7d.this
                r10.getClass()
                com.oplus.aiunit.vision.l7d r0 = com.oplus.aiunit.vision.l7d.INSTANCE
                java.lang.String r1 = "MosaicVM"
                r2 = 3
                com.oplus.aiunit.vision.kg8.c(r1, r2, r0)
                int r0 = com.oplus.aiunit.vision.wp4.b.d
                kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
                r7.<init>()
                com.oplus.gallery.framework.abilities.editing.sink.c r1 = com.oplus.aiunit.vision.k7d.P
                r7.element = r1
                com.oplus.gallery.framework.abilities.editing.sink.a r8 = new com.oplus.gallery.framework.abilities.editing.sink.a
                com.oplus.aiunit.vision.m7d r9 = new com.oplus.aiunit.vision.m7d
                r1 = r9
                r2 = r10
                r3 = r7
                r4 = r11
                r5 = r0
                r6 = r0
                r1.<init>(r2, r3, r4, r5, r6)
                r8.<init>(r0, r0, r9)
                r7.element = r8
                java.util.concurrent.atomic.AtomicReference<com.oplus.gallery.framework.abilities.editing.sink.IAvSink> r11 = r10.C
                java.lang.Object r11 = r11.getAndSet(r8)
                com.oplus.gallery.framework.abilities.editing.sink.IAvSink r11 = (com.oplus.gallery.framework.abilities.editing.sink.IAvSink) r11
                com.oplus.gallery.photoeditor.editingvvm.EditingVM r10 = r10.f9810a
                if (r11 == 0) goto L_0x0042
                com.oplus.aiunit.vision.a0k r0 = r10.b
                com.oplus.gallery.framework.abilities.editing.sink.IAvSink$AvSinkType r1 = com.oplus.gallery.framework.abilities.editing.sink.IAvSink.AvSinkType.BITMAP
                r0.K(r1, r11)
            L_0x0042:
                T r11 = r7.element
                com.oplus.gallery.framework.abilities.editing.sink.IAvSink r11 = (com.oplus.gallery.framework.abilities.editing.sink.IAvSink) r11
                com.oplus.aiunit.vision.a0k r10 = r10.b
                com.oplus.gallery.framework.abilities.editing.sink.IAvSink$AvSinkType r0 = com.oplus.gallery.framework.abilities.editing.sink.IAvSink.AvSinkType.BITMAP
                r10.c(r0, r11)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k7d.j.a(com.oplus.aiunit.vision.d6d):void");
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof w5d.a) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(1, k7d.this, k7d.class, "asyncFetchPreviewContent", "asyncFetchPreviewContent(Lkotlin/jvm/functions/Function1;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* compiled from: MosaicVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class k implements w5d.c, FunctionAdapter {
        public k() {
        }

        @Override // com.oplus.aiunit.vision.w5d.c
        public final void a(NotificationAction notificationAction) {
            Intrinsics.checkNotNullParameter(notificationAction, "p0");
            xpa xpa = k7d.this.c;
            if (xpa != null) {
                han.e(xpa, "NotificationVM/NotificationAction", notificationAction);
            }
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof w5d.c) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(1, k7d.this, k7d.class, "publishNotification", "publishNotification(Lcom/oplus/gallery/foundation/ui/notification/NotificationAction;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* compiled from: MosaicVM.kt */
    @SourceDebugExtension({"SMAP\nMosaicVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM$Companion$replierOf$1\n+ 2 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM\n*L\n1#1,840:1\n94#2:841\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class l<R> implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k7d f6194a;

        public l(k7d k7d) {
            this.f6194a = k7d;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final R a(Object[] objArr) {
            Boolean bool;
            R r;
            Intrinsics.checkNotNullParameter(objArr, "it");
            k7d k7d = this.f6194a;
            k7d.getClass();
            if (objArr.length < 2) {
                kg8.s("MosaicVM", 3, null, p7d.INSTANCE, 4);
                return null;
            }
            Object obj = objArr[0];
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            } else {
                bool = null;
            }
            if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                Object obj2 = objArr[1];
                if (obj2 instanceof Rect) {
                    r = (R) ((Rect) obj2);
                } else {
                    r = null;
                }
                if (r == null) {
                    kg8.s("MosaicVM", 3, null, new r7d(objArr), 4);
                    return null;
                }
                if (booleanValue) {
                    ((Rect) r).bottom -= k7d.d.getResources().getDimensionPixelSize(R$dimen.picture3d_mosaic_preview_margin_bottom_landscape);
                }
                return r;
            }
            kg8.s("MosaicVM", 3, null, new q7d(objArr), 4);
            return null;
        }
    }

    /* compiled from: MosaicVM.kt */
    @SourceDebugExtension({"SMAP\nMosaicVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM$Companion$unitReplierOf$1\n+ 2 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM\n*L\n1#1,840:1\n96#2:841\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class m<R> implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k7d f6195a;

        public m(k7d k7d) {
            this.f6195a = k7d;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "it");
            Object cast = a.c.class.cast(objArr[0]);
            if (cast == null) {
                return null;
            }
            k7d k7d = this.f6195a;
            k7d.getClass();
            if (((a.c) cast).f14846a.isManualMode()) {
                k7d.t(k7d.y);
            } else if (k7d.q().getNeedDownload()) {
                w5d w5d = k7d.x;
                if (!w5d.f.getNeedDownload()) {
                    kg8.c("MosaicSensitiveDetector", 3, new x5d(w5d));
                } else {
                    w5d.d();
                    new ig1().a(w5d.f11565a, new y5d(w5d), new z5d(w5d.d));
                }
            } else if (!k7d.q().isDownloading() && !k7d.q().isInstalling()) {
                k7d.t(k7d.z);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MosaicVM.kt */
    @SourceDebugExtension({"SMAP\nMosaicVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM$Companion$unitReplierOf$1\n+ 2 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM\n*L\n1#1,840:1\n97#2:841\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class n<R> implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k7d f6196a;

        public n(k7d k7d) {
            this.f6196a = k7d;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "it");
            Object cast = a.C0929a.class.cast(objArr[0]);
            if (cast == null) {
                return null;
            }
            k7d k7d = this.f6196a;
            k7d.getClass();
            a aVar = k7d.y;
            aVar.getClass();
            MosaicStatus.BrushStyle brushStyle = ((a.C0929a) cast).f14841a;
            Intrinsics.checkNotNullParameter(brushStyle, "<set-?>");
            aVar.b = brushStyle;
            if (k7d.p().isManualMode()) {
                k7d.u(aVar.b);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MosaicVM.kt */
    @SourceDebugExtension({"SMAP\nMosaicVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM$Companion$unitReplierOf$1\n+ 2 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM\n*L\n1#1,840:1\n98#2:841\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class o<R> implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k7d f6197a;

        public o(k7d k7d) {
            this.f6197a = k7d;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "it");
            Object cast = a.e.class.cast(objArr[0]);
            if (cast == null) {
                return null;
            }
            k7d k7d = this.f6197a;
            k7d.getClass();
            k7d.y.c = ((a.e) cast).f14848a;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MosaicVM.kt */
    @SourceDebugExtension({"SMAP\nMosaicVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM$Companion$unitReplierOf$1\n+ 2 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM\n*L\n1#1,840:1\n99#2:841\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class p<R> implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k7d f6198a;

        public p(k7d k7d) {
            this.f6198a = k7d;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "it");
            boolean z = false;
            Object cast = a.b.class.cast(objArr[0]);
            if (cast == null) {
                return null;
            }
            a.b bVar = (a.b) cast;
            k7d k7d = this.f6198a;
            k7d.O.c = true;
            boolean z2 = bVar instanceof a.b.C0930a;
            AtomicReference<PointF> atomicReference = k7d.D;
            PointF pointF = k7d.E;
            if (z2) {
                atomicReference.set(new PointF(bVar.getPosition()));
                pointF.x = Float.MIN_VALUE;
                pointF.y = Float.MIN_VALUE;
            } else {
                boolean z3 = bVar instanceof a.b.d;
                com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.a aVar = k7d.w;
                if (z3) {
                    PointF andSet = atomicReference.getAndSet(null);
                    if (andSet != null) {
                        pointF.x = bVar.a().x;
                        pointF.y = bVar.a().y;
                        List<PointF> listOf = CollectionsKt.listOf((Object[]) new PointF[]{andSet, bVar.getPosition()});
                        aVar.getClass();
                        a aVar2 = k7d.y;
                        Intrinsics.checkNotNullParameter(aVar2, "operationModeStatus");
                        Intrinsics.checkNotNullParameter(listOf, "positions");
                        kg8.c("MosaicEffector", 3, new u4d(aVar2));
                        ManualMosaicRecord manualMosaicRecord = aVar.f;
                        ArrayMap<ManualMosaicRecord, Boolean> arrayMap = aVar.g;
                        ArrayMap<ManualMosaicRecord, Boolean> arrayMap2 = aVar.h;
                        if (manualMosaicRecord != null && Intrinsics.areEqual(arrayMap2.get(manualMosaicRecord), Boolean.TRUE)) {
                            ManualMosaicRecord manualMosaicRecord2 = aVar.f;
                            Boolean bool = Boolean.FALSE;
                            arrayMap2.put(manualMosaicRecord2, bool);
                            arrayMap.put(aVar.f, bool);
                            ManualMosaicRecord manualMosaicRecord3 = aVar.f;
                            Intrinsics.checkNotNull(manualMosaicRecord3);
                            kg8.c("MosaicEffector", 3, new o4d(manualMosaicRecord3));
                            aVar.b.c(manualMosaicRecord3);
                        }
                        aVar.e.clear();
                        ArrayList arrayList = aVar.d;
                        arrayList.clear();
                        for (PointF pointF2 : listOf) {
                            arrayList.add(Float.valueOf(pointF2.x));
                            arrayList.add(Float.valueOf(pointF2.y));
                        }
                        List list = CollectionsKt.toList(arrayList);
                        ManualMosaicRecord manualMosaicRecord4 = new ManualMosaicRecord();
                        boolean compareAndSet = aVar.c.compareAndSet(false, true);
                        KProperty<?>[] kPropertyArr = ManualMosaicRecord.u;
                        manualMosaicRecord4.k.setValue(manualMosaicRecord4, kPropertyArr[0], Boolean.valueOf(compareAndSet));
                        manualMosaicRecord4.q(ManualMosaicRecord.TouchStage.Down);
                        manualMosaicRecord4.l.setValue(manualMosaicRecord4, kPropertyArr[1], Float.valueOf(0.025f));
                        manualMosaicRecord4.m.setValue(manualMosaicRecord4, kPropertyArr[2], Float.valueOf(0.03f));
                        manualMosaicRecord4.n.setValue(manualMosaicRecord4, kPropertyArr[3], Float.valueOf(1.0f));
                        manualMosaicRecord4.o.setValue(manualMosaicRecord4, kPropertyArr[4], Float.valueOf(aVar2.c));
                        MosaicStatus.BrushStyle brushStyle = aVar2.b;
                        Intrinsics.checkNotNullParameter(brushStyle, "<set-?>");
                        manualMosaicRecord4.p.setValue(manualMosaicRecord4, kPropertyArr[5], brushStyle);
                        Intrinsics.checkNotNullParameter(list, "<set-?>");
                        manualMosaicRecord4.q.setValue(manualMosaicRecord4, kPropertyArr[6], list);
                        manualMosaicRecord4.p(list.size());
                        manualMosaicRecord4.o(0);
                        arrayMap2.put(manualMosaicRecord4, Boolean.TRUE);
                        arrayMap.put(manualMosaicRecord4, Boolean.FALSE);
                        aVar.f = manualMosaicRecord4;
                        aVar.d(manualMosaicRecord4, OperatingType.RECORD_AND_EFFECT, new v4d(aVar, manualMosaicRecord4));
                    } else {
                        PointF a2 = bVar.a();
                        if (rgc.a(pointF.x, pointF.y, a2.x, a2.y) < 40.0f) {
                            z = true;
                        }
                        if (!z) {
                            pointF.x = bVar.a().x;
                            pointF.y = bVar.a().y;
                            aVar.f(CollectionsKt.listOf(bVar.getPosition()));
                        }
                    }
                } else if (bVar instanceof a.b.C0931b) {
                    PointF andSet2 = atomicReference.getAndSet(null);
                    kg8.c("MosaicVM", 3, new o7d(andSet2));
                    if (andSet2 == null) {
                        aVar.e();
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MosaicVM.kt */
    @SourceDebugExtension({"SMAP\nMosaicVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM$Companion$unitReplierOf$1\n+ 2 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM\n*L\n1#1,840:1\n100#2:841\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class q<R> implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k7d f6199a;

        public q(k7d k7d) {
            this.f6199a = k7d;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            MosaicStatus.PrivacyMosaic privacyMosaic;
            Intrinsics.checkNotNullParameter(objArr, "it");
            Object cast = a.C0929a.class.cast(objArr[0]);
            if (cast == null) {
                return null;
            }
            k7d k7d = this.f6199a;
            k7d.getClass();
            a aVar = k7d.z;
            aVar.getClass();
            MosaicStatus.BrushStyle brushStyle = ((a.C0929a) cast).f14841a;
            Intrinsics.checkNotNullParameter(brushStyle, "<set-?>");
            aVar.b = brushStyle;
            xpa xpa = k7d.c;
            if (xpa == null || (privacyMosaic = (MosaicStatus.PrivacyMosaic) han.b(xpa, "MosaicVM/PrivacyMosaicStatus")) == null) {
                privacyMosaic = MosaicStatus.PrivacyMosaic.NotSupport;
            }
            if (privacyMosaic.isUsing()) {
                k7d.w.b(aVar.b, k7d.A);
            }
            if (k7d.p().isAutoMode()) {
                k7d.u(aVar.b);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MosaicVM.kt */
    @SourceDebugExtension({"SMAP\nMosaicVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM$Companion$unitReplierOf$1\n+ 2 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM\n*L\n1#1,840:1\n101#2:841\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class r<R> implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k7d f6200a;

        public r(k7d k7d) {
            this.f6200a = k7d;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            MosaicStatus.PrivacyMosaic privacyMosaic;
            Set set;
            Intrinsics.checkNotNullParameter(objArr, "it");
            boolean z = false;
            Object cast = a.d.class.cast(objArr[0]);
            if (cast == null) {
                return null;
            }
            a.d dVar = (a.d) cast;
            k7d k7d = this.f6200a;
            k7d.getClass();
            Job unused = BuildersKt__Builders_commonKt.launch$default(k7d, Dispatchers.getIO(), null, new n7d(k7d, dVar, null), 2, null);
            xpa xpa = k7d.c;
            if (xpa == null || (privacyMosaic = (MosaicStatus.PrivacyMosaic) han.b(xpa, "MosaicVM/PrivacyMosaicStatus")) == null) {
                privacyMosaic = MosaicStatus.PrivacyMosaic.NotSupport;
            }
            if (privacyMosaic.isSupported()) {
                MosaicStatus.SensitiveDetection.i r = k7d.r();
                if (r.b.isEmpty() && r.c.isEmpty()) {
                    z = true;
                }
                if (z) {
                    k7d.u(MosaicStatus.PrivacyMosaic.NotSupport);
                } else {
                    LinkedHashSet linkedHashSet = k7d.A;
                    if (dVar.f14847a) {
                        set = SetsKt.plus((Set) linkedHashSet, (Iterable) k7d.r().b);
                    } else {
                        set = SetsKt.minus((Set) linkedHashSet, (Iterable) k7d.r().b);
                    }
                    k7d.w(k7d, MosaicStatus.AutoMosaicPaintedStatus.Trigger.PrivacyMosaic, set);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: MosaicVM.kt */
    @SourceDebugExtension({"SMAP\nMosaicVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM$Companion$unitReplierOf$1\n+ 2 MosaicVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/mosaic/MosaicVM\n*L\n1#1,840:1\n102#2:841\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class s<R> implements kui {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ k7d f6201a;

        public s(k7d k7d) {
            this.f6201a = k7d;
        }

        @Override // com.oplus.aiunit.vision.kui
        public final Object a(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "it");
            boolean z = false;
            Object cast = a.b.class.cast(objArr[0]);
            if (cast == null) {
                return null;
            }
            a.b bVar = (a.b) cast;
            k7d k7d = this.f6201a;
            k7d.getClass();
            if (bVar instanceof a.b.C0930a) {
                LinkedHashSet linkedHashSet = k7d.A;
                Set set = CollectionsKt.toSet(linkedHashSet);
                b bVar2 = new b(bVar.getPosition(), CollectionsKt.toMutableSet(linkedHashSet), set, SetsKt.minus((Set) k7d.r().d.getValue(), (Iterable) set));
                k7d.B = bVar2;
                CollectionsKt__MutableCollectionsKt.removeAll((Collection) bVar2.b, (Iterable) bVar2.a(bVar.getPosition()));
                b bVar3 = k7d.B;
                CollectionsKt__MutableCollectionsKt.addAll(bVar3.b, bVar3.b(bVar.getPosition()));
            } else if (bVar instanceof a.b.d) {
                b bVar4 = k7d.B;
                bVar4.getClass();
                if (bVar4 != b.e) {
                    z = true;
                }
                if (z) {
                    b bVar5 = k7d.B;
                    CollectionsKt__MutableCollectionsKt.removeAll((Collection) bVar5.b, (Iterable) bVar5.a(bVar.getPosition()));
                    b bVar6 = k7d.B;
                    CollectionsKt__MutableCollectionsKt.addAll(bVar6.b, bVar6.b(bVar.getPosition()));
                    b bVar7 = k7d.B;
                    PointF position = bVar.getPosition();
                    bVar7.getClass();
                    Intrinsics.checkNotNullParameter(position, "newPosition");
                    float f = position.x;
                    PointF pointF = bVar7.f6188a;
                    pointF.x = f;
                    pointF.y = position.y;
                }
            } else if (bVar instanceof a.b.c) {
                k7d.B = b.e;
            } else if (bVar instanceof a.b.C0931b) {
                b bVar8 = k7d.B;
                bVar8.getClass();
                b bVar9 = b.e;
                if (bVar8 != bVar9) {
                    z = true;
                }
                if (z) {
                    b bVar10 = k7d.B;
                    Set<MosaicStatus.b> set2 = bVar10.c;
                    Set<MosaicStatus.b> set3 = bVar10.b;
                    if (set3.size() != set2.size() || !set3.containsAll(set2)) {
                        int size = set3.size() - set2.size();
                        c7d c7d = k7d.O;
                        if (size > 0) {
                            c7d.f2668a++;
                        } else {
                            c7d.b++;
                        }
                        k7d.B = bVar9;
                        k7d.w(k7d, MosaicStatus.AutoMosaicPaintedStatus.Trigger.TouchRegion, set3);
                    } else {
                        k7d.B = bVar9;
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k7d(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
    }

    public static void w(k7d k7d, MosaicStatus.AutoMosaicPaintedStatus.Trigger trigger, Set set) {
        MosaicStatus.PrivacyMosaic privacyMosaic;
        LinkedHashSet linkedHashSet = k7d.A;
        linkedHashSet.clear();
        linkedHashSet.addAll(set);
        Set<MosaicStatus.b> set2 = CollectionsKt.toSet(linkedHashSet);
        a aVar = k7d.z;
        k7d.w.b(aVar.b, set2);
        if (k7d.r().b.isEmpty()) {
            privacyMosaic = MosaicStatus.PrivacyMosaic.NotSupport;
        } else if (set2.containsAll(k7d.r().b)) {
            privacyMosaic = MosaicStatus.PrivacyMosaic.InUsing;
        } else {
            privacyMosaic = MosaicStatus.PrivacyMosaic.Unused;
        }
        MosaicStatus.AutoMosaicPaintedStatus autoMosaicPaintedStatus = new MosaicStatus.AutoMosaicPaintedStatus(trigger, aVar.b, set2);
        k7d.u(privacyMosaic);
        k7d.u(autoMosaicPaintedStatus);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0038, code lost:
        if ((!r4.isEmpty()) == true) goto L_0x003c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o() {
        /*
            r10 = this;
            java.lang.String r0 = r10.G
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L_0x0009
            return
        L_0x0009:
            com.oplus.aiunit.vision.xpa r0 = r10.c
            if (r0 == 0) goto L_0x0016
            java.lang.String r1 = "InputArgumentsVM/DataSource"
            java.lang.Object r0 = com.oplus.aiunit.vision.han.b(r0, r1)
            com.oplus.aiunit.vision.b65 r0 = (com.oplus.aiunit.vision.b65) r0
            goto L_0x0017
        L_0x0016:
            r0 = 0
        L_0x0017:
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x001f
            java.lang.String r0 = r0.b
            if (r0 != 0) goto L_0x0020
        L_0x001f:
            r0 = r1
        L_0x0020:
            java.lang.String r2 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r2)
            android.app.Application r2 = r10.d
            java.lang.String r3 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            java.util.ArrayList r4 = com.oplus.aiunit.vision.cjj.e(r0)
            if (r4 == 0) goto L_0x003b
            boolean r0 = r4.isEmpty()
            r3 = 1
            r0 = r0 ^ r3
            if (r0 != r3) goto L_0x003b
            goto L_0x003c
        L_0x003b:
            r3 = 0
        L_0x003c:
            if (r3 == 0) goto L_0x0052
            int r0 = com.oplus.gallery.basebiz.R$string.base_join_symbol
            java.lang.String r5 = r2.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 62
            java.lang.String r1 = kotlin.collections.CollectionsKt.l(r4, r5, r6, r7, r8, r9)
        L_0x0052:
            r10.G = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k7d.o():void");
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("MosaicVM/OperationModeEvent", this.g);
            xpa.o("MosaicVM/ManualBrushStyleEvent", this.h);
            xpa.o("MosaicVM/ManualStrokeWidthEvent", this.i);
            xpa.o("MosaicVM/ManualDrawPositionEvent", this.j);
            xpa.o("MosaicVM/AutoBrushStyleEvent", this.k);
            xpa.o("MosaicVM/PrivacyMosaicEvent", this.l);
            xpa.o("MosaicVM/AutoDrawPositionEvent", this.m);
            han.l(xpa, "OperatingVM/Record", this.n);
        } else {
            kg8.H("MosaicVM", 3, a8d.INSTANCE);
        }
        if (xpa != null) {
            new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.s7d
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((k7d) this.receiver).p;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((k7d) this.receiver).p = (k8i) obj;
                }
            }.set(xpa.j(null, "MosaicVM/BrushStylesStatus"));
            new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.t7d
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((k7d) this.receiver).q;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((k7d) this.receiver).q = (k8i) obj;
                }
            }.set(xpa.j(null, "MosaicVM/OperationModeStatus"));
            new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.u7d
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((k7d) this.receiver).r;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((k7d) this.receiver).r = (k8i) obj;
                }
            }.set(xpa.j(null, "MosaicVM/PrivacyMosaicStatus"));
            new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.v7d
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((k7d) this.receiver).s;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((k7d) this.receiver).s = (k8i) obj;
                }
            }.set(xpa.j(null, "MosaicVM/SensitiveDetectionStatus"));
            new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.w7d
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((k7d) this.receiver).t;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((k7d) this.receiver).t = (k8i) obj;
                }
            }.set(xpa.j(null, "MosaicVM/AutoMosaicPaintedStatus"));
            new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.x7d
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((k7d) this.receiver).u;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((k7d) this.receiver).u = (k8i) obj;
                }
            }.set(xpa.j(null, "MosaicVM/ManualBrushStyleStatus"));
            new MutablePropertyReference0Impl(this) { // from class: com.oplus.aiunit.vision.y7d
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((k7d) this.receiver).v;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((k7d) this.receiver).v = (k8i) obj;
                }
            }.set(xpa.j(null, "MosaicVM/AutoBrushStyleStatus"));
        } else {
            kg8.H("MosaicVM", 3, z7d.INSTANCE);
        }
        MosaicStatus.OperationMode operationMode = MosaicStatus.OperationMode.Manual;
        int i2 = R$array.picture3d_editor_array_manual_mosaic_style_id_array;
        int i3 = R$array.picture3d_editor_array_manual_mosaic_style_icon_array;
        int i4 = R$array.picture3d_editor_array_mosaic_style_text_id_array;
        Application application = this.d;
        u(new MosaicStatus.a(MapsKt.mapOf(TuplesKt.to(operationMode, kw6.o(application, i2, i3, i4)), TuplesKt.to(MosaicStatus.OperationMode.Auto, kw6.o(application, R$array.picture3d_editor_array_auto_mosaic_style_id_array, R$array.picture3d_editor_array_auto_mosaic_style_icon_array, i4)))));
        q2i q2i = new q2i(this, 1);
        w5d w5d = this.x;
        w5d.getClass();
        Unit unit = Unit.INSTANCE;
        q2i.a(w5d.f);
        w5d.e = q2i;
        w5d.a(true);
        t(this.y);
        this.F = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus$SensitiveDetection$i] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r1v16 */
    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        MosaicStatus.SensitiveDetection.i iVar;
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Bitmap bitmap;
        super.onDestroy();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("MosaicVM/OperationModeEvent", this.g);
            xpa.b("MosaicVM/ManualBrushStyleEvent", this.h);
            xpa.b("MosaicVM/ManualStrokeWidthEvent", this.i);
            xpa.b("MosaicVM/ManualDrawPositionEvent", this.j);
            xpa.b("MosaicVM/AutoBrushStyleEvent", this.k);
            xpa.b("MosaicVM/PrivacyMosaicEvent", this.l);
            xpa.b("MosaicVM/AutoDrawPositionEvent", this.m);
            xpa.h("OperatingVM/Record", this.n);
        } else {
            kg8.H("MosaicVM", 3, d8d.INSTANCE);
        }
        if (xpa != null) {
            xpa.l("MosaicVM/BrushStylesStatus", this.p);
            xpa.l("MosaicVM/OperationModeStatus", this.q);
            xpa.l("MosaicVM/PrivacyMosaicStatus", this.r);
            xpa.l("MosaicVM/SensitiveDetectionStatus", this.s);
            xpa.l("MosaicVM/AutoMosaicPaintedStatus", this.t);
            xpa.l("MosaicVM/ManualBrushStyleStatus", this.u);
            xpa.l("MosaicVM/AutoBrushStyleStatus", this.v);
        } else {
            kg8.H("MosaicVM", 3, c8d.INSTANCE);
        }
        w5d w5d = this.x;
        Throwable th = null;
        if (w5d.h.compareAndSet(false, true)) {
            kg8.c("MosaicSensitiveDetector", 3, e6d.INSTANCE);
            MosaicStatus.SensitiveDetection sensitiveDetection = w5d.f;
            if (sensitiveDetection instanceof MosaicStatus.SensitiveDetection.i) {
                iVar = (MosaicStatus.SensitiveDetection.i) sensitiveDetection;
            } else {
                iVar = th;
            }
            if (!(iVar == 0 || (bitmap = iVar.f14838a) == null)) {
                bitmap.recycle();
                Unit unit = Unit.INSTANCE;
            }
            kg8.c("MosaicSensitiveDetector", 3, f6d.INSTANCE);
            Context applicationContext = w5d.f11565a.getApplicationContext();
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                autoCloseable = galleryApplication.a(w1a.class);
            } else {
                autoCloseable = th;
            }
            if (autoCloseable != 0) {
                try {
                    w1a w1a = (w1a) autoCloseable;
                    String c2 = AIUnitPlugin.AUTO_MOSAIC.getDownloadPlugin().c();
                    if (c2 == null) {
                        c2 = "";
                    }
                    w1a.d2(c2);
                    Unit unit2 = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                        AutoCloseableKt.closeFinally(autoCloseable, th2);
                    }
                }
            }
        }
        IAvSink andSet = this.C.getAndSet(th);
        if (andSet != null) {
            this.f9810a.b.K(IAvSink.AvSinkType.BITMAP, andSet);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onPause() {
        super.onPause();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.b("PreviewVM/ChangePreviewSize", this.f);
            xpa.b("OperatingAction/Confirm", this.o);
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onResume() {
        super.onResume();
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.o("PreviewVM/ChangePreviewSize", this.f);
            xpa.o("OperatingAction/Confirm", this.o);
        }
    }

    public final MosaicStatus.OperationMode p() {
        MosaicStatus.OperationMode operationMode;
        xpa xpa = this.c;
        if (xpa == null || (operationMode = (MosaicStatus.OperationMode) han.b(xpa, "MosaicVM/OperationModeStatus")) == null) {
            return MosaicStatus.OperationMode.Manual;
        }
        return operationMode;
    }

    public final MosaicStatus.SensitiveDetection q() {
        MosaicStatus.SensitiveDetection sensitiveDetection;
        xpa xpa = this.c;
        if (xpa == null || (sensitiveDetection = (MosaicStatus.SensitiveDetection) han.b(xpa, "MosaicVM/SensitiveDetectionStatus")) == null) {
            return MosaicStatus.SensitiveDetection.NotSupport.UnsupportedDevice;
        }
        return sensitiveDetection;
    }

    public final MosaicStatus.SensitiveDetection.i r() {
        MosaicStatus.SensitiveDetection.i iVar;
        MosaicStatus.SensitiveDetection q2 = q();
        if (q2 instanceof MosaicStatus.SensitiveDetection.i) {
            iVar = (MosaicStatus.SensitiveDetection.i) q2;
        } else {
            iVar = null;
        }
        if (iVar != null) {
            return iVar;
        }
        MosaicStatus.SensitiveDetection.i iVar2 = MosaicStatus.SensitiveDetection.i.e;
        return MosaicStatus.SensitiveDetection.i.e;
    }

    public final void t(a aVar) {
        if (aVar.f6187a == MosaicStatus.OperationMode.Auto) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new g(this, null), 2, null);
        }
        u(aVar.f6187a);
        u(aVar.b);
    }

    public final void u(MosaicStatus mosaicStatus) {
        if (s6o.j()) {
            v(mosaicStatus);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.i(Dispatchers.INSTANCE), null, new h(this, mosaicStatus, null), 2, null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0077 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0078  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void v(com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus r7) {
        /*
        // Method dump skipped, instructions count: 214
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k7d.v(com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus):void");
    }
}
