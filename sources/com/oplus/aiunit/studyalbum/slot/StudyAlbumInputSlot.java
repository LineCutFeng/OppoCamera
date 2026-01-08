package com.oplus.aiunit.studyalbum.slot;

import android.content.Context;
import android.graphics.Bitmap;
import com.google.gson.Gson;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.studyalbum.constants.RequestParamConstant;
import com.oplus.aiunit.studyalbum.request.StudyAlbumRequest;
import com.oplus.dmp.sdk.search.SearchProtocol;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StudyAlbumInputSlot extends BaseInputSlot {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "StudyAlbumInputSlot";

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public StudyAlbumInputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "context");
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot, com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlotInterface
    public <T> void handleExpendInput(T t, String str) {
        Bitmap.Config config;
        Intrinsics.checkNotNullParameter(str, "methods");
        if (str.equals(RequestParamConstant.METHOD_STUDY_ALBUM)) {
            Intrinsics.checkNotNull(t, "null cannot be cast to non-null type com.oplus.aiunit.studyalbum.request.StudyAlbumRequest");
            Bitmap bitmap = ((StudyAlbumRequest) t).getBitmap();
            setTargetBitmap(bitmap, Boolean.TRUE);
            AILog.d(TAG, "addExpendData bitmap  = " + bitmap);
            if (bitmap != null) {
                config = bitmap.getConfig();
            } else {
                config = null;
            }
            AILog.d(TAG, "addExpendData bitmap  = " + config);
        }
    }

    public final void setRequest(Context context, StudyAlbumRequest studyAlbumRequest) {
        Intrinsics.checkNotNullParameter(context, "mContext");
        Intrinsics.checkNotNullParameter(studyAlbumRequest, SearchProtocol.ARG_REQUEST);
        setCustomParam("packageJson", new Gson().toJson(studyAlbumRequest));
    }
}
