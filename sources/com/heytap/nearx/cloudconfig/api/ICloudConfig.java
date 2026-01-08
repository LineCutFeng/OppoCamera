package com.heytap.nearx.cloudconfig.api;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.channel.client.data.Action;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* compiled from: ICloudConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0014\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H&J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u0006H&J!\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u000eH&¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\tH&J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\tH&J\u0014\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bH&¨\u0006\u0019"}, d2 = {"Lcom/heytap/nearx/cloudconfig/api/ICloudConfig;", "", "checkUpdate", "", "conditions", "", "", "configCodeVersion", "Lkotlin/Pair;", "", "configCode", Action.LIFE_CIRCLE_VALUE_CREATE, ExifInterface.GPS_DIRECTION_TRUE, NotificationCompat.CATEGORY_SERVICE, "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", Action.LIFE_CIRCLE_VALUE_DESTROY, "", "fileService", "Lcom/heytap/nearx/cloudconfig/api/FileService;", "notifyConditionDimenChanged", "dimen", "notifyProductUpdated", "version", "productVersion", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public interface ICloudConfig {
    boolean checkUpdate();

    Map<String, String> conditions();

    Pair<String, Integer> configCodeVersion(String str);

    <T> T create(Class<T> cls);

    void destroy();

    FileService fileService();

    void notifyConditionDimenChanged(int i);

    void notifyProductUpdated(int i);

    Pair<String, Integer> productVersion();
}
