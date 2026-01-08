package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.pqi;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.selectionpage.SelectAlbumInputData;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.support.snackbar.R$id;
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
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.IOUtils;

/* compiled from: MoveToOperation.kt */
@SourceDebugExtension({"SMAP\nMoveToOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveToOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveToOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,492:1\n1#2:493\n1864#3,3:494\n*S KotlinDebug\n*F\n+ 1 MoveToOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveToOperation\n*L\n304#1:494,3\n*E\n"})
/* loaded from: classes8.dex */
public final class s9d extends f9d {
    public List<fue> m = CollectionsKt.emptyList();
    public WeakReference<Fragment> n;
    public String o;
    public int p;
    public fue q;
    public String r;
    public Bundle s;
    public boolean t;
    public int u;
    public int v;
    public COUISnackBar w;

    /* compiled from: MoveToOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.MoveToOperation$onSelectionFinished$3", f = "MoveToOperation.kt", i = {0}, l = {374, 387}, m = "invokeSuspend", n = {"isVideoFiltered"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nMoveToOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MoveToOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/MoveToOperation$onSelectionFinished$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,492:1\n1#2:493\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ Ref.ObjectRef<String> $targetCustomAlbumName;
        final /* synthetic */ View $view;
        Object L$0;
        int label;
        final /* synthetic */ s9d this$0;

        /* compiled from: MoveToOperation.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.MoveToOperation$onSelectionFinished$3$1$2", f = "MoveToOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.s9d$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0452a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.ObjectRef<String> $targetCustomAlbumName;
            int label;
            final /* synthetic */ s9d this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0452a(s9d s9d, Ref.ObjectRef<String> objectRef, Continuation<? super C0452a> continuation) {
                super(2, continuation);
                this.this$0 = s9d;
                this.$targetCustomAlbumName = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0452a(this.this$0, this.$targetCustomAlbumName, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                shc shc;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    oj5 oj5 = oj5.k;
                    String str = this.this$0.r;
                    Intrinsics.checkNotNull(str);
                    String g = oj5.g(str);
                    ArrayList f = com.oplus.gallery.standard_lib.file.utils.a.f(g);
                    Intrinsics.checkNotNull(f);
                    pqi.b.a(f, g, this.$targetCustomAlbumName.element, Calendar.getInstance().getTimeInMillis());
                    if (!f.isEmpty()) {
                        MediaObject f2 = fue.b(t1l.i0.toString() + IOUtils.DIR_SEPARATOR_UNIX + f.get(0)).f();
                        if (f2 instanceof shc) {
                            shc = (shc) f2;
                        } else {
                            shc = null;
                        }
                        if (shc != null) {
                            shc.a0();
                            e01.c().V(shc);
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0452a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: MoveToOperation.kt */
        @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.MoveToOperation$onSelectionFinished$3$resultEntry$1", f = "MoveToOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes8.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super z3j>, Object> {
            final /* synthetic */ String $bucketId;
            int label;
            final /* synthetic */ s9d this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(s9d s9d, String str, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = s9d;
                this.$bucketId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.$bucketId, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Integer num;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    s9d s9d = this.this$0;
                    List<fue> list = s9d.m;
                    String str = s9d.r;
                    fue fue = s9d.q;
                    Object obj2 = s9d.b.get("from_page");
                    if (obj2 instanceof Integer) {
                        num = (Integer) obj2;
                    } else {
                        num = null;
                    }
                    return s9d.r(list, str, fue, num, this.$bucketId);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super z3j> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(s9d s9d, View view, FragmentActivity fragmentActivity, Ref.ObjectRef<String> objectRef, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = s9d;
            this.$view = view;
            this.$activity = fragmentActivity;
            this.$targetCustomAlbumName = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$view, this.$activity, this.$targetCustomAlbumName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.BooleanRef booleanRef;
            Object obj2;
            String str;
            wmc wmc;
            boolean z;
            String str2;
            boolean z2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z3 = false;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                s9d s9d = this.this$0;
                View view = this.$view;
                COUISnackBar cOUISnackBar = s9d.w;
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
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                String string = context2.getResources().getString(R$string.common_cancel);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                make.setOnAction(string, new em2(s9d, 2));
                Lazy<Integer> lazy = BottomMenuHelper.o;
                Context context3 = make.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                Intrinsics.checkNotNull(imageView);
                BottomMenuHelper.e.a(context3, imageView);
                make.setOnStatusChangeListener(new t9d(make, imageView, s9d));
                make.show();
                s9d.w = make;
                fue fue = this.this$0.q;
                if (fue != null) {
                    wmc = j45.h(fue);
                } else {
                    wmc = null;
                }
                if (wmc == null || (wmc.h() & 17179869184L) == 0) {
                    z = false;
                } else {
                    z = true;
                }
                booleanRef = new Ref.BooleanRef();
                if (z) {
                    int size = this.this$0.m.size();
                    s9d s9d2 = this.this$0;
                    s9d2.m = z1n.b(s9d2.m);
                    if (this.this$0.m.size() != size) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    booleanRef.element = z2;
                }
                fue fue2 = this.this$0.q;
                if (fue2 != null) {
                    str2 = fue2.b;
                } else {
                    str2 = null;
                }
                CoroutineDispatcher b2 = tfj.b(Dispatchers.INSTANCE);
                b bVar = new b(this.this$0, str2, null);
                this.L$0 = booleanRef;
                this.label = 1;
                obj2 = BuildersKt.withContext(b2, bVar, this);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                booleanRef = (Ref.BooleanRef) this.L$0;
                obj2 = obj;
            } else if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z3j z3j = (z3j) obj2;
            kg8.e("MoveToOperation", "onSelectionFinished, resultEntry:" + z3j, null);
            s9d s9d3 = this.this$0;
            COUISnackBar cOUISnackBar2 = s9d3.w;
            if (cOUISnackBar2 != null) {
                cOUISnackBar2.dismiss();
            }
            COUISnackBar cOUISnackBar3 = s9d3.w;
            if (cOUISnackBar3 != null) {
                cOUISnackBar3.setOnStatusChangeListener(null);
            }
            if (z3j != null) {
                s9d s9d4 = this.this$0;
                FragmentActivity fragmentActivity = this.$activity;
                Ref.ObjectRef<String> objectRef = this.$targetCustomAlbumName;
                boolean z4 = booleanRef.element;
                s9d4.getClass();
                int i2 = z3j.f12833a;
                if (i2 != 0) {
                    if (i2 == 1 || i2 == 2) {
                        Resources resources = fragmentActivity.getResources();
                        int i3 = R$plurals.base_move_image_filter_failed_tip;
                        int i4 = z3j.c;
                        String quantityString = resources.getQuantityString(i3, i4, Integer.valueOf(i4));
                        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                        kim.h(quantityString);
                    } else if (i2 == 3) {
                        kim.g(R$string.base_move_to_fail);
                    } else if (i2 == 4) {
                        wcl.c(fragmentActivity, z3j.e, z3j.f, 0);
                    } else if (i2 == 6) {
                        kg8.b("MoveToOperation", 3, "[handleMoveResult] user cancel move");
                    }
                } else if (z4) {
                    kim.h(fragmentActivity.getResources().getQuantityString(R$plurals.base_photo_move_success_video_cannot_move, z3j.b));
                } else {
                    kim.g(R$string.base_move_to_success);
                }
                HashMap hashMap = new HashMap();
                hashMap.put("album_name", CollectionsKt.arrayListOf(s9d4.r));
                if (s9d4.q == null) {
                    z3 = true;
                }
                hashMap.put("create_new_album", Boxing.boxBoolean(z3));
                Unit unit = Unit.INSTANCE;
                gxc.m(s9d4, null, hashMap, null, false, 13);
                String str3 = objectRef.element;
                if (!(str3 == null || (str = s9d4.r) == null || Intrinsics.areEqual(str, str3))) {
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    C0452a aVar = new C0452a(s9d4, objectRef, null);
                    this.L$0 = null;
                    this.label = 2;
                    if (BuildersKt.withContext(io2, aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s9d(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.f9d, com.oplus.aiunit.vision.gxc
    public final Map c() {
        Integer num;
        String str;
        HashMap hashMap = new HashMap();
        Object obj = this.b.get("items_media_type");
        String str2 = null;
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num != null) {
            str = num.toString();
        } else {
            str = null;
        }
        hashMap.put("items_media_type", str);
        fue fue = this.q;
        if (fue != null) {
            str2 = fue.toString();
        }
        hashMap.put("target_album_set_path", str2);
        hashMap.put("target_album_set_name", this.r);
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.f9d, com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.m);
    }

    @Override // com.oplus.aiunit.vision.f9d, com.oplus.aiunit.vision.gxc
    public final String f() {
        return "append_to";
    }

    @Override // com.oplus.aiunit.vision.f9d, com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List<fue> list;
        boolean z;
        WeakReference<Fragment> weakReference;
        String str;
        Integer num;
        Boolean bool;
        Map<String, Object> map = this.b;
        Object obj = map.get("path_list");
        Boolean bool2 = null;
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        List<fue> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            gxc.m(this, "result_error_no_data", null, iu.a("CollageOperation", "onCheckAndPrepare, path list = null", null, "failed_param_no_data", "onCheckAndPrepare, pathList = null"), false, 10);
            return false;
        }
        this.m = list;
        Object obj2 = map.get("fragment_ref");
        if (obj2 instanceof WeakReference) {
            weakReference = (WeakReference) obj2;
        } else {
            weakReference = null;
        }
        if (weakReference == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("MoveToOperation", "onCheckAndPrepare, fragment = null", null, "failed_param_no_context", "onCheckAndPrepare"), false, 10);
            return false;
        }
        this.n = weakReference;
        Object obj3 = map.get("album_set_path");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        if (str == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("MoveToOperation", "onCheckAndPrepare, albumPath = null", null, "failed_param_no_data", "onCheckAndPrepare, albumPath = null"), false, 10);
            return false;
        }
        this.o = str;
        Object obj4 = map.get("items_media_type");
        if (obj4 instanceof Integer) {
            num = (Integer) obj4;
        } else {
            num = null;
        }
        if (num != null) {
            num.intValue();
            this.p = num.intValue();
            Object obj5 = map.get("is_from_timeline");
            if (obj5 instanceof Boolean) {
                bool = (Boolean) obj5;
            } else {
                bool = null;
            }
            if (bool != null) {
                this.t = bool.booleanValue();
            }
            Object obj6 = map.get("is_start_activity");
            if (obj6 instanceof Boolean) {
                bool2 = (Boolean) obj6;
            }
            if (bool2 != null) {
                bool2.booleanValue();
            }
            return true;
        }
        gxc.m(this, "result_error_no_data", null, wv4.a("MoveToOperation", "onCheckAndPrepare, itemsMediaType = null", null, "failed_param_no_data", "itemsMediaType = null"), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.f9d, com.oplus.aiunit.vision.gxc
    public final /* bridge */ /* synthetic */ Unit j() {
        t();
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.f9d
    public final void s() {
        e01.c().t("sync_incr", "sync_type_move_file");
    }

    @Override // com.oplus.aiunit.vision.f9d
    public final void t() {
        Fragment fragment;
        FragmentActivity activity;
        Lifecycle lifecycle;
        if (Intrinsics.areEqual(e01.c().E0(), Boolean.TRUE)) {
            WeakReference<Fragment> weakReference = this.n;
            if (weakReference != null && (fragment = weakReference.get()) != null && (activity = fragment.getActivity()) != null) {
                yv7 yv7 = new yv7(activity, this.m, new r9d(this), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MOVE_TO);
                yv7.a();
                mp1 b = yv7.b();
                if (b != null) {
                    wv7.c(b);
                    WeakReference<Lifecycle> weakReference2 = this.h;
                    if (weakReference2 != null && (lifecycle = weakReference2.get()) != null) {
                        Intrinsics.checkNotNull(lifecycle);
                        Intrinsics.checkNotNullParameter(b, "<this>");
                        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                        fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b));
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        w();
    }

    public final void w() {
        FragmentActivity fragmentActivity;
        TrackCallerEntry trackCallerEntry;
        String str;
        String str2;
        String str3;
        String path;
        Fragment fragment;
        WeakReference<Fragment> weakReference = this.n;
        Context context = null;
        if (weakReference == null || (fragment = weakReference.get()) == null) {
            fragmentActivity = null;
        } else {
            fragmentActivity = fragment.getActivity();
        }
        if (fragmentActivity == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("MoveToOperation", "onRun, activity = null", null, "failed_param_no_context", "onRun, activity = null"), false, 10);
            return;
        }
        rue rue = z1n.f12811a;
        this.u = z1n.h(this.m);
        this.v = this.m.size() - this.u;
        Object obj = this.b.get("track_caller_entry");
        if (obj instanceof TrackCallerEntry) {
            trackCallerEntry = (TrackCallerEntry) obj;
        } else {
            trackCallerEntry = null;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        String string = fragmentActivity.getString(R$string.base_move_to_album);
        int i = this.p;
        String str4 = this.o;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumPath");
            str = null;
        } else {
            str = str4;
        }
        int size = this.m.size();
        Bundle bundle = new Bundle();
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        bundle.putString("model_name", context.getString(R$string.common_set_label_local_albums));
        bundle.putInt(RequestParamConstant.RSP_KEY_MODE, 8584);
        bundle.putInt("not_support_tip_id", R$string.base_video_cannot_move_to_album);
        Bundle createBundle = new SelectAlbumInputData(string, 0, null, str, size, i, "/Local/AllSelectableSet", bundle, false, 262, null).createBundle();
        createBundle.putBoolean("is_from_timeline", this.t);
        createBundle.putInt("image_count", this.v);
        String str5 = "";
        if (trackCallerEntry == null || (str2 = trackCallerEntry.getPage()) == null) {
            str2 = str5;
        }
        createBundle.putString("current_page", str2);
        if (trackCallerEntry == null || (str3 = trackCallerEntry.getCurrentAlbumName()) == null) {
            str3 = str5;
        }
        createBundle.putString("current_album_name", str3);
        if (!(trackCallerEntry == null || (path = trackCallerEntry.getPath()) == null)) {
            str5 = path;
        }
        createBundle.putString("path", str5);
        createBundle.putString("menu_action_id", "3");
        ArrayList<String> arrayList = new ArrayList<>();
        int i2 = 0;
        for (Object obj2 : this.m) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            fue fue = (fue) obj2;
            if (i2 < 3) {
                arrayList.add(fue.toString());
            }
            i2 = i3;
        }
        createBundle.putStringArrayList("path_list", arrayList);
        createBundle.putString("request_key", "moveToSelectAlbum.requestKey");
        createBundle.putString("create_album_add_type", "2");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("1", String.valueOf(this.v));
        linkedHashMap.put("2", String.valueOf(this.u));
        rue rue2 = z1n.f12811a;
        linkedHashMap.put("3", String.valueOf(z1n.f(this.m)));
        linkedHashMap.put("4", String.valueOf(z1n.e(this.m)));
        String h = ydb.h(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
        createBundle.putString("create_album_res_count", h);
        PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_album_panel_dialog"), 8);
        if (panelDialog != null) {
            panelDialog.R1("moveToSelectAlbum.requestKey", new FragmentResultListener() { // from class: com.oplus.aiunit.vision.q9d
                @Override // androidx.fragment.app.FragmentResultListener
                public final void onFragmentResult(String str6, Bundle bundle2) {
                    s9d s9d = s9d.this;
                    Intrinsics.checkNotNullParameter(s9d, "this$0");
                    Intrinsics.checkNotNullParameter(str6, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(bundle2, "bundle");
                    s9d.s = bundle2;
                    s9d.x(bundle2);
                }
            });
            panelDialog.f = new vf0(this, 1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.String] */
    public final void x(Bundle bundle) {
        FragmentActivity fragmentActivity;
        Fragment fragment;
        shc shc;
        String str;
        Fragment fragment2;
        if (bundle == null) {
            gxc.m(this, "result_failed", null, new gxc.c(TrackHelper.KEY_CANCEL, "no data"), false, 10);
            return;
        }
        View view = null;
        if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
            kg8.K("MoveToOperation", "onSelectionFinished: cancel select items.", null);
            gxc.m(this, "result_cancel", null, new gxc.c(TrackHelper.KEY_CANCEL, TrackHelper.KEY_CANCEL), false, 10);
            return;
        }
        WeakReference<Fragment> weakReference = this.n;
        if (weakReference == null || (fragment2 = weakReference.get()) == null) {
            fragmentActivity = null;
        } else {
            fragmentActivity = fragment2.getActivity();
        }
        if (fragmentActivity == null) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_context", "onSelectionFinished, activity = null"), false, 10);
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (bundle.getInt("result_type") == 0) {
            fue b = fue.b(bundle.getString("result_data"));
            this.q = b;
            MediaObject f = b.f();
            if (f instanceof shc) {
                shc = (shc) f;
            } else {
                shc = null;
            }
            if (shc != null) {
                if (!shc.U()) {
                    shc = null;
                }
                if (shc != null) {
                    str = shc.v();
                    this.r = str;
                }
            }
            str = null;
            this.r = str;
        } else if (bundle.getInt("result_type") == 2) {
            this.q = null;
            this.r = bundle.getString("result_real_album_name");
            objectRef.element = bundle.getString("result_custom_album_name");
        }
        WeakReference<Fragment> weakReference2 = this.n;
        if (!(weakReference2 == null || (fragment = weakReference2.get()) == null)) {
            view = fragment.getView();
        }
        if (view == null) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_context", "onSelectionFinished, view = null"), false, 10);
        } else {
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new a(this, view, fragmentActivity, objectRef, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.f9d, com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
