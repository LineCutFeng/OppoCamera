package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableKt;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.basebiz.task.IThumbTask;
import com.oplus.gallery.framework.abilities.resourcing.result.LoadStatus;
import com.oplus.gallery.standard_lib.graphics.GridDrawableType;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.BiConsumer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.codec.language.Soundex;

/* compiled from: MultiThumbnailTask.kt */
@SourceDebugExtension({"SMAP\nMultiThumbnailTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiThumbnailTask.kt\ncom/oplus/gallery/business_lib/viewmodel/loader/MultiThumbnailTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,307:1\n1747#2,3:308\n1864#2,3:312\n1#3:311\n28#4:315\n*S KotlinDebug\n*F\n+ 1 MultiThumbnailTask.kt\ncom/oplus/gallery/business_lib/viewmodel/loader/MultiThumbnailTask\n*L\n93#1:308,3\n232#1:312,3\n277#1:315\n*E\n"})
/* loaded from: classes8.dex */
public final class kdd extends ax1 {
    public final List<qlc> l;
    public final Map<Integer, Drawable> m;
    public final GridDrawableType n;
    public final t5o o;
    public boolean p;
    public int q;
    public Bitmap r;
    public final Drawable[] s;
    public final Object t;
    public final Lazy u;
    public CountDownLatch v;
    public final String w;

    /* compiled from: MultiThumbnailTask.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ kdd $this_run;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(kdd kdd) {
            super(0);
            this.$this_run = kdd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLoadBitmap: subThumbStyle is null return null " + this.$this_run.hashCode();
        }
    }

    /* compiled from: MultiThumbnailTask.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ kdd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(kdd kdd) {
            super(0);
            this.this$0 = kdd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onLoadBitmap#" + this.this$0.hashCode();
        }
    }

    /* compiled from: MultiThumbnailTask.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ CountDownLatch $countDownLatch;
        final /* synthetic */ kdd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(CountDownLatch countDownLatch, kdd kdd) {
            super(0);
            this.$countDownLatch = countDownLatch;
            this.this$0 = kdd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onLoadBitmap#waitEnd-");
            CountDownLatch countDownLatch = this.$countDownLatch;
            sb.append(countDownLatch != null ? Long.valueOf(countDownLatch.getCount()) : null);
            sb.append(Soundex.SILENT_MARKER);
            sb.append(this.this$0.hashCode());
            return sb.toString();
        }
    }

    /* compiled from: MultiThumbnailTask.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ long $decodeTime;
        final /* synthetic */ kdd this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Bitmap bitmap, long j, kdd kdd) {
            super(0);
            this.$bitmap = bitmap;
            this.$decodeTime = j;
            this.this$0 = kdd;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onLoadBitmap:size=");
            zgl.a(this.$bitmap, sb, COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            rpb.a(this.$bitmap, sb, ",cost=");
            long j = this.$decodeTime;
            kg8 kg8 = kg8.f6299a;
            edo.a(j, sb, ",bitmap=");
            sb.append(this.$bitmap);
            sb.append(FileHighlighter.PARAMS_DIVIDER);
            sb.append(this.this$0.hashCode());
            return sb.toString();
        }
    }

    public /* synthetic */ kdd(Context context, List list, Map map, StyleData styleData, iwh iwh) {
        this(context, list, map, styleData, GridDrawableType.FOUR_GRID, iwh);
    }

    /* JADX INFO: finally extract failed */
    @Override // com.oplus.aiunit.vision.ax1
    public final void a() {
        int i;
        Function1<? super nzj<?>, Unit> function1;
        super.a();
        boolean z = true;
        int i2 = 0;
        if (!j().isEmpty()) {
            kg8.c("MultiThumbnailTask", 3, new edd(this));
            t5o t5o = this.o;
            ArrayList arrayList = new ArrayList(j());
            t5o.getClass();
            Intrinsics.checkNotNullParameter(arrayList, "jobList");
            ReentrantReadWriteLock reentrantReadWriteLock = t5o.d;
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i = 0;
            }
            for (int i3 = 0; i3 < i; i3++) {
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                Ref.IntRef intRef = new Ref.IntRef();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ecb ecb = (ecb) it.next();
                    Iterator it2 = t5o.j.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (true) {
                        if (it2.hasNext()) {
                            o5o o5o = (o5o) it2.next();
                            if (Intrinsics.areEqual(ecb, o5o.h)) {
                                o5o.cancel(false);
                                it2.remove();
                                intRef.element++;
                                break;
                            }
                        }
                    }
                }
                if (intRef.element > 0 && (function1 = t5o.g) != null) {
                    function1.invoke(t5o);
                }
                kg8.c("WorkerSession", 3, new u5o(t5o, intRef));
                Unit unit = Unit.INSTANCE;
                for (int i4 = 0; i4 < i; i4++) {
                    readLock.lock();
                }
                writeLock.unlock();
                synchronized (this.t) {
                    j().clear();
                    Unit unit2 = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                while (i2 < i) {
                    readLock.lock();
                    i2++;
                }
                writeLock.unlock();
                throw th;
            }
        }
        CountDownLatch countDownLatch = this.v;
        if (countDownLatch != null) {
            if (countDownLatch.getCount() <= 0) {
                z = false;
            }
            if (!z) {
                countDownLatch = null;
            }
            if (countDownLatch != null) {
                int count = (int) countDownLatch.getCount();
                while (i2 < count) {
                    countDownLatch.countDown();
                    i2++;
                }
                kg8.c("MultiThumbnailTask", 3, new ldd(count, countDownLatch, this));
            }
        }
    }

    @Override // com.oplus.gallery.basebiz.task.IThumbTask
    public final IThumbTask.TaskType b() {
        boolean z;
        List<qlc> list = this.l;
        boolean z2 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((qlc) it.next()).D() == 1) {
                        z = true;
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        z2 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        if (z2) {
            return IThumbTask.TaskType.CLOUD;
        }
        if (this.j) {
            return IThumbTask.TaskType.LOCAL_RETRY;
        }
        return IThumbTask.TaskType.LOCAL;
    }

    @Override // com.oplus.aiunit.vision.ax1
    public final Drawable f(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        Resources resources = this.f2126a.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        return new BitmapDrawable(resources, bitmap);
    }

    @Override // com.oplus.aiunit.vision.ax1
    public final Bitmap g() {
        CountDownLatch countDownLatch;
        StyleData styleData$default = StyleData.getStyleData$default(this.b, StyleData.KEY_SUB_STYLE, null, 2, null);
        if (styleData$default == null) {
            kg8.H("MultiThumbnailTask", 3, new a(this));
            return null;
        }
        qi8.e(new b(this));
        Drawable[] drawableArr = new Drawable[this.n.getThumbnailNum()];
        Drawable[] drawableArr2 = new Drawable[this.n.getThumbnailNum()];
        ggl ggl = new ggl(this.b);
        ggl ggl2 = new ggl(styleData$default);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        long currentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        for (Object obj : this.l) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            qlc qlc = (qlc) obj;
            if (i <= this.n.getThumbnailNum() - 1) {
                synchronized (this.t) {
                    Drawable[] drawableArr3 = this.s;
                    Drawable drawable = drawableArr3[i];
                    if (drawable != null) {
                        drawableArr[i] = drawable;
                        drawableArr3[i] = null;
                    } else {
                        linkedHashMap.put(Integer.valueOf(i), qlc);
                    }
                }
            }
            i = i2;
        }
        qlc qlc2 = (qlc) linkedHashMap.remove(0);
        int size = linkedHashMap.size();
        if (size > 0) {
            countDownLatch = new CountDownLatch(size);
        } else {
            countDownLatch = null;
        }
        this.v = countDownLatch;
        e eVar = new e(countDownLatch, this, drawableArr, ggl2, drawableArr2, booleanRef);
        linkedHashMap.forEach(new BiConsumer(new jdd(this, styleData$default, eVar)) { // from class: com.oplus.aiunit.vision.ddd

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Function2 f3211a;

            {
                this.f3211a = r1;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj2, Object obj3) {
                Function2 function2 = this.f3211a;
                Intrinsics.checkNotNullParameter(function2, "$tmp0");
                function2.invoke(obj2, obj3);
            }
        });
        if (qlc2 != null) {
            qi8.e(new idd(this));
            pxa<Bitmap> e2 = e(qlc2, styleData$default);
            if (e2 != null) {
                Bitmap bitmap = e2.f8733a;
                if (this.p) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new mdd(this, bitmap, null), 2, null);
                }
            }
            eVar.invoke((e) e2, (pxa<Bitmap>) qlc2, (qlc) 0);
            qi8.g();
        }
        qi8.g();
        if (countDownLatch != null) {
            countDownLatch.await(10, TimeUnit.SECONDS);
        }
        qi8.e(new c(countDownLatch, this));
        boolean z = booleanRef.element;
        this.j = z;
        if (z) {
            Object[] unused2 = ArraysKt___ArraysJvmKt.copyInto$default(drawableArr2, this.s, 0, 0, 0, 14, (Object) null);
        }
        for (Map.Entry<Integer, Drawable> entry : this.m.entrySet()) {
            if (entry.getKey().intValue() < this.n.getThumbnailNum()) {
                drawableArr[entry.getKey().intValue()] = entry.getValue();
            }
        }
        Bitmap bitmap$default = DrawableKt.toBitmap$default(ggl.e(ggl, this.n, drawableArr, 4), StyleData.getInt$default(this.b, StyleData.KEY_THUMB_SIZE_WIDTH, 0, 2, null), StyleData.getInt$default(this.b, StyleData.KEY_THUMB_SIZE_HEIGHT, 0, 2, null), null, 4, null);
        if (bi8.f2380a) {
            kg8.c("MultiThumbnailTask", 3, new d(bitmap$default, currentTimeMillis, this));
        }
        qi8.g();
        return bitmap$default;
    }

    @Override // com.oplus.aiunit.vision.coa
    public final String getId() {
        return this.w;
    }

    public final List<ecb<Bitmap>> j() {
        return (List) this.u.getValue();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kdd(Context context, List list, Map map, StyleData styleData, GridDrawableType gridDrawableType, iwh iwh) {
        super(context, styleData);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "mediaItemList");
        Intrinsics.checkNotNullParameter(map, "replaceThumbs");
        Intrinsics.checkNotNullParameter(styleData, "thumbStyle");
        Intrinsics.checkNotNullParameter(gridDrawableType, "gridDrawableType");
        Intrinsics.checkNotNullParameter(iwh, "subDecodeSession");
        this.l = list;
        this.m = map;
        this.n = gridDrawableType;
        this.o = iwh;
        this.s = new Drawable[gridDrawableType.getThumbnailNum()];
        this.t = new Object();
        this.u = LazyKt.lazy(ndd.INSTANCE);
        this.w = kdd.class.getSimpleName() + '{' + list.hashCode() + '}';
    }

    /* compiled from: MultiThumbnailTask.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function3<pxa<Bitmap>, qlc, Integer, Unit> {
        final /* synthetic */ CountDownLatch $countDownLatch;
        final /* synthetic */ Drawable[] $drawableList;
        final /* synthetic */ Ref.BooleanRef $hasLowResolutionImage;
        final /* synthetic */ Drawable[] $highResolutionDrawableList;
        final /* synthetic */ ggl $subStyleDrawableMaker;
        final /* synthetic */ kdd this$0;

        /* compiled from: MultiThumbnailTask.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $index;
            final /* synthetic */ qlc $mediaItem;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, qlc qlc) {
                super(0);
                this.$index = i;
                this.$mediaItem = qlc;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onLoadBitmap: bitmap is null, index: " + this.$index + ", mediaItem: " + this.$mediaItem;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(CountDownLatch countDownLatch, kdd kdd, Drawable[] drawableArr, ggl ggl, Drawable[] drawableArr2, Ref.BooleanRef booleanRef) {
            super(3);
            this.$countDownLatch = countDownLatch;
            this.this$0 = kdd;
            this.$drawableList = drawableArr;
            this.$subStyleDrawableMaker = ggl;
            this.$highResolutionDrawableList = drawableArr2;
            this.$hasLowResolutionImage = booleanRef;
        }

        public final void invoke(pxa<Bitmap> pxa, qlc qlc, int i) {
            Unit unit;
            CountDownLatch countDownLatch;
            Bitmap bitmap;
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            if (pxa == null || (bitmap = pxa.f8733a) == null) {
                unit = null;
            } else {
                kdd kdd = this.this$0;
                Drawable[] drawableArr = this.$drawableList;
                ggl ggl = this.$subStyleDrawableMaker;
                Drawable[] drawableArr2 = this.$highResolutionDrawableList;
                synchronized (kdd.t) {
                    Drawable c = ggl.c(ggl, bitmap, vlc.g(qlc), 4);
                    drawableArr[i] = c;
                    if (pxa.b != LoadStatus.LOW_RESOLUTION) {
                        drawableArr2[i] = c;
                    }
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                kg8.H("MultiThumbnailTask", 3, new a(i, qlc));
            }
            if (pxa != null) {
                Ref.BooleanRef booleanRef = this.$hasLowResolutionImage;
                booleanRef.element = booleanRef.element || pxa.b == LoadStatus.LOW_RESOLUTION;
            }
            if (i != 0 && (countDownLatch = this.$countDownLatch) != null) {
                countDownLatch.countDown();
            }
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(pxa<Bitmap> pxa, qlc qlc, Integer num) {
            invoke(pxa, qlc, num.intValue());
            return Unit.INSTANCE;
        }
    }
}
