package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.renderscript.RenderScript;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.core.graphics.Insets;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.i9f;
import com.oplus.aiunit.vision.tt4;
import com.oplus.aiunit.vision.w42;
import com.oplus.aiunit.vision.z7m;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: ContentFactory.kt */
@VisibleForTesting(otherwise = 3)
@SourceDebugExtension({"SMAP\nContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentFactory.kt\ncom/oplus/gallery/business/contentloading/AsyncContentFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1147:1\n1#2:1148\n1855#3,2:1149\n1855#3,2:1153\n215#4,2:1151\n*S KotlinDebug\n*F\n+ 1 ContentFactory.kt\ncom/oplus/gallery/business/contentloading/AsyncContentFactory\n*L\n771#1:1149,2\n975#1:1153,2\n969#1:1151,2\n*E\n"})
/* loaded from: classes8.dex */
public class q91 implements ls4 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8868a;
    public final Lifecycle b;
    public final Function1<Integer, qlc> c;
    public final iwh d;
    public final CoroutineScope e;
    public final Function2<Integer, Integer, Integer> f;
    public final g g;
    public final b h;
    public final LinkedHashMap i;
    public final LinkedHashMap j;
    public final Lazy k;
    public final Lazy l;
    public final Lazy m;
    public final Lazy n;
    public final Lazy o;

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a implements b {

        /* compiled from: ContentFactory.kt */
        /* renamed from: com.oplus.aiunit.vision.q91$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0406a extends Lambda implements Function0<Unit> {
            public static final C0406a INSTANCE = new C0406a();

            public C0406a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
            }
        }

        @Override // com.oplus.aiunit.vision.q91.b
        public final void a(f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "scheduleRecord");
            fVar.e.invoke();
        }

        @Override // com.oplus.aiunit.vision.q91.b
        public final void b(f fVar) {
            Intrinsics.checkNotNullParameter(fVar, "scheduleRecord");
            fVar.d.invoke(C0406a.INSTANCE);
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void a(f fVar);

        void b(f fVar);
    }

    /* compiled from: ContentFactory.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f8869a;
        public final int b;
        public final tt4 c;

        public c(String str, int i, tt4 tt4) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(tt4, "contentType");
            this.f8869a = str;
            this.b = i;
            this.c = tt4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f8869a, cVar.f8869a) && this.b == cVar.b && Intrinsics.areEqual(this.c, cVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + l65.a(this.b, this.f8869a.hashCode() * 31, 31);
        }

        public final String toString() {
            return "LoaderKey(id=" + this.f8869a + ", sizeType=" + this.b + ", contentType=" + this.c + ')';
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public final class d implements Function1<Drawable, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final c f8870a;
        public e b;
        public final /* synthetic */ q91 c;

        public d(q91 q91, c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "loaderKey");
            this.c = q91;
            this.f8870a = cVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x0065  */
        @Override // kotlin.jvm.functions.Function1
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final kotlin.Unit invoke(android.graphics.drawable.Drawable r7) {
            /*
                r6 = this;
                android.graphics.drawable.Drawable r7 = (android.graphics.drawable.Drawable) r7
                com.oplus.aiunit.vision.q91 r0 = r6.c
                java.util.LinkedHashMap r1 = r0.i
                com.oplus.aiunit.vision.q91$c r2 = r6.f8870a
                java.lang.Object r1 = r1.get(r2)
                com.oplus.aiunit.vision.q91$e r1 = (com.oplus.aiunit.vision.q91.e) r1
                com.oplus.aiunit.vision.q91$e r3 = r6.b
                java.lang.String r4 = "AsyncContentFactory"
                r5 = 0
                if (r1 == r3) goto L_0x002c
                com.oplus.aiunit.vision.r91 r2 = new com.oplus.aiunit.vision.r91
                r2.<init>(r6, r1)
                r1 = 2
                com.oplus.aiunit.vision.kg8.i(r4, r2, r1)
                com.oplus.aiunit.vision.q91.f(r7)
                com.oplus.aiunit.vision.q91$e r6 = r6.b
                if (r6 != 0) goto L_0x0026
                goto L_0x0028
            L_0x0026:
                r6.h = r5
            L_0x0028:
                com.oplus.aiunit.vision.q91.d(r0, r6, r5)
                goto L_0x006d
            L_0x002c:
                com.oplus.aiunit.vision.s91 r1 = new com.oplus.aiunit.vision.s91
                r1.<init>(r0, r6, r7)
                java.lang.String r6 = "notifyDrawable"
                com.oplus.aiunit.vision.qi8.b(r6, r1)
                if (r7 == 0) goto L_0x0062
                java.util.LinkedHashMap r6 = r0.j
                java.lang.Object r0 = r6.get(r2)
                android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
                if (r1 == 0) goto L_0x0048
                goto L_0x006d
            L_0x0048:
                com.oplus.aiunit.vision.q91.f(r0)
                r6.put(r2, r7)
                com.oplus.aiunit.vision.q91$c r7 = com.oplus.aiunit.vision.q91.h(r2)
                if (r7 == 0) goto L_0x0062
                java.lang.Object r6 = r6.remove(r7)
                android.graphics.drawable.Drawable r6 = (android.graphics.drawable.Drawable) r6
                if (r6 == 0) goto L_0x0062
                com.oplus.aiunit.vision.q91.f(r6)
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                goto L_0x0063
            L_0x0062:
                r6 = r5
            L_0x0063:
                if (r6 != 0) goto L_0x006d
                com.oplus.aiunit.vision.t91 r6 = new com.oplus.aiunit.vision.t91
                r6.<init>(r2)
                com.oplus.aiunit.vision.kg8.z(r4, r5, r6)
            L_0x006d:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q91.d.invoke(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: ContentFactory.kt */
    @VisibleForTesting(otherwise = 2)
    /* loaded from: classes8.dex */
    public static final class e {

        /* renamed from: a  reason: collision with root package name */
        public final String f8871a;
        public final int b;
        public final long c;
        public final PhotoItemViewData d;
        public final ts4<?> e;
        public final tt4 f;
        public final List<tv5> g;
        public Drawable h;
        public f i;

        public e() {
            throw null;
        }

        public e(String str, int i, long j, PhotoItemViewData photoItemViewData, ts4 ts4, tt4 tt4) {
            ArrayList arrayList = new ArrayList();
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(photoItemViewData, "itemViewData");
            Intrinsics.checkNotNullParameter(ts4, "contentLoader");
            Intrinsics.checkNotNullParameter(tt4, "contentType");
            Intrinsics.checkNotNullParameter(arrayList, "drawableCallbacks");
            this.f8871a = str;
            this.b = i;
            this.c = j;
            this.d = photoItemViewData;
            this.e = ts4;
            this.f = tt4;
            this.g = arrayList;
            this.h = null;
            this.i = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (Intrinsics.areEqual(this.f8871a, eVar.f8871a) && this.b == eVar.b && this.c == eVar.c && Intrinsics.areEqual(this.d, eVar.d) && Intrinsics.areEqual(this.e, eVar.e) && Intrinsics.areEqual(this.f, eVar.f) && Intrinsics.areEqual(this.g, eVar.g) && Intrinsics.areEqual(this.h, eVar.h) && Intrinsics.areEqual(this.i, eVar.i)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = u8b.a(this.c, l65.a(this.b, this.f8871a.hashCode() * 31, 31), 31);
            int hashCode = this.e.hashCode();
            int a3 = ra3.a(this.g, (this.f.hashCode() + ((hashCode + ((this.d.hashCode() + a2) * 31)) * 31)) * 31, 31);
            Drawable drawable = this.h;
            int i2 = 0;
            if (drawable == null) {
                i = 0;
            } else {
                i = drawable.hashCode();
            }
            int i3 = (a3 + i) * 31;
            f fVar = this.i;
            if (fVar != null) {
                i2 = fVar.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            return "LoaderRecord(id=" + this.f8871a + ", sizeType=" + this.b + ", dataVersion=" + this.c + ", itemViewData=" + this.d + ", contentLoader=" + this.e + ", contentType=" + this.f + ", drawableCallbacks=" + this.g + ", drawable=" + this.h + ", scheduleRecord=" + this.i + ')';
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        public final PhotoItemViewData f8872a;
        public final int b;
        public final tt4 c;
        public final Function1<Function0<Unit>, Unit> d;
        public final Function0<Unit> e;

        public f(PhotoItemViewData photoItemViewData, int i, tt4 tt4, x91 x91, y91 y91) {
            Intrinsics.checkNotNullParameter(photoItemViewData, "viewData");
            Intrinsics.checkNotNullParameter(tt4, "contentType");
            Intrinsics.checkNotNullParameter(x91, "loadAction");
            Intrinsics.checkNotNullParameter(y91, "cancelAction");
            this.f8872a = photoItemViewData;
            this.b = i;
            this.c = tt4;
            this.d = x91;
            this.e = y91;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (Intrinsics.areEqual(this.f8872a, fVar.f8872a) && this.b == fVar.b && Intrinsics.areEqual(this.c, fVar.c) && Intrinsics.areEqual(this.d, fVar.d) && Intrinsics.areEqual(this.e, fVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int a2 = l65.a(this.b, this.f8872a.hashCode() * 31, 31);
            int hashCode = this.d.hashCode();
            return this.e.hashCode() + ((hashCode + ((this.c.hashCode() + a2) * 31)) * 31);
        }

        public final String toString() {
            return "ScheduleRecord(viewData=" + this.f8872a + ", loadType=" + this.b + ", contentType=" + this.c + ')';
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public final int f8873a;
        public final Insets b;
        public final int c;
        public final d9m d;

        public g(int i, Insets insets, int i2, d9m d9m) {
            Intrinsics.checkNotNullParameter(insets, "tilePadding");
            Intrinsics.checkNotNullParameter(d9m, "tileTaskDispatcher");
            this.f8873a = i;
            this.b = insets;
            this.c = i2;
            this.d = d9m;
        }

        public final boolean equals(Object obj) {
            g gVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof g) && this.f8873a == (gVar = (g) obj).f8873a && Intrinsics.areEqual(this.b, gVar.b) && this.c == gVar.c && Intrinsics.areEqual(this.d, gVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.d.hashCode() + l65.a(this.c, (hashCode + (Integer.hashCode(this.f8873a) * 31)) * 31, 31);
        }

        public final String toString() {
            return "TileLoaderConfig(tileSize=" + this.f8873a + ", tilePadding=" + this.b + ", tilePoolLimit=" + this.c + ", tileTaskDispatcher=" + this.d + ')';
        }
    }

    /* compiled from: ContentFactory.kt */
    @SourceDebugExtension({"SMAP\nContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentFactory.kt\ncom/oplus/gallery/business/contentloading/AsyncContentFactory$bitmapPool$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1147:1\n1#2:1148\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<w42.b> {
        final /* synthetic */ q91 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(q91 q91) {
            super(0);
            this.this$0 = q91;
        }

        @Override // kotlin.jvm.functions.Function0
        public final w42.b invoke() {
            Insets insets = this.this$0.g.b;
            int maxOf = ComparisonsKt.maxOf(insets.left, insets.top, insets.right, insets.bottom);
            g gVar = this.this$0.g;
            int i = (maxOf * 2) + gVar.f8873a;
            CopyOnWriteArrayList<lhh> copyOnWriteArrayList = w42.f11548a;
            long j = ((long) (i * i * 4)) * ((long) gVar.c);
            if (j <= 0) {
                j = 10485760;
            }
            return w42.b(new lhh("tile", j));
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ String $id;
        final /* synthetic */ int $sizeType;
        final /* synthetic */ q91 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(q91 q91, String str, int i, tt4 tt4) {
            super(0);
            this.this$0 = q91;
            this.$id = str;
            this.$sizeType = i;
            this.$contentType = tt4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[cancelLoadDrawable] ");
            q91 q91 = this.this$0;
            String str = this.$id;
            int i = this.$sizeType;
            tt4 tt4 = this.$contentType;
            q91.getClass();
            sb.append(q91.i(str, i, tt4, null, null));
            return sb.toString();
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "Skip cancel load drawable cause taskRecord is null";
        }
    }

    /* compiled from: ContentFactory.kt */
    @DebugMetadata(c = "com.oplus.gallery.business.contentloading.AsyncContentFactory$doReleaseDrawable$1", f = "ContentFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Drawable $drawable;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(Drawable drawable, Continuation<? super k> continuation) {
            super(2, continuation);
            this.$drawable = drawable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.$drawable, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Drawable drawable = this.$drawable;
                if (drawable != null) {
                    xv5.e(drawable);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<Boolean> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_local_hdr_only", false, 6));
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<Boolean> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_support_tile_level_optimization", false, 6));
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[release]";
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ String $id;
        final /* synthetic */ PhotoItemViewData $itemViewData;
        final /* synthetic */ e $loaderRecord;
        final /* synthetic */ int $sizeType;
        final /* synthetic */ q91 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(q91 q91, String str, int i, tt4 tt4, PhotoItemViewData photoItemViewData, e eVar) {
            super(0);
            this.this$0 = q91;
            this.$id = str;
            this.$sizeType = i;
            this.$contentType = tt4;
            this.$itemViewData = photoItemViewData;
            this.$loaderRecord = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[releaseLoadedDrawable] ");
            q91 q91 = this.this$0;
            String str = this.$id;
            int i = this.$sizeType;
            tt4 tt4 = this.$contentType;
            PhotoItemViewData photoItemViewData = this.$itemViewData;
            e eVar = this.$loaderRecord;
            q91.getClass();
            sb.append(q91.i(str, i, tt4, photoItemViewData, eVar));
            return sb.toString();
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoItemViewData $itemViewData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(PhotoItemViewData photoItemViewData) {
            super(0);
            this.$itemViewData = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startLoadDrawable], mediaItem is null for " + this.$itemViewData;
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ e $cachedLoaderRecord;
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ String $id;
        final /* synthetic */ PhotoItemViewData $itemViewData;
        final /* synthetic */ etk $sizeType;
        final /* synthetic */ q91 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(q91 q91, String str, etk etk, tt4 tt4, PhotoItemViewData photoItemViewData, e eVar) {
            super(0);
            this.this$0 = q91;
            this.$id = str;
            this.$sizeType = etk;
            this.$contentType = tt4;
            this.$itemViewData = photoItemViewData;
            this.$cachedLoaderRecord = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            q91 q91 = this.this$0;
            String str = this.$id;
            int b = this.$sizeType.b();
            tt4 tt4 = this.$contentType;
            PhotoItemViewData photoItemViewData = this.$itemViewData;
            e eVar = this.$cachedLoaderRecord;
            q91.getClass();
            return lda.b("[startLoadDrawable] itemViewData content is not valid, cancel last one for ", q91.i(str, b, tt4, photoItemViewData, eVar));
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function0<String> {
        final /* synthetic */ e $cachedLoaderRecord;
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ String $id;
        final /* synthetic */ PhotoItemViewData $itemViewData;
        final /* synthetic */ etk $sizeType;
        final /* synthetic */ q91 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(q91 q91, String str, etk etk, tt4 tt4, PhotoItemViewData photoItemViewData, e eVar) {
            super(0);
            this.this$0 = q91;
            this.$id = str;
            this.$sizeType = etk;
            this.$contentType = tt4;
            this.$itemViewData = photoItemViewData;
            this.$cachedLoaderRecord = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            q91 q91 = this.this$0;
            String str = this.$id;
            int b = this.$sizeType.b();
            tt4 tt4 = this.$contentType;
            PhotoItemViewData photoItemViewData = this.$itemViewData;
            e eVar = this.$cachedLoaderRecord;
            q91.getClass();
            return lda.b("[startLoadDrawable] itemViewData content is invalid, cancel last one for ", q91.i(str, b, tt4, photoItemViewData, eVar));
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function0<String> {
        final /* synthetic */ e $cachedLoaderRecord;
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ String $id;
        final /* synthetic */ PhotoItemViewData $itemViewData;
        final /* synthetic */ etk $sizeType;
        final /* synthetic */ q91 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(q91 q91, String str, etk etk, tt4 tt4, PhotoItemViewData photoItemViewData, e eVar) {
            super(0);
            this.this$0 = q91;
            this.$id = str;
            this.$sizeType = etk;
            this.$contentType = tt4;
            this.$itemViewData = photoItemViewData;
            this.$cachedLoaderRecord = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            q91 q91 = this.this$0;
            String str = this.$id;
            int b = this.$sizeType.b();
            tt4 tt4 = this.$contentType;
            PhotoItemViewData photoItemViewData = this.$itemViewData;
            e eVar = this.$cachedLoaderRecord;
            q91.getClass();
            String i = q91.i(str, b, tt4, photoItemViewData, eVar);
            StringBuilder a2 = bl2.a("[startLoadDrawable] loader is running, but rotation changed (", this.$cachedLoaderRecord.d.e(), " -> ", this.$itemViewData.e(), ") for ");
            a2.append(i);
            return a2.toString();
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ e $cachedLoaderRecord;
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ String $id;
        final /* synthetic */ PhotoItemViewData $itemViewData;
        final /* synthetic */ etk $sizeType;
        final /* synthetic */ q91 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(q91 q91, String str, etk etk, tt4 tt4, PhotoItemViewData photoItemViewData, e eVar) {
            super(0);
            this.this$0 = q91;
            this.$id = str;
            this.$sizeType = etk;
            this.$contentType = tt4;
            this.$itemViewData = photoItemViewData;
            this.$cachedLoaderRecord = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            q91 q91 = this.this$0;
            String str = this.$id;
            int b = this.$sizeType.b();
            tt4 tt4 = this.$contentType;
            PhotoItemViewData photoItemViewData = this.$itemViewData;
            e eVar = this.$cachedLoaderRecord;
            q91.getClass();
            return lda.b("[startLoadDrawable] itemViewData is valid, loader is running, add to loader callback for ", q91.i(str, b, tt4, photoItemViewData, eVar));
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function0<String> {
        final /* synthetic */ e $cachedLoaderRecord;
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ String $id;
        final /* synthetic */ PhotoItemViewData $itemViewData;
        final /* synthetic */ etk $sizeType;
        final /* synthetic */ q91 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(q91 q91, String str, etk etk, tt4 tt4, PhotoItemViewData photoItemViewData, e eVar) {
            super(0);
            this.this$0 = q91;
            this.$id = str;
            this.$sizeType = etk;
            this.$contentType = tt4;
            this.$itemViewData = photoItemViewData;
            this.$cachedLoaderRecord = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            q91 q91 = this.this$0;
            String str = this.$id;
            int b = this.$sizeType.b();
            tt4 tt4 = this.$contentType;
            PhotoItemViewData photoItemViewData = this.$itemViewData;
            e eVar = this.$cachedLoaderRecord;
            q91.getClass();
            StringBuilder a2 = yxh.a("[startLoadDrawable] itemViewData is valid, use cached drawable for ", q91.i(str, b, tt4, photoItemViewData, eVar), ", isReleased:");
            Drawable drawable = this.$cachedLoaderRecord.h;
            a2.append(drawable != null ? Boolean.valueOf(xv5.c(drawable)) : null);
            return a2.toString();
        }
    }

    /* compiled from: ContentFactory.kt */
    @DebugMetadata(c = "com.oplus.gallery.business.contentloading.AsyncContentFactory$startLoadDrawable$7", f = "ContentFactory.kt", i = {}, l = {484}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class v extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ts4<?> $contentLoader;
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ tv5 $drawableCallback;
        final /* synthetic */ String $id;
        final /* synthetic */ PhotoItemViewData $itemViewData;
        final /* synthetic */ c $loaderKey;
        final /* synthetic */ Function0<Unit> $scheduleLoad;
        final /* synthetic */ etk $sizeType;
        int label;
        final /* synthetic */ q91 this$0;

        /* compiled from: ContentFactory.kt */
        @DebugMetadata(c = "com.oplus.gallery.business.contentloading.AsyncContentFactory$startLoadDrawable$7$1", f = "ContentFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ts4<?> $contentLoader;
            final /* synthetic */ tt4 $contentType;
            final /* synthetic */ tv5 $drawableCallback;
            final /* synthetic */ Drawable $drawableFromCache;
            final /* synthetic */ String $id;
            final /* synthetic */ PhotoItemViewData $itemViewData;
            final /* synthetic */ c $loaderKey;
            final /* synthetic */ Function0<Unit> $scheduleLoad;
            final /* synthetic */ etk $sizeType;
            int label;
            final /* synthetic */ q91 this$0;

            /* compiled from: ContentFactory.kt */
            /* renamed from: com.oplus.aiunit.vision.q91$v$a$a  reason: collision with other inner class name */
            /* loaded from: classes8.dex */
            public static final class C0407a extends Lambda implements Function0<String> {
                final /* synthetic */ tt4 $contentType;
                final /* synthetic */ Drawable $drawableFromCache;
                final /* synthetic */ PhotoItemViewData $itemViewData;
                final /* synthetic */ etk $sizeType;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0407a(PhotoItemViewData photoItemViewData, etk etk, tt4 tt4, Drawable drawable) {
                    super(0);
                    this.$itemViewData = photoItemViewData;
                    this.$sizeType = etk;
                    this.$contentType = tt4;
                    this.$drawableFromCache = drawable;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[startLoadDrawable] load from cache, viewData:" + this.$itemViewData + ", sizeType:" + this.$sizeType + ", contentType:" + this.$contentType + ", isReleased:" + xv5.c(this.$drawableFromCache);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Drawable drawable, String str, etk etk, PhotoItemViewData photoItemViewData, ts4<?> ts4, tt4 tt4, q91 q91, c cVar, tv5 tv5, Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$drawableFromCache = drawable;
                this.$id = str;
                this.$sizeType = etk;
                this.$itemViewData = photoItemViewData;
                this.$contentLoader = ts4;
                this.$contentType = tt4;
                this.this$0 = q91;
                this.$loaderKey = cVar;
                this.$drawableCallback = tv5;
                this.$scheduleLoad = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$drawableFromCache, this.$id, this.$sizeType, this.$itemViewData, this.$contentLoader, this.$contentType, this.this$0, this.$loaderKey, this.$drawableCallback, this.$scheduleLoad, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.$drawableFromCache != null) {
                        String str = this.$id;
                        int b = this.$sizeType.b();
                        PhotoItemViewData photoItemViewData = this.$itemViewData;
                        e eVar = new e(str, b, photoItemViewData.e, photoItemViewData, this.$contentLoader, this.$contentType);
                        eVar.h = this.$drawableFromCache;
                        this.this$0.i.put(this.$loaderKey, eVar);
                        kg8.i("AsyncContentFactory", new C0407a(this.$itemViewData, this.$sizeType, this.$contentType, this.$drawableFromCache), 2);
                        this.$drawableCallback.a(this.$drawableFromCache);
                        return Unit.INSTANCE;
                    }
                    this.$scheduleLoad.invoke();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(ts4<?> ts4, String str, etk etk, PhotoItemViewData photoItemViewData, tt4 tt4, q91 q91, c cVar, tv5 tv5, Function0<Unit> function0, Continuation<? super v> continuation) {
            super(2, continuation);
            this.$contentLoader = ts4;
            this.$id = str;
            this.$sizeType = etk;
            this.$itemViewData = photoItemViewData;
            this.$contentType = tt4;
            this.this$0 = q91;
            this.$loaderKey = cVar;
            this.$drawableCallback = tv5;
            this.$scheduleLoad = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new v(this.$contentLoader, this.$id, this.$sizeType, this.$itemViewData, this.$contentType, this.this$0, this.$loaderKey, this.$drawableCallback, this.$scheduleLoad, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            f5a f5a;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ts4<?> ts4 = this.$contentLoader;
                Drawable drawable = null;
                if (ts4 instanceof f5a) {
                    f5a = (f5a) ts4;
                } else {
                    f5a = null;
                }
                if (f5a != null) {
                    drawable = f5a.a();
                }
                MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                a aVar = new a(drawable, this.$id, this.$sizeType, this.$itemViewData, this.$contentLoader, this.$contentType, this.this$0, this.$loaderKey, this.$drawableCallback, this.$scheduleLoad, null);
                this.label = 1;
                if (BuildersKt.withContext(immediate, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((v) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ContentFactory.kt */
    @SourceDebugExtension({"SMAP\nContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentFactory.kt\ncom/oplus/gallery/business/contentloading/AsyncContentFactory$startLoadDrawable$scheduleLoad$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1147:1\n1#2:1148\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<Unit> {
        final /* synthetic */ ts4<?> $contentLoader;
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ tv5 $drawableCallback;
        final /* synthetic */ String $id;
        final /* synthetic */ PhotoItemViewData $itemViewData;
        final /* synthetic */ c $loaderKey;
        final /* synthetic */ d $loaderListener;
        final /* synthetic */ etk $sizeType;
        final /* synthetic */ q91 this$0;

        /* compiled from: ContentFactory.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ tt4 $contentType;
            final /* synthetic */ String $id;
            final /* synthetic */ PhotoItemViewData $itemViewData;
            final /* synthetic */ e $loaderRecord;
            final /* synthetic */ etk $sizeType;
            final /* synthetic */ q91 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(q91 q91, String str, etk etk, tt4 tt4, PhotoItemViewData photoItemViewData, e eVar) {
                super(0);
                this.this$0 = q91;
                this.$id = str;
                this.$sizeType = etk;
                this.$contentType = tt4;
                this.$itemViewData = photoItemViewData;
                this.$loaderRecord = eVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[startLoadDrawable] startLoad for ");
                q91 q91 = this.this$0;
                String str = this.$id;
                int b = this.$sizeType.b();
                tt4 tt4 = this.$contentType;
                PhotoItemViewData photoItemViewData = this.$itemViewData;
                e eVar = this.$loaderRecord;
                q91.getClass();
                sb.append(q91.i(str, b, tt4, photoItemViewData, eVar));
                return sb.toString();
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(String str, etk etk, PhotoItemViewData photoItemViewData, ts4<?> ts4, tt4 tt4, tv5 tv5, d dVar, q91 q91, c cVar) {
            super(0);
            this.$id = str;
            this.$sizeType = etk;
            this.$itemViewData = photoItemViewData;
            this.$contentLoader = ts4;
            this.$contentType = tt4;
            this.$drawableCallback = tv5;
            this.$loaderListener = dVar;
            this.this$0 = q91;
            this.$loaderKey = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            e eVar;
            String str = this.$id;
            int b = this.$sizeType.b();
            PhotoItemViewData photoItemViewData = this.$itemViewData;
            e eVar2 = new e(str, b, photoItemViewData.e, photoItemViewData, this.$contentLoader, this.$contentType);
            eVar2.g.add(this.$drawableCallback);
            this.$loaderListener.b = eVar2;
            this.this$0.i.put(this.$loaderKey, eVar2);
            q91 q91 = this.this$0;
            c cVar = this.$loaderKey;
            q91.getClass();
            c h = q91.h(cVar);
            if (!(h == null || (eVar = (e) this.this$0.i.remove(h)) == null)) {
                q91.g(eVar);
            }
            kg8.i("AsyncContentFactory", new a(this.this$0, this.$id, this.$sizeType, this.$contentType, this.$itemViewData, eVar2), 2);
            q91 q912 = this.this$0;
            q912.getClass();
            f fVar = new f(eVar2.d, eVar2.b, eVar2.f, new x91(eVar2), new y91(eVar2.e));
            eVar2.i = fVar;
            q912.h.b(fVar);
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function0<n52> {
        final /* synthetic */ q91 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(q91 q91) {
            super(0);
            this.this$0 = q91;
        }

        @Override // kotlin.jvm.functions.Function0
        public final n52 invoke() {
            boolean z = n52.b;
            if (!z) {
                return null;
            }
            n52 n52 = new n52();
            Context applicationContext = this.this$0.f8868a.getApplicationContext();
            if (!z || applicationContext == null || n52.f7438a != null) {
                return n52;
            }
            StringBuilder sb = new StringBuilder("init, limitSize: ");
            sb.append(n52.c);
            sb.append(", MATRIX_FACTOR: ");
            sb.append(n52.d);
            sb.append(", matrixMiddleValue: ");
            float[] fArr = n52.e;
            sb.append(fArr[fArr.length / 2]);
            kg8.y("BitmapSharpEffectProcessor", sb.toString());
            n52.f7438a = RenderScript.create(applicationContext);
            return n52;
        }
    }

    /* compiled from: ContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class y extends Lambda implements Function0<Integer> {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.f("default_tile_max_count", 9));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends com.oplus.aiunit.vision.qlc> */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, java.lang.Integer> */
    /* JADX WARN: Multi-variable type inference failed */
    public q91(Context context, Lifecycle lifecycle, Function1<? super Integer, ? extends qlc> function1, iwh iwh, CoroutineScope coroutineScope, Function2<? super Integer, ? super Integer, Integer> function2, g gVar, b bVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(gVar, "tileLoaderConfig");
        Intrinsics.checkNotNullParameter(bVar, "taskScheduler");
        this.f8868a = context;
        this.b = lifecycle;
        this.c = function1;
        this.d = iwh;
        this.e = coroutineScope;
        this.f = function2;
        this.g = gVar;
        this.h = bVar;
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
        this.k = LazyKt.lazy(new h(this));
        this.l = LazyKt.lazy(new x(this));
        this.m = LazyKt.lazy(m.INSTANCE);
        this.n = LazyKt.lazy(y.INSTANCE);
        this.o = LazyKt.lazy(l.INSTANCE);
    }

    public static final void d(q91 q91, e eVar, Drawable drawable) {
        q91.getClass();
        if (eVar != null) {
            eVar.h = drawable;
            List<tv5> list = eVar.g;
            List<tv5> list2 = CollectionsKt.toList(list);
            list.clear();
            for (tv5 tv5 : list2) {
                tv5.a(drawable);
            }
            kg8.i("AsyncContentFactory", new v91(eVar), 2);
        }
    }

    public static void f(Drawable drawable) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new k(drawable, null), 2, null);
    }

    public static void g(e eVar) {
        Drawable drawable;
        List<tv5> list;
        ts4<?> ts4;
        if (!(eVar == null || (ts4 = eVar.e) == null)) {
            ts4.b();
        }
        if (!(eVar == null || (list = eVar.g) == null)) {
            list.clear();
        }
        if (!(eVar == null || (drawable = eVar.h) == null)) {
            f(drawable);
        }
        if (eVar != null) {
            eVar.h = null;
        }
    }

    public static c h(c cVar) {
        int i2;
        if (!Intrinsics.areEqual(cVar.c, tt4.b.f10502a) || (i2 = cVar.b) != 5) {
            return null;
        }
        tt4.m mVar = tt4.m.f10513a;
        String str = cVar.f8869a;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(mVar, "contentType");
        return new c(str, i2, mVar);
    }

    public static String i(String str, int i2, tt4 tt4, PhotoItemViewData photoItemViewData, e eVar) {
        String str2;
        Long l2;
        Integer num;
        String str3;
        PhotoItemViewData photoItemViewData2;
        StringBuilder b2 = xr4.b("id=", str, ",sizeType=", i2, ",contentType=");
        b2.append(tt4);
        b2.append(",viewData.path=");
        Long l3 = null;
        if (photoItemViewData != null) {
            str2 = photoItemViewData.c;
        } else {
            str2 = null;
        }
        b2.append(str2);
        b2.append(",viewData.dataVersion=");
        if (photoItemViewData != null) {
            l2 = Long.valueOf(photoItemViewData.e);
        } else {
            l2 = null;
        }
        b2.append(l2);
        b2.append(",loaderRecord.id=");
        if (eVar != null) {
            num = Integer.valueOf(eVar.hashCode());
        } else {
            num = null;
        }
        b2.append(num);
        b2.append(",loaderRecord.path=");
        if (eVar == null || (photoItemViewData2 = eVar.d) == null) {
            str3 = null;
        } else {
            str3 = photoItemViewData2.c;
        }
        b2.append(str3);
        b2.append(",loaderRecord.dataVersion=");
        if (eVar != null) {
            l3 = Long.valueOf(eVar.c);
        }
        b2.append(l3);
        return b2.toString();
    }

    @Override // com.oplus.aiunit.vision.ls4
    public void a(PhotoItemViewData photoItemViewData, int i2, tt4 tt4) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "itemViewData");
        Intrinsics.checkNotNullParameter(tt4, "contentType");
        b(photoItemViewData, i2, tt4);
        String str = photoItemViewData.c;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(tt4, "contentType");
        c cVar = new c(str, i2, tt4);
        e eVar = (e) this.i.remove(cVar);
        kg8.i("AsyncContentFactory", new o(this, str, i2, tt4, photoItemViewData, eVar), 2);
        if (eVar != null) {
            g(eVar);
        }
        this.j.remove(cVar);
    }

    @Override // com.oplus.aiunit.vision.ls4
    @UiThread
    public final void b(PhotoItemViewData photoItemViewData, int i2, tt4 tt4) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "itemViewData");
        Intrinsics.checkNotNullParameter(tt4, "contentType");
        String str = photoItemViewData.c;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(tt4, "contentType");
        e eVar = (e) this.i.get(new c(str, i2, tt4));
        if (eVar != null) {
            kg8.i("AsyncContentFactory", new i(this, str, i2, tt4), 2);
            f fVar = eVar.i;
            if (fVar == null) {
                kg8.P("AsyncContentFactory", null, j.INSTANCE, 2);
            } else {
                this.h.a(fVar);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:121:0x02b7, code lost:
        if (r28.e() == r2.e()) goto L_0x02c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x02c2, code lost:
        if (r28.e() == r2.e()) goto L_0x02c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0130, code lost:
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0.get((java.lang.Object) "fileSize"), r3.get((java.lang.Object) "fileSize")) != false) goto L_0x0132;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x022a, code lost:
        if (r5.h != null) goto L_0x02c4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x02cc  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x02e9  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x041c  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x0451  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0154  */
    @Override // com.oplus.aiunit.vision.ls4
    @androidx.annotation.UiThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r28, com.oplus.aiunit.vision.etk r29, com.oplus.aiunit.vision.tt4 r30, com.oplus.aiunit.vision.etb r31, boolean r32, com.oplus.aiunit.vision.tv5 r33) {
        /*
        // Method dump skipped, instructions count: 1115
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q91.c(com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData, com.oplus.aiunit.vision.etk, com.oplus.aiunit.vision.tt4, com.oplus.aiunit.vision.etb, boolean, com.oplus.aiunit.vision.tv5):void");
    }

    public final ts4 e(int i2, Context context, tt4 tt4, etb etb, etk etk, qlc qlc, d dVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Integer num;
        boolean z7 = false;
        boolean z8 = true;
        if (tt4 == null || !i9f.a.a(tt4)) {
            z = false;
        } else {
            z = true;
        }
        if (z && ((Boolean) this.o.getValue()).booleanValue()) {
            z7 = true;
        }
        if (Intrinsics.areEqual(tt4, tt4.a.f10501a)) {
            return new q29(context, qlc, this.d, this.e, dVar);
        }
        if (Intrinsics.areEqual(tt4, tt4.l.f10512a)) {
            z2 = true;
        } else {
            z2 = Intrinsics.areEqual(tt4, tt4.e.f10505a);
        }
        if (z2) {
            g gVar = this.g;
            z7m z7m = new z7m(new z7m.a(context, etk.a(), (w42.b) this.k.getValue(), gVar, gVar.d, (o4a) this.l.getValue()), this.b, qlc, this.d, this.e, dVar);
            z7m.k = z7;
            return z7m;
        }
        if (Intrinsics.areEqual(tt4, tt4.k.f10511a)) {
            z3 = true;
        } else {
            z3 = Intrinsics.areEqual(tt4, tt4.d.f10504a);
        }
        if (z3) {
            x8o x8o = new x8o(context, qlc, this.d, this.e, dVar);
            x8o.i = z7;
            return x8o;
        }
        if (Intrinsics.areEqual(tt4, tt4.m.f10513a)) {
            z4 = true;
        } else {
            z4 = Intrinsics.areEqual(tt4, tt4.f.f10506a);
        }
        if (z4) {
            z5 = true;
        } else {
            z5 = Intrinsics.areEqual(tt4, tt4.j.f10510a);
        }
        if (z5) {
            z6 = true;
        } else {
            z6 = Intrinsics.areEqual(tt4, tt4.b.f10502a);
        }
        if (z6) {
            return new qj(context, qlc, this.d, this.e, dVar);
        }
        if (!Intrinsics.areEqual(tt4, tt4.g.f10507a)) {
            z8 = Intrinsics.areEqual(tt4, tt4.c.f10503a);
        }
        if (z8) {
            Lifecycle lifecycle = this.b;
            Function2<Integer, Integer, Integer> function2 = this.f;
            if (function2 != null) {
                num = function2.invoke(Integer.valueOf(etk.b()), Integer.valueOf(i2));
            } else {
                num = null;
            }
            r5m r5m = new r5m(context, lifecycle, 5, false, num, null, qlc, this.d, this.e, dVar);
            r5m.m = z7;
            return r5m;
        } else if (!(tt4 instanceof tt4.h)) {
            return new u67(qlc, this.d, this.e, dVar);
        } else {
            tt4.h hVar = (tt4.h) tt4;
            return new zxd(qlc, this.d, this.e, e(i2, context, hVar.f10508a, etb, etk, qlc, dVar), e(i2, context, hVar.b, etb, etk, qlc, dVar), etb, dVar);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001d, code lost:
        if (com.oplus.aiunit.vision.vlc.r(r13) == true) goto L_0x0021;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0067  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(com.oplus.aiunit.vision.q91.e r12, com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r13) {
        /*
            r11 = this;
            android.graphics.drawable.Drawable r0 = r12.h
            if (r0 == 0) goto L_0x0092
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.e9m
            if (r1 == 0) goto L_0x0092
            boolean r1 = com.oplus.aiunit.vision.h01.a()
            if (r1 != 0) goto L_0x0026
            com.oplus.aiunit.vision.qlc r13 = r13.f14564a
            boolean r1 = r13 instanceof com.oplus.aiunit.vision.qlc
            if (r1 == 0) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r13 = 0
        L_0x0016:
            if (r13 == 0) goto L_0x0020
            boolean r13 = com.oplus.aiunit.vision.vlc.r(r13)
            r1 = 1
            if (r13 != r1) goto L_0x0020
            goto L_0x0021
        L_0x0020:
            r1 = 0
        L_0x0021:
            if (r1 == 0) goto L_0x0026
            com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$ProgressiveDisplayType r13 = com.oplus.gallery.photopager.renderer.content.tile.TileDrawable.ProgressiveDisplayType.PROGRESSIVE_NOT_PREPARE
            goto L_0x0028
        L_0x0026:
            com.oplus.gallery.photopager.renderer.content.tile.TileDrawable$ProgressiveDisplayType r13 = com.oplus.gallery.photopager.renderer.content.tile.TileDrawable.ProgressiveDisplayType.PROGRESSIVE_ONLY_PART_VISIBLE
        L_0x0028:
            r5 = r13
            boolean r13 = r0 instanceof com.oplus.aiunit.vision.ct9
            kotlin.Lazy r1 = r11.n
            kotlin.Lazy r2 = r11.m
            r9 = 2
            java.lang.String r10 = "AsyncContentFactory"
            com.oplus.aiunit.vision.q91$g r11 = r11.g
            if (r13 == 0) goto L_0x0067
            r13 = r0
            com.oplus.aiunit.vision.e9m r13 = (com.oplus.aiunit.vision.e9m) r13
            com.oplus.aiunit.vision.c7m r13 = r13.w
            androidx.core.graphics.Insets r3 = r11.b
            java.lang.Object r11 = r2.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r6 = r11.booleanValue()
            java.lang.Object r11 = r1.getValue()
            java.lang.Number r11 = (java.lang.Number) r11
            int r4 = r11.intValue()
            com.oplus.aiunit.vision.ct9 r0 = (com.oplus.aiunit.vision.ct9) r0
            android.graphics.Bitmap r7 = r0.E
            com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack r8 = r0.F
            com.oplus.aiunit.vision.ct9 r11 = new com.oplus.aiunit.vision.ct9
            r1 = r11
            r2 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            com.oplus.aiunit.vision.z91 r13 = new com.oplus.aiunit.vision.z91
            r13.<init>(r11)
            com.oplus.aiunit.vision.kg8.i(r10, r13, r9)
            goto L_0x0090
        L_0x0067:
            com.oplus.aiunit.vision.e9m r0 = (com.oplus.aiunit.vision.e9m) r0
            com.oplus.aiunit.vision.c7m r13 = r0.w
            androidx.core.graphics.Insets r3 = r11.b
            java.lang.Object r11 = r2.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r6 = r11.booleanValue()
            java.lang.Object r11 = r1.getValue()
            java.lang.Number r11 = (java.lang.Number) r11
            int r4 = r11.intValue()
            com.oplus.aiunit.vision.e9m r11 = new com.oplus.aiunit.vision.e9m
            r1 = r11
            r2 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            com.oplus.aiunit.vision.aa1 r13 = new com.oplus.aiunit.vision.aa1
            r13.<init>(r11)
            com.oplus.aiunit.vision.kg8.i(r10, r13, r9)
        L_0x0090:
            r12.h = r11
        L_0x0092:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.q91.j(com.oplus.aiunit.vision.q91$e, com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData):void");
    }

    @Override // com.oplus.aiunit.vision.ls4
    @UiThread
    public void release() {
        LinkedHashMap linkedHashMap;
        kg8.i("AsyncContentFactory", n.INSTANCE, 2);
        LinkedHashMap linkedHashMap2 = this.i;
        Iterator it = linkedHashMap2.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            linkedHashMap = this.j;
            if (!hasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            g((e) entry.getValue());
            linkedHashMap.remove((c) entry.getKey());
        }
        linkedHashMap2.clear();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            f((Drawable) entry2.getValue());
        }
        linkedHashMap.clear();
        ((w42.b) this.k.getValue()).a();
        o4a o4a = (o4a) this.l.getValue();
        if (o4a != null) {
            o4a.destroy();
        }
    }

    public /* synthetic */ q91(Context context, Function1 function1, iwh iwh, CoroutineScope coroutineScope, g gVar) {
        this(context, null, function1, iwh, coroutineScope, null, gVar, new a());
    }
}
