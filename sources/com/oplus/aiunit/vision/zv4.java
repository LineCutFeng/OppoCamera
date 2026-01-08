package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.core.provider.FontsContractCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.y18;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.selectionpage.SelectAlbumInputData;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CopyToOperation.kt */
@SourceDebugExtension({"SMAP\nCopyToOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CopyToOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CopyToOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,450:1\n1864#2,3:451\n1#3:454\n*S KotlinDebug\n*F\n+ 1 CopyToOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CopyToOperation\n*L\n240#1:451,3\n*E\n"})
/* loaded from: classes8.dex */
public final class zv4 extends uu4 {
    public int A;
    public wtb B;
    public WeakReference<Fragment> t;
    public String u;
    public int v;
    public fue w;
    public String x;
    public Bundle y;
    public int z;
    public List<fue> s = CollectionsKt.emptyList();
    public final wcl C = new wcl();

    /* compiled from: CopyToOperation.kt */
    @DebugMetadata(c = "com.oplus.gallery.business_lib.menuoperation.item.CopyToOperation$onSelectionFinished$3", f = "CopyToOperation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nCopyToOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CopyToOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CopyToOperation$onSelectionFinished$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,450:1\n1#2:451\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FragmentActivity $activity;
        final /* synthetic */ Ref.ObjectRef<String> $targetCustomAlbumName;
        int label;
        final /* synthetic */ zv4 this$0;

        /* compiled from: CopyToOperation.kt */
        /* renamed from: com.oplus.aiunit.vision.zv4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0612a implements y18 {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ zv4 f13150a;
            public final /* synthetic */ FragmentActivity b;
            public final /* synthetic */ Ref.ObjectRef<String> c;

            public C0612a(zv4 zv4, FragmentActivity fragmentActivity, Ref.ObjectRef<String> objectRef) {
                this.f13150a = zv4;
                this.b = fragmentActivity;
                this.c = objectRef;
            }

            @Override // com.oplus.aiunit.vision.y18
            public final void a(int i, String str, boolean z) {
                if (z) {
                    zv4 zv4 = this.f13150a;
                    zv4.getClass();
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new xv4(zv4, this.b, this.c.element, null), 2, null);
                    return;
                }
                kg8.K("CopyToOperation", dl2.a("downloadOrigAndCopyTo, download fail , errCode is ", i, ", errMsg is ", str), null);
                gxc.m(this.f13150a, "result_failed", null, null, true, 6);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FragmentActivity fragmentActivity, zv4 zv4, Ref.ObjectRef<String> objectRef, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$activity = fragmentActivity;
            this.this$0 = zv4;
            this.$targetCustomAlbumName = objectRef;
        }

        /* access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(C0612a aVar) {
            y18.a.a(aVar, false, 0, 6);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$activity, this.this$0, this.$targetCustomAlbumName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Lifecycle lifecycle;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                C0612a aVar = new C0612a(this.this$0, this.$activity, this.$targetCustomAlbumName);
                yv7 yv7 = new yv7(this.$activity, this.this$0.s, aVar, FileProcessScene.DOWNLOAD_ORIGIN_SCENE_COPY_TO);
                yv7.a();
                yv7.g = new z3b(aVar);
                mp1 b = yv7.b();
                if (b != null) {
                    zv4 zv4 = this.this$0;
                    wv7.c(b);
                    WeakReference<Lifecycle> weakReference = zv4.h;
                    if (!(weakReference == null || (lifecycle = weakReference.get()) == null)) {
                        Intrinsics.checkNotNull(lifecycle);
                        Intrinsics.checkNotNullParameter(b, "<this>");
                        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                        fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b));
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
    public zv4(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    public final void A(Context context, z3j z3j, boolean z) {
        wtb wtb;
        boolean z2 = false;
        if (z3j != null) {
            int i = z3j.f12833a;
            int i2 = z3j.b;
            if (i != 0) {
                if (i == 2) {
                    String string = context.getResources().getString(R$string.base_copy_image_filter_failed_tip);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    kim.h(string);
                } else if (i == 4) {
                    if (z3j.d > 0 && (wtb = this.B) != null) {
                        wtb.c(false);
                    }
                    if (z3j.f == StorageLimitHelper.State.NO_SPACE) {
                        this.C.b(context, z3j.i, z3j.j, StorageLimitHelper.Scene.COPY_TO);
                    }
                } else if (i == 5) {
                    String quantityString = context.getResources().getQuantityString(R$plurals.base_item_already_exist, z3j.h);
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                    kim.h(quantityString);
                } else if (i == 6) {
                    String quantityString2 = context.getResources().getQuantityString(R$plurals.base_copy_success_item, i2, Integer.valueOf(i2));
                    Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
                    kim.h(quantityString2);
                }
            } else if (z) {
                kim.h(context.getResources().getQuantityString(R$plurals.base_photo_copy_success_video_cannot_copy, i2));
            } else {
                kim.g(R$string.base_copy_success);
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("album_name", CollectionsKt.arrayListOf(this.x));
        if (this.w == null) {
            z2 = true;
        }
        hashMap.put("create_new_album", Boolean.valueOf(z2));
        Unit unit = Unit.INSTANCE;
        gxc.m(this, null, hashMap, null, false, 13);
    }

    /* JADX WARN: Type inference failed for: r11v2, types: [T, java.lang.String] */
    public final void B(Bundle bundle) {
        FragmentActivity fragmentActivity;
        shc shc;
        String str;
        Fragment fragment;
        if (bundle == null) {
            gxc.m(this, "result_failed", null, new gxc.c(TrackHelper.KEY_CANCEL, "no data"), false, 10);
        } else if (bundle.getInt(FontsContractCompat.Columns.RESULT_CODE) != -1) {
            kg8.K("CopyToOperation", "onSelectionFinished: cancel select items.", null);
            gxc.m(this, "result_cancel", null, new gxc.c(TrackHelper.KEY_CANCEL, TrackHelper.KEY_CANCEL), false, 10);
        } else {
            WeakReference<Fragment> weakReference = this.t;
            if (weakReference == null || (fragment = weakReference.get()) == null) {
                fragmentActivity = null;
            } else {
                fragmentActivity = fragment.getActivity();
            }
            if (fragmentActivity == null) {
                gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_context", "onSelectionFinished, activity = null"), false, 10);
                return;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (bundle.getInt("result_type") == 0) {
                fue b = fue.b(bundle.getString("result_data"));
                this.w = b;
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
                        this.x = str;
                    }
                }
                str = null;
                this.x = str;
            } else if (bundle.getInt("result_type") == 2) {
                this.w = null;
                this.x = bundle.getString("result_real_album_name");
                objectRef.element = bundle.getString("result_custom_album_name");
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new a(fragmentActivity, this, objectRef, null), 2, null);
        }
    }

    @Override // com.oplus.aiunit.vision.uu4, com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List<fue> list;
        boolean z;
        WeakReference<Fragment> weakReference;
        String str;
        Integer num;
        Map<String, Object> map = this.b;
        Object obj = map.get("path_list");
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
        this.s = list;
        Object obj2 = map.get("fragment_ref");
        if (obj2 instanceof WeakReference) {
            weakReference = (WeakReference) obj2;
        } else {
            weakReference = null;
        }
        if (weakReference == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("CopyToOperation", "onCheckAndPrepare, fragment = null", null, "failed_param_no_context", "onCheckAndPrepare"), false, 10);
            return false;
        }
        this.t = weakReference;
        Object obj3 = map.get("album_set_path");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        if (str == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("CopyToOperation", "onCheckAndPrepare, albumPath = null", null, "failed_param_no_data", "onCheckAndPrepare, albumPath = null"), false, 10);
            return false;
        }
        this.u = str;
        Object obj4 = map.get("items_media_type");
        if (obj4 instanceof Integer) {
            num = (Integer) obj4;
        } else {
            num = null;
        }
        if (num != null) {
            num.intValue();
            this.v = num.intValue();
            return true;
        }
        gxc.m(this, "result_error_no_data", null, wv4.a("CopyToOperation", "onCheckAndPrepare, itemsMediaType = null", null, "failed_param_no_data", "itemsMediaType = null"), false, 10);
        return false;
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
        FragmentActivity fragmentActivity;
        String str;
        Fragment fragment;
        WeakReference<Fragment> weakReference = this.t;
        Context context = null;
        if (weakReference == null || (fragment = weakReference.get()) == null) {
            fragmentActivity = null;
        } else {
            fragmentActivity = fragment.getActivity();
        }
        if (fragmentActivity == null) {
            gxc.m(this, "result_error_no_data", null, wv4.a("CopyToOperation", "onRun, activity = null", null, "failed_param_no_context", "onRun, activity = null"), false, 10);
            return;
        }
        rue rue = z1n.f12811a;
        this.z = z1n.h(this.s);
        this.A = this.s.size() - this.z;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        String string = fragmentActivity.getString(R$string.base_copy_to);
        int i = this.v;
        String str2 = this.u;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("albumPath");
            str = null;
        } else {
            str = str2;
        }
        int size = this.s.size();
        Bundle bundle = new Bundle();
        Context context2 = zt4.f13129a;
        if (context2 != null) {
            context = context2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        bundle.putString("model_name", context.getString(R$string.common_set_label_local_albums));
        bundle.putInt(RequestParamConstant.RSP_KEY_MODE, 8584);
        bundle.putInt("not_support_tip_id", R$string.base_video_cannot_copy_to_album);
        Bundle createBundle = new SelectAlbumInputData(string, 0, null, str, size, i, "/Local/AllSelectableSet", bundle, false, 262, null).createBundle();
        ArrayList<String> arrayList = new ArrayList<>();
        int i2 = 0;
        for (Object obj : this.s) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            fue fue = (fue) obj;
            if (i2 < 3) {
                arrayList.add(fue.toString());
            }
            i2 = i3;
        }
        createBundle.putStringArrayList("path_list", arrayList);
        createBundle.putString("request_key", "copyToSelectAlbum.requestKey");
        createBundle.putString("create_album_add_type", "1");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("1", String.valueOf(this.A));
        linkedHashMap.put("2", String.valueOf(this.z));
        rue rue2 = z1n.f12811a;
        linkedHashMap.put("3", String.valueOf(z1n.f(this.s)));
        linkedHashMap.put("4", String.valueOf(z1n.e(this.s)));
        String h = ydb.h(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
        createBundle.putString("create_album_res_count", h);
        PanelDialog panelDialog = (PanelDialog) k53.a(supportFragmentManager, createBundle, new pkh("router://main/selection_album_panel_dialog"), 8);
        if (panelDialog != null) {
            panelDialog.R1("copyToSelectAlbum.requestKey", new tv4(this, 0));
            panelDialog.f = new uv4(this, 0);
        }
    }

    public final void z(Activity activity, int i, boolean z) {
        if (this.B == null) {
            wtb wtb = new wtb(activity);
            h6i h6i = wtb.c;
            AlertDialog alertDialog = h6i.b;
            if (alertDialog != null) {
                alertDialog.setTitle(i);
            }
            h6i.f10411a.i(i);
            wtb.e = new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.vv4
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    zv4 zv4 = zv4.this;
                    Intrinsics.checkNotNullParameter(zv4, "this$0");
                    wtb wtb2 = zv4.B;
                    if (wtb2 != null) {
                        wtb2.c(false);
                    }
                    zv4.b();
                }
            };
            this.B = wtb;
        }
        if (z) {
            wtb wtb2 = this.B;
            if (wtb2 != null) {
                wtb2.d(0);
                return;
            }
            return;
        }
        wtb wtb3 = this.B;
        if (wtb3 != null) {
            wtb3.d(300);
        }
    }

    @Override // com.oplus.aiunit.vision.uu4, com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
