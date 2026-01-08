package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.pqi;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.support.snackbar.R$id;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.IOUtils;

/* compiled from: CreateAlbumOperation.kt */
@SourceDebugExtension({"SMAP\nCreateAlbumOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateAlbumOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CreateAlbumOperation\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,550:1\n26#2:551\n11065#3:552\n11400#3,3:553\n1549#4:556\n1620#4,3:557\n1855#4,2:560\n1855#4,2:562\n*S KotlinDebug\n*F\n+ 1 CreateAlbumOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CreateAlbumOperation\n*L\n230#1:551\n231#1:552\n231#1:553,3\n480#1:556\n480#1:557,3\n487#1:560,2\n492#1:562,2\n*E\n"})
/* loaded from: classes8.dex */
public final class gx4 extends gxc<Unit> {
    public WeakReference<Fragment> i;
    public String j;
    public String k;
    public boolean l;
    public bx4 n;
    public gxc p;
    public wtb q;
    public COUISnackBar s;
    public Integer t;
    public final ArrayList<fue> m = new ArrayList<>();
    public int o = 2;
    public final wcl r = new wcl();

    /* compiled from: CreateAlbumOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CreateAlbumOperation$doOperation$1", f = "CreateAlbumOperation.kt", i = {}, l = {355, 368}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ Function0<z3j> $fileOperation;
        final /* synthetic */ Function1<z3j, Unit> $handleResult;
        final /* synthetic */ int $opType;
        final /* synthetic */ int $titleId;
        final /* synthetic */ View $view;
        int label;
        final /* synthetic */ gx4 this$0;

        /* compiled from: CreateAlbumOperation.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CreateAlbumOperation$doOperation$1$1", f = "CreateAlbumOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.gx4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0220a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<Integer> $bucketIds;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0220a(List<Integer> list, Continuation<? super C0220a> continuation) {
                super(2, continuation);
                this.$bucketIds = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0220a(this.$bucketIds, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                shc shc;
                Unit unit;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<Integer> list = this.$bucketIds;
                    Intrinsics.checkNotNullExpressionValue(list, "$bucketIds");
                    if (!list.isEmpty()) {
                        MediaObject f = fue.b(t1l.i0.toString() + IOUtils.DIR_SEPARATOR_UNIX + this.$bucketIds.get(0)).f();
                        if (f instanceof shc) {
                            shc = (shc) f;
                        } else {
                            shc = null;
                        }
                        if (shc != null) {
                            shc.a0();
                            e01.c().V(shc);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            kg8.o("CreateAlbumOperation", "doOperation: cast exception ,updateToCloudMediaSet is null", null);
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0220a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: CreateAlbumOperation.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CreateAlbumOperation$doOperation$1$resultEntry$1", f = "CreateAlbumOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super z3j>, Object> {
            final /* synthetic */ Function0<z3j> $fileOperation;
            int label;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(Function0<z3j> function0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.$fileOperation = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.$fileOperation, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return this.$fileOperation.invoke();
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super z3j> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.z3j, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gx4 gx4, FragmentActivity fragmentActivity, View view, int i, int i2, Function1<? super z3j, Unit> function1, Function0<z3j> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = gx4;
            this.$activity = fragmentActivity;
            this.$view = view;
            this.$titleId = i;
            this.$opType = i2;
            this.$handleResult = function1;
            this.$fileOperation = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$activity, this.$view, this.$titleId, this.$opType, this.$handleResult, this.$fileOperation, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                gx4 gx4 = this.this$0;
                FragmentActivity fragmentActivity = this.$activity;
                View view = this.$view;
                int i2 = this.$titleId;
                int i3 = this.$opType;
                if (i3 == 0) {
                    COUISnackBar cOUISnackBar = gx4.s;
                    if (cOUISnackBar != null) {
                        cOUISnackBar.dismiss();
                    }
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    COUISnackBar make = COUISnackBar.make(view, context.getResources().getString(R$string.base_virtual_set_move), 1000000);
                    ImageView imageView = (ImageView) make.findViewById(R$id.iv_snack_bar_icon);
                    String string = make.getContext().getResources().getString(R$string.common_cancel);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    make.setOnAction(string, new f3f(gx4, 1));
                    Lazy<Integer> lazy = BottomMenuHelper.o;
                    Context context2 = make.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    Intrinsics.checkNotNull(imageView);
                    BottomMenuHelper.e.a(context2, imageView);
                    make.setOnStatusChangeListener(new ex4(make, imageView, gx4));
                    make.show();
                    gx4.s = make;
                } else if (i3 != 1) {
                    gx4.getClass();
                } else {
                    if (gx4.q == null) {
                        wtb wtb = new wtb(fragmentActivity);
                        h6i h6i = wtb.c;
                        AlertDialog alertDialog = h6i.b;
                        if (alertDialog != null) {
                            alertDialog.setTitle(i2);
                        }
                        h6i.f10411a.i(i2);
                        wtb.e = new dx4(gx4);
                        gx4.q = wtb;
                    }
                    wtb wtb2 = gx4.q;
                    if (wtb2 != null) {
                        wtb2.d(300);
                    }
                }
                CoroutineDispatcher b2 = tfj.b(Dispatchers.INSTANCE);
                b bVar = new b(this.$fileOperation, null);
                this.label = 1;
                obj = BuildersKt.withContext(b2, bVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3j z3j = (z3j) obj;
            kg8.e("CreateAlbumOperation", "doOperation, resultEntry:" + z3j, null);
            gx4 gx42 = this.this$0;
            Function1<z3j, Unit> function1 = this.$handleResult;
            int i4 = this.$opType;
            if (i4 == 0) {
                COUISnackBar cOUISnackBar2 = gx42.s;
                if (cOUISnackBar2 != null) {
                    cOUISnackBar2.dismiss();
                }
                COUISnackBar cOUISnackBar3 = gx42.s;
                if (cOUISnackBar3 != null) {
                    cOUISnackBar3.setOnStatusChangeListener(null);
                }
                if (z3j != null) {
                    function1.invoke(z3j);
                }
            } else if (i4 != 1) {
                gx42.getClass();
            } else {
                wtb wtb3 = gx42.q;
                if (wtb3 == null || !wtb3.c.f()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    fx4 fx4 = new fx4(z3j, function1);
                    wtb wtb4 = gx42.q;
                    if (wtb4 != null) {
                        wtb4.f = fx4;
                    }
                    if (wtb4 != null) {
                        wtb4.c(true);
                    }
                } else {
                    wtb wtb5 = gx42.q;
                    if (wtb5 != null) {
                        wtb5.c(false);
                    }
                    if (z3j != null) {
                        function1.invoke(z3j);
                    }
                }
            }
            gx4 gx43 = this.this$0;
            String str = gx43.j;
            if (!gx43.l && str != null) {
                String g = oj5.k.g(str);
                ArrayList f = com.oplus.gallery.standard_lib.file.utils.a.f(g);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("uriType", "1");
                Intrinsics.checkNotNull(f);
                pqi.b.b(f, g, this.this$0.k, Calendar.getInstance().getTimeInMillis(), linkedHashMap);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C0220a aVar = new C0220a(f, null);
                this.label = 2;
                if (BuildersKt.withContext(io2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gx4(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    public static final void n(gx4 gx4, z3j z3j, String str) {
        gx4.getClass();
        if (z3j.f12833a == 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            rue rue = z1n.f12811a;
            ArrayList<fue> arrayList = gx4.m;
            int h = z1n.h(arrayList);
            linkedHashMap.put("1", String.valueOf(arrayList.size() - h));
            linkedHashMap.put("2", String.valueOf(h));
            linkedHashMap.put("3", String.valueOf(z1n.f(arrayList)));
            linkedHashMap.put("4", String.valueOf(z1n.e(arrayList)));
            String str2 = gx4.k;
            if (str2 != null) {
                String h2 = ydb.h(linkedHashMap);
                Intrinsics.checkNotNullExpressionValue(h2, "toJson(...)");
                Intrinsics.checkNotNullParameter(h2, "cnt");
                Intrinsics.checkNotNullParameter(str, "addType");
                Intrinsics.checkNotNullParameter(str2, "selfName");
                fn0.a("2006002030", new rn0(h2, str, str2));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        HashMap hashMap = new HashMap();
        hashMap.put("target_album_set_name", this.j);
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.m);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "create_album";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        WeakReference<Fragment> weakReference;
        Unit unit;
        String str;
        Map<String, Object> map = this.b;
        Object obj = map.get("fragment_ref");
        String str2 = null;
        if (obj instanceof WeakReference) {
            weakReference = (WeakReference) obj;
        } else {
            weakReference = null;
        }
        if (weakReference != null) {
            this.i = weakReference;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        int i = 0;
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("CreateAlbumOperation", "onCheckAndPrepare, fragmentRef = null", null, "failed_param_no_context", null), false, 10);
            return false;
        }
        Object obj2 = map.get("target_album_name");
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        this.j = str;
        Object obj3 = map.get("mime_type");
        if (obj3 instanceof String) {
            str2 = (String) obj3;
        }
        if (!Intrinsics.areEqual(str2, VideoUtils.IMAGE_UNSPECIFIED)) {
            if (Intrinsics.areEqual(str2, VideoUtils.VIDEO_UNSPECIFIED)) {
                i = 1;
            } else {
                i = 2;
            }
        }
        this.o = i;
        return true;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final void i(int i) {
        bx4 bx4;
        prk prk;
        if (i == 1 && (bx4 = this.n) != null && (prk = bx4.c) != null) {
            prk.d();
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Unit unit;
        FragmentActivity activity;
        WeakReference<Fragment> weakReference = this.i;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentFragmentRef");
            weakReference = null;
        }
        Fragment fragment = weakReference.get();
        if (fragment == null || (activity = fragment.getActivity()) == null) {
            unit = null;
        } else if (this.j != null) {
            this.l = true;
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            p(supportFragmentManager);
            unit = Unit.INSTANCE;
        } else {
            bx4 bx4 = new bx4(activity, new jx4(this, activity));
            this.n = bx4;
            bx4.a();
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_context", null), false, 10);
        }
        return Unit.INSTANCE;
    }

    public final void o(FragmentActivity fragmentActivity, View view, int i, Function0<z3j> function0, Function1<? super z3j, Unit> function1, int i2) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragmentActivity), tfj.i(Dispatchers.INSTANCE).plus(tfj.f10336a), null, new a(this, fragmentActivity, view, i, i2, function1, function0, null), 2, null);
    }

    public final void p(FragmentManager fragmentManager) {
        Bundle createBundle = new SelectInputData(0, true, false, this.o, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, null, null, null, null, null, "from_create_alum", null, false, 0, 0, false, false, 133169141, null).createBundle();
        createBundle.putString("request_key", "createAlbumOperation.requestKey");
        createBundle.putString("create_album_name", this.k);
        PanelDialog panelDialog = (PanelDialog) k53.a(fragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
        if (panelDialog != null) {
            panelDialog.R1("createAlbumOperation.requestKey", new FragmentResultListener() { // from class: com.oplus.aiunit.vision.cx4
                @Override // androidx.fragment.app.FragmentResultListener
                public final void onFragmentResult(String str, Bundle bundle) {
                    FragmentActivity activity;
                    View view;
                    String str2;
                    gx4 gx4 = gx4.this;
                    Intrinsics.checkNotNullParameter(gx4, "this$0");
                    Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                    gx4.getClass();
                    if (bundle == null) {
                        gxc.m(gx4, "result_failed", null, new gxc.c("failed_param_no_data", TrackHelper.KEY_CANCEL), false, 10);
                        return;
                    }
                    Integer num = null;
                    if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
                        if (bundle.getBoolean("download_orig_fail", false)) {
                            kg8.K("CreateAlbumOperation", "onSelectionFinished: download fail", null);
                            kim.g(R$string.base_copy_to_down_fail);
                        }
                        kg8.K("CreateAlbumOperation", "onSelectionFinished: cancel select items.", null);
                        gxc.m(gx4, "result_cancel", null, new gxc.c(TrackHelper.KEY_CANCEL, TrackHelper.KEY_CANCEL), false, 10);
                        return;
                    }
                    String[] stringArray = bundle.getStringArray("result_data_list");
                    if (stringArray == null) {
                        stringArray = new String[0];
                    }
                    ArrayList<fue> arrayList = gx4.m;
                    ArrayList arrayList2 = new ArrayList(stringArray.length);
                    for (String str3 : stringArray) {
                        arrayList2.add(fue.b(str3));
                    }
                    arrayList.addAll(arrayList2);
                    WeakReference<Fragment> weakReference = gx4.i;
                    if (weakReference == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentFragmentRef");
                        weakReference = null;
                    }
                    Fragment fragment = weakReference.get();
                    if (fragment == null || (activity = fragment.getActivity()) == null) {
                        kg8.K("CreateAlbumOperation", "onSelectionFinished: activity is null", null);
                        gxc.m(gx4, "result_cancel", null, new gxc.c(TrackHelper.KEY_CANCEL, TrackHelper.KEY_CANCEL), false, 10);
                        return;
                    }
                    WeakReference<Fragment> weakReference2 = gx4.i;
                    if (weakReference2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentFragmentRef");
                        weakReference2 = null;
                    }
                    Fragment fragment2 = weakReference2.get();
                    if (fragment2 == null || (view = fragment2.getView()) == null) {
                        kg8.K("CreateAlbumOperation", "onSelectionFinished: view is null", null);
                        gxc.m(gx4, "result_cancel", null, new gxc.c(TrackHelper.KEY_CANCEL, TrackHelper.KEY_CANCEL), false, 10);
                        return;
                    }
                    Map<String, Object> map = gx4.b;
                    Object obj = map.get("current_bucketid");
                    if (obj != null) {
                        str2 = obj.toString();
                    } else {
                        str2 = null;
                    }
                    int i = bundle.getInt("result_op_type", 0);
                    Object obj2 = map.get("from_card_case_type");
                    if (obj2 instanceof Integer) {
                        num = (Integer) obj2;
                    }
                    gx4.t = num;
                    if (i == 1) {
                        kx4 kx4 = new kx4(gx4);
                        kx4.r = new lx4(gx4);
                        gx4.p = kx4;
                        gx4.o(activity, view, R$string.base_copying, new mx4(gx4, str2), new nx4(gx4, activity), i);
                    } else {
                        gx4.p = new ox4(gx4);
                        gx4.o(activity, view, R$string.base_virtual_set_move, new px4(gx4, str2), new qx4(gx4, activity), i);
                    }
                    String str4 = gx4.j;
                    if (str4 == null) {
                        str4 = "";
                    }
                    gxc.m(gx4, null, MapsKt.mapOf(TuplesKt.to("album_name", str4)), null, false, 13);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
