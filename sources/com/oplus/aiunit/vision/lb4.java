package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: CollageLivePhotoToolViewBinder.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class lb4 extends FunctionReferenceImpl implements Function2<Integer, Boolean, Unit> {
    public lb4(Object obj) {
        super(2, obj, pb4.class, "onPlaybackOrderSelect", "onPlaybackOrderSelect(IZ)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
        invoke(num.intValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0046, code lost:
        if (r4 == r1.ordinal()) goto L_0x003e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(int r4, boolean r5) {
        /*
            r3 = this;
            java.lang.Object r3 = r3.receiver
            com.oplus.aiunit.vision.pb4 r3 = (com.oplus.aiunit.vision.pb4) r3
            r3.getClass()
            com.oplus.aiunit.vision.rb4 r0 = new com.oplus.aiunit.vision.rb4
            r0.<init>(r4, r3)
            java.lang.String r1 = "CollageLivePhotoToolViewModel"
            r2 = 2
            com.oplus.aiunit.vision.kg8.i(r1, r0, r2)
            com.oplus.gallery.collagepage.viewmodel.CollageViewModel r0 = r3.f8410a
            if (r5 != 0) goto L_0x002d
            com.oplus.aiunit.vision.qc4 r3 = r0.J()
            android.app.Application r4 = r0.getApplication()
            int r5 = com.oplus.gallery.collagepage.R$string.collage_not_support_export_when_duration_out_of_limit
            java.lang.String r4 = r4.getString(r5)
            java.lang.String r5 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            r3.c(r4)
            goto L_0x008f
        L_0x002d:
            com.oplus.gallery.cobox.components.PlaybackOrder r5 = com.oplus.gallery.cobox.components.PlaybackOrder.Once
            int r1 = r5.ordinal()
            if (r4 != r1) goto L_0x0036
            goto L_0x0049
        L_0x0036:
            com.oplus.gallery.cobox.components.PlaybackOrder r1 = com.oplus.gallery.cobox.components.PlaybackOrder.Loop
            int r2 = r1.ordinal()
            if (r4 != r2) goto L_0x0040
        L_0x003e:
            r5 = r1
            goto L_0x0049
        L_0x0040:
            com.oplus.gallery.cobox.components.PlaybackOrder r1 = com.oplus.gallery.cobox.components.PlaybackOrder.Sequence
            int r2 = r1.ordinal()
            if (r4 != r2) goto L_0x0049
            goto L_0x003e
        L_0x0049:
            kotlinx.coroutines.flow.MutableStateFlow<com.oplus.gallery.cobox.components.PlaybackOrder> r1 = r3.b
            r1.setValue(r5)
            java.util.Map<java.lang.Integer, java.lang.Integer> r5 = r3.h
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r4 = r5.get(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.Integer> r3 = r3.c
            if (r4 == 0) goto L_0x0063
            int r4 = r4.intValue()
            goto L_0x006d
        L_0x0063:
            java.lang.Object r4 = r3.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
        L_0x006d:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.setValue(r4)
            com.oplus.gallery.cobox.components.PlaybackState r3 = com.oplus.gallery.cobox.components.PlaybackState.Resume
            r0.T(r3)
            java.lang.Object r3 = r1.getValue()
            com.oplus.gallery.cobox.components.PlaybackOrder r3 = (com.oplus.gallery.cobox.components.PlaybackOrder) r3
            java.lang.String r4 = "playbackOrder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4)
            com.oplus.aiunit.vision.mi4 r4 = new com.oplus.aiunit.vision.mi4
            r4.<init>(r3)
            com.oplus.aiunit.vision.cx3 r3 = r0.D
            r3.d(r4)
        L_0x008f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lb4.invoke(int, boolean):void");
    }
}
