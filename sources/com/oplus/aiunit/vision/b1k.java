package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.business_lib.R$anim;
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

/* compiled from: SetAsContactPhotoOperation.kt */
@SourceDebugExtension({"SMAP\nSetAsContactPhotoOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetAsContactPhotoOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/SetAsContactPhotoOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1#2:124\n*E\n"})
/* loaded from: classes8.dex */
public final class b1k extends gxc<Unit> {
    public fue i;
    public WeakReference<Activity> j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b1k(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        HashMap hashMap = new HashMap();
        hashMap.put("media_object_path", String.valueOf(this.i));
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        fue fue;
        Object obj = this.b.get("image_path");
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
        return "set_as_contact_photo";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        fue fue;
        Unit unit;
        WeakReference<Activity> weakReference;
        Unit unit2;
        Map<String, Object> map = this.b;
        Object obj = map.get("image_path");
        if (obj instanceof fue) {
            fue = (fue) obj;
        } else {
            fue = null;
        }
        if (fue != null) {
            this.i = fue;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_failed", null, wv4.a("SetAsContactPhotoOperation", "onCheckAndPrepare, image path is null", null, "failed_param_no_data", null), false, 10);
            return false;
        }
        Object obj2 = map.get("activity");
        if (obj2 instanceof WeakReference) {
            weakReference = (WeakReference) obj2;
        } else {
            weakReference = null;
        }
        if (weakReference != null) {
            this.j = weakReference;
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 != null) {
            return true;
        }
        gxc.m(this, "result_failed", null, wv4.a("SetAsContactPhotoOperation", "onCheckAndPrepare, activityRef is invalid", null, "failed_param_no_context", null), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Activity activity;
        String str;
        Object obj;
        Object obj2;
        fue fue = this.i;
        if (fue != null) {
            WeakReference<Activity> weakReference = this.j;
            if (weakReference == null || (activity = weakReference.get()) == null) {
                gxc.m(this, "result_failed", null, new gxc.c("failed_param_no_context", null), false, 10);
                kg8.o("SetAsContactPhotoOperation", "onRun, reference activity is null", null);
            } else {
                Intrinsics.checkNotNull(activity);
                int j = j45.j(fue);
                if (j == 1) {
                    str = VideoUtils.IMAGE_UNSPECIFIED;
                } else if (j != 3) {
                    str = "*/*";
                } else {
                    str = VideoUtils.VIDEO_UNSPECIFIED;
                }
                Intrinsics.checkNotNullExpressionValue(str, "getMimeType(...)");
                Intent dataAndType = new Intent("android.intent.action.ATTACH_DATA").setDataAndType(j45.d(fue), str);
                Intrinsics.checkNotNullExpressionValue(dataAndType, "setDataAndType(...)");
                Intent intent = dataAndType.addFlags(1).setPackage("com.android.contacts");
                Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
                intent.putExtra("mimeType", intent.getType());
                try {
                    Result.Companion companion = Result.Companion;
                    activity.startActivity(intent);
                    activity.overridePendingTransition(R$anim.set_as_contact_coui_push_up_enter_activitydialog, R$anim.set_as_contact_coui_push_down_exit);
                    gxc.m(this, null, null, null, false, 15);
                    obj = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r5 = Result.m102exceptionOrNullimpl(obj);
                if (r5 != null) {
                    kg8.o("SetAsContactPhotoOperation", "onRun, start com.android.contacts failed! " + r5, null);
                    intent.setPackage("com.google.android.contacts");
                    try {
                        activity.startActivity(intent);
                        gxc.m(this, null, null, null, false, 15);
                        obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion3 = Result.Companion;
                        obj2 = Result.m99constructorimpl(ResultKt.createFailure(th2));
                    }
                    Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                    if (r0 != null) {
                        gxc.m(this, "result_failed", null, new gxc.c("failed_unknown", r0.getMessage()), false, 10);
                        jq.a("onRun, restart for com.google.android.contacts, failed again! ", r5, "SetAsContactPhotoOperation", null);
                    }
                }
                Result.m98boximpl(obj);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
