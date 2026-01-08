package com.accountservice;

import android.content.ContentProviderClient;
import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface;
import com.platform.usercenter.account.ams.apis.beans.MethodConstant;
import com.platform.usercenter.account.ams.provider.AcAccountSdkInitProvider;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.tools.json.JsonUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcRequestHelper.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "it", "Landroid/content/ContentProviderClient;", "invoke", "(Landroid/content/ContentProviderClient;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class h0 extends Lambda implements Function1 {
    public final /* synthetic */ Class $clazz;
    public final /* synthetic */ String $fileName;
    public final /* synthetic */ String $key;
    public final /* synthetic */ boolean $mustEncrypted;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String str, Class cls, String str2, boolean z) {
        super(1);
        this.$fileName = str;
        this.$clazz = cls;
        this.$key = str2;
        this.$mustEncrypted = z;
    }

    public final Object invoke(ContentProviderClient contentProviderClient) {
        Bundle call;
        Bundle bundle = new Bundle();
        String str = this.$key;
        boolean z = this.$mustEncrypted;
        bundle.putString(AcAccountSdkInitProvider.EXTRA_SP_KEY, str);
        bundle.putBoolean(AcAccountSdkInitProvider.EXTRA_SP_MUST_ENCRYPTED, z);
        Object obj = null;
        String string = (contentProviderClient == null || (call = contentProviderClient.call(MethodConstant.LOAD, this.$fileName, bundle)) == null) ? null : call.getString(AcAccountSdkInitProvider.EXTRA_RESULT);
        boolean z2 = false;
        if (!(string == null || string.length() == 0)) {
            obj = JsonUtil.stringToClass(string, this.$clazz);
            StringBuilder sb = new StringBuilder("load cache ");
            sb.append(this.$fileName);
            sb.append(" finish, bean is null? ");
            if (obj == null) {
                z2 = true;
            }
            sb.append(z2);
            AcLogUtil.i("AcRequestHelper", sb.toString());
        } else {
            AcLogUtil.e("AcRequestHelper", "load cache " + this.$fileName + " , content is null");
        }
        return obj;
    }
}
