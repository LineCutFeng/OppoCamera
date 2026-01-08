package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.collection.LruCache;
import com.oplus.aiunit.vision.q91;
import com.oplus.aiunit.vision.tt4;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CShotAsyncContentFactory.kt */
@SuppressLint({"VisibleForTests"})
@SourceDebugExtension({"SMAP\nCShotAsyncContentFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CShotAsyncContentFactory.kt\ncom/oplus/gallery/cshot_page/viewmodel/contentloading/CShotAsyncContentFactory\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n215#2,2:137\n215#2,2:139\n1#3:141\n*S KotlinDebug\n*F\n+ 1 CShotAsyncContentFactory.kt\ncom/oplus/gallery/cshot_page/viewmodel/contentloading/CShotAsyncContentFactory\n*L\n119#1:137,2\n124#1:139,2\n*E\n"})
/* loaded from: classes8.dex */
public final class hn2 extends q91 {
    public final LinkedHashMap p = new LinkedHashMap();
    public final LruCache<q91.c, Drawable> q = new LruCache<>(11);

    /* compiled from: CShotAsyncContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ tt4 $contentType;
        final /* synthetic */ String $id;
        final /* synthetic */ int $sizeType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, int i, tt4 tt4) {
            super(0);
            this.$id = str;
            this.$sizeType = i;
            this.$contentType = tt4;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[releaseLoadedDrawable] remove one shot content by key: {id: " + this.$id + ", sizeType: " + this.$sizeType + ", contentType: " + this.$contentType + '}';
        }
    }

    /* compiled from: CShotAsyncContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ q91.c $loaderKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(q91.c cVar) {
            super(0);
            this.$loaderKey = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startLoadDrawable] one shot content cache is valid, use cached drawable for " + this.$loaderKey;
        }
    }

    /* compiled from: CShotAsyncContentFactory.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ q91.c $loaderKey;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(q91.c cVar) {
            super(0);
            this.$loaderKey = cVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startLoadDrawable] content cache is valid, use cached drawable for " + this.$loaderKey;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hn2(Context context, Function1 function1, iwh iwh, CoroutineScope coroutineScope, q91.g gVar) {
        super(context, function1, iwh, coroutineScope, gVar);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function1, "mediaItemGetter");
        Intrinsics.checkNotNullParameter(iwh, "workSession");
        Intrinsics.checkNotNullParameter(coroutineScope, "workScope");
        Intrinsics.checkNotNullParameter(gVar, "tileLoaderConfig");
    }

    public static void k(hn2 hn2, f5m f5m, String str, int i) {
        tt4.g gVar = tt4.g.f10507a;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(gVar, "contentType");
        hn2.p.put(new q91.c(str, i, gVar), f5m);
    }

    @Override // com.oplus.aiunit.vision.q91, com.oplus.aiunit.vision.ls4
    public final void a(PhotoItemViewData photoItemViewData, int i, tt4 tt4) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "itemViewData");
        Intrinsics.checkNotNullParameter(tt4, "contentType");
        String str = photoItemViewData.c;
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(tt4, "contentType");
        q91.c cVar = new q91.c(str, i, tt4);
        Drawable drawable = (Drawable) this.p.remove(cVar);
        kg8.i("CShotAsyncContentFactory", new a(str, i, tt4), 2);
        if (drawable != null) {
            xv5.e(drawable);
        }
        Drawable remove = this.q.remove(cVar);
        if (remove != null) {
            xv5.e(remove);
        }
        super.a(photoItemViewData, i, tt4);
    }

    @Override // com.oplus.aiunit.vision.q91, com.oplus.aiunit.vision.ls4
    public final void c(PhotoItemViewData photoItemViewData, etk etk, tt4 tt4, etb etb, boolean z, tv5 tv5) {
        Intrinsics.checkNotNullParameter(photoItemViewData, "itemViewData");
        Intrinsics.checkNotNullParameter(etk, "sizeType");
        Intrinsics.checkNotNullParameter(tt4, "contentType");
        Intrinsics.checkNotNullParameter(tv5, "drawableCallback");
        String str = photoItemViewData.c;
        int b2 = etk.b();
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(tt4, "contentType");
        q91.c cVar = new q91.c(str, b2, tt4);
        Drawable drawable = (Drawable) this.p.remove(cVar);
        if (drawable == null || !xv5.d(drawable)) {
            Drawable drawable2 = this.q.get(cVar);
            if (drawable2 == null || !xv5.d(drawable2)) {
                super.c(photoItemViewData, etk, tt4, etb, z, new tv5(this, cVar) { // from class: com.oplus.aiunit.vision.gn2
                    public final /* synthetic */ hn2 b;
                    public final /* synthetic */ q91.c c;

                    {
                        this.b = r2;
                        this.c = r3;
                    }

                    @Override // com.oplus.aiunit.vision.tv5
                    public final void a(Drawable drawable3) {
                        tv5 tv52 = tv5.this;
                        Intrinsics.checkNotNullParameter(tv52, "$drawableCallback");
                        hn2 hn2 = this.b;
                        Intrinsics.checkNotNullParameter(hn2, "this$0");
                        q91.c cVar2 = this.c;
                        Intrinsics.checkNotNullParameter(cVar2, "$loaderKey");
                        if (drawable3 != null) {
                            hn2.q.put(cVar2, drawable3);
                        }
                        tv52.a(drawable3);
                    }
                });
                return;
            }
            kg8.i("CShotAsyncContentFactory", new c(cVar), 2);
            tv5.a(drawable2);
            return;
        }
        kg8.i("CShotAsyncContentFactory", new b(cVar), 2);
        tv5.a(drawable);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0024, code lost:
        if ((!com.oplus.aiunit.vision.xv5.c(r2)) == true) goto L_0x0028;
     */
    @Override // com.oplus.aiunit.vision.q91, com.oplus.aiunit.vision.ls4
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void release() {
        /*
            r5 = this;
            java.util.LinkedHashMap r0 = r5.p
            java.util.Set r1 = r0.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x000a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x002e
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            if (r2 == 0) goto L_0x0027
            boolean r3 = com.oplus.aiunit.vision.xv5.c(r2)
            r4 = 1
            r3 = r3 ^ r4
            if (r3 != r4) goto L_0x0027
            goto L_0x0028
        L_0x0027:
            r4 = 0
        L_0x0028:
            if (r4 == 0) goto L_0x000a
            com.oplus.aiunit.vision.xv5.e(r2)
            goto L_0x000a
        L_0x002e:
            r0.clear()
            androidx.collection.LruCache<com.oplus.aiunit.vision.q91$c, android.graphics.drawable.Drawable> r0 = r5.q
            java.util.Map r1 = r0.snapshot()
            java.lang.String r2 = "snapshot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0045:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0060
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            if (r2 == 0) goto L_0x0045
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.oplus.aiunit.vision.xv5.e(r2)
            goto L_0x0045
        L_0x0060:
            r0.evictAll()
            super.release()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.hn2.release():void");
    }
}
