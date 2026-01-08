package com.oplus.aiunit.core.callback;

import com.oplus.aiunit.core.base.FrameOutputSlot;
import kotlin.Metadata;

/* compiled from: ProcessCallback.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0007\u001a\u00020\bH&¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/core/callback/ProcessCallback;", "O", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "", "onResult", "", "outputSlot", "errorCode", "", "(Lcom/oplus/aiunit/core/base/FrameOutputSlot;I)V", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface ProcessCallback<O extends FrameOutputSlot> {
    void onResult(O o, int i);
}
