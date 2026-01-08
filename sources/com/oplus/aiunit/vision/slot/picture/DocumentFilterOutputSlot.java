package com.oplus.aiunit.vision.slot.picture;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.vision.data.DocumentFilterResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DocumentFilterOutputSlot.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DocumentFilterOutputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "getResult", "Lcom/oplus/aiunit/vision/data/DocumentFilterResult;", "errorCode", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class DocumentFilterOutputSlot extends FrameOutputSlot {
    public static final Companion Companion = new Companion(null);

    /* compiled from: DocumentFilterOutputSlot.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/slot/picture/DocumentFilterOutputSlot$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public DocumentFilterOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public final DocumentFilterResult getResult(int i) {
        DocumentFilterResult fromJson = DocumentFilterResult.Companion.fromJson(i);
        if (fromJson == null) {
            return null;
        }
        fromJson.setBitmap(getBitmap("filter_result"));
        return fromJson;
    }
}
