package com.oplus.gallery.questionnaire.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.oplus.gallery.questionnaire.data.entity.IgnoredRecord;
import java.util.List;
import kotlin.Metadata;

/* compiled from: IgnoredServiceDao.kt */
@Dao
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H'¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/questionnaire/data/local/IgnoredServiceDao;", "", "getIgnoredServiceByServiceId", "", "Lcom/oplus/gallery/questionnaire/data/entity/IgnoredRecord;", "serviceId", "", "insertIgnoredService", "", "ignoredServiceEntity", "questionnaire_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface IgnoredServiceDao {
    @Query("SELECT * FROM ignoredRecord WHERE serviceId == :serviceId")
    List<IgnoredRecord> getIgnoredServiceByServiceId(int i);

    @Insert(onConflict = 1)
    long insertIgnoredService(IgnoredRecord ignoredRecord);
}
