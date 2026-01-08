package com.oplus.gallery.business_lib.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.f9k;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.g9k;
import com.oplus.aiunit.vision.gao;
import com.oplus.aiunit.vision.gbn;
import com.oplus.aiunit.vision.h01;
import com.oplus.aiunit.vision.hwh;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.k45;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.s0m;
import com.oplus.aiunit.vision.tu4;
import com.oplus.aiunit.vision.u4c;
import com.oplus.aiunit.vision.uwj;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.xki;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.z1n;
import com.oplus.aiunit.vision.z53;
import com.oplus.aiunit.vision.zt4;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.interconnect.share.sdk.data.MimeType;
import com.oplus.interconnect.share.sdk.data.SharedData;
import com.oplus.interconnect.share.sdk.data.SharedRecord;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ShareUtils.kt */
@SourceDebugExtension({"SMAP\nShareUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareUtils.kt\ncom/oplus/gallery/business_lib/util/ShareUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1060:1\n1855#2,2:1061\n1855#2,2:1063\n1855#2,2:1066\n1#3:1065\n*S KotlinDebug\n*F\n+ 1 ShareUtils.kt\ncom/oplus/gallery/business_lib/util/ShareUtils\n*L\n202#1:1061,2\n363#1:1063,2\n597#1:1066,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ShareUtils {
    public static gao e;

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f13714a = {"com.coloros.smartsidebar", "jp.naver.line.android"};
    public static final ArrayList<fue> b = new ArrayList<>();
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);
    public static final hwh d = new hwh(new s0m("share_business", 0, 14));
    public static boolean f = true;
    public static final Lazy g = LazyKt.lazy(i.INSTANCE);
    public static final Lazy h = LazyKt.lazy(h.INSTANCE);

    /* compiled from: ShareUtils.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/business_lib/util/ShareUtils$OShareShowType;", "", "(Ljava/lang/String;I)V", "SHOW_WITH_NEW_UI", "SHOW_WITH_OLD_UI", "SHOW_IN_APP_LIST", "HIDE", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class OShareShowType extends Enum<OShareShowType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OShareShowType[] $VALUES;
        public static final OShareShowType SHOW_WITH_NEW_UI = new OShareShowType("SHOW_WITH_NEW_UI", 0);
        public static final OShareShowType SHOW_WITH_OLD_UI = new OShareShowType("SHOW_WITH_OLD_UI", 1);
        public static final OShareShowType SHOW_IN_APP_LIST = new OShareShowType("SHOW_IN_APP_LIST", 2);
        public static final OShareShowType HIDE = new OShareShowType("HIDE", 3);

        private static final /* synthetic */ OShareShowType[] $values() {
            return new OShareShowType[]{SHOW_WITH_NEW_UI, SHOW_WITH_OLD_UI, SHOW_IN_APP_LIST, HIDE};
        }

        static {
            OShareShowType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private OShareShowType(String str, int i) {
        }

        public static EnumEntries<OShareShowType> getEntries() {
            return $ENTRIES;
        }

        public static OShareShowType valueOf(String str) {
            return (OShareShowType) Enum.valueOf(OShareShowType.class, str);
        }

        public static OShareShowType[] values() {
            return (OShareShowType[]) $VALUES.clone();
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return (ShareUtils.h() || !bq4.d("is_oneplus_brand", false, false)) ? "com.coloros.oshare.ui.ShareActivity" : "com.oplus.oshare.ui.ShareActivity";
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteShareItemsIfNecessary, window no focus return";
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteShareItemsIfNecessary, is floating window return";
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteShareItemsIfNecessary, shareZoomWindowManager is null";
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "deleteShareItemsIfNecessary.";
        }
    }

    /* compiled from: ShareUtils.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.util.ShareUtils$deleteShareItemsIfNecessary$4", f = "ShareUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nShareUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareUtils.kt\ncom/oplus/gallery/business_lib/util/ShareUtils$deleteShareItemsIfNecessary$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1060:1\n1855#2,2:1061\n*S KotlinDebug\n*F\n+ 1 ShareUtils.kt\ncom/oplus/gallery/business_lib/util/ShareUtils$deleteShareItemsIfNecessary$4\n*L\n243#1:1061,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* compiled from: ShareUtils.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return z53.b(ShareUtils.b, new StringBuilder("deleteShareItemsIfNecessary: delete share items size: "));
            }
        }

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList<fue> arrayList = ShareUtils.b;
                synchronized (arrayList) {
                    Context context = null;
                    if (ShareUtils.f && arrayList.size() <= 0) {
                        Context context2 = zt4.f13129a;
                        if (context2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                            context2 = null;
                        }
                        String g = r8j.g(context2, "shared_need_delete_item_preference", "select_item_path", null);
                        if (g == null) {
                            return Unit.INSTANCE;
                        }
                        for (String str : StringsKt__StringsKt.split$default(g, new String[]{"|"}, false, 0, 6, (Object) null)) {
                            fue b = fue.b(str);
                            String fue = b.toString();
                            Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                            if (fue.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!z) {
                                ShareUtils.b.add(b);
                            }
                        }
                    }
                    ArrayList<fue> arrayList2 = ShareUtils.b;
                    if (arrayList2.size() > 0) {
                        kg8.c("ShareUtils", 3, a.INSTANCE);
                        new xki().b(arrayList2, false);
                        arrayList2.clear();
                        Context context3 = zt4.f13129a;
                        if (context3 != null) {
                            context = context3;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        }
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter("select_item_path", "key");
                        r8j.f(context, "shared_need_delete_item_preference").edit().remove("select_item_path").apply();
                    }
                    ShareUtils.f = false;
                    return Unit.INSTANCE;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getShareUri] Failed : pathList is empty!";
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(!ShareUtils.h() && h01.e());
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<String> {
        final /* synthetic */ fue $path;
        final /* synthetic */ qlc $this_apply;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(fue fue, qlc qlc) {
            super(0);
            this.$path = fue;
            this.$this_apply = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "makeShareIntent: path=" + this.$path + ", mediaId=" + this.$this_apply.F() + " , isOlivePhoto =" + vlc.r(this.$this_apply);
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "makeShareIntent: contentUri is null";
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<String> {
        final /* synthetic */ int $size;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(int i) {
            super(0);
            this.$size = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "makeShareIntent. size: " + this.$size;
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isOShareAppSupportSharePanel;
        final /* synthetic */ boolean $isSystemShareSupportNewUI;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(boolean z, boolean z2) {
            super(0);
            this.$isOShareAppSupportSharePanel = z;
            this.$isSystemShareSupportNewUI = z2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[supportNewSystemSharePanel] + isOShareAppSupportSharePanel" + this.$isOShareAppSupportSharePanel + "isSystemShareSupportNewUI" + this.$isSystemShareSupportNewUI;
        }
    }

    /* compiled from: ShareUtils.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.util.ShareUtils$updateShareAddScore$1", f = "ShareUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nShareUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareUtils.kt\ncom/oplus/gallery/business_lib/util/ShareUtils$updateShareAddScore$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1060:1\n1855#2,2:1061\n*S KotlinDebug\n*F\n+ 1 ShareUtils.kt\ncom/oplus/gallery/business_lib/util/ShareUtils$updateShareAddScore$1\n*L\n1003#1:1061,2\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class n extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<fue> $sharePaths;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(Set<fue> set, Continuation<? super n> continuation) {
            super(2, continuation);
            this.$sharePaths = set;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.$sharePaths, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            qlc qlc;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ArrayList a2 = tu4.a(obj);
                Set<fue> set = this.$sharePaths;
                if (set != null) {
                    for (fue fue : set) {
                        if (z1n.i(fue)) {
                            MediaObject f = fue.f();
                            if (f instanceof qlc) {
                                qlc = (qlc) f;
                            } else {
                                qlc = null;
                            }
                            if (qlc != null) {
                                Boxing.boxBoolean(a2.add(qlc));
                            }
                        }
                    }
                }
                uwj.f11008a.getClass();
                uwj.a(a2);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((n) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateShareIntent. error result null";
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function0<String> {
        final /* synthetic */ Ref.ObjectRef<Uri> $uri;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(Ref.ObjectRef<Uri> objectRef) {
            super(0);
            this.$uri = objectRef;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updateShareIntent. uri: " + this.$uri.element;
        }
    }

    /* compiled from: ShareUtils.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<Uri> $shareUris;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(ArrayList<Uri> arrayList) {
            super(0);
            this.$shareUris = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("updateShareIntent, size=");
            u4c.b(this.$shareUris, sb, ",uri[0]=");
            sb.append(this.$shareUris.get(0));
            return sb.toString();
        }
    }

    @JvmStatic
    public static final SharedData a(String str, ArrayList arrayList) {
        MimeType mimeType;
        Intrinsics.checkNotNullParameter(arrayList, "shareUris");
        kg8.c("ShareUtils", 3, new f9k(arrayList, str));
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("com.coloros.gallery3d");
        arrayList3.add("com.oneplus.gallery");
        if (Intrinsics.areEqual(str, VideoUtils.IMAGE_UNSPECIFIED)) {
            mimeType = MimeType.IMAGE;
        } else if (Intrinsics.areEqual(str, VideoUtils.VIDEO_UNSPECIFIED)) {
            mimeType = MimeType.VIDEO;
        } else {
            mimeType = MimeType.FILE;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            if (uri != null) {
                arrayList2.add(new SharedRecord(mimeType, null, uri.toString(), null));
            }
        }
        SharedData sharedData = new SharedData(arrayList2, arrayList3, null);
        kg8.c("ShareUtils", 3, new g9k(sharedData));
        return sharedData;
    }

    @JvmStatic
    public static final boolean b(Context context, String str) {
        Object[] objArr;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "packageName");
        Lazy lazy = gbn.f4514a;
        if (Settings.System.getInt(context.getContentResolver(), "setting_zoomwindow_open_from_share", gbn.e() ? 1 : 0) != 1) {
            return false;
        }
        Intrinsics.checkNotNullParameter(str, "packageName");
        String[] strArr = f13714a;
        int i2 = 0;
        while (true) {
            if (i2 >= 2) {
                objArr = 1;
                break;
            } else if (StringsKt__StringsJVMKt.equals(str, strArr[i2], true)) {
                objArr = null;
                break;
            } else {
                i2++;
            }
        }
        if (objArr != null) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void c(boolean z) {
        if (!z) {
            kg8.c("ShareUtils", 3, b.INSTANCE);
            return;
        }
        gao gao = e;
        if (gao != null) {
            if (gao.d()) {
                kg8.H("ShareUtils", 3, c.INSTANCE);
                return;
            } else {
                e = null;
                kg8.c("ShareUtils", 3, d.INSTANCE);
            }
        }
        kg8.c("ShareUtils", 3, e.INSTANCE);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new f(null), 2, null);
    }

    @JvmStatic
    public static final ResolveInfo d(Intent intent) {
        Intent intent2 = new Intent(intent);
        intent2.setComponent(new ComponentName(y11.f.d(), (String) c.getValue()));
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            return packageManager.resolveActivity(intent2, 0);
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003d, code lost:
        if (com.oplus.aiunit.vision.h01.e() == false) goto L_0x003f;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.gallery.business_lib.util.ShareUtils.OShareShowType e() {
        /*
            boolean r0 = com.oplus.aiunit.vision.ps7.n()
            if (r0 != 0) goto L_0x0009
            com.oplus.gallery.business_lib.util.ShareUtils$OShareShowType r0 = com.oplus.gallery.business_lib.util.ShareUtils.OShareShowType.HIDE
            return r0
        L_0x0009:
            boolean r0 = l()
            java.lang.String r1 = "is_oneplus_brand"
            r2 = 0
            if (r0 == 0) goto L_0x0042
            boolean r0 = h()
            if (r0 == 0) goto L_0x001b
            com.oplus.gallery.business_lib.util.ShareUtils$OShareShowType r0 = com.oplus.gallery.business_lib.util.ShareUtils.OShareShowType.SHOW_WITH_NEW_UI
            return r0
        L_0x001b:
            boolean r0 = com.oplus.aiunit.vision.bq4.d(r1, r2, r2)
            if (r0 == 0) goto L_0x002a
            boolean r0 = com.oplus.aiunit.vision.h01.b()
            if (r0 == 0) goto L_0x004f
            com.oplus.gallery.business_lib.util.ShareUtils$OShareShowType r0 = com.oplus.gallery.business_lib.util.ShareUtils.OShareShowType.SHOW_IN_APP_LIST
            return r0
        L_0x002a:
            boolean r0 = com.oplus.aiunit.vision.h01.b()
            if (r0 != 0) goto L_0x003f
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 != r1) goto L_0x0037
            r2 = 1
        L_0x0037:
            if (r2 == 0) goto L_0x004f
            boolean r0 = com.oplus.aiunit.vision.h01.e()
            if (r0 != 0) goto L_0x004f
        L_0x003f:
            com.oplus.gallery.business_lib.util.ShareUtils$OShareShowType r0 = com.oplus.gallery.business_lib.util.ShareUtils.OShareShowType.SHOW_IN_APP_LIST
            return r0
        L_0x0042:
            boolean r0 = h()
            if (r0 != 0) goto L_0x0052
            boolean r0 = com.oplus.aiunit.vision.bq4.d(r1, r2, r2)
            if (r0 != 0) goto L_0x004f
            goto L_0x0052
        L_0x004f:
            com.oplus.gallery.business_lib.util.ShareUtils$OShareShowType r0 = com.oplus.gallery.business_lib.util.ShareUtils.OShareShowType.HIDE
            return r0
        L_0x0052:
            com.oplus.gallery.business_lib.util.ShareUtils$OShareShowType r0 = com.oplus.gallery.business_lib.util.ShareUtils.OShareShowType.SHOW_WITH_OLD_UI
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.util.ShareUtils.e():com.oplus.gallery.business_lib.util.ShareUtils$OShareShowType");
    }

    @JvmStatic
    public static final ArrayList<Uri> f(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        ArrayList<fue> k2 = k(intent);
        ArrayList<Uri> arrayList = new ArrayList<>();
        if (k2.isEmpty()) {
            kg8.H("ShareUtils", 3, g.INSTANCE);
            return new ArrayList<>();
        }
        String action = intent.getAction();
        if (action != null) {
            int hashCode = action.hashCode();
            if (hashCode != -1173264947) {
                if (hashCode == -58484670 && action.equals("android.intent.action.SEND_MULTIPLE")) {
                    ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("android.intent.extra.STREAM");
                    Intrinsics.checkNotNull(parcelableArrayListExtra, "null cannot be cast to non-null type java.util.ArrayList<android.net.Uri>{ kotlin.collections.TypeAliasesKt.ArrayList<android.net.Uri> }");
                    arrayList.addAll(parcelableArrayListExtra);
                }
            } else if (action.equals("android.intent.action.SEND")) {
                Parcelable parcelableExtra = intent.getParcelableExtra("android.intent.extra.STREAM");
                Intrinsics.checkNotNull(parcelableExtra, "null cannot be cast to non-null type android.net.Uri");
                arrayList.add((Uri) parcelableExtra);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean g() {
        if (!l() || h() || !h01.b()) {
            return false;
        }
        if (h01.e() || bq4.d("is_oneplus_brand", false, false)) {
            return true;
        }
        return false;
    }

    public static final boolean h() {
        return ((Boolean) g.getValue()).booleanValue();
    }

    @JvmStatic
    public static final boolean i(String str) {
        if (TextUtils.equals(str, y11.f.d()) || TextUtils.equals(str, "com.android.bluetooth")) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x009a, code lost:
        if (r15 == null) goto L_0x009c;
     */
    @kotlin.jvm.JvmStatic
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.content.Intent j(java.util.Set<com.oplus.aiunit.vision.fue> r17, boolean r18) {
        /*
        // Method dump skipped, instructions count: 360
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.business_lib.util.ShareUtils.j(java.util.Set, boolean):android.content.Intent");
    }

    @JvmStatic
    public static final ArrayList<fue> k(Intent intent) {
        ArrayList<String> arrayList;
        boolean z;
        ArrayList<fue> arrayList2 = new ArrayList<>();
        if (intent == null) {
            return arrayList2;
        }
        if (intent.hasExtra("extra_path_array")) {
            Intent intent2 = p7b.f8370a;
            try {
                arrayList = intent.getStringArrayListExtra("extra_path_array");
            } catch (Exception e2) {
                kg8.o("IntentUtils", "getStringArrayListExtra, catch error. key = extra_path_array, e=", e2);
                arrayList = null;
            }
            if (arrayList == null || arrayList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return arrayList2;
            }
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(fue.b(it.next()));
            }
        }
        return arrayList2;
    }

    @JvmStatic
    public static final boolean l() {
        ResolveInfo resolveInfo;
        boolean z;
        boolean z2;
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            resolveInfo = packageManager.resolveActivity(new Intent().setComponent(new ComponentName(y11.f.d(), (String) c.getValue())), 0);
        } else {
            resolveInfo = null;
        }
        if (resolveInfo != null) {
            z = true;
        } else {
            z = false;
        }
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        int identifier = context3.getResources().getIdentifier("oplus_new_ui_13", "bool", "oplus");
        if (identifier > 0) {
            Context context4 = zt4.f13129a;
            if (context4 != null) {
                context2 = context4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            z2 = context2.getResources().getBoolean(identifier);
        } else {
            z2 = false;
        }
        kg8.c("ShareUtils", 3, new m(z, z2));
        if ((!ps7.n() || !z || !z2) && (ps7.n() || !z2)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean m(fue fue) {
        long j2;
        Uri uri = j45.f5743a;
        Intrinsics.checkNotNullParameter(fue, "path");
        MediaObject g2 = j45.g(fue);
        if (g2 != null) {
            j2 = g2.h();
        } else {
            kg8.s("DataManager", 3, null, new k45(fue), 4);
            j2 = 0;
        }
        if ((j2 & 4) != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void n(Set<fue> set) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new n(set, null), 2, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v9, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r8v10, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, android.net.Uri] */
    @JvmStatic
    public static final void o(Intent intent, Set<fue> set, Map<fue, ? extends Uri> map) {
        boolean z;
        if (!(intent == null || map == null)) {
            if (set == null || set.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                ArrayList arrayList2 = new ArrayList();
                for (fue fue : set) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = j45.d(fue);
                    if (map.containsKey(fue)) {
                        Uri uri = (Uri) map.get(fue);
                        T t = uri;
                        if (uri == null) {
                            kg8.H("ShareUtils", 3, o.INSTANCE);
                            t = j45.d(fue);
                        }
                        objectRef.element = t;
                    }
                    if (m(fue)) {
                        arrayList.add(objectRef.element);
                        arrayList2.add(fue.toString());
                        kg8.c("ShareUtils", 3, new p(objectRef));
                    }
                }
                int size = arrayList.size();
                if (size > 0) {
                    if (size > 1) {
                        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    } else {
                        intent.putExtra("android.intent.extra.STREAM", (Parcelable) arrayList.get(0));
                    }
                    intent.addFlags(1);
                    intent.putExtra("extra_path_array", arrayList2);
                    kg8.c("ShareUtils", 3, new q(arrayList));
                }
            }
        }
    }
}
