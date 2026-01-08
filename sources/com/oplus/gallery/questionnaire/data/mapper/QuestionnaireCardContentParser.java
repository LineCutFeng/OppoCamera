package com.oplus.gallery.questionnaire.data.mapper;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.lzb;
import com.oplus.aiunit.vision.sn4;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireContentData;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireCardContentParser.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/mapper/QuestionnaireCardContentParser;", "", "()V", "parse", "Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireUiData;", "content", "", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class QuestionnaireCardContentParser {
    public static final QuestionnaireCardContentParser INSTANCE = new QuestionnaireCardContentParser();

    private QuestionnaireCardContentParser() {
    }

    public final QuestionnaireUiData parse(String str) {
        if (str != null) {
            try {
                Object fromJson = new Gson().fromJson(str, new TypeToken<QuestionnaireContentData>() { // from class: com.oplus.gallery.questionnaire.data.mapper.QuestionnaireCardContentParser$parse$1$questionnaireContentDataType$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(fromJson, "fromJson(...)");
                return ((QuestionnaireContentData) fromJson).mapperToUiData();
            } catch (Exception e) {
                int i = lzb.f6985a;
                String a2 = sn4.a("QuestionnaireCardContentParser has error -> ", e);
                if (lzb.f6985a <= 6) {
                    Log.e("question::", lzb.c(a2));
                }
            }
        }
        return null;
    }
}
