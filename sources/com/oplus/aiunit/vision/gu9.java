package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.timelinepage.header.TimeLineHeaderCloudSyncTipsContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HeadSkipMeasureLayoutHelper.kt */
@SourceDebugExtension({"SMAP\nHeadSkipMeasureLayoutHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeadSkipMeasureLayoutHelper.kt\ncom/oplus/gallery/timelinepage/header/HeadSkipMeasureLayoutHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,158:1\n1#2:159\n302#3:160\n302#3:161\n302#3:162\n302#3:163\n302#3:164\n302#3:165\n302#3:166\n*S KotlinDebug\n*F\n+ 1 HeadSkipMeasureLayoutHelper.kt\ncom/oplus/gallery/timelinepage/header/HeadSkipMeasureLayoutHelper\n*L\n72#1:160\n73#1:161\n74#1:162\n76#1:163\n77#1:164\n78#1:165\n79#1:166\n*E\n"})
/* loaded from: classes10.dex */
public final class gu9 {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f4756a;
    public ViewGroup b;
    public ViewGroup c;
    public View d;
    public View e;
    public View f;
    public View g;
    public View h;
    public int i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;

    /* compiled from: HeadSkipMeasureLayoutHelper.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $value;
        final /* synthetic */ gu9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gu9 gu9, boolean z) {
            super(0);
            this.this$0 = gu9;
            this.$value = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isSkipAdjustContentOnMeasure: " + this.this$0.m + "->" + this.$value + "  childCount=" + this.this$0.f4756a.getChildCount() + ' ' + this.this$0.b;
        }
    }

    public gu9(TimeLineHeaderCloudSyncTipsContainer timeLineHeaderCloudSyncTipsContainer) {
        Intrinsics.checkNotNullParameter(timeLineHeaderCloudSyncTipsContainer, "headView");
        this.f4756a = timeLineHeaderCloudSyncTipsContainer;
    }

    public static void a(int i, View view) {
        Unit unit;
        if (view != null) {
            view.setLeftTopRightBottom(view.getLeft(), view.getTop(), view.getRight() + i, view.getBottom());
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.u("HeadSkipMeasureLayoutHelper", null, hu9.INSTANCE, 2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x002f, code lost:
        if ((!r6) != false) goto L_0x0033;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0051, code lost:
        if ((!r6) != false) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0069, code lost:
        if ((!r6) != false) goto L_0x006d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0083, code lost:
        if ((!r6) != false) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x009f, code lost:
        if ((!r6) != false) goto L_0x00a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x00bb, code lost:
        if ((!r6) != false) goto L_0x00bf;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(boolean r8) {
        /*
        // Method dump skipped, instructions count: 282
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gu9.b(boolean):void");
    }
}
