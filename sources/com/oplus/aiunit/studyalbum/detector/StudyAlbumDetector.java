package com.oplus.aiunit.studyalbum.detector;

import android.content.Context;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseDetector;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseOutputSlot;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.studyalbum.slot.StudyAlbumInputSlot;
import com.oplus.aiunit.studyalbum.slot.StudyAlbumOutputSlot;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StudyAlbumDetector extends BaseDetector<BaseInputSlot, BaseOutputSlot> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StudyAlbumDetector(Context context, String str, String str2) {
        super(context, str2, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appTag");
        Intrinsics.checkNotNullParameter(str2, "detectorName");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public StudyAlbumInputSlot createInputSlot() {
        AILog.i("StudyAlbumDetector", "createInputSlot");
        return new StudyAlbumInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector, com.oplus.aiunit.core.base.AIDetector
    public StudyAlbumOutputSlot createOutputSlot() {
        AILog.i("StudyAlbumDetector", "createOutputSlot");
        return new StudyAlbumOutputSlot(this);
    }
}
