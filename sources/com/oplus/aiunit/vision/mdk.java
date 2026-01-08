package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.fik;
import com.oplus.aiunit.vision.g5a;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.nz1;
import com.oplus.aiunit.vision.tck;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.xck;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumFileResponse;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.sharealbum.bean.QuerySharedAlbumListRequest;
import com.oplus.sharealbum.bean.QuerySharedAlbumListResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumListRepository.kt */
@SourceDebugExtension({"SMAP\nSharedAlbumListRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumListRepository.kt\ncom/oplus/sharealbum/helper/SharedAlbumListRepository\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,252:1\n29#2:253\n81#3:254\n1855#4,2:255\n766#4:257\n857#4,2:258\n1549#4:260\n1620#4,3:261\n766#4:264\n857#4,2:265\n1549#4:267\n1620#4,3:268\n1549#4:271\n1620#4,3:272\n1#5:275\n*S KotlinDebug\n*F\n+ 1 SharedAlbumListRepository.kt\ncom/oplus/sharealbum/helper/SharedAlbumListRepository\n*L\n93#1:253\n93#1:254\n95#1:255,2\n143#1:257\n143#1:258,2\n144#1:260\n144#1:261,3\n177#1:264\n177#1:265,2\n179#1:267\n179#1:268,3\n193#1:271\n193#1:272,3\n*E\n"})
/* loaded from: classes11.dex */
public final class mdk {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f7143a;
    public final ConcurrentLinkedQueue<List<SharedAlbumResponse>> b = new ConcurrentLinkedQueue<>();
    public List<SharedAlbumResponse> c;

    /* compiled from: SharedAlbumListRepository.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    /* compiled from: SharedAlbumListRepository.kt */
    @DebugMetadata(c = "com.oplus.sharealbum.helper.SharedAlbumListRepository$addThumbTask$1", f = "SharedAlbumListRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes11.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ mdk this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(mdk mdk, Continuation<? super b> continuation) {
            super(2, continuation);
            this.this$0 = mdk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.d();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: SharedAlbumListRepository.kt */
    /* loaded from: classes11.dex */
    public static final class c extends Lambda implements Function1<QuerySharedAlbumListResponse, Unit> {
        final /* synthetic */ int $index;
        final /* synthetic */ String $pageSession;
        final /* synthetic */ Function1<QuerySharedAlbumListResponse, Unit> $successCallback;
        final /* synthetic */ mdk this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.sharealbum.bean.QuerySharedAlbumListResponse, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, int i, mdk mdk, Function1<? super QuerySharedAlbumListResponse, Unit> function1) {
            super(1);
            this.$pageSession = str;
            this.$index = i;
            this.this$0 = mdk;
            this.$successCallback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(QuerySharedAlbumListResponse querySharedAlbumListResponse) {
            invoke(querySharedAlbumListResponse);
            return Unit.INSTANCE;
        }

        public final void invoke(QuerySharedAlbumListResponse querySharedAlbumListResponse) {
            List<SharedAlbumResponse> album;
            g5a.e n8;
            String fileId;
            boolean z = true;
            if ((this.$pageSession.length() == 0) && this.$index == 0) {
                this.this$0.getClass();
                ld5.a aVar = new ld5.a();
                aVar.f6623a = 0;
                aVar.b = 28;
                new ld5(aVar).a();
            }
            if (!(querySharedAlbumListResponse == null || (album = querySharedAlbumListResponse.getAlbum()) == null)) {
                this.this$0.getClass();
                if (!album.isEmpty()) {
                    Context context = zt4.f13129a;
                    AutoCloseable autoCloseable = null;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    Context applicationContext = context.getApplicationContext();
                    GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
                    if (galleryApplication != null) {
                        autoCloseable = galleryApplication.a(g5a.class);
                    }
                    g5a g5a = (g5a) autoCloseable;
                    if (g5a == null || (n8 = g5a.n8()) == null) {
                        z = false;
                    } else {
                        for (SharedAlbumResponse sharedAlbumResponse : album) {
                            SharedAlbumFileResponse coverFile = sharedAlbumResponse.getCoverFile();
                            if (!(coverFile == null || (fileId = coverFile.getFileId()) == null)) {
                                sharedAlbumResponse.setCoverThumbnailDownloaded(Intrinsics.areEqual(n8.d(new mik(fileId), new zu2(1, null, null, 0, 0.0f, 30)), Boolean.TRUE));
                            }
                        }
                        g5a.close();
                    }
                }
                if (z) {
                    mdk.c(album);
                } else {
                    return;
                }
            }
            this.$successCallback.invoke(querySharedAlbumListResponse);
        }
    }

    public static void c(Collection collection) {
        boolean z;
        if (collection == null || collection.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            os5 os5 = new os5();
            long currentTimeMillis = System.currentTimeMillis();
            Collection<SharedAlbumResponse> collection2 = collection;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10));
            for (SharedAlbumResponse sharedAlbumResponse : collection2) {
                long j = 1 + currentTimeMillis;
                sharedAlbumResponse.setExtSaveTime(Long.valueOf(currentTimeMillis));
                x2b.a aVar = new x2b.a();
                aVar.f6623a = 0;
                aVar.b = 28;
                aVar.e.put("no-notify", "1");
                aVar.f = new s7a(sharedAlbumResponse) { // from class: com.oplus.aiunit.vision.ldk
                    public final /* synthetic */ SharedAlbumResponse b;

                    {
                        this.b = r2;
                    }

                    @Override // com.oplus.aiunit.vision.s7a
                    public final Object convert(Object obj) {
                        Void r2 = (Void) obj;
                        os5 os52 = os5.this;
                        Intrinsics.checkNotNullParameter(os52, "$convert");
                        SharedAlbumResponse sharedAlbumResponse2 = this.b;
                        Intrinsics.checkNotNullParameter(sharedAlbumResponse2, "$item");
                        os52.getClass();
                        return os5.a(sharedAlbumResponse2);
                    }
                };
                arrayList.add(new x2b(aVar));
                currentTimeMillis = j;
            }
            nz1.a aVar2 = new nz1.a();
            aVar2.b(arrayList);
            new nz1(aVar2).a();
            u7n.b(null, 28, 0);
        }
    }

    public static List e() {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 28;
        aVar.k = "save_time ASC";
        aVar.m = new l05();
        return (List) loi.a(aVar, "exec(...)");
    }

    public final void a(List<SharedAlbumResponse> list) {
        Intrinsics.checkNotNullParameter(list, "albumList");
        kg8.e("SharedAlbumListRepository", "addThumbTask call.", null);
        this.b.add(list);
        if (!this.f7143a) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new b(this, null), 2, null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0066, code lost:
        if (r6 != false) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x006c, code lost:
        if (r5.isCoverThumbnailDownloaded() == false) goto L_0x006e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x006e, code lost:
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x006f, code lost:
        if (r4 == false) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0071, code lost:
        r0.add(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r8 = this;
            java.lang.String r0 = "SharedAlbumListRepository"
            java.lang.String r1 = "clearThumbTaskQueue call."
            r2 = 0
            com.oplus.aiunit.vision.kg8.e(r0, r1, r2)
            java.util.concurrent.ConcurrentLinkedQueue<java.util.List<com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse>> r1 = r8.b
            r1.clear()
            java.util.List<com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse> r1 = r8.c
            boolean r3 = r8.f7143a
            if (r3 == 0) goto L_0x00a3
            if (r1 == 0) goto L_0x00a3
            java.lang.String r3 = "stopDownloadThumbImage call"
            com.oplus.aiunit.vision.kg8.e(r0, r3, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x0025:
            boolean r3 = r1.hasNext()
            r4 = 0
            if (r3 == 0) goto L_0x0075
            java.lang.Object r3 = r1.next()
            r5 = r3
            com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse r5 = (com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse) r5
            com.oplus.gallery.business_lib.sharedalbum.SharedAlbumFileResponse r6 = r5.getCoverFile()
            if (r6 == 0) goto L_0x003e
            java.lang.String r6 = r6.getFileId()
            goto L_0x003f
        L_0x003e:
            r6 = r2
        L_0x003f:
            r7 = 1
            if (r6 == 0) goto L_0x004b
            int r6 = r6.length()
            if (r6 != 0) goto L_0x0049
            goto L_0x004b
        L_0x0049:
            r6 = r4
            goto L_0x004c
        L_0x004b:
            r6 = r7
        L_0x004c:
            if (r6 != 0) goto L_0x0068
            com.oplus.gallery.business_lib.sharedalbum.SharedAlbumFileResponse r6 = r5.getCoverFile()
            if (r6 == 0) goto L_0x0059
            java.lang.String r6 = r6.getFilePath()
            goto L_0x005a
        L_0x0059:
            r6 = r2
        L_0x005a:
            if (r6 == 0) goto L_0x0065
            int r6 = r6.length()
            if (r6 != 0) goto L_0x0063
            goto L_0x0065
        L_0x0063:
            r6 = r4
            goto L_0x0066
        L_0x0065:
            r6 = r7
        L_0x0066:
            if (r6 == 0) goto L_0x006e
        L_0x0068:
            boolean r5 = r5.isCoverThumbnailDownloaded()
            if (r5 != 0) goto L_0x006f
        L_0x006e:
            r4 = r7
        L_0x006f:
            if (r4 == 0) goto L_0x0025
            r0.add(r3)
            goto L_0x0025
        L_0x0075:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = kotlin.collections.CollectionsKt.h(r0)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L_0x0082:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0096
            java.lang.Object r3 = r0.next()
            com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse r3 = (com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse) r3
            com.oplus.aiunit.vision.tck r3 = com.oplus.aiunit.vision.tck.a.b(r3)
            r1.add(r3)
            goto L_0x0082
        L_0x0096:
            kotlin.Lazy<com.oplus.aiunit.vision.fik> r0 = com.oplus.aiunit.vision.fik.b
            com.oplus.aiunit.vision.fik r0 = com.oplus.aiunit.vision.fik.b.a()
            r0.i(r1)
            r8.f7143a = r4
            r8.c = r2
        L_0x00a3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mdk.b():void");
    }

    public final void d() {
        List<SharedAlbumResponse> poll = this.b.poll();
        this.c = poll;
        if (poll == null) {
            this.f7143a = false;
            kg8.e("SharedAlbumListRepository", "loopThumbTask  taskRunning end", null);
            return;
        }
        this.f7143a = true;
        ArrayList arrayList = new ArrayList();
        for (Object obj : poll) {
            if (!((SharedAlbumResponse) obj).isCoverThumbnailDownloaded()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(tck.a.b((SharedAlbumResponse) it.next()));
        }
        kg8.e("SharedAlbumListRepository", "startDownloadThumbImage, need download size = " + arrayList2.size(), null);
        if (!arrayList2.isEmpty()) {
            Lazy<fik> lazy = fik.b;
            fik.b.a().e(arrayList2, new ndk());
        }
        d();
    }

    public final void f(int i, String str, int i2, Function1<? super QuerySharedAlbumListResponse, Unit> function1, Function2<? super Integer, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(str, "pageSession");
        Intrinsics.checkNotNullParameter(function1, "successCallback");
        Intrinsics.checkNotNullParameter(function2, "errorCallback");
        kg8.e("SharedAlbumListRepository", "reqSharedAlbumList call， index = " + i2, null);
        QuerySharedAlbumListRequest querySharedAlbumListRequest = new QuerySharedAlbumListRequest(i, str, i2);
        String str2 = xck.b;
        k2c.b(((cma) xck.b.a().a()).s(querySharedAlbumListRequest), new c(str, i2, this, function1), function2);
    }
}
