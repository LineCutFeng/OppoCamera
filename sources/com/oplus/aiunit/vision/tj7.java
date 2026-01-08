package com.oplus.aiunit.vision;

import android.content.ContentProviderOperation;
import android.content.ContentProviderResult;
import android.content.Context;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.ypc;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.FilenameUtils;

/* compiled from: ExportVideoOperation.kt */
@SourceDebugExtension({"SMAP\nExportVideoOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportVideoOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ExportVideoOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,707:1\n1#2:708\n1864#3,3:709\n1855#3,2:712\n1855#3,2:714\n1855#3,2:716\n1855#3,2:718\n29#4:720\n81#5:721\n*S KotlinDebug\n*F\n+ 1 ExportVideoOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/ExportVideoOperation\n*L\n230#1:709,3\n294#1:712,2\n313#1:714,2\n345#1:716,2\n402#1:718,2\n493#1:720\n493#1:721\n*E\n"})
/* loaded from: classes8.dex */
public final class tj7 extends uu4 implements ypc.a {
    public int A;
    public boolean B;
    public wtb E;
    public i0d F;
    public c G;
    public List<fue> s;
    public WeakReference<Fragment> t;
    public fue u;
    public fue v;
    public long w;
    public int x;
    public long y;
    public final CopyOnWriteArrayList<Uri> z = new CopyOnWriteArrayList<>();
    public ArrayList C = new ArrayList();
    public final Lazy D = LazyKt.lazy(mk7.INSTANCE);

    /* compiled from: ExportVideoOperation.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void a(int i, int i2);
    }

    /* compiled from: ExportVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Uri f10370a;
        public final String b;

        public b(Uri uri, String str) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(str, "filePath");
            this.f10370a = uri;
            this.b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f10370a, bVar.f10370a) && Intrinsics.areEqual(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f10370a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PendingFileInfo(uri=");
            sb.append(this.f10370a);
            sb.append(", filePath=");
            return q15.a(sb, this.b, ')');
        }
    }

    /* compiled from: ExportVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final long f10371a;
        public final long b;
        public final long c;
        public final long d;

        public c() {
            this(0, 0, 0, 0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f10371a == cVar.f10371a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.d) + u8b.a(this.c, u8b.a(this.b, Long.hashCode(this.f10371a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VideoInfo(offset=");
            sb.append(this.f10371a);
            sb.append(", length=");
            sb.append(this.b);
            sb.append(", videoStartUs=");
            sb.append(this.c);
            sb.append(", videoEndUs=");
            return mu7.a(sb, this.d, ')');
        }

        public c(long j, long j2, long j3, long j4) {
            this.f10371a = j;
            this.b = j2;
            this.c = j3;
            this.d = j4;
        }
    }

    /* compiled from: ExportVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ tj7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(tj7 tj7) {
            super(0);
            this.this$0 = tj7;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteExportedFiles: size = " + this.this$0.z.size();
        }
    }

    /* compiled from: ExportVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteExportedFiles, fail: " + this.$it;
        }
    }

    /* compiled from: ExportVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class f implements y18 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ tj7 f10372a;
        public final /* synthetic */ AppCompatActivity b;

        public f(tj7 tj7, AppCompatActivity appCompatActivity) {
            this.f10372a = tj7;
            this.b = appCompatActivity;
        }

        @Override // com.oplus.aiunit.vision.y18
        public final void a(int i, String str, boolean z) {
            qlc qlc;
            String str2;
            boolean z2;
            qlc qlc2;
            String str3;
            if (z) {
                tj7 tj7 = this.f10372a;
                List<fue> list = tj7.s;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemPathList");
                    list = null;
                }
                MediaObject l = j45.l((fue) CollectionsKt.first((List<? extends Object>) list));
                if (l instanceof qlc) {
                    qlc = (qlc) l;
                } else {
                    qlc = null;
                }
                if (qlc != null) {
                    str2 = qlc.w();
                } else {
                    str2 = null;
                }
                long e = StorageLimitHelper.e(str2);
                List<fue> list2 = tj7.s;
                if (list2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("itemPathList");
                    list2 = null;
                }
                Iterator<T> it = list2.iterator();
                while (true) {
                    z2 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    long j = tj7.w;
                    MediaObject l2 = j45.l((fue) it.next());
                    if (l2 instanceof qlc) {
                        qlc2 = (qlc) l2;
                    } else {
                        qlc2 = null;
                    }
                    if (qlc2 != null) {
                        str3 = qlc2.w();
                    } else {
                        str3 = null;
                    }
                    long t = new tt7(str3).t() + j;
                    tj7.w = t;
                    if (e < t) {
                        tj7.x++;
                        tj7.y = t - e;
                    }
                }
                int i2 = tj7.x;
                y41 y41 = y41.f12395a;
                AppCompatActivity appCompatActivity = this.b;
                if (i2 > 0) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE).plus(new CoroutineName("isSpaceEnough")), null, new jk7(tj7, appCompatActivity, null), 2, null);
                    z2 = false;
                }
                if (!z2) {
                    kg8.s("ExportVideoOperation", 5, null, vj7.INSTANCE, 4);
                    gxc.m(tj7, "result_failed", null, null, true, 6);
                    return;
                }
                Job unused2 = BuildersKt__Builders_commonKt.launch$default(y41, tfj.i(Dispatchers.INSTANCE).plus(new CoroutineName("ExportVideoOperation")), null, new wj7(tj7, appCompatActivity, null), 2, null);
                return;
            }
            kg8.H("ExportVideoOperation", 5, new lk7(i, str));
            gxc.m(this.f10372a, "result_failed", null, null, true, 6);
        }
    }

    /* compiled from: ExportVideoOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.ExportVideoOperation$requestCancel$1", f = "ExportVideoOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ tj7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(tj7 tj7, Continuation<? super g> continuation) {
            super(2, continuation);
            this.this$0 = tj7;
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
                this.this$0.C();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tj7(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    public static b B(AppCompatActivity appCompatActivity, String str, String str2) {
        tt7 tt7;
        Uri uri;
        String b2;
        gjd.a aVar = new gjd.a();
        tt7 tt72 = new tt7(new tt7(str).l(), com.oplus.gallery.standard_lib.file.utils.a.z(str) + FilenameUtils.EXTENSION_SEPARATOR + str2);
        if (!tt72.e()) {
            tt7 = tt72;
        } else {
            tt7 = null;
        }
        if (tt7 == null) {
            tt7 = com.oplus.gallery.standard_lib.file.utils.a.a(tt72);
        }
        String f2 = tt7.f();
        Intrinsics.checkNotNullExpressionValue(f2, "getAbsolutePath(...)");
        aVar.f4608a = new tt7(f2);
        aVar.c = Boolean.FALSE;
        bw7 g2 = ut7.j().g(appCompatActivity, new gjd(aVar));
        if (g2 == null || (uri = g2.c) == null || (b2 = wnc.b(uri)) == null) {
            return null;
        }
        Intrinsics.checkNotNull(b2);
        return new b(uri, b2);
    }

    public static Context G() {
        Context context = zt4.f13129a;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object z(com.oplus.aiunit.vision.tj7 r20, androidx.appcompat.app.AppCompatActivity r21, com.oplus.aiunit.vision.wj7.a r22, kotlin.coroutines.Continuation r23) {
        /*
        // Method dump skipped, instructions count: 396
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tj7.z(com.oplus.aiunit.vision.tj7, androidx.appcompat.app.AppCompatActivity, com.oplus.aiunit.vision.wj7$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void A(Object obj, String str, String str2) {
        if (obj == null) {
            kg8.s("ExportVideoOperation", 5, null, new uj7(str2), 4);
            gxc.m(this, "result_error_no_data", null, new gxc.c(str, str2), false, 10);
        }
    }

    public final void C() {
        Object obj;
        CopyOnWriteArrayList<Uri> copyOnWriteArrayList = this.z;
        if (!copyOnWriteArrayList.isEmpty()) {
            kg8.c("ExportVideoOperation", 3, new d(this));
            ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
            Iterator<Uri> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                arrayList.add(ContentProviderOperation.newDelete(it.next()).build());
            }
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(G().getContentResolver().applyBatch("media", arrayList));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m106isSuccessimpl(obj)) {
                ContentProviderResult[] contentProviderResultArr = (ContentProviderResult[]) obj;
                copyOnWriteArrayList.clear();
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("ExportVideoOperation", 3, null, new e(r0), 4);
            }
        }
    }

    public final void D(String str) {
        fue fue;
        if (Intrinsics.areEqual(str, "result_success")) {
            Object obj = this.b.get("is_from_photo_page");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) obj).booleanValue() || (fue = this.u) == null || this.v == null) {
                gxc.m(this, str, null, null, false, 14);
            } else {
                gxc.m(this, str, MapsKt.mapOf(TuplesKt.to("media-item-path", String.valueOf(fue)), TuplesKt.to("media-set-path", String.valueOf(this.v))), null, false, 12);
            }
            u();
        } else {
            gxc.m(this, str, null, null, false, 14);
        }
        ypc.c().e(this);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:0x0172 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r6v4. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r1v7. Raw type applied. Possible types: T */
    /* JADX DEBUG: Type inference failed for r1v15. Raw type applied. Possible types: T */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.oplus.aiunit.vision.fin] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, com.oplus.aiunit.vision.fin] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0104, code lost:
        if (r3 != null) goto L_0x0108;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x02b8  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x019b A[Catch: all -> 0x02ad, TRY_LEAVE, TryCatch #8 {all -> 0x02ad, blocks: (B:62:0x0127, B:72:0x0185, B:74:0x019b), top: B:139:0x0127 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x01d7  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0211 A[Catch: all -> 0x01d1, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x01d1, blocks: (B:83:0x01ba, B:91:0x0211), top: B:125:0x01ba }] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0297 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0298  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object E(com.oplus.aiunit.vision.qlc r33, com.oplus.aiunit.vision.tt7 r34, com.oplus.aiunit.vision.fk7 r35, kotlin.coroutines.Continuation r36) {
        /*
        // Method dump skipped, instructions count: 711
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tj7.E(com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.tt7, com.oplus.aiunit.vision.fk7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v16, types: [com.oplus.aiunit.vision.tj7$a] */
    /* JADX WARNING: Can't wrap try/catch for region: R(12:73|74|128|75|76|126|77|78|118|79|80|(1:82)(15:83|132|84|(0)|87|88|102|(0)(0)|106|(0)(0)|110|112|113|22|(0)(0))) */
    /* JADX WARNING: Can't wrap try/catch for region: R(13:33|122|34|(1:36)(1:38)|39|(13:41|120|42|43|134|44|45|116|46|(1:48)(1:49)|50|(1:52)|53)(1:58)|130|59|(1:61)(1:62)|63|(1:65)(1:66)|67|(5:69|70|113|22|(2:114|115)(0))(12:73|74|128|75|76|126|77|78|118|79|80|(1:82)(15:83|132|84|(0)|87|88|102|(0)(0)|106|(0)(0)|110|112|113|22|(0)(0)))) */
    /* JADX WARNING: Can't wrap try/catch for region: R(13:41|(1:120)|42|43|134|44|45|116|46|(1:48)(1:49)|50|(1:52)|53) */
    /* JADX WARNING: Can't wrap try/catch for region: R(13:41|120|42|43|134|44|45|116|46|(1:48)(1:49)|50|(1:52)|53) */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x01e5, code lost:
        r5 = r2;
        r2 = r4;
        r4 = r10;
        r10 = r3;
        r3 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x010e, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x010f, code lost:
        r29 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0170, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0171, code lost:
        r5 = r2;
        r10 = r3;
        r2 = r4;
        r11 = r26;
        r3 = r29;
        r4 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01d1, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01d2, code lost:
        r5 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x01d5, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x01d6, code lost:
        r5 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x01da, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x01dc, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01dd, code lost:
        r10 = r34;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x01df, code lost:
        r11 = r26;
     */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0202  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0217  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x021e  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x022c  */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x0241  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01bf A[Catch: all -> 0x01ce, TryCatch #8 {all -> 0x01ce, blocks: (B:84:0x01b7, B:86:0x01bf, B:87:0x01c6), top: B:132:0x01b7 }] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object F(androidx.appcompat.app.AppCompatActivity r33, com.oplus.aiunit.vision.wj7.a r34, kotlin.coroutines.Continuation r35) {
        /*
        // Method dump skipped, instructions count: 580
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tj7.F(androidx.appcompat.app.AppCompatActivity, com.oplus.aiunit.vision.wj7$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final AppCompatActivity H() {
        FragmentActivity fragmentActivity;
        WeakReference<Fragment> weakReference = this.t;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFragmentRef");
            weakReference = null;
        }
        Fragment fragment = weakReference.get();
        if (fragment != null) {
            fragmentActivity = fragment.getActivity();
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity instanceof AppCompatActivity) {
            return (AppCompatActivity) fragmentActivity;
        }
        return null;
    }

    public final void I() {
        this.B = true;
        D("result_cancel");
        wtb wtb = this.E;
        if (wtb != null) {
            wtb.c(false);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO().plus(new CoroutineName("deleteVideo")), null, new g(this, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.ypc.a
    public final void M0() {
        I();
    }

    @Override // com.oplus.aiunit.vision.uu4, com.oplus.aiunit.vision.ev7
    public final void b() {
        this.B = true;
    }

    @Override // com.oplus.aiunit.vision.uu4, com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Object obj;
        WeakReference<Fragment> weakReference;
        Map<String, Object> map = this.b;
        Object obj2 = map.get("path_list");
        Object obj3 = null;
        if (obj2 instanceof List) {
            obj = (List) obj2;
        } else {
            obj = null;
        }
        A(obj, "failed_param_no_data", "path list is null");
        List<fue> list = (List) obj;
        if (list == null) {
            return false;
        }
        this.s = list;
        Object obj4 = map.get("fragment_ref");
        if (obj4 instanceof WeakReference) {
            weakReference = (WeakReference) obj4;
        } else {
            weakReference = null;
        }
        A(weakReference, "failed_param_no_context", "fragment is null");
        if (weakReference == null) {
            return false;
        }
        this.t = weakReference;
        Object obj5 = map.get("album_set_path");
        if (obj5 instanceof String) {
            obj3 = (String) obj5;
        }
        A(obj3, "failed_param_no_data", "albumPath is null");
        if (obj3 == null) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ypc.a
    public final boolean isActive() {
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        AppCompatActivity H = H();
        if (H == null || (lifecycle = H.getLifecycle()) == null || (currentState = lifecycle.getCurrentState()) == null) {
            return false;
        }
        return currentState.isAtLeast(Lifecycle.State.RESUMED);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.uu4, com.oplus.aiunit.vision.gxc
    public final /* bridge */ /* synthetic */ Unit j() {
        v();
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.uu4
    public final void u() {
        e01.c().t("sync_incr", "sync_type_copy_file");
    }

    @Override // com.oplus.aiunit.vision.uu4
    public final void v() {
        Lifecycle lifecycle;
        ypc.c().d(this);
        AppCompatActivity H = H();
        A(H, "failed_param_no_context", "onRun, activity = null");
        if (H != null) {
            f fVar = new f(this, H);
            List<fue> list = this.s;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemPathList");
                list = null;
            }
            yv7 yv7 = new yv7(H, list, fVar, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_OLIVE);
            yv7.a();
            yv7.g = new uj3(fVar);
            mp1 b2 = yv7.b();
            if (b2 != null) {
                wv7.c(b2);
                WeakReference<Lifecycle> weakReference = this.h;
                if (weakReference != null && (lifecycle = weakReference.get()) != null) {
                    Intrinsics.checkNotNull(lifecycle);
                    Intrinsics.checkNotNullParameter(b2, "<this>");
                    Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                    fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b2));
                }
            }
        }
    }
}
