package com.oplus.gallery.questionnaire.data.remote;

import com.android.providers.downloads.Downloads;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.gci;
import com.oplus.aiunit.vision.lzb;
import com.oplus.aiunit.vision.mg9;
import com.oplus.aiunit.vision.qu9;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.u4j;
import com.oplus.channel.client.data.Action;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireDto;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* compiled from: QuestionnaireService.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ>\u0010\u0002\u001a\u00020\u00032$\b\u0001\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00072\b\b\u0001\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\n¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/remote/QuestionnaireService;", "", "getContent", "Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireDto;", Downloads.Impl.RequestHeaders.COLUMN_HEADER, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", TtmlNode.TAG_BODY, "Lcom/oplus/gallery/questionnaire/data/remote/InputServiceInfoParams;", "(Ljava/util/HashMap;Lcom/oplus/gallery/questionnaire/data/remote/InputServiceInfoParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface QuestionnaireService {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: QuestionnaireService.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/remote/QuestionnaireService$Companion;", "", "()V", "BASE_URL", "", "HTTP_LOGGER_TAG", "TIME_OUT", "", Action.LIFE_CIRCLE_VALUE_CREATE, "Lcom/oplus/gallery/questionnaire/data/remote/QuestionnaireService;", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQuestionnaireService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionnaireService.kt\ncom/oplus/gallery/questionnaire/data/remote/QuestionnaireService$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n1#2:75\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String BASE_URL;
        private static final String HTTP_LOGGER_TAG;
        private static final long TIME_OUT;

        private Companion() {
        }

        public static final void create$lambda$0(String str) {
            lzb.a(HTTP_LOGGER_TAG, str);
        }

        public final QuestionnaireService create() {
            HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new gci(0));
            httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            OkHttpClient build = builder.connectTimeout(TIME_OUT, timeUnit).readTimeout(TIME_OUT, timeUnit).writeTimeout(TIME_OUT, timeUnit).addInterceptor(httpLoggingInterceptor).build();
            u4j.b bVar = new u4j.b();
            bVar.c(BASE_URL);
            bVar.e(build);
            bVar.b(new mg9(new Gson()));
            Object b = bVar.d().b(QuestionnaireService.class);
            Intrinsics.checkNotNullExpressionValue(b, "create(...)");
            return (QuestionnaireService) b;
        }
    }

    @toe("operate_service/v1/prod/get_content")
    Object getContent(@qu9 HashMap<String, String> hashMap, @b92 InputServiceInfoParams inputServiceInfoParams, Continuation<? super QuestionnaireDto> continuation);
}
