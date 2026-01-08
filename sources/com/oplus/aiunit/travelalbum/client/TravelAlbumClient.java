package com.oplus.aiunit.travelalbum.client;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.travelalbum.data.ClusterResultData;
import com.oplus.aiunit.travelalbum.data.ConfigData;
import com.oplus.aiunit.travelalbum.data.TravelAlbumInputData;
import com.oplus.aiunit.travelalbum.detector.TravelAlbumDetector;
import com.oplus.aiunit.travelalbum.request.TravelAlbumRequest;
import com.oplus.aiunit.travelalbum.slot.TravelAlbumInputSlot;
import com.oplus.aiunit.travelalbum.slot.TravelAlbumOutputSlot;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class TravelAlbumClient extends AIConnector<TravelAlbumInputSlot, TravelAlbumOutputSlot> {
    public static final Companion Companion = new Companion(null);
    public static final String DETECTOR_NAME_KEY = "travel_album";
    public static final String SCENE_NAME_KEY = "travel_album";

    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TravelAlbumClient(Context context) {
        super(context, new TravelAlbumDetector(context), "TravelAlbumClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ List process$default(TravelAlbumClient travelAlbumClient, TravelAlbumInputData travelAlbumInputData, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return travelAlbumClient.process(travelAlbumInputData, z);
    }

    public final List<ClusterResultData> cluster(TravelAlbumInputData travelAlbumInputData) {
        Intrinsics.checkNotNullParameter(travelAlbumInputData, "inputData");
        return process$default(this, travelAlbumInputData, false, 2, null);
    }

    public final String getVersionName() {
        String str = (String) runAction(new AIConnector.Action<String>(this) { // from class: com.oplus.aiunit.travelalbum.client.TravelAlbumClient$getVersionName$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TravelAlbumClient f1727a;

            {
                this.f1727a = r1;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String failure(ErrorCode errorCode, String str2) {
                return (String) AIConnector.Action.DefaultImpls.failure(this, errorCode, str2);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public String run() {
                FrameDetector access$getDetector = TravelAlbumClient.access$getDetector(this.f1727a);
                Intrinsics.checkNotNull(access$getDetector, "null cannot be cast to non-null type com.oplus.aiunit.travelalbum.detector.TravelAlbumDetector");
                return ((TravelAlbumDetector) access$getDetector).getVersionName();
            }
        });
        if (str == null) {
            return null;
        }
        return str;
    }

    public final void initConfig(ConfigData configData) {
        Intrinsics.checkNotNullParameter(configData, "configData");
        configData.getType();
        configData.getAppTag();
        configData.getSubAppTag();
    }

    public final List<ClusterResultData> process(TravelAlbumInputData travelAlbumInputData, boolean z) {
        Intrinsics.checkNotNullParameter(travelAlbumInputData, "inputData");
        if (isSupported()) {
            return (List) runAction(new AIConnector.Action<List<? extends ClusterResultData>>(this, travelAlbumInputData, z) { // from class: com.oplus.aiunit.travelalbum.client.TravelAlbumClient$process$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ TravelAlbumClient f1728a;
                public final /* synthetic */ TravelAlbumInputData b;
                public final /* synthetic */ boolean c;

                {
                    this.f1728a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                /* Return type fixed from 'java.util.List<com.oplus.aiunit.travelalbum.data.ClusterResultData>' to match base method */
                @Override // com.oplus.aiunit.core.AIConnector.Action
                public List<? extends ClusterResultData> failure(ErrorCode errorCode, String str) {
                    return (List) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
                }

                /* Return type fixed from 'java.util.List<com.oplus.aiunit.travelalbum.data.ClusterResultData>' to match base method */
                @Override // com.oplus.aiunit.core.AIConnector.Action
                public List<? extends ClusterResultData> run() {
                    FrameInputSlot createInputSlot = TravelAlbumClient.access$getDetector(this.f1728a).createInputSlot();
                    Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                    TravelAlbumInputSlot travelAlbumInputSlot = (TravelAlbumInputSlot) createInputSlot;
                    FrameOutputSlot createOutputSlot = TravelAlbumClient.access$getDetector(this.f1728a).createOutputSlot();
                    Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                    TravelAlbumOutputSlot travelAlbumOutputSlot = (TravelAlbumOutputSlot) createOutputSlot;
                    travelAlbumInputSlot.cluster(new TravelAlbumRequest(TravelAlbumClient.access$getContext(this.f1728a).getPackageName(), this.b.getFaceInfos(), null, null, 0, 16, null));
                    Bitmap bitmap = this.b.getBitmap();
                    Intrinsics.checkNotNull(bitmap);
                    if (travelAlbumInputSlot.setValue(bitmap, this.c) != 0) {
                        return null;
                    }
                    AILog.i(TravelAlbumClient.access$getTAG(this.f1728a), "album cluster process");
                    TravelAlbumClient.access$getDetector(this.f1728a).process(travelAlbumInputSlot, travelAlbumOutputSlot);
                    return travelAlbumOutputSlot.getResult();
                }
            });
        }
        return null;
    }
}
