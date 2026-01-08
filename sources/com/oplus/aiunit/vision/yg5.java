package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetectingVM.kt */
/* loaded from: classes10.dex */
public final class yg5 extends Lambda implements Function1<List<? extends Rect>, Unit> {
    final /* synthetic */ lg5 $arg;
    final /* synthetic */ vg5 this$0;

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ List<Rect> $faceRectList;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<Rect> list) {
            super(0);
            this.$faceRectList = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder(" [detectingByAiBestTake] result faceRectList size = ");
            List<Rect> list = this.$faceRectList;
            sb.append(list != null ? Integer.valueOf(list.size()) : null);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yg5(vg5 vg5, lg5 lg5) {
        super(1);
        this.this$0 = vg5;
        this.$arg = lg5;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Rect> list) {
        invoke((List<Rect>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<Rect> list) {
        kg8.c("DetectingVM", 3, new a(list));
        this.$arg.a(this.this$0.g, vg5.p(this.this$0, list));
    }
}
