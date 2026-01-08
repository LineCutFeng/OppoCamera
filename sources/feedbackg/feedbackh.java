package feedbackg;

import android.os.Handler;
import android.text.TextUtils;
import com.customer.feedback.sdk.FeedbackHelper;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.vision.efo;
import com.oplus.aiunit.vision.k9e;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class feedbackh {

    /* renamed from: a  reason: collision with root package name */
    public static final feedbackh f16341a = new feedbackh();

    /* loaded from: classes4.dex */
    public static final class feedbacka extends Lambda implements Function1<feedbackh, Unit> {
        public final /* synthetic */ JSONObject feedbacka;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public feedbacka(JSONObject jSONObject) {
            super(1);
            this.feedbacka = jSONObject;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(feedbackh feedbackh) {
            Intrinsics.checkNotNullParameter(feedbackh, "$this$ktxRunOnUi");
            FeedbackHelper.RequestMadeCallback requestMadeCallback = com.customer.feedback.sdk.feedbacka.f;
            if (requestMadeCallback != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<String> keys = this.feedbacka.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String optString = this.feedbacka.optString(next);
                    if (!TextUtils.isEmpty(optString)) {
                        RequestData.Companion companion = RequestData.Companion;
                        Intrinsics.checkNotNullExpressionValue(next, "key");
                        Intrinsics.checkNotNullExpressionValue(optString, "value");
                        RequestData fromString = companion.fromString(next, optString);
                        if (fromString != null) {
                            arrayList.add(fromString);
                        }
                    }
                }
                requestMadeCallback.onRequestMade(arrayList);
            }
            return Unit.INSTANCE;
        }
    }

    @JvmStatic
    public static final void a(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        feedbacka feedbacka2 = new feedbacka(jSONObject);
        Handler handler = efo.f3669a;
        Intrinsics.checkNotNullParameter(feedbacka2, "block");
        efo.f3669a.post(new k9e(4, feedbacka2, f16341a));
    }
}
