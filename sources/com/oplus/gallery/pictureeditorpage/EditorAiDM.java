package com.oplus.gallery.pictureeditorpage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.eaj;
import com.oplus.aiunit.vision.jq;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.noj;
import com.oplus.aiunit.vision.ob6;
import com.oplus.aiunit.vision.q9l;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.y9l;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity;
import com.oplus.gallery.business_lib.api.IEditorAiDM;
import com.oplus.gallery.photoeditor.editingvvm.sticker.db.StickerDatabase;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EditorAiDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/EditorAiDM;", "Lcom/oplus/gallery/business_lib/api/IEditorAiDM;", "<init>", "()V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditorAiDM implements IEditorAiDM {

    /* renamed from: a  reason: collision with root package name */
    public final noj f15247a = new noj();

    @Override // com.oplus.gallery.business_lib.api.IEditorAiDM
    public final int a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StickerDatabase.Companion companion = StickerDatabase.f15028a;
        y9l d = companion.a(context).d();
        q9l c = companion.a(context).c();
        Intrinsics.checkNotNullParameter(d, "stickerItemDao");
        Intrinsics.checkNotNullParameter(c, "stickerCategoryDao");
        Intrinsics.checkNotNullParameter("custom", "categoryId");
        return d.d();
    }

    @Override // com.oplus.gallery.business_lib.api.IEditorAiDM
    public final void b(Uri uri, SelectionActivity selectionActivity) {
        Object obj;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(selectionActivity, "activity");
        Intent intent = new Intent("android.intent.action.EDIT");
        intent.setData(uri);
        noj noj = this.f15247a;
        noj.getClass();
        Intrinsics.checkNotNullExpressionValue(null, "getFinishOperate(...)");
        noj.getClass();
        Intrinsics.checkNotNullExpressionValue(null, "getFeature(...)");
        kg8.e("EditorAiDM", "[enterSingleEdit] Operate->null feature->null", null);
        noj.getClass();
        Intrinsics.checkNotNullExpressionValue(null, "getFeature(...)");
        intent.putExtra("edit_skill", (String) null);
        noj.getClass();
        Intrinsics.checkNotNullExpressionValue(null, "getFinishOperate(...)");
        intent.putExtra("finish_operate", (String) null);
        noj.getClass();
        intent.putExtra(TypedValues.TransitionType.S_FROM, (String) null);
        intent.addFlags(32768);
        intent.setClass(selectionActivity, PhotoEditorActivity.class);
        try {
            Result.Companion companion = Result.Companion;
            selectionActivity.startActivity(intent);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            jq.a("enterSingleEdit e = ", r5, "EditorAiDM", null);
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IEditorAiDM
    public final void c(Context context, tt7 tt7, Long l, eaj.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tt7, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new ob6(context, tt7, aVar, l, null), 2, null);
    }
}
