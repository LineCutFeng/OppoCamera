package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.transform.MediaType;
import com.oplus.gallery.framework.abilities.transform.TransformMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: ShareConvertHelper.kt */
@SourceDebugExtension({"SMAP\nShareConvertHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareConvertHelper.kt\ncom/oplus/gallery/business_lib/helper/ShareConvertHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,306:1\n1#2:307\n*E\n"})
/* loaded from: classes8.dex */
public final class q6k {
    public static final List<String> m = CollectionsKt.listOf("com.lemon.lv");

    /* renamed from: a  reason: collision with root package name */
    public final BaseActivity f8833a;
    public final t5o b;
    public final Set<fue> c;
    public final Function3<Integer, Map<fue, ? extends Uri>, Boolean, Unit> d;
    public int h;
    public String e = "0";
    public final dt9 f = new dt9(0);
    public final dt9 g = new dt9(0);
    public final Lazy i = LazyKt.lazy(c.INSTANCE);
    public final Lazy j = LazyKt.lazy(new d(this));
    public final Lazy k = LazyKt.lazy(new f(this));
    public final Lazy l = LazyKt.lazy(new e(this));

    /* compiled from: ShareConvertHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $position;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$position = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkHeifPicsAndShare " + this.$position;
        }
    }

    /* compiled from: ShareConvertHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function1<Map<MediaType, List<fue>>, Unit> {
        final /* synthetic */ boolean $forDirectShare;
        final /* synthetic */ Boolean $isNeedConvertImage;
        final /* synthetic */ Boolean $isNeedConvertVideo;
        final /* synthetic */ String $packageName;
        final /* synthetic */ q6k this$0;

        /* compiled from: ShareConvertHelper.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.helper.ShareConvertHelper$checkConvertAndShare$2$1$1", f = "ShareConvertHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $forDirectShare;
            final /* synthetic */ Boolean $isNeedConvertImage;
            final /* synthetic */ Boolean $isNeedConvertVideo;
            final /* synthetic */ String $packageName;
            final /* synthetic */ Map<MediaType, List<fue>> $pathsMap;
            int label;
            final /* synthetic */ q6k this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Map<MediaType, List<fue>> map, q6k q6k, Boolean bool, Boolean bool2, String str, boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$pathsMap = map;
                this.this$0 = q6k;
                this.$isNeedConvertImage = bool;
                this.$isNeedConvertVideo = bool2;
                this.$packageName = str;
                this.$forDirectShare = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$pathsMap, this.this$0, this.$isNeedConvertImage, this.$isNeedConvertVideo, this.$packageName, this.$forDirectShare, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z;
                int i;
                boolean z2;
                boolean z3;
                boolean z4;
                boolean z5;
                qlc qlc;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<fue> list = this.$pathsMap.get(MediaType.HEIF);
                    if (list == null) {
                        list = new ArrayList<>();
                    }
                    List<fue> list2 = this.$pathsMap.get(MediaType.HLG);
                    if (list2 == null) {
                        list2 = new ArrayList<>();
                    }
                    List<fue> list3 = this.$pathsMap.get(MediaType.DOLBY);
                    if (list3 == null) {
                        list3 = new ArrayList<>();
                    }
                    List<fue> list4 = this.$pathsMap.get(MediaType.OLIVE);
                    if (list4 == null) {
                        list4 = new ArrayList<>();
                    }
                    dt9 dt9 = this.this$0.f;
                    StringBuilder sb = new StringBuilder();
                    if (!list2.isEmpty()) {
                        for (fue fue : list2) {
                            MediaObject f = fue.f();
                            if (f instanceof qlc) {
                                qlc = (qlc) f;
                            } else {
                                qlc = null;
                            }
                            if (qlc != null) {
                                sb.append(String.valueOf(qlc.s()));
                                sb.append("-");
                            }
                        }
                    } else {
                        kg8.G(3, "ShareConvertHelper", "hdrList = null");
                    }
                    String sb2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                    dt9.getClass();
                    Intrinsics.checkNotNullParameter(sb2, "<set-?>");
                    dt9.c = sb2;
                    q6k q6k = this.this$0;
                    list.size();
                    q6k.getClass();
                    this.this$0.f.b = (long) list2.size();
                    q6k q6k2 = this.this$0;
                    HashMap hashMap = new HashMap();
                    hashMap.put("heif_image_key", list);
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(list2);
                    arrayList.addAll(list3);
                    hashMap.put("hdr_video_key", arrayList);
                    hashMap.put("olive_key", list4);
                    Boolean bool = this.$isNeedConvertImage;
                    Boolean bool2 = this.$isNeedConvertVideo;
                    String str = this.$packageName;
                    boolean z6 = this.$forDirectShare;
                    q6k2.getClass();
                    List list5 = (List) hashMap.get("heif_image_key");
                    List list6 = list5;
                    if (list6 == null || list6.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z || Intrinsics.areEqual(bool, Boolean.FALSE)) {
                        kg8.D("ShareConvertHelper", new v6k(list5, bool));
                        q6k2.e = "0";
                        i = 0;
                    } else {
                        i = 1;
                    }
                    List list7 = (List) hashMap.get("hdr_video_key");
                    List list8 = list7;
                    if (list8 == null || list8.isEmpty()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 || Intrinsics.areEqual(bool2, Boolean.FALSE)) {
                        kg8.D("ShareConvertHelper", new u6k(list7, bool2));
                        dt9 dt92 = q6k2.f;
                        dt92.getClass();
                        Intrinsics.checkNotNullParameter("0", "<set-?>");
                        dt92.f3407a = "0";
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        i |= 2;
                    }
                    List list9 = (List) hashMap.get("olive_key");
                    List list10 = list9;
                    if (list10 == null || list10.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4 || Intrinsics.areEqual(bool2, Boolean.FALSE)) {
                        kg8.c("ShareConvertHelper", 3, new w6k(list9, bool2));
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (z5) {
                        i |= 4;
                    }
                    if (i == 0) {
                        q6k2.d.invoke(Integer.valueOf(q6k2.h), null, Boolean.valueOf(z6));
                    } else {
                        kg8.b("ShareConvertHelper", 3, "covertHdr2SdrAndShare should convert.");
                        qqm c = q6k2.c(str);
                        if (c != null) {
                            Set<String> set = bx9.f2574a;
                            c.d(i, hashMap, true, new r6k(q6k2, str, z6));
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(q6k q6k, Boolean bool, Boolean bool2, String str, boolean z) {
            super(1);
            this.this$0 = q6k;
            this.$isNeedConvertImage = bool;
            this.$isNeedConvertVideo = bool2;
            this.$packageName = str;
            this.$forDirectShare = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Map<MediaType, List<fue>> map) {
            invoke(map);
            return Unit.INSTANCE;
        }

        public final void invoke(Map<MediaType, List<fue>> map) {
            Intrinsics.checkNotNullParameter(map, "pathsMap");
            kg8.E("ShareConvertHelper", "MSG_TYPE_DETECT_END. ");
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.this$0.f8833a), tfj.i(Dispatchers.INSTANCE), null, new a(map, this.this$0, this.$isNeedConvertImage, this.$isNeedConvertVideo, this.$packageName, this.$forDirectShare, null), 2, null);
        }
    }

    /* compiled from: ShareConvertHelper.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<h99> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final h99 invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return new h99(context);
        }
    }

    /* compiled from: ShareConvertHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<qqm> {
        final /* synthetic */ q6k this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(q6k q6k) {
            super(0);
            this.this$0 = q6k;
        }

        @Override // kotlin.jvm.functions.Function0
        public final qqm invoke() {
            q6k q6k = this.this$0;
            return new qqm(q6k.f8833a, q6k.b, TransformMode.APP_CACHE);
        }
    }

    /* compiled from: ShareConvertHelper.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<qqm> {
        final /* synthetic */ q6k this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(q6k q6k) {
            super(0);
            this.this$0 = q6k;
        }

        @Override // kotlin.jvm.functions.Function0
        public final qqm invoke() {
            q6k q6k = this.this$0;
            return new qqm(q6k.f8833a, q6k.b, TransformMode.HIDDEN_DIR_OPEN);
        }
    }

    /* compiled from: ShareConvertHelper.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<qqm> {
        final /* synthetic */ q6k this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(q6k q6k) {
            super(0);
            this.this$0 = q6k;
        }

        @Override // kotlin.jvm.functions.Function0
        public final qqm invoke() {
            q6k q6k = this.this$0;
            return new qqm(q6k.f8833a, q6k.b, TransformMode.HIDDEN_DIR_MEDIA);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.util.Map<com.oplus.aiunit.vision.fue, ? extends android.net.Uri>, ? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public q6k(BaseActivity baseActivity, t5o t5o, Set<fue> set, Function3<? super Integer, ? super Map<fue, ? extends Uri>, ? super Boolean, Unit> function3) {
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(t5o, "workerSession");
        Intrinsics.checkNotNullParameter(function3, "handleShareAction");
        this.f8833a = baseActivity;
        this.b = t5o;
        this.c = set;
        this.d = function3;
    }

    public final void a(int i, Boolean bool, Boolean bool2, String str, boolean z) {
        ArrayList arrayList;
        this.e = "0";
        dt9 dt9 = this.f;
        dt9.getClass();
        Intrinsics.checkNotNullParameter("0", "<set-?>");
        dt9.f3407a = "0";
        dt9 dt92 = this.g;
        dt92.getClass();
        Intrinsics.checkNotNullParameter("0", "<set-?>");
        dt92.f3407a = "0";
        dt9.b = 0;
        dt92.b = 0;
        this.h = i;
        kg8.D("ShareConvertHelper", new a(i));
        Set<fue> set = this.c;
        if (set != null) {
            arrayList = new ArrayList(set);
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            qqm c2 = c(str);
            if (c2 != null) {
                b bVar = new b(this, bool, bool2, str, z);
                c2.b.i(new gm9(arrayList), new mqm(c2, arrayList, new LinkedHashMap(), bVar));
                return;
            }
            return;
        }
        this.d.invoke(Integer.valueOf(this.h), null, Boolean.valueOf(z));
    }

    public final qqm c(String str) {
        if (Intrinsics.areEqual("com.cainiao.wireless", str)) {
            return (qqm) this.k.getValue();
        }
        if (CollectionsKt.contains(m, str)) {
            return (qqm) this.l.getValue();
        }
        return (qqm) this.j.getValue();
    }
}
