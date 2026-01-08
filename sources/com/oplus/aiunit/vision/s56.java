package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: EditShortcutComplexSetModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.model.EditShortcutComplexSetModel", f = "EditShortcutComplexSetModel.kt", i = {0}, l = {Constant.CODE_COMPLETE_RESULT_NULL}, m = "saveData", n = {"saveShortcutSuccess"}, s = {"I$0"})
/* loaded from: classes8.dex */
public final class s56 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ r56 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s56(r56 r56, Continuation<? super s56> continuation) {
        super(continuation);
        this.this$0 = r56;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.j(0, null, this);
    }
}
