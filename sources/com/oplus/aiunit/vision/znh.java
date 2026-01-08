package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: PresentationContentView.kt */
/* loaded from: classes8.dex */
public final /* synthetic */ class znh extends FunctionReferenceImpl implements Function2<Integer, Boolean, Unit> {
    public znh(Object obj) {
        super(2, obj, ynh.class, "notifyPhotoSlotFocusChanged", "notifyPhotoSlotFocusChanged(IZ)V", 0);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
        invoke(num.intValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, boolean z) {
        ((ynh) this.receiver).b(i, z);
    }
}
