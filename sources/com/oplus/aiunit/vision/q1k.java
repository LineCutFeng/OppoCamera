package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.business_lib.api.IPictureEditorDM;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SetWallpaperOperation.kt */
@SourceDebugExtension({"SMAP\nSetWallpaperOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetWallpaperOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/SetWallpaperOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
/* loaded from: classes8.dex */
public final class q1k extends gxc<Unit> {
    public WeakReference<Activity> i;
    public fue j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q1k(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        HashMap hashMap = new HashMap();
        hashMap.put("media_object_path", String.valueOf(this.j));
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        fue fue;
        Object obj = this.b.get("img_path");
        ArrayList arrayList = null;
        if (obj instanceof fue) {
            fue = (fue) obj;
        } else {
            fue = null;
        }
        if (fue != null) {
            arrayList = CollectionsKt.arrayListOf(fue);
        }
        return gxc.d(arrayList);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "set_wallpaper";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Map<String, Object> map = this.b;
            Object obj2 = map.get("activity");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.lang.ref.WeakReference<android.app.Activity>");
            this.i = (WeakReference) obj2;
            Object obj3 = map.get("img_path");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.Path");
            this.j = (fue) obj3;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            gxc.m(this, "result_failed", null, wv4.a("SetWallpaperOperation", "onCheckAndPrepare :", r1, "failed_param_no_data", null), false, 10);
        }
        return Result.m106isSuccessimpl(obj);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Unit unit;
        Unit unit2;
        WeakReference<Activity> weakReference = this.i;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activityRef");
            weakReference = null;
        }
        Activity activity = weakReference.get();
        if (activity != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.ATTACH_DATA");
            intent.setFlags(1);
            fue fue = this.j;
            if (fue != null) {
                intent.setDataAndType(j45.d(fue), VideoUtils.IMAGE_UNSPECIFIED);
            }
            Uri data = intent.getData();
            if (data != null) {
                Intrinsics.checkNotNull(data);
                ((IPictureEditorDM) u6j.b.b(IPictureEditorDM.class, ga5.f4494a)).a(activity, data);
                gxc.m(this, null, null, null, false, 15);
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                gxc.m(this, "result_failed", null, new gxc.c("failed_param_no_data", "uri = null"), false, 10);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_failed", null, wv4.a("SetWallpaperOperation", "onRun :activity is null", null, "failed_param_no_context", null), false, 10);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
