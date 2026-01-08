package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.gifsynthesis.GifSynthesisSpecificationChecker;
import com.oplus.gallery.business_lib.gifsynthesis.b;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.foundation.util.storage.StorageLimitHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: GifSynthesisTipOperation.kt */
@SourceDebugExtension({"SMAP\nGifSynthesisTipOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisTipOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/GifSynthesisTipOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,357:1\n1549#2:358\n1620#2,3:359\n1864#2,3:362\n1855#2,2:365\n*S KotlinDebug\n*F\n+ 1 GifSynthesisTipOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/GifSynthesisTipOperation\n*L\n245#1:358\n245#1:359,3\n322#1:362,3\n330#1:365,2\n*E\n"})
/* loaded from: classes8.dex */
public final class c59 extends gxc<Unit> {
    public boolean A;
    public String B;
    public WeakReference<BaseFragment> i;
    public int l;
    public boolean m;
    public boolean n;
    public String p;
    public String q;
    public Rect s;
    public Rect t;
    public Drawable u;
    public String v;
    public String w;
    public int x;
    public int y;
    public long z;
    public final ArrayList<fue> j = new ArrayList<>();
    public final ArrayList<String> k = new ArrayList<>();
    public final int o = 7;
    public boolean r = true;

    /* compiled from: GifSynthesisTipOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<GifSynthesisSpecificationChecker.a, Unit> {
        final /* synthetic */ Ref.BooleanRef $checkValidFormat;
        final /* synthetic */ c59 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Ref.BooleanRef booleanRef, c59 c59) {
            super(1);
            this.$checkValidFormat = booleanRef;
            this.this$0 = c59;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GifSynthesisSpecificationChecker.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(GifSynthesisSpecificationChecker.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "checkResult");
            if (aVar.f13558a == GifSynthesisSpecificationChecker.ResultCode.SUCCEED) {
                this.$checkValidFormat.element = true;
                c59 c59 = this.this$0;
                c59.l = aVar.b;
                c59.j.clear();
                this.this$0.j.addAll(aVar.c);
                c59 c592 = this.this$0;
                ArrayList<String> arrayList = c592.k;
                ArrayList<fue> arrayList2 = c592.j;
                ArrayList arrayList3 = new ArrayList();
                Iterator<fue> it = arrayList2.iterator();
                while (it.hasNext()) {
                    MediaObject f = it.next().f();
                    qlc qlc = f instanceof qlc ? (qlc) f : null;
                    if (qlc != null) {
                        arrayList3.add(qlc.w());
                    }
                }
                arrayList.addAll(arrayList3);
                return;
            }
            gxc.m(this.this$0, "result_invalid", MapsKt.mapOf(new Pair("result", aVar)), null, true, 4);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c59(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "default_null";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final void g(HashMap hashMap) {
        gxc.m(this, "result_success", null, null, true, 6);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        String str;
        Throwable th;
        WeakReference<BaseFragment> weakReference;
        String str2;
        String str3;
        Rect rect;
        Rect rect2;
        Drawable drawable;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Rect rect3;
        Rect rect4;
        Drawable drawable2;
        String str9;
        String str10;
        String str11;
        Map<String, Object> map = this.b;
        try {
            Result.Companion companion = Result.Companion;
            Object obj = map.get("action_gif_fragment_ref");
            if (obj instanceof WeakReference) {
                weakReference = (WeakReference) obj;
            } else {
                weakReference = null;
            }
            this.i = weakReference;
            if (weakReference == null) {
                kg8.e("GifSynthesisTipOperation", "onCheckAndPrepare, activity = null", null);
                gxc.m(this, "result_failed", null, null, true, 6);
                return false;
            }
            Object obj2 = map.get("action_gif_form_cshot");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            this.m = ((Boolean) obj2).booleanValue();
            Object obj3 = map.get("action_gif_from_olive");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj3).booleanValue();
            this.n = booleanValue;
            str = "GifSynthesisTipOperation";
            try {
                if (this.m) {
                    this.x = 0;
                    Object obj4 = map.get("action_gif_image_uri");
                    if (obj4 instanceof String) {
                        str7 = (String) obj4;
                    } else {
                        str7 = null;
                    }
                    this.p = str7;
                    Object obj5 = map.get("action_gif_image_path");
                    if (obj5 instanceof String) {
                        str8 = (String) obj5;
                    } else {
                        str8 = null;
                    }
                    this.q = str8;
                    Object obj6 = map.get("action_gif_constraint_display_rect");
                    if (obj6 instanceof Rect) {
                        rect3 = (Rect) obj6;
                    } else {
                        rect3 = null;
                    }
                    this.s = rect3;
                    Object obj7 = map.get("action_gif_content_display_rect");
                    if (obj7 instanceof Rect) {
                        rect4 = (Rect) obj7;
                    } else {
                        rect4 = null;
                    }
                    this.t = rect4;
                    Object obj8 = map.get("action_gif_thumbnail");
                    if (obj8 instanceof Drawable) {
                        drawable2 = (Drawable) obj8;
                    } else {
                        drawable2 = null;
                    }
                    this.u = drawable2;
                    Object obj9 = map.get("action_gif_invoker_token");
                    if (obj9 instanceof String) {
                        str9 = (String) obj9;
                    } else {
                        str9 = null;
                    }
                    this.v = str9;
                    Object obj10 = map.get("action_gif_origin_set_path");
                    if (obj10 instanceof String) {
                        str10 = (String) obj10;
                    } else {
                        str10 = null;
                    }
                    this.w = str10;
                    Object obj11 = map.get("action_gif_invalid_image_count");
                    Intrinsics.checkNotNull(obj11, "null cannot be cast to non-null type kotlin.Int");
                    this.l = ((Integer) obj11).intValue();
                    Object obj12 = map.get("action_gif_editor_from_photo");
                    Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Boolean");
                    this.r = ((Boolean) obj12).booleanValue();
                    Object obj13 = map.get("action_gif_best_pic_media_id");
                    Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.Int");
                    this.y = ((Integer) obj13).intValue();
                    Object obj14 = map.get("action_gif_is_lock_mode");
                    Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.Boolean");
                    this.A = ((Boolean) obj14).booleanValue();
                    Object obj15 = map.get("action_gif_best_cshot_Id");
                    Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.Long");
                    this.z = ((Long) obj15).longValue();
                    Object obj16 = map.get("chain_from");
                    if (obj16 instanceof String) {
                        str11 = (String) obj16;
                    } else {
                        str11 = null;
                    }
                    this.B = str11;
                    gxc.m(this, "result_success", null, null, true, 6);
                    return true;
                } else if (!booleanValue) {
                    return n();
                } else {
                    this.x = 2;
                    Object obj17 = map.get("action_gif_image_uri");
                    if (obj17 instanceof String) {
                        str2 = (String) obj17;
                    } else {
                        str2 = null;
                    }
                    this.p = str2;
                    Object obj18 = map.get("action_gif_image_path");
                    if (obj18 instanceof String) {
                        str3 = (String) obj18;
                    } else {
                        str3 = null;
                    }
                    this.q = str3;
                    Object obj19 = map.get("action_gif_constraint_display_rect");
                    if (obj19 instanceof Rect) {
                        rect = (Rect) obj19;
                    } else {
                        rect = null;
                    }
                    this.s = rect;
                    Object obj20 = map.get("action_gif_content_display_rect");
                    if (obj20 instanceof Rect) {
                        rect2 = (Rect) obj20;
                    } else {
                        rect2 = null;
                    }
                    this.t = rect2;
                    Object obj21 = map.get("action_gif_thumbnail");
                    if (obj21 instanceof Drawable) {
                        drawable = (Drawable) obj21;
                    } else {
                        drawable = null;
                    }
                    this.u = drawable;
                    Object obj22 = map.get("action_gif_invoker_token");
                    if (obj22 instanceof String) {
                        str4 = (String) obj22;
                    } else {
                        str4 = null;
                    }
                    this.v = str4;
                    Object obj23 = map.get("action_gif_origin_set_path");
                    if (obj23 instanceof String) {
                        str5 = (String) obj23;
                    } else {
                        str5 = null;
                    }
                    this.w = str5;
                    Object obj24 = map.get("action_gif_editor_from_photo");
                    Intrinsics.checkNotNull(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                    this.r = ((Boolean) obj24).booleanValue();
                    Object obj25 = map.get("action_gif_best_pic_media_id");
                    Intrinsics.checkNotNull(obj25, "null cannot be cast to non-null type kotlin.Int");
                    this.y = ((Integer) obj25).intValue();
                    Object obj26 = map.get("action_gif_is_lock_mode");
                    Intrinsics.checkNotNull(obj26, "null cannot be cast to non-null type kotlin.Boolean");
                    this.A = ((Boolean) obj26).booleanValue();
                    Object obj27 = map.get("chain_from");
                    if (obj27 instanceof String) {
                        str6 = (String) obj27;
                    } else {
                        str6 = null;
                    }
                    this.B = str6;
                    gxc.m(this, "result_success", null, null, true, 6);
                    return true;
                }
            } catch (Throwable th2) {
                th = th2;
                Result.Companion companion2 = Result.Companion;
                Throwable c = vp1.c(th);
                if (c == null) {
                    return false;
                }
                gxc.m(this, "result_failed", null, null, true, 6);
                kg8.o(str, "onCheckAndPrepare :", c);
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            str = "GifSynthesisTipOperation";
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        BaseFragment baseFragment;
        WeakReference<BaseFragment> weakReference = this.i;
        if (!(weakReference == null || (baseFragment = weakReference.get()) == null)) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(baseFragment), null, null, new b59(baseFragment, this, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public final boolean n() {
        List list;
        boolean z;
        qlc qlc;
        boolean z2;
        Object obj = this.b.get("action_gif_path_list");
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        List<fue> list2 = list;
        boolean z3 = true;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.e("GifSynthesisTipOperation", "prepareWithMultiple, path list = null", null);
            return false;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.j.addAll(list2);
        this.x = 1;
        if (!StorageLimitHelper.f(OplusEnvironment.StorageType.PHONE_STORAGE, 31457280)) {
            gxc.m(this, "result_invalid", MapsKt.mapOf(new Pair("result", new GifSynthesisSpecificationChecker.a(GifSynthesisSpecificationChecker.ResultCode.FAILED_NOT_ENOUGH_SPACE, -1, CollectionsKt.emptyList()))), null, true, 4);
            return false;
        }
        GifSynthesisSpecificationChecker gifSynthesisSpecificationChecker = GifSynthesisSpecificationChecker.f13557a;
        a aVar = new a(booleanRef, this);
        IntRange intRange = GifSynthesisSpecificationChecker.b;
        gifSynthesisSpecificationChecker.getClass();
        Intrinsics.checkNotNullParameter(list2, "paths");
        Intrinsics.checkNotNullParameter(intRange, "synthesisThreshold");
        Intrinsics.checkNotNullParameter(aVar, "resultCallback");
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        Ref.IntRef intRef3 = new Ref.IntRef();
        ArrayList arrayList = new ArrayList();
        b bVar = new b(aVar, intRef, arrayList, intRef2, intRef3);
        if (list2.isEmpty()) {
            bVar.invoke((b) new GifSynthesisSpecificationChecker.a(GifSynthesisSpecificationChecker.ResultCode.FAILED_NO_RES, -1, arrayList));
        } else {
            for (fue fue : list2) {
                MediaObject f = fue.f();
                if (f instanceof qlc) {
                    qlc = (qlc) f;
                } else {
                    qlc = null;
                }
                if (qlc != null) {
                    String H = qlc.H();
                    if (t0d.n(H)) {
                        bVar.invoke((b) new GifSynthesisSpecificationChecker.a(GifSynthesisSpecificationChecker.ResultCode.FAILED_HAS_VIDEO, -1, arrayList));
                        break;
                    } else if (t0d.j(H)) {
                        intRef.element++;
                        Intrinsics.checkNotNull(H);
                        boolean c = GifSynthesisSpecificationChecker.c(H);
                        if (!GifSynthesisSpecificationChecker.e(qlc) || !GifSynthesisSpecificationChecker.f(qlc)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!c) {
                            intRef2.element++;
                        }
                        if (!z2) {
                            intRef3.element++;
                        }
                        if (c && z2) {
                            arrayList.add(fue);
                            if (arrayList.size() > intRange.getLast()) {
                                break;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
            int size = arrayList.size();
            int i = intRef.element;
            int i2 = i - size;
            if (size == 0) {
                if (i2 == intRef3.element) {
                    bVar.invoke((b) new GifSynthesisSpecificationChecker.a(GifSynthesisSpecificationChecker.ResultCode.FAILED_PICTURE_PIXEL_INVALID, i2, arrayList));
                } else if (i2 == intRef2.element) {
                    bVar.invoke((b) new GifSynthesisSpecificationChecker.a(GifSynthesisSpecificationChecker.ResultCode.FAILED_PICTURE_FORMAT_INVALID, i2, arrayList));
                } else {
                    bVar.invoke((b) new GifSynthesisSpecificationChecker.a(GifSynthesisSpecificationChecker.ResultCode.FAILED_PICTURE_PIXEL_INVALID, i2, arrayList));
                }
            } else if (i < 2) {
                bVar.invoke((b) new GifSynthesisSpecificationChecker.a(GifSynthesisSpecificationChecker.ResultCode.FAILED_IMG_NUMBER_NOT_ENOUGH, i2, arrayList));
            } else {
                int first = intRange.getFirst();
                if (size > intRange.getLast() || first > size) {
                    z3 = false;
                }
                if (!z3) {
                    bVar.invoke((b) new GifSynthesisSpecificationChecker.a(GifSynthesisSpecificationChecker.ResultCode.FAILED_PICTURE_COUNT_INVALID, i2, arrayList));
                } else {
                    bVar.invoke((b) new GifSynthesisSpecificationChecker.a(GifSynthesisSpecificationChecker.ResultCode.SUCCEED, i2, arrayList));
                }
            }
        }
        return booleanRef.element;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
