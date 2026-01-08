package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.preference.PreferenceManager;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.google.gson.reflect.TypeToken;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.gallery.videoeditorpage.resource.room.bean.Item;
import com.oplus.gallery.videoeditorpage.resource.util.ErrorCode;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: BaseResourceManager.kt */
@SourceDebugExtension({"SMAP\nBaseResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/base/BaseResourceManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,714:1\n1855#2,2:715\n766#2:717\n857#2,2:718\n1549#2:720\n1620#2,3:721\n1855#2,2:724\n1855#2,2:726\n1855#2,2:728\n1549#2:730\n1620#2,3:731\n1855#2,2:734\n1855#2,2:738\n1855#2,2:740\n29#3:736\n81#4:737\n*S KotlinDebug\n*F\n+ 1 BaseResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/base/BaseResourceManager\n*L\n268#1:715,2\n272#1:717\n272#1:718,2\n294#1:720\n294#1:721,3\n325#1:724,2\n326#1:726,2\n327#1:728,2\n329#1:730\n329#1:731,3\n343#1:734,2\n646#1:738,2\n417#1:740,2\n410#1:736\n410#1:737\n*E\n"})
/* loaded from: classes11.dex */
public abstract class bv1<ITEM extends Item> {
    public static final b Companion = new b();
    private static final String DEFAULT_VERSION_NAME = "none";
    private static final String HTTPS_PREFIX = "https";
    public static final int MAX_PROGRESS = 100;
    private static final String RESOURCE_ROOT_DIRECTORY = "resource";
    private static final String TAG = "BaseResourceManager";
    private Context context;
    private volatile boolean isReleased;
    private final Map<String, ITEM> itemsMap = new LinkedHashMap();
    private final HashMap<d<ITEM>, c<ITEM>> downloadItemMap = new HashMap<>();
    private final HashMap<d<ITEM>, c<ITEM>> retryDownloadItems = new HashMap<>();

    /* compiled from: BaseResourceManager.kt */
    /* loaded from: classes11.dex */
    public static final class a<ITEM> {

        /* renamed from: a  reason: collision with root package name */
        public final List<ITEM> f2531a;
        public final List<ITEM> b;
        public final List<Pair<ITEM, ITEM>> c;
        public final List<ITEM> d;

        public a(ArrayList arrayList, List list, ArrayList arrayList2, ArrayList arrayList3) {
            Intrinsics.checkNotNullParameter(arrayList, "addedItems");
            Intrinsics.checkNotNullParameter(list, "removedItems");
            Intrinsics.checkNotNullParameter(arrayList2, "updatedItems");
            Intrinsics.checkNotNullParameter(arrayList3, "sameItems");
            this.f2531a = arrayList;
            this.b = list;
            this.c = arrayList2;
            this.d = arrayList3;
        }

        public final boolean a() {
            if ((!this.f2531a.isEmpty()) || (!this.b.isEmpty()) || (!this.c.isEmpty())) {
                return true;
            }
            return false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f2531a, aVar.f2531a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.d.hashCode() + ra3.a(this.c, ra3.a(this.b, this.f2531a.hashCode() * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Change(addedItems=");
            sb.append(this.f2531a);
            sb.append(", removedItems=");
            sb.append(this.b);
            sb.append(", updatedItems=");
            sb.append(this.c);
            sb.append(", sameItems=");
            return irl.a(sb, this.d, ')');
        }
    }

    /* compiled from: BaseResourceManager.kt */
    /* loaded from: classes11.dex */
    public static final class b {
    }

    /* compiled from: BaseResourceManager.kt */
    /* loaded from: classes11.dex */
    public static final class c<ITEM extends Item> {

        /* renamed from: a  reason: collision with root package name */
        public final List<oae<ITEM>> f2532a;
        public final String b;

        public c(ArrayList arrayList, String str) {
            Intrinsics.checkNotNullParameter(arrayList, "listeners");
            this.f2532a = arrayList;
            this.b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f2532a, cVar.f2532a) && Intrinsics.areEqual(this.b, cVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f2532a.hashCode() * 31;
            String str = this.b;
            if (str == null) {
                i = 0;
            } else {
                i = str.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DownloadItem(listeners=");
            sb.append(this.f2532a);
            sb.append(", tag=");
            return q15.a(sb, this.b, ')');
        }
    }

    /* compiled from: BaseResourceManager.kt */
    /* loaded from: classes11.dex */
    public static final class d<ITEM extends Item> {

        /* renamed from: a  reason: collision with root package name */
        public final ITEM f2533a;
        public final String b;
        public final String c;

        public d(ITEM item, String str, String str2) {
            Intrinsics.checkNotNullParameter(item, MapController.ITEM_LAYER_TAG);
            Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
            Intrinsics.checkNotNullParameter(str2, "filePath");
            this.f2533a = item;
            this.b = str;
            this.c = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (Intrinsics.areEqual(this.f2533a.getItemUniqueId(), dVar.f2533a.getItemUniqueId()) && Intrinsics.areEqual(this.b, dVar.b) && Intrinsics.areEqual(this.c, dVar.c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.c.hashCode() + nl.b(this.b, this.f2533a.getItemUniqueId().hashCode() * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("DownloadKey(item=");
            sb.append(this.f2533a);
            sb.append(", url=");
            sb.append(this.b);
            sb.append(", filePath=");
            return q15.a(sb, this.c, ')');
        }
    }

    /* compiled from: BaseResourceManager.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ String $assetPath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.$assetPath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "copyAssetsToInternalStorage fileName isNullOrEmpty, assetPath:" + this.$assetPath;
        }
    }

    /* compiled from: BaseResourceManager.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ String $assetPath;
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Throwable th, String str) {
            super(0);
            this.$it = th;
            this.$assetPath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "copyAssetsToInternalStorage failed:" + this.$it + ", assetPath:" + this.$assetPath;
        }
    }

    /* compiled from: BaseResourceManager.kt */
    /* JADX WARN: Incorrect field signature: TITEM; */
    @SourceDebugExtension({"SMAP\nBaseResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/base/BaseResourceManager$downloadNormal$2$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,714:1\n1855#2,2:715\n1855#2,2:717\n*S KotlinDebug\n*F\n+ 1 BaseResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/base/BaseResourceManager$downloadNormal$2$2\n*L\n427#1:715,2\n440#1:717,2\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class g implements x41<tt7> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ bv1<ITEM> f2534a;
        public final /* synthetic */ d<ITEM> b;
        public final /* synthetic */ Item c;
        public final /* synthetic */ String d;

        public g(bv1<ITEM> bv1, d<ITEM> dVar, ITEM item, String str) {
            this.f2534a = bv1;
            this.b = dVar;
            this.c = item;
            this.d = str;
        }

        @Override // com.oplus.aiunit.vision.x41
        public final void onFailed(int i, String str) {
            List<oae<ITEM>> list;
            StringBuilder b = s13.b("downloadNormal.onFailed code:", i, ", msg:", str, ", url:");
            b.append(this.d);
            kg8.l(bv1.TAG, 3, b.toString(), null);
            HashMap hashMap = ((bv1) this.f2534a).downloadItemMap;
            bv1<ITEM> bv1 = this.f2534a;
            Object obj = this.b;
            Item item = this.c;
            synchronized (hashMap) {
                c cVar = (c) ((bv1) bv1).downloadItemMap.remove(obj);
                if (!(cVar == null || (list = cVar.f2532a) == null)) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ((oae) it.next()).onError(bv1.rtnCodeToErrorCode(i), item);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.x41
        public final void onSuccess(tt7 tt7) {
            List<oae<ITEM>> list;
            tt7 tt72 = tt7;
            HashMap hashMap = ((bv1) this.f2534a).downloadItemMap;
            bv1<ITEM> bv1 = this.f2534a;
            Object obj = this.b;
            Item item = this.c;
            synchronized (hashMap) {
                c cVar = (c) ((bv1) bv1).downloadItemMap.remove(obj);
                if (!(cVar == null || (list = cVar.f2532a) == null)) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        oae oae = (oae) it.next();
                        if (tt72 == null) {
                            oae.onError(ErrorCode.DOWNLOAD_FILE_FAIL, item);
                        } else {
                            oae.onFinish(item);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    /* compiled from: BaseResourceManager.kt */
    /* loaded from: classes11.dex */
    public static final class h extends Lambda implements Function1<d<ITEM>, c<ITEM>> {
        final /* synthetic */ Ref.ObjectRef<String> $requestTag;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(Ref.ObjectRef<String> objectRef) {
            super(1);
            this.$requestTag = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((d) ((d) obj));
        }

        public final c<ITEM> invoke(d<ITEM> dVar) {
            Intrinsics.checkNotNullParameter(dVar, "it");
            return new c<>(new ArrayList(), this.$requestTag.element);
        }
    }

    /* compiled from: BaseResourceManager.kt */
    /* loaded from: classes11.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ List<ITEM> $list;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends ITEM extends com.oplus.gallery.videoeditorpage.resource.room.bean.Item> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(List<? extends ITEM> list) {
            super(0);
            this.$list = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$list, new StringBuilder("handleListRefresh, size:"));
        }
    }

    /* compiled from: BaseResourceManager.kt */
    /* JADX WARN: Incorrect field signature: TITEM; */
    /* loaded from: classes11.dex */
    public static final class j extends Lambda implements Function0<Unit> {
        final /* synthetic */ Item $item;
        final /* synthetic */ oae<ITEM> $listener;
        final /* synthetic */ bv1<ITEM> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.vision.oae<? super ITEM extends com.oplus.gallery.videoeditorpage.resource.room.bean.Item> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(bv1<ITEM> bv1, ITEM item, oae<? super ITEM> oae) {
            super(0);
            this.this$0 = bv1;
            this.$item = item;
            this.$listener = oae;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.onLoadFile(this.$item, this.$listener);
        }
    }

    /* compiled from: BaseResourceManager.kt */
    /* JADX WARN: Incorrect field signature: TITEM; */
    /* loaded from: classes11.dex */
    public static final class k extends Lambda implements Function0<Unit> {
        final /* synthetic */ Item $item;
        final /* synthetic */ oae<ITEM> $listener;
        final /* synthetic */ bv1<ITEM> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.vision.oae<? super ITEM extends com.oplus.gallery.videoeditorpage.resource.room.bean.Item> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(bv1<ITEM> bv1, ITEM item, oae<? super ITEM> oae) {
            super(0);
            this.this$0 = bv1;
            this.$item = item;
            this.$listener = oae;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.onLoadIcon(this.$item, this.$listener);
        }
    }

    /* compiled from: BaseResourceManager.kt */
    @DebugMetadata(c = "com.oplus.gallery.videoeditorpage.resource.base.BaseResourceManager$loadList$1", f = "BaseResourceManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBaseResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/base/BaseResourceManager$loadList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,714:1\n766#2:715\n857#2,2:716\n766#2:718\n857#2,2:719\n*S KotlinDebug\n*F\n+ 1 BaseResourceManager.kt\ncom/oplus/gallery/videoeditorpage/resource/base/BaseResourceManager$loadList$1\n*L\n106#1:715\n106#1:716,2\n107#1:718\n107#1:719,2\n*E\n"})
    /* loaded from: classes11.dex */
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ nae<ITEM> $listener;
        final /* synthetic */ boolean $requestNetwork;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ bv1<ITEM> this$0;

        /* compiled from: BaseResourceManager.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $requestNetwork;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(0);
                this.$requestNetwork = z;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "loadList requestNetwork:" + this.$requestNetwork;
            }
        }

        /* compiled from: BaseResourceManager.kt */
        /* loaded from: classes11.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Ref.ObjectRef<List<ITEM>> $builtinList;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref.ObjectRef<List<ITEM>> objectRef) {
                super(0);
                this.$builtinList = objectRef;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: T */
            /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: T */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("loadList builtinList size:");
                nd5.a((List) this.$builtinList.element, sb, " networkList size:");
                return dic.a((List) this.$builtinList.element, sb);
            }
        }

        /* compiled from: BaseResourceManager.kt */
        /* loaded from: classes11.dex */
        public static final class c extends nqk<ITEM> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ nae<ITEM> f2535a;
            public final /* synthetic */ List<ITEM> b;
            public final /* synthetic */ List<ITEM> c;
            public final /* synthetic */ Ref.ObjectRef<List<ITEM>> d;
            public final /* synthetic */ bv1<ITEM> e;

            /* compiled from: BaseResourceManager.kt */
            /* loaded from: classes11.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ List<ITEM> $allList;
                final /* synthetic */ List<ITEM> $items;
                final /* synthetic */ List<ITEM> $networkList;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends ITEM extends com.oplus.gallery.videoeditorpage.resource.room.bean.Item> */
                /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends ITEM extends com.oplus.gallery.videoeditorpage.resource.room.bean.Item> */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(List<? extends ITEM> list, List<? extends ITEM> list2, List<ITEM> list3) {
                    super(0);
                    this.$items = list;
                    this.$networkList = list2;
                    this.$allList = list3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("onLoadFinish loadList items:");
                    nd5.a(this.$items, sb, " networkList:");
                    nd5.a(this.$networkList, sb, " allList:");
                    return dic.a(this.$allList, sb);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(nae nae, ArrayList arrayList, ArrayList arrayList2, Ref.ObjectRef objectRef, bv1 bv1) {
                super(nae);
                this.f2535a = nae;
                this.b = arrayList;
                this.c = arrayList2;
                this.d = objectRef;
                this.e = bv1;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<ITEM> */
            /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: T */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.oplus.aiunit.vision.nqk, com.oplus.aiunit.vision.nae
            public final void onLoadFinish(List<? extends ITEM> list) {
                Intrinsics.checkNotNullParameter(list, "items");
                List<ITEM> list2 = this.b;
                boolean areEqual = Intrinsics.areEqual(list, list2);
                nae<ITEM> nae = this.f2535a;
                List<ITEM> list3 = this.c;
                if (!areEqual) {
                    list3.clear();
                    list3.addAll((Collection) this.d.element);
                    list3.addAll(list);
                    this.e.handleListRefresh(list3, nae);
                }
                kg8.c(bv1.TAG, 3, new a(list, list2, list3));
                if (nae != 0) {
                    nae.onLoadFinish(list3);
                }
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.oplus.aiunit.vision.nae<? super ITEM extends com.oplus.gallery.videoeditorpage.resource.room.bean.Item> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(bv1<ITEM> bv1, nae<? super ITEM> nae, boolean z, Continuation<? super l> continuation) {
            super(2, continuation);
            this.this$0 = bv1;
            this.$listener = nae;
            this.$requestNetwork = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            l lVar = new l(this.this$0, this.$listener, this.$requestNetwork, continuation);
            lVar.L$0 = obj;
            return lVar;
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r10v12, types: [java.util.List, T] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                if (r0 != 0) goto L_0x00bc
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                kotlinx.coroutines.CoroutineScope r10 = (kotlinx.coroutines.CoroutineScope) r10
                com.oplus.aiunit.vision.bv1$l$a r10 = new com.oplus.aiunit.vision.bv1$l$a
                boolean r0 = r9.$requestNetwork
                r10.<init>(r0)
                java.lang.String r0 = "BaseResourceManager"
                r1 = 3
                com.oplus.aiunit.vision.kg8.c(r0, r1, r10)
                com.oplus.aiunit.vision.bv1<ITEM> r10 = r9.this$0
                com.oplus.aiunit.vision.cv1 r10 = r10.getResourceStorage()
                java.util.List r10 = r10.c()
                if (r10 != 0) goto L_0x0033
                com.oplus.aiunit.vision.nae<ITEM> r9 = r9.$listener
                if (r9 == 0) goto L_0x0030
                com.oplus.gallery.videoeditorpage.resource.util.ErrorCode r10 = com.oplus.gallery.videoeditorpage.resource.util.ErrorCode.DATABASE_QUERY_ERROR
                r9.onError(r10)
            L_0x0030:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            L_0x0033:
                kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
                r4.<init>()
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                java.util.Iterator r3 = r10.iterator()
            L_0x0043:
                boolean r5 = r3.hasNext()
                if (r5 == 0) goto L_0x005a
                java.lang.Object r5 = r3.next()
                r6 = r5
                com.oplus.gallery.videoeditorpage.resource.room.bean.Item r6 = (com.oplus.gallery.videoeditorpage.resource.room.bean.Item) r6
                boolean r6 = r6.isBuiltin()
                if (r6 == 0) goto L_0x0043
                r2.add(r5)
                goto L_0x0043
            L_0x005a:
                r4.element = r2
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.Iterator r10 = r10.iterator()
            L_0x0065:
                boolean r2 = r10.hasNext()
                if (r2 == 0) goto L_0x007e
                java.lang.Object r2 = r10.next()
                r3 = r2
                com.oplus.gallery.videoeditorpage.resource.room.bean.Item r3 = (com.oplus.gallery.videoeditorpage.resource.room.bean.Item) r3
                boolean r3 = r3.isBuiltin()
                r3 = r3 ^ 1
                if (r3 == 0) goto L_0x0065
                r6.add(r2)
                goto L_0x0065
            L_0x007e:
                com.oplus.aiunit.vision.bv1$l$b r10 = new com.oplus.aiunit.vision.bv1$l$b
                r10.<init>(r4)
                com.oplus.aiunit.vision.kg8.c(r0, r1, r10)
                com.oplus.aiunit.vision.bv1<ITEM> r10 = r9.this$0
                T r0 = r4.element
                java.util.List r0 = (java.util.List) r0
                java.util.List r10 = com.oplus.aiunit.vision.bv1.access$tryLoadBuiltinList(r10, r0)
                r4.element = r10
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                T r10 = r4.element
                java.util.Collection r10 = (java.util.Collection) r10
                r3.addAll(r10)
                r3.addAll(r6)
                com.oplus.aiunit.vision.bv1<ITEM> r10 = r9.this$0
                com.oplus.aiunit.vision.nae<ITEM> r0 = r9.$listener
                com.oplus.aiunit.vision.bv1.access$handleListRefresh(r10, r3, r0)
                com.oplus.aiunit.vision.bv1<ITEM> r10 = r9.this$0
                boolean r7 = r9.$requestNetwork
                com.oplus.aiunit.vision.bv1$l$c r8 = new com.oplus.aiunit.vision.bv1$l$c
                com.oplus.aiunit.vision.nae<ITEM> r1 = r9.$listener
                r0 = r8
                r2 = r6
                r5 = r10
                r0.<init>(r1, r2, r3, r4, r5)
                com.oplus.aiunit.vision.bv1.access$tryLoadNetworkList(r10, r7, r6, r8)
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            L_0x00bc:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bv1.l.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: BaseResourceManager.kt */
    /* JADX WARN: Incorrect field signature: TITEM; */
    /* loaded from: classes11.dex */
    public static final class m extends Lambda implements Function0<Unit> {
        final /* synthetic */ Item $item;
        final /* synthetic */ oae<ITEM> $listener;
        final /* synthetic */ bv1<ITEM> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.oplus.aiunit.vision.oae<? super ITEM extends com.oplus.gallery.videoeditorpage.resource.room.bean.Item> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(bv1<ITEM> bv1, ITEM item, oae<? super ITEM> oae) {
            super(0);
            this.this$0 = bv1;
            this.$item = item;
            this.$listener = oae;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            this.this$0.onLoadTextTranslate(this.$item, this.$listener);
        }
    }

    /* compiled from: BaseResourceManager.kt */
    /* loaded from: classes11.dex */
    public static final class n extends nqk<ITEM> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ nae<ITEM> f2536a;
        public final /* synthetic */ bv1<ITEM> b;
        public final /* synthetic */ List<ITEM> c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(bv1 bv1, List list, nae nae) {
            super(nae);
            this.f2536a = nae;
            this.b = bv1;
            this.c = list;
        }

        @Override // com.oplus.aiunit.vision.nqk, com.oplus.aiunit.vision.nae
        public final void onLoadFinish(List<? extends ITEM> list) {
            Intrinsics.checkNotNullParameter(list, "items");
            List<ITEM> list2 = this.c;
            bv1<ITEM> bv1 = this.b;
            a detectListChange = bv1.detectListChange(list, list2);
            if (detectListChange.a() && bi8.m) {
                kg8.b(bv1.TAG, 3, "loadList network list has changed:" + list);
            }
            bv1.onNetworkListChanged(detectListChange.f2531a, detectListChange.b, detectListChange.c);
            bv1.updateDataToDB(detectListChange, true);
            this.f2536a.onLoadFinish(bv1.getFinalSaveList(list, detectListChange));
        }
    }

    public bv1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
    }

    /* access modifiers changed from: private */
    public final a<ITEM> detectListChange(List<? extends ITEM> list, List<? extends ITEM> list2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            Item item = (Item) it.next();
            String itemUniqueId = item.getItemUniqueId();
            Intrinsics.checkNotNullExpressionValue(itemUniqueId, "getItemUniqueId(...)");
            linkedHashMap.put(itemUniqueId, item);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            Item item2 = (Item) obj;
            Item item3 = (Item) linkedHashMap.remove(item2.getItemUniqueId());
            if (item3 != null) {
                if (Intrinsics.areEqual(item3.getItemVersion(), item2.getItemVersion())) {
                    arrayList.add(item3);
                } else {
                    arrayList2.add(new Pair(item2, item3));
                }
            }
            if (item3 == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList3.add(obj);
            }
        }
        return new a<>(arrayList3, CollectionsKt.toList(linkedHashMap.values()), arrayList2, arrayList);
    }

    public static /* synthetic */ String downloadNormal$default(bv1 bv1, Item item, String str, String str2, oae oae, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 16) != 0) {
                z = true;
            }
            return bv1.downloadNormal(item, str, str2, oae, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: downloadNormal");
    }

    /* access modifiers changed from: private */
    public static final void downloadNormal$lambda$22$lambda$17(bv1 bv1, d dVar, Item item, long j2, long j3, boolean z) {
        List<oae<ITEM>> list;
        Intrinsics.checkNotNullParameter(bv1, "this$0");
        Intrinsics.checkNotNullParameter(dVar, "$downloadKey");
        Intrinsics.checkNotNullParameter(item, "$item");
        if (j3 != 0) {
            synchronized (bv1.downloadItemMap) {
                int i2 = (int) (((((float) j2) * 1.0f) / ((float) j3)) * ((float) 100));
                c<ITEM> cVar = bv1.downloadItemMap.get(dVar);
                if (!(cVar == null || (list = cVar.f2532a) == null)) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ((oae) it.next()).onProgress(i2, item);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final c downloadNormal$lambda$22$lambda$21$lambda$20$lambda$18(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        return (c) function1.invoke(obj);
    }

    private final String getBuiltinUpdateKey() {
        return "key_builtin_update_" + getBusinessKey();
    }

    /* access modifiers changed from: private */
    public final List<ITEM> getFinalSaveList(List<? extends ITEM> list, a<ITEM> aVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ITEM item : aVar.f2531a) {
            String itemUniqueId = item.getItemUniqueId();
            Intrinsics.checkNotNullExpressionValue(itemUniqueId, "getItemUniqueId(...)");
            linkedHashMap.put(itemUniqueId, item);
        }
        Iterator<T> it = aVar.c.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String itemUniqueId2 = ((Item) pair.getFirst()).getItemUniqueId();
            Intrinsics.checkNotNullExpressionValue(itemUniqueId2, "getItemUniqueId(...)");
            linkedHashMap.put(itemUniqueId2, pair.getFirst());
        }
        for (ITEM item2 : aVar.d) {
            String itemUniqueId3 = item2.getItemUniqueId();
            Intrinsics.checkNotNullExpressionValue(itemUniqueId3, "getItemUniqueId(...)");
            linkedHashMap.put(itemUniqueId3, item2);
        }
        List<? extends ITEM> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            Item item3 = (Item) it2.next();
            Item item4 = (Item) linkedHashMap.get(item3.getItemUniqueId());
            if (item4 != null) {
                item3 = item4;
            }
            arrayList.add(item3);
        }
        return arrayList;
    }

    private final String getNetworkUpdateKey() {
        return "key_network_update_" + getBusinessKey();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.Map<java.lang.String, ITEM extends com.oplus.gallery.videoeditorpage.resource.room.bean.Item> */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    public final void handleListRefresh(List<? extends ITEM> list, nae<? super ITEM> nae) {
        kg8.c(TAG, 3, new i(list));
        synchronized (this.itemsMap) {
            this.itemsMap.clear();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Item item = (Item) it.next();
                String itemUniqueId = item.getItemUniqueId();
                Intrinsics.checkNotNullExpressionValue(itemUniqueId, "getItemUniqueId(...)");
                this.itemsMap.put(itemUniqueId, item);
            }
            Unit unit = Unit.INSTANCE;
        }
        if (nae != null) {
            nae.onLoadRefresh(list);
        }
    }

    private final boolean inDelayTime() {
        Context context = this.context;
        long j2 = 0;
        try {
            j2 = PreferenceManager.getDefaultSharedPreferences(context).getLong(getNetworkUpdateKey(), 0);
        } catch (Exception unused) {
        }
        if (System.currentTimeMillis() - j2 < TextUtil.ONE_DAY) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.util.List<? extends ITEM extends com.oplus.gallery.videoeditorpage.resource.room.bean.Item> */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    public final List<ITEM> tryLoadBuiltinList(List<? extends ITEM> list) {
        List<ITEM> onLoadBuiltinList;
        if (!checkNeedUpdateBuiltinList() || (onLoadBuiltinList = onLoadBuiltinList()) == null) {
            return list;
        }
        a<ITEM> detectListChange = detectListChange(onLoadBuiltinList, list);
        if (detectListChange.a() && bi8.m) {
            kg8.b(TAG, 3, "tryLoadBuiltinList builtin list has changed:" + onLoadBuiltinList);
        }
        onBuiltinListChanged(detectListChange.f2531a, detectListChange.b, detectListChange.c);
        updateDataToDB(detectListChange, false);
        return getFinalSaveList(onLoadBuiltinList, detectListChange);
    }

    /* access modifiers changed from: private */
    public final void tryLoadNetworkList(boolean z, List<? extends ITEM> list, nae<? super ITEM> nae) {
        if (!z || !checkNeedUpdateNetworkList()) {
            nae.onLoadFinish(list);
        } else if (!vid.d()) {
            nae.onError(ErrorCode.NO_ALLOW_OPEN_NETWORK);
        } else if (!NetworkMonitor.d) {
            nae.onError(ErrorCode.NO_NETWORK);
        } else {
            onLoadNetworkList(new n(this, list, nae));
        }
    }

    /* access modifiers changed from: private */
    public final void updateDataToDB(a<ITEM> aVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        List<ITEM> list = aVar.f2531a;
        List<Pair<ITEM, ITEM>> list2 = aVar.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add((Item) ((Pair) it.next()).getFirst());
        }
        if (!list.isEmpty()) {
            z2 = getResourceStorage().e(list);
        } else {
            z2 = true;
        }
        List<ITEM> list3 = aVar.b;
        if (!(!list3.isEmpty()) || list3.size() == getResourceStorage().a(list3)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!arrayList.isEmpty()) {
            z4 = getResourceStorage().e(arrayList);
        } else {
            z4 = true;
        }
        if (z2 && z3 && z4) {
            if (z) {
                markNetworkListUpdated();
            } else if (!z) {
                markBuiltinListUpdated();
            }
        }
    }

    public final void cancelAllDownloadTask() {
        kg8.b(TAG, 3, "cancelAllDownloadTask");
        removeAllDownloadTask();
        synchronized (this.downloadItemMap) {
            this.retryDownloadItems.putAll(this.downloadItemMap);
            Unit unit = Unit.INSTANCE;
        }
    }

    public boolean checkNeedUpdateBuiltinList() {
        String d2 = m51.d(this.context);
        String e2 = rdn.e(this.context, getBusinessKey(), "none");
        kg8.b(TAG, 3, k03.b("checkBuiltinListChanged. ", d2, " : ", e2));
        if (!TextUtils.equals(e2, d2) || bi8.k) {
            return true;
        }
        return false;
    }

    public boolean checkNeedUpdateNetworkList() {
        if (!inDelayTime() || bi8.l) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036 A[Catch: all -> 0x0077, TryCatch #2 {all -> 0x0077, blocks: (B:3:0x000f, B:5:0x0020, B:6:0x0023, B:8:0x002a, B:14:0x0036, B:16:0x003f, B:20:0x0061, B:17:0x0050, B:19:0x005e, B:18:0x0057), top: B:27:0x000f }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003f A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #2 {all -> 0x0077, blocks: (B:3:0x000f, B:5:0x0020, B:6:0x0023, B:8:0x002a, B:14:0x0036, B:16:0x003f, B:20:0x0061, B:17:0x0050, B:19:0x005e, B:18:0x0057), top: B:27:0x000f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String copyAssetsToInternalStorage(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "BaseResourceManager"
            java.lang.String r1 = "assetPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            java.lang.String r1 = "resourceDir"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            r1 = 4
            r2 = 3
            r3 = 0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch: all -> 0x0077
            com.oplus.aiunit.vision.tt7 r4 = new com.oplus.aiunit.vision.tt7     // Catch: all -> 0x0077
            java.lang.String r9 = r7.getDownloadPath(r9)     // Catch: all -> 0x0077
            r4.<init>(r9)     // Catch: all -> 0x0077
            boolean r9 = r4.e()     // Catch: all -> 0x0077
            if (r9 != 0) goto L_0x0023
            r4.x()     // Catch: all -> 0x0077
        L_0x0023:
            java.lang.String r9 = com.oplus.gallery.standard_lib.file.utils.a.o(r8)     // Catch: all -> 0x0077
            r5 = 0
            if (r9 == 0) goto L_0x0033
            int r6 = r9.length()     // Catch: all -> 0x0077
            if (r6 != 0) goto L_0x0031
            goto L_0x0033
        L_0x0031:
            r6 = r5
            goto L_0x0034
        L_0x0033:
            r6 = 1
        L_0x0034:
            if (r6 == 0) goto L_0x003f
            com.oplus.aiunit.vision.bv1$e r7 = new com.oplus.aiunit.vision.bv1$e     // Catch: all -> 0x0077
            r7.<init>(r8)     // Catch: all -> 0x0077
            com.oplus.aiunit.vision.kg8.s(r0, r2, r3, r7, r1)     // Catch: all -> 0x0077
            return r3
        L_0x003f:
            com.oplus.aiunit.vision.tt7 r6 = new com.oplus.aiunit.vision.tt7     // Catch: all -> 0x0077
            java.io.File r4 = r4.b     // Catch: all -> 0x0077
            r6.<init>(r4, r9)     // Catch: all -> 0x0077
            android.content.Context r7 = r7.context     // Catch: all -> 0x0077
            android.content.res.AssetManager r7 = r7.getAssets()     // Catch: all -> 0x0077
            java.io.InputStream r7 = r7.open(r8)     // Catch: all -> 0x0077
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: all -> 0x0070
            java.io.File r4 = r6.b     // Catch: all -> 0x0070
            r9.<init>(r4)     // Catch: all -> 0x0070
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: all -> 0x0069
            r4 = 2
            kotlin.io.ByteStreamsKt.copyTo$default(r7, r9, r5, r4, r3)     // Catch: all -> 0x0069
            kotlin.io.CloseableKt.closeFinally(r9, r3)     // Catch: all -> 0x0070
            kotlin.io.CloseableKt.closeFinally(r7, r3)     // Catch: all -> 0x0077
            java.lang.String r7 = r6.f()     // Catch: all -> 0x0077
            return r7
        L_0x0069:
            r4 = move-exception
            throw r4     // Catch: all -> 0x006b
        L_0x006b:
            r5 = move-exception
            kotlin.io.CloseableKt.closeFinally(r9, r4)     // Catch: all -> 0x0070
            throw r5     // Catch: all -> 0x0070
        L_0x0070:
            r9 = move-exception
            throw r9     // Catch: all -> 0x0072
        L_0x0072:
            r4 = move-exception
            kotlin.io.CloseableKt.closeFinally(r7, r9)     // Catch: all -> 0x0077
            throw r4     // Catch: all -> 0x0077
        L_0x0077:
            r7 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.Companion
            java.lang.Throwable r7 = com.oplus.aiunit.vision.vp1.c(r7)
            if (r7 == 0) goto L_0x0088
            com.oplus.aiunit.vision.bv1$f r9 = new com.oplus.aiunit.vision.bv1$f
            r9.<init>(r7, r8)
            com.oplus.aiunit.vision.kg8.s(r0, r2, r3, r9, r1)
        L_0x0088:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bv1.copyAssetsToInternalStorage(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [T, java.lang.String] */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00f9, code lost:
        if (r0 == null) goto L_0x0107;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String downloadNormal(ITEM r17, java.lang.String r18, java.lang.String r19, com.oplus.aiunit.vision.oae<? super ITEM> r20, boolean r21) {
        /*
        // Method dump skipped, instructions count: 278
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bv1.downloadNormal(com.oplus.gallery.videoeditorpage.resource.room.bean.Item, java.lang.String, java.lang.String, com.oplus.aiunit.vision.oae, boolean):java.lang.String");
    }

    public final List<ITEM> getAllItems() {
        List<ITEM> list;
        synchronized (this.itemsMap) {
            list = CollectionsKt.toList(this.itemsMap.values());
        }
        return list;
    }

    public abstract String getBuiltinConfigPath();

    public abstract String getBusinessKey();

    public final Context getContext() {
        return this.context;
    }

    public final String getDownloadPath(String str) {
        Intrinsics.checkNotNullParameter(str, "res");
        StringBuilder sb = new StringBuilder();
        sb.append(this.context.getFilesDir().getAbsolutePath());
        String str2 = tt7.c;
        String a2 = fu.a(sb, str2, "resource", str2, str);
        Intrinsics.checkNotNullExpressionValue(a2, "toString(...)");
        return a2;
    }

    public final ITEM getItem(String str) {
        ITEM item;
        Intrinsics.checkNotNullParameter(str, "id");
        synchronized (this.itemsMap) {
            item = this.itemsMap.get(str);
        }
        if (item == null) {
            return getResourceStorage().b(str);
        }
        return item;
    }

    public abstract cv1<ITEM> getResourceStorage();

    public abstract TypeToken<List<ITEM>> getTypeTokenOfListItem();

    public final boolean hasDownloadTask() {
        if (this.downloadItemMap.size() > 0 || this.retryDownloadItems.size() > 0) {
            return true;
        }
        return false;
    }

    public final boolean isReleased() {
        return this.isReleased;
    }

    public final void loadFile(String str, oae<? super ITEM> oae) {
        Intrinsics.checkNotNullParameter(str, "itemUniqueId");
        ITEM item = getItem(str);
        if (item == null) {
            if (oae != null) {
                oae.onError(ErrorCode.ID_INVALID, null);
            }
        } else if (item.isNeedDownloadFile()) {
            fw4.g(null, new j(this, item, oae), 3);
        } else if (oae != null) {
            oae.onFinish(item);
        }
    }

    public final void loadIcon(String str, oae<? super ITEM> oae) {
        Intrinsics.checkNotNullParameter(str, "itemUniqueId");
        ITEM item = getItem(str);
        if (item == null) {
            if (oae != null) {
                oae.onError(ErrorCode.ID_INVALID, null);
            }
        } else if (item.isNeedDownloadIcon()) {
            fw4.g(null, new k(this, item, oae), 3);
        } else if (oae != null) {
            oae.onFinish(item);
        }
    }

    public final void loadList(boolean z, nae<? super ITEM> nae) {
        if (!this.isReleased) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new l(this, nae, z, null), 2, null);
        } else if (nae != null) {
            nae.onError(ErrorCode.CANCEL);
        }
    }

    public final void loadTextTranslate(String str, oae<? super ITEM> oae) {
        Intrinsics.checkNotNullParameter(str, "itemUniqueId");
        ITEM item = getItem(str);
        if (item == null) {
            if (oae != null) {
                oae.onError(ErrorCode.ID_INVALID, null);
            }
        } else if (item.isNeedDownloadTextTranslate()) {
            fw4.g(null, new m(this, item, oae), 3);
        } else if (oae != null) {
            oae.onFinish(item);
        }
    }

    public void markBuiltinListUpdated() {
        String d2 = m51.d(this.context);
        kg8.b(TAG, 3, "updateBuiltinInitStatus.".concat(d2));
        rdn.h(this.context, getBusinessKey(), d2);
    }

    public void markNetworkListUpdated() {
        Context context = this.context;
        String networkUpdateKey = getNetworkUpdateKey();
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putLong(networkUpdateKey, currentTimeMillis);
        edit.commit();
    }

    public void onBuiltinListChanged(List<? extends ITEM> list, List<? extends ITEM> list2, List<? extends Pair<? extends ITEM, ? extends ITEM>> list3) {
        Intrinsics.checkNotNullParameter(list, "newItems");
        Intrinsics.checkNotNullParameter(list2, "removeItems");
        Intrinsics.checkNotNullParameter(list3, "updatedItems");
    }

    public List<ITEM> onLoadBuiltinList() {
        return (List) k71.h(this.context, getBuiltinConfigPath(), getTypeTokenOfListItem().getType());
    }

    public void onLoadFile(ITEM item, oae<? super ITEM> oae) {
        Intrinsics.checkNotNullParameter(item, MapController.ITEM_LAYER_TAG);
        if (oae != null) {
            oae.onFinish(item);
        }
    }

    public void onLoadIcon(ITEM item, oae<? super ITEM> oae) {
        Intrinsics.checkNotNullParameter(item, MapController.ITEM_LAYER_TAG);
        if (oae != null) {
            oae.onFinish(item);
        }
    }

    public void onLoadNetworkList(nae<? super ITEM> nae) {
        if (nae != null) {
            nae.onLoadFinish(CollectionsKt.emptyList());
        }
    }

    public void onLoadTextTranslate(ITEM item, oae<? super ITEM> oae) {
        Intrinsics.checkNotNullParameter(item, MapController.ITEM_LAYER_TAG);
        if (oae != null) {
            oae.onFinish(item);
        }
    }

    public void onNetworkListChanged(List<? extends ITEM> list, List<? extends ITEM> list2, List<? extends Pair<? extends ITEM, ? extends ITEM>> list3) {
        Intrinsics.checkNotNullParameter(list, "newItems");
        Intrinsics.checkNotNullParameter(list2, "removeItems");
        Intrinsics.checkNotNullParameter(list3, "updatedItems");
    }

    public void release() {
        this.isReleased = true;
        removeAllDownloadTask();
    }

    public final void removeAllDownloadTask() {
        synchronized (this.downloadItemMap) {
            for (Map.Entry<d<ITEM>, c<ITEM>> entry : this.downloadItemMap.entrySet()) {
                d<ITEM> key = entry.getKey();
                c<ITEM> value = entry.getValue();
                ihd.c().b(value.b);
                Iterator<T> it = value.f2532a.iterator();
                while (it.hasNext()) {
                    ((oae) it.next()).onError(ErrorCode.CANCEL, key.f2533a);
                }
            }
            this.downloadItemMap.clear();
            this.retryDownloadItems.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void retryAllDownloadTask() {
        kg8.b(TAG, 3, "retryAllDownloadTask");
        synchronized (this.downloadItemMap) {
            if (this.retryDownloadItems.size() <= 0) {
                cancelAllDownloadTask();
            }
            for (Map.Entry<d<ITEM>, c<ITEM>> entry : this.retryDownloadItems.entrySet()) {
                d<ITEM> key = entry.getKey();
                downloadNormal$default(this, key.f2533a, key.b, key.c, (oae) CollectionsKt.firstOrNull((List<? extends Object>) entry.getValue().f2532a), false, 16, null);
            }
            this.retryDownloadItems.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    public final ErrorCode rtnCodeToErrorCode(int i2) {
        if (i2 == -1) {
            return ErrorCode.NO_NETWORK_WHEN_DOWNLOADING;
        }
        if (i2 == 0) {
            return ErrorCode.SUCCESS;
        }
        if (i2 == 2) {
            return ErrorCode.NO_NETWORK;
        }
        if (i2 == 3) {
            return ErrorCode.PARAM_INVALID;
        }
        if (i2 != 4) {
            return ErrorCode.DOWNLOAD_FILE_FAIL;
        }
        return ErrorCode.NOT_PRIVACY_AUTHORIZATION;
    }

    public final void save(ITEM item) {
        Intrinsics.checkNotNullParameter(item, MapController.ITEM_LAYER_TAG);
        getResourceStorage().d(item);
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }
}
