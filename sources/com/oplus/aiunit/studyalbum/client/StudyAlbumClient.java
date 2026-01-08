package com.oplus.aiunit.studyalbum.client;

import android.content.Context;
import android.util.Log;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseClient;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseInputSlot;
import com.oplus.aiunit.aikit.base.aisdk.common.BaseOutputSlot;
import com.oplus.aiunit.aikit.base.utils.ParserUtil;
import com.oplus.aiunit.studyalbum.BuildConfig;
import com.oplus.aiunit.studyalbum.constants.RequestParamConstant;
import com.oplus.aiunit.studyalbum.data.StudyAlbumInputData;
import com.oplus.aiunit.studyalbum.data.StudyAlbumRspData;
import com.oplus.aiunit.studyalbum.detector.StudyAlbumDetector;
import com.oplus.aiunit.studyalbum.request.StudyAlbumRequest;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class StudyAlbumClient extends BaseClient<BaseInputSlot, BaseOutputSlot, StudyAlbumDetector> {
    public static final Companion Companion = new Companion(null);
    public static final String TAGS = "StudyClientClient";

    /* loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StudyAlbumClient(Context context, String str) {
        this(context, str, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appTag");
    }

    private final StudyAlbumRspData tagImage(StudyAlbumRequest studyAlbumRequest) {
        String processSyn = processSyn(studyAlbumRequest, null, RequestParamConstant.METHOD_STUDY_ALBUM);
        String tag = getTAG();
        Log.d(tag, "study album json:" + processSyn);
        return (StudyAlbumRspData) ParserUtil.getDataFromJson(processSyn, StudyAlbumRspData.class);
    }

    public final StudyAlbumRspData cluster(StudyAlbumInputData studyAlbumInputData) {
        List<String> list;
        Intrinsics.checkNotNullParameter(studyAlbumInputData, "inputData");
        StudyAlbumRspData tagImage = tagImage(new StudyAlbumRequest(studyAlbumInputData.getBitmap()));
        String tag = getTAG();
        List<Float> list2 = null;
        if (tagImage != null) {
            list = tagImage.getTag();
        } else {
            list = null;
        }
        if (tagImage != null) {
            list2 = tagImage.getScore();
        }
        Log.d(tag, "study album tags:" + list + ", cluster value: " + list2);
        return tagImage;
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClient, com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getAlgorithmVersion() {
        return super.getAlgorithmVersion();
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getPluginDetectName() {
        return "study_album";
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getPluginSceneName() {
        return "study_album";
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClient, com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getPluginVersion() {
        return super.getPluginVersion();
    }

    @Override // com.oplus.aiunit.aikit.base.aisdk.common.BaseClientInterface
    public String getSdkVersion() {
        return BuildConfig.VERSION_NAME;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StudyAlbumClient(Context context, String str, StudyAlbumDetector studyAlbumDetector) {
        super(context, str, studyAlbumDetector, TAGS);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appTag");
        Intrinsics.checkNotNullParameter(studyAlbumDetector, "detector");
    }

    public /* synthetic */ StudyAlbumClient(Context context, String str, StudyAlbumDetector studyAlbumDetector, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? new StudyAlbumDetector(context, str, "study_album") : studyAlbumDetector);
    }
}
