package com.oplus.aiunit.nlp.slot;

import com.oplus.aiunit.core.base.AIContext;
import com.oplus.aiunit.core.base.FrameOutputSlot;
import com.oplus.aiunit.nlp.result.NlpEntity;
import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.yxh;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: NlpOutputSlot.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \b2\u00020\u0001:\u0001\bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/nlp/slot/NlpOutputSlot;", "Lcom/oplus/aiunit/core/base/FrameOutputSlot;", "aiContext", "Lcom/oplus/aiunit/core/base/AIContext;", "(Lcom/oplus/aiunit/core/base/AIContext;)V", "getResult", "", "Lcom/oplus/aiunit/nlp/result/NlpEntity;", "Companion", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNlpOutputSlot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NlpOutputSlot.kt\ncom/oplus/aiunit/nlp/slot/NlpOutputSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
/* loaded from: classes7.dex */
public class NlpOutputSlot extends FrameOutputSlot {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "NlpOutputSlot";

    /* compiled from: NlpOutputSlot.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/aiunit/nlp/slot/NlpOutputSlot$Companion;", "", "()V", "TAG", "", "aiunit.sdk.core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public NlpOutputSlot(AIContext aIContext) {
        super(aIContext);
        Intrinsics.checkNotNullParameter(aIContext, "aiContext");
    }

    public List<NlpEntity> getResult() {
        boolean z;
        Exception e;
        String jsonResult = getJsonResult();
        if (jsonResult == null || jsonResult.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = null;
        if (z) {
            return null;
        }
        try {
            JSONArray optJSONArray = new JSONObject(jsonResult).optJSONArray("processedResult");
            if (optJSONArray == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    NlpEntity fromJson = NlpEntity.Companion.fromJson(optJSONArray.getString(i));
                    if (fromJson != null) {
                        arrayList2.add(fromJson);
                    }
                }
                return arrayList2;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayList2;
                it1.b(e, yxh.a("getResult failed. ", jsonResult, ". "), TAG);
                return arrayList;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
