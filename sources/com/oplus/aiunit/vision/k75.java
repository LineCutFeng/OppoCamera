package com.oplus.aiunit.vision;

import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class k75 {
    public static FrameUnit a(FrameInputSlot frameInputSlot, String str, FrameOutputSlot frameOutputSlot, String str2, FramePackage framePackage, String str3, int i) {
        Intrinsics.checkNotNullParameter(frameInputSlot, str);
        Intrinsics.checkNotNullParameter(frameOutputSlot, str2);
        Intrinsics.checkNotNullParameter(framePackage, str3);
        return frameInputSlot.getFrameUnit(i);
    }
}
