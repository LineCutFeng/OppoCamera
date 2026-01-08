package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.foundation.tracing.template.DcsSingleTrackTemplate;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplusos.vfxsdk.doodleengine.Paint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: PictureEditTrackHelper.kt */
@SourceDebugExtension({"SMAP\nPictureEditTrackHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PictureEditTrackHelper.kt\ncom/oplus/gallery/pictureeditorpage/common/PictureEditTrackHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,687:1\n1#2:688\n215#3,2:689\n*S KotlinDebug\n*F\n+ 1 PictureEditTrackHelper.kt\ncom/oplus/gallery/pictureeditorpage/common/PictureEditTrackHelper\n*L\n527#1:689,2\n*E\n"})
/* loaded from: classes10.dex */
public final class c9h {

    /* renamed from: a  reason: collision with root package name */
    public static final kge<Integer> f2690a = new kge<>();
    public static final HashMap<String, String> b = new HashMap<>();
    public static final HashMap<String, String> c = new HashMap<>();

    /* compiled from: PictureEditTrackHelper.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.common.PictureEditTrackHelper$trackSuperTextPageSubAction$1", f = "PictureEditTrackHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, String> $actions;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Map<String, String> map, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$actions = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$actions, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kge<Integer> kge = c9h.f2690a;
                kge<Integer> kge2 = c9h.f2690a;
                Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new t8h(null), 3, null);
                SingleTrack b = kom.b.b("2006007060", "2006007", new DcsSingleTrackTemplate(), false, null);
                b.putProperties(c9h.c);
                b.putProperties(this.$actions);
                b.save();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static void a(String str, HashMap hashMap) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new s8h(str, hashMap, null), 3, null);
    }

    public static String b(int i) {
        if (i == R$drawable.picture3d_editor_ic_background_color_white_normal) {
            return "white";
        }
        if (i == R$drawable.picture3d_editor_ic_background_gradient_color_grey_normal) {
            return "grey_linear";
        }
        if (i == R$drawable.picture3d_editor_ic_background_color_red_normal) {
            return Paint.M_RED;
        }
        if (i == R$drawable.picture3d_editor_ic_background_gradient_color_red_normal) {
            return "red_linear";
        }
        if (i == R$drawable.picture3d_editor_ic_background_radial_color_red_normal) {
            return "red_radial";
        }
        if (i == R$drawable.picture3d_editor_ic_background_color_blue_normal) {
            return Paint.M_BLUE;
        }
        if (i == R$drawable.picture3d_editor_ic_background_gradient_color_blue_normal) {
            return "blue_linear";
        }
        if (i == R$drawable.picture3d_editor_ic_background_radial_color_blue_normal) {
            return "blue_radial";
        }
        return null;
    }

    @JvmStatic
    public static final String c(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList e = cjj.e(str);
        if (e == null || !(!e.isEmpty())) {
            return null;
        }
        String string = context.getString(R$string.base_join_symbol);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return CollectionsKt___CollectionsKt.joinToString$default(e, string, null, null, 0, null, null, 62, null);
    }

    public static String d(int i) {
        if (i == 0) {
            return "size11";
        }
        if (i == 1) {
            return "size7";
        }
        if (i == 10001) {
            return "size9";
        }
        if (i == 10002) {
            return "size10";
        }
        switch (i) {
            case 4:
                return "size8";
            case 5:
                return "size1";
            case 6:
                return "size2";
            case 7:
                return "size3";
            case 8:
                return "size4";
            case 9:
                return "size5";
            case 10:
                return "size6";
            default:
                return "size0";
        }
    }

    @JvmStatic
    public static final synchronized void e(int i) {
        synchronized (c9h.class) {
            f2690a.c(Integer.valueOf(i));
        }
    }

    public static void f(String str, boolean z, String str2, y40 y40, int i) {
        String str3;
        y40 y402;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            str3 = null;
        } else {
            str3 = str2;
        }
        if ((i & 8) != 0) {
            y402 = null;
        } else {
            y402 = y40;
        }
        Intrinsics.checkNotNullParameter(str, "btnName");
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new u8h(str, z, str3, y402, null), 3, null);
    }

    public static void g(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "totalTime");
        Intrinsics.checkNotNullParameter(str2, "transferTime");
        Intrinsics.checkNotNullParameter(str3, "tokenTime");
        Intrinsics.checkNotNullParameter(str4, "cloudTime");
        Intrinsics.checkNotNullParameter(str5, "algorithmTime");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("idphoto_total_time", str);
        linkedHashMap.put("idphoto_transfer_time", str2);
        linkedHashMap.put("idphoto_cloud_time", str4);
        linkedHashMap.put("idphoto_algorithm_process", str5);
        linkedHashMap.put("idphoto_token_time", str3);
        a("aiidphpto_loading_time", linkedHashMap);
    }

    public static void h(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "btnName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("edit_pageName", "size");
        linkedHashMap.put("edit_clickButtonName", str);
        if (str2 != null) {
            linkedHashMap.put("sizechange_abnormal", str2);
        }
        a("aiidphoto_subpage_click", linkedHashMap);
    }

    public static void i(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "pageName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("edit_pageName", str);
        linkedHashMap.put("edit_clickButtonName", str2);
        a("aiidphoto_subpage_click", linkedHashMap);
    }

    @JvmStatic
    public static final void j(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "actions");
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new a(map, null), 3, null);
    }
}
