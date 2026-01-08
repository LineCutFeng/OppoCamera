package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.google.gson.JsonArray;
import com.oplus.gallery.foundation.tracing.constant.TriggerFuncOnLongPress;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.LiftShiftProductTracker;
import java.util.ArrayList;
import java.util.List;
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
import kotlinx.coroutines.CoroutineScope;

/* compiled from: LiftShiftProductTracker.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.LiftShiftProductTracker$trackLnSOperationEvent$2", f = "LiftShiftProductTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class fnb extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    final /* synthetic */ boolean $hasClickedSelectAll;
    final /* synthetic */ String $lnsAction;
    final /* synthetic */ ExtraMap $longPressTrackMap;
    final /* synthetic */ List<prb> $selectedItemsList;
    final /* synthetic */ ExtraMap $trackMap;
    int label;
    final /* synthetic */ LiftShiftProductTracker this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fnb(LiftShiftProductTracker liftShiftProductTracker, List<prb> list, String str, ExtraMap extraMap, String str2, boolean z, ExtraMap extraMap2, Continuation<? super fnb> continuation) {
        super(2, continuation);
        this.this$0 = liftShiftProductTracker;
        this.$selectedItemsList = list;
        this.$filePath = str;
        this.$trackMap = extraMap;
        this.$lnsAction = str2;
        this.$hasClickedSelectAll = z;
        this.$longPressTrackMap = extraMap2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fnb(this.this$0, this.$selectedItemsList, this.$filePath, this.$trackMap, this.$lnsAction, this.$hasClickedSelectAll, this.$longPressTrackMap, continuation);
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num;
        Integer num2;
        List<prb> list;
        List<prb> list2;
        String str;
        opb opb;
        ppb ppb;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = new StringBuilder();
            PhotoItemViewData d = this.this$0.d();
            JsonArray jsonArray = null;
            if (d != null) {
                num = Boxing.boxInt(d.g());
            } else {
                num = null;
            }
            sb.append(num);
            sb.append('x');
            PhotoItemViewData d2 = this.this$0.d();
            if (d2 != null) {
                num2 = Boxing.boxInt(d2.c());
            } else {
                num2 = null;
            }
            sb.append(num2);
            String sb2 = sb.toString();
            LiftShiftProductTracker liftShiftProductTracker = this.this$0;
            List<prb> list3 = this.$selectedItemsList;
            liftShiftProductTracker.getClass();
            ArrayList arrayList = new ArrayList();
            tkb value = liftShiftProductTracker.f14651a.K().n.getValue();
            if (value == null || (opb = value.c) == null || (ppb = opb.b) == null) {
                list = null;
            } else {
                list = ppb.f8597a;
            }
            if (list != null) {
                list2 = CollectionsKt.minus((Iterable) list, (Iterable) CollectionsKt.toSet(list3));
            } else {
                list2 = null;
            }
            for (prb prb : list3) {
                RectF rectF = prb.b;
                arrayList.add(new xrb(rectF.left, rectF.top, rectF.right, rectF.bottom, true));
            }
            if (list2 != null) {
                for (prb prb2 : list2) {
                    RectF rectF2 = prb2.b;
                    arrayList.add(new xrb(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, false));
                }
            }
            try {
                jsonArray = ydb.f12510a.toJsonTree(arrayList).getAsJsonArray();
            } catch (IllegalStateException e) {
                kg8.o("JsonUtil", "toJsonArray", e);
            }
            LiftShiftProductTracker liftShiftProductTracker2 = this.this$0;
            this.$trackMap.put("lift_shift_tags", LiftShiftProductTracker.a(liftShiftProductTracker2, this.$filePath, liftShiftProductTracker2.f14651a.getContext()));
            this.$trackMap.put("lift_shift_select_subject_number", Boxing.boxInt(this.$selectedItemsList.size()));
            this.$trackMap.put("lift_shift_action", this.$lnsAction);
            this.$trackMap.put("lift_shift_size", sb2);
            ExtraMap extraMap = this.$trackMap;
            Intrinsics.checkNotNull(jsonArray);
            extraMap.put("lift_shift_msgs", jsonArray);
            if (this.$hasClickedSelectAll) {
                this.$trackMap.put("lift_shift_select_all", "yes");
            }
            LiftShiftProductTracker.b(this.this$0, "2006007070", this.$trackMap);
            TriggerFuncOnLongPress triggerFuncOnLongPress = this.this$0.f14651a.a0().i;
            if (triggerFuncOnLongPress != null) {
                ExtraMap extraMap2 = this.$longPressTrackMap;
                LiftShiftProductTracker liftShiftProductTracker3 = this.this$0;
                String str2 = this.$lnsAction;
                extraMap2.put("func", triggerFuncOnLongPress.getFuncAction());
                liftShiftProductTracker3.getClass();
                switch (str2.hashCode()) {
                    case 3059573:
                        if (str2.equals("copy")) {
                            str = LiftShiftProductTracker.LiftShiftSubAction.LIFT_SHIFT_COPY.getAction();
                            break;
                        }
                        str = LiftShiftProductTracker.LiftShiftSubAction.LIFT_SHIFT_CANCEL.getAction();
                        break;
                    case 3522941:
                        if (str2.equals("save")) {
                            str = LiftShiftProductTracker.LiftShiftSubAction.LIFT_SHIFT_SAVE.getAction();
                            break;
                        }
                        str = LiftShiftProductTracker.LiftShiftSubAction.LIFT_SHIFT_CANCEL.getAction();
                        break;
                    case 95844734:
                        if (str2.equals("drag2")) {
                            str = LiftShiftProductTracker.LiftShiftSubAction.LIFT_SHIFT_DRAG2.getAction();
                            break;
                        }
                        str = LiftShiftProductTracker.LiftShiftSubAction.LIFT_SHIFT_CANCEL.getAction();
                        break;
                    case 109400031:
                        if (str2.equals("share")) {
                            str = LiftShiftProductTracker.LiftShiftSubAction.LIFT_SHIFT_SHARE.getAction();
                            break;
                        }
                        str = LiftShiftProductTracker.LiftShiftSubAction.LIFT_SHIFT_CANCEL.getAction();
                        break;
                    case 1936334386:
                        if (str2.equals("save_as_sticker")) {
                            str = LiftShiftProductTracker.LiftShiftSubAction.LIFT_SHIFT_SAVE_STICKER.getAction();
                            break;
                        }
                        str = LiftShiftProductTracker.LiftShiftSubAction.LIFT_SHIFT_CANCEL.getAction();
                        break;
                    default:
                        str = LiftShiftProductTracker.LiftShiftSubAction.LIFT_SHIFT_CANCEL.getAction();
                        break;
                }
                extraMap2.put("sub_act", str);
                LiftShiftProductTracker.b(liftShiftProductTracker3, "2006007083", extraMap2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fnb) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
