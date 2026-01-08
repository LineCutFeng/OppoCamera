package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.eraser.data.InpaintingResult;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: MaskEliminateRequester.kt */
/* loaded from: classes10.dex */
public final class fac implements in4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ eac f4052a;
    public final /* synthetic */ ykb b;

    public fac(eac eac, ykb ykb) {
        this.f4052a = eac;
        this.b = ykb;
    }

    @Override // com.oplus.aiunit.vision.in4
    public final void onComplete(int i, InpaintingResult inpaintingResult) {
        Bitmap bitmap;
        boolean z;
        eac eac = this.f4052a;
        if (!CoroutineScopeKt.isActive(eac)) {
            kg8.e(eac.d(), "[onComplete] request is inactive, so return", null);
            return;
        }
        eac.getClass();
        boolean z2 = false;
        if (inpaintingResult != null) {
            Intrinsics.checkNotNullParameter(inpaintingResult, "<this>");
            if (inpaintingResult.getSpecificCode() == 3000603 || inpaintingResult.getSpecificCode() == ErrorCode.kErrorOperationNoPerm.value()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2) {
            eac.q(eac, EliminateState.ERROR_CONTENT_NOT_SUPPORT, null, null, 0, false, null, null, 0, 254);
            eac.f();
            return;
        }
        if (inpaintingResult != null) {
            bitmap = inpaintingResult.getImg();
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            eac.n(inpaintingResult);
        } else {
            ykb ykb = this.b;
            if (i == 1 && ykb.c) {
                eac.q(eac, EliminateState.PRE_COMPLETE_RESULT, eac.m(ykb, bitmap), null, 0, false, null, null, 0, 252);
                EliminateState eliminateState = EliminateState.FINAL_RESULT;
                Bitmap bitmap2 = ykb.f;
                List<vkb> list = ykb.g;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (vkb vkb : list) {
                    arrayList.add(Integer.valueOf(vkb.f11305a));
                }
                eac.q(eac, eliminateState, null, bitmap, 0, true, bitmap2, CollectionsKt.toList(arrayList), 0, TsExtractor.TS_STREAM_TYPE_DTS);
                eac.f();
            } else if (i == 0) {
                eac.q(eac, EliminateState.PRE_COMPLETE_RESULT, eac.m(ykb, bitmap), bitmap, 0, false, null, null, 0, 248);
            } else if (i == 1 && eac.f == 0) {
                EliminateState eliminateState2 = EliminateState.FINAL_RESULT;
                Bitmap bitmap3 = ykb.f;
                List<vkb> list2 = ykb.g;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (vkb vkb2 : list2) {
                    arrayList2.add(Integer.valueOf(vkb2.f11305a));
                }
                eac.q(eac, eliminateState2, null, bitmap, 0, false, bitmap3, CollectionsKt.toList(arrayList2), 0, VibrateUtils.TYPE_STEPABLE_EDGE);
                eac.f();
            } else {
                eac.n(inpaintingResult);
            }
        }
        eac.f = i;
    }

    @Override // com.oplus.aiunit.vision.in4
    public final void onProgress(int i) {
        eac eac = this.f4052a;
        if (!CoroutineScopeKt.isActive(eac)) {
            kg8.e(eac.d(), "[onProgress] request is inactive, so return", null);
        } else {
            eac.q(this.f4052a, EliminateState.COMPLETING_PROGRESS, null, null, i, this.b.c, null, null, 0, 230);
        }
    }
}
