package com.oplus.aiunit.vision.client;

import android.content.Context;
import com.oplus.aiunit.core.AIConnector;
import com.oplus.aiunit.core.base.FrameInputSlot;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.detector.picture.NearDupDetector;
import com.oplus.aiunit.vision.result.picture.DupResult;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import com.oplus.aiunit.vision.slot.picture.DupOutputSlot;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NearDupClient.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J6\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\b@FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/client/NearDupClient;", "Lcom/oplus/aiunit/core/AIConnector;", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot;", "Lcom/oplus/aiunit/vision/slot/picture/DupOutputSlot;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "value", "Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "parameters", "getParameters", "()Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;", "setParameters", "(Lcom/oplus/aiunit/vision/detector/picture/NearDupDetector$DupParameters;)V", "process", "Lcom/oplus/aiunit/vision/result/picture/DupResult;", "imageList", "", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupImage;", "featureList", "", "options", "Lcom/oplus/aiunit/vision/slot/picture/DupInputSlot$DupOptions;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class NearDupClient extends AIConnector<DupInputSlot, DupOutputSlot> {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public NearDupDetector.DupParameters f2863a;

    /* compiled from: NearDupClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/vision/client/NearDupClient$Companion;", "", "()V", "TAG", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public NearDupClient(Context context) {
        super(context, new NearDupDetector(context), "NearDupClient");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.client.NearDupClient */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DupResult process$default(NearDupClient nearDupClient, List list, List list2, DupInputSlot.DupOptions dupOptions, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = null;
        }
        if ((i & 4) != 0) {
            dupOptions = null;
        }
        return nearDupClient.process(list, list2, dupOptions);
    }

    public final NearDupDetector.DupParameters getParameters() {
        return this.f2863a;
    }

    @JvmOverloads
    public final DupResult process(List<DupInputSlot.DupImage> list) {
        Intrinsics.checkNotNullParameter(list, "imageList");
        return process$default(this, list, null, null, 6, null);
    }

    public final void setParameters(NearDupDetector.DupParameters dupParameters) {
        NearDupDetector.DupParameters dupParameters2;
        if (dupParameters != null) {
            dupParameters2 = NearDupDetector.DupParameters.copy$default(dupParameters, 0.0f, 0, 0, 7, null);
        } else {
            dupParameters2 = null;
        }
        this.f2863a = dupParameters2;
        getDetector().setParameters(this.f2863a);
    }

    @JvmOverloads
    public final DupResult process(List<DupInputSlot.DupImage> list, List<float[]> list2) {
        Intrinsics.checkNotNullParameter(list, "imageList");
        return process$default(this, list, list2, null, 4, null);
    }

    @JvmOverloads
    public final DupResult process(List<DupInputSlot.DupImage> list, List<float[]> list2, DupInputSlot.DupOptions dupOptions) {
        Intrinsics.checkNotNullParameter(list, "imageList");
        return (DupResult) runAction(new AIConnector.Action<DupResult>(this, list, list2, dupOptions) { // from class: com.oplus.aiunit.vision.client.NearDupClient$process$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ NearDupClient f2864a;
            public final /* synthetic */ List<DupInputSlot.DupImage> b;
            public final /* synthetic */ List<float[]> c;
            public final /* synthetic */ DupInputSlot.DupOptions d;

            {
                this.f2864a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public DupResult failure(ErrorCode errorCode, String str) {
                return (DupResult) AIConnector.Action.DefaultImpls.failure(this, errorCode, str);
            }

            @Override // com.oplus.aiunit.core.AIConnector.Action
            public DupResult run() {
                FrameInputSlot createInputSlot = NearDupClient.access$getDetector(this.f2864a).createInputSlot();
                Intrinsics.checkNotNullExpressionValue(createInputSlot, "createInputSlot(...)");
                DupInputSlot dupInputSlot = (DupInputSlot) createInputSlot;
                FrameOutputSlot createOutputSlot = NearDupClient.access$getDetector(this.f2864a).createOutputSlot();
                Intrinsics.checkNotNullExpressionValue(createOutputSlot, "createOutputSlot(...)");
                DupOutputSlot dupOutputSlot = (DupOutputSlot) createOutputSlot;
                if (dupInputSlot.setValue(this.b, this.c, this.d) != 0) {
                    return null;
                }
                NearDupClient.access$getDetector(this.f2864a).process(dupInputSlot, dupOutputSlot);
                return dupOutputSlot.getResult();
            }
        });
    }
}
