package com.oplus.gallery.questionnaire.data.mapper;

import com.oplus.aiunit.vision.k90;
import com.oplus.gallery.questionnaire.data.entity.Questionnaire;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiData;
import com.oplus.gallery.questionnaire.data.entity.QuestionnaireUiDataWithServiceId;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Mapper2QuestionnaireUiData.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/mapper/Mapper2QuestionnaireUiData;", "Lcom/oplus/gallery/questionnaire/data/mapper/Mapper;", "", "Lcom/oplus/gallery/questionnaire/data/entity/Questionnaire;", "Lcom/oplus/gallery/questionnaire/data/entity/QuestionnaireUiDataWithServiceId;", "()V", "map", "input", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapper2QuestionnaireUiData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mapper2QuestionnaireUiData.kt\ncom/oplus/gallery/questionnaire/data/mapper/Mapper2QuestionnaireUiData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,32:1\n1855#2,2:33\n*S KotlinDebug\n*F\n+ 1 Mapper2QuestionnaireUiData.kt\ncom/oplus/gallery/questionnaire/data/mapper/Mapper2QuestionnaireUiData\n*L\n24#1:33,2\n*E\n"})
/* loaded from: classes10.dex */
public final class Mapper2QuestionnaireUiData implements Mapper<List<? extends Questionnaire>, List<? extends QuestionnaireUiDataWithServiceId>> {
    public List<QuestionnaireUiDataWithServiceId> map(List<Questionnaire> list) {
        ArrayList a2 = k90.a(list, "input");
        for (Questionnaire questionnaire : list) {
            int serviceId = questionnaire.getServiceId();
            QuestionnaireUiData parse = QuestionnaireCardContentParser.INSTANCE.parse(questionnaire.getContent());
            if (parse != null) {
                a2.add(new QuestionnaireUiDataWithServiceId(serviceId, parse));
            }
        }
        return a2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.gallery.questionnaire.data.mapper.Mapper
    public /* bridge */ /* synthetic */ List<? extends QuestionnaireUiDataWithServiceId> map(List<? extends Questionnaire> list) {
        return map((List<Questionnaire>) list);
    }
}
