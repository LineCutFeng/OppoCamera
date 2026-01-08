package com.oplus.aiunit.aikit.base.aisdk.common;

import android.content.Context;
import android.os.Bundle;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseOutputSlot;
import com.oplus.aiunit.aikit.base.constants.RequestParamConstant;
import com.oplus.aiunit.core.base.FrameDetector;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class BaseDetector<IP extends BaseInputSlot, OP extends BaseOutputSlot> extends FrameDetector<IP, OP> {
    public static final Companion Companion = new Companion(null);
    private String appTag;

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDetector(Context context, String str) {
        super(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectorName");
        this.appTag = RequestParamConstant.DEFAULT_APP_TAG;
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public Bundle getExtras() {
        Bundle extras = super.getExtras();
        Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
        extras.putString(RequestParamConstant.KEY_BIZ_KEY, this.appTag);
        return extras;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public BaseDetector(Context context, String str, String str2) {
        this(context, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "detectorName");
        Intrinsics.checkNotNullParameter(str2, "appTag");
        this.appTag = str2;
    }
}
