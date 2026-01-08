package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oplus.aiunit.vision.er4;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.timeline.view.TimelineView;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: TimelineDebug.kt */
@DebugMetadata(c = "com.oplus.gallery.timelinepage.debug.TimelineDebug$showSeniorSelectResult$1", f = "TimelineDebug.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class gbm extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ vam $data;
    final /* synthetic */ TimelineView $timelineView;
    int label;

    /* compiled from: TimelineDebug.kt */
    @DebugMetadata(c = "com.oplus.gallery.timelinepage.debug.TimelineDebug$showSeniorSelectResult$1$1", f = "TimelineDebug.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTimelineDebug.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineDebug.kt\ncom/oplus/gallery/timelinepage/debug/TimelineDebug$showSeniorSelectResult$1$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,323:1\n177#2,2:324\n*S KotlinDebug\n*F\n+ 1 TimelineDebug.kt\ncom/oplus/gallery/timelinepage/debug/TimelineDebug$showSeniorSelectResult$1$1\n*L\n164#1:324,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ StringBuilder $seniorResult;
        final /* synthetic */ TimelineView $timelineView;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(TimelineView timelineView, qlc qlc, StringBuilder sb, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$timelineView = timelineView;
            this.$mediaItem = qlc;
            this.$seniorResult = sb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$timelineView, this.$mediaItem, this.$seniorResult, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                IScanDM i = e01.i();
                Context context = this.$timelineView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                StringBuilder a0 = i.a0(context, this.$mediaItem);
                Context context2 = this.$timelineView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                er4.a aVar = new er4.a(context2);
                TextView textView = new TextView(this.$timelineView.getContext());
                StringBuilder sb = this.$seniorResult;
                sb.append((CharSequence) a0);
                textView.setText(sb);
                textView.setSingleLine(false);
                textView.setPadding(40, 40, 40, 40);
                textView.setLayoutParams(new ViewGroup.MarginLayoutParams(ogj.g, ogj.h / 2));
                aVar.q(textView);
                aVar.e(true);
                aVar.a().k();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gbm(vam vam, TimelineView timelineView, Continuation<? super gbm> continuation) {
        super(2, continuation);
        this.$data = vam;
        this.$timelineView = timelineView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new gbm(this.$data, this.$timelineView, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ywj ywj;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaObject f = fue.b(this.$data.getId()).f();
            Intrinsics.checkNotNull(f, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
            qlc qlc = (qlc) f;
            Object e = e01.i().e(qlc);
            Lazy lazy = ebm.f3624a;
            if (e instanceof ywj) {
                ywj = (ywj) e;
            } else {
                ywj = null;
            }
            StringBuilder sb = new StringBuilder();
            if (ywj == null) {
                sb.append("优选结果：未扫描或不满足基本条件");
            } else {
                Integer num = ywj.h;
                String str = ywj.i;
                Float f2 = ywj.c;
                float f3 = ywj.d;
                int i2 = ywj.g;
                int i3 = ywj.b;
                if (num == null) {
                    if (f2 == null) {
                        sb.append("优选结果：未扫描");
                        if (i3 == 2) {
                            sb.append("\n加分策略：加分");
                        }
                    } else {
                        if (((float) ((int) f2.floatValue())) >= 3.0f) {
                            sb.append("优选结果：是(旧数据)");
                        } else {
                            sb.append("优选结果：否(旧数据)");
                        }
                        sb.append("\niqaQualityScore=" + f2);
                    }
                    sb.append("\nsimilarGroupId=" + i2);
                } else {
                    if (num.intValue() == 1) {
                        sb.append("优选结果：是(新数据)");
                    } else {
                        sb.append("优选结果：否(新数据)");
                    }
                    sb.append("\niqaQualityScore=" + f2);
                    sb.append("\nssaQualityScore=" + f3);
                    sb.append("\nsimilarGroupId=" + i2);
                    if (i3 == 2) {
                        sb.append("\n加分策略：加分");
                    }
                    if (TextUtils.isEmpty(str)) {
                        sb.append("\nseniorResultVersion null需要重新扫描");
                    }
                }
            }
            MainCoroutineDispatcher i4 = tfj.i(Dispatchers.INSTANCE);
            a aVar = new a(this.$timelineView, qlc, sb, null);
            this.label = 1;
            if (BuildersKt.withContext(i4, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((gbm) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
